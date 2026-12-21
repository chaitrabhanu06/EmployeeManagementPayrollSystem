package com.corejava.employeepayroll.manager;

import com.corejava.employeepayroll.model.*;
import com.corejava.employeepayroll.task.PayrollTask;
import com.corejava.employeepayroll.exception.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class PayrollManager implements AutoCloseable {
    private final Queue<Employee> queue=new ArrayDeque<>();
    private final List<PayrollResult> history=Collections.synchronizedList(new ArrayList<>());
    private final ConcurrentHashMap<Integer,PayrollResult> resultByEmployee=new ConcurrentHashMap<>();
    private final AtomicInteger payrollIds=new AtomicInteger(1000);
    private final ExecutorService executor=Executors.newFixedThreadPool(Math.max(2,Runtime.getRuntime().availableProcessors()));
    public synchronized void enqueue(Employee e){queue.offer(e);}
    public synchronized List<Employee> pending(){return new ArrayList<>(queue);}
    public synchronized PayrollResult processNext() throws PayrollProcessingException {
        Employee e=queue.poll();if(e==null)throw new IllegalStateException("No pending payroll requests.");
        return processOne(e);
    }
    private PayrollResult processOne(Employee e)throws PayrollProcessingException{
        Payroll payroll=new Payroll(payrollIds.incrementAndGet(),e);
        try{
            PayrollResult r=executor.submit(new PayrollTask(payroll)).get();
            history.add(r);resultByEmployee.put(e.getId(),r);return r;
        }catch(InterruptedException ex){Thread.currentThread().interrupt();throw new PayrollProcessingException("Payroll interrupted.",ex);}
        catch(ExecutionException ex){throw new PayrollProcessingException("Payroll task failed.",ex.getCause());}
    }
    public List<PayrollResult> processBulk(Collection<Employee> employees)throws PayrollProcessingException{
        List<Future<PayrollResult>> futures=new ArrayList<>();
        for(Employee e:employees)futures.add(executor.submit(new PayrollTask(new Payroll(payrollIds.incrementAndGet(),e))));
        List<PayrollResult> results=new ArrayList<>();
        for(Future<PayrollResult> f:futures)try{
            PayrollResult r=f.get();results.add(r);history.add(r);resultByEmployee.put(r.getEmployeeId(),r);
        }catch(InterruptedException ex){Thread.currentThread().interrupt();throw new PayrollProcessingException("Bulk payroll interrupted.",ex);}
        catch(ExecutionException ex){throw new PayrollProcessingException("Bulk payroll task failed.",ex.getCause());}
        return results;
    }
    public List<PayrollResult> getHistory(){synchronized(history){return new ArrayList<>(history);}}
    public Optional<PayrollResult> findResult(int employeeId){return Optional.ofNullable(resultByEmployee.get(employeeId));}
    public synchronized int pendingCount(){return queue.size();}
    @Override public void close(){executor.shutdown();try{if(!executor.awaitTermination(5,TimeUnit.SECONDS))executor.shutdownNow();}
        catch(InterruptedException e){executor.shutdownNow();Thread.currentThread().interrupt();}}
}
