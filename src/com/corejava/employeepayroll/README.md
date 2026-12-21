# Employee Management & Payroll Processing System

Core Java 17+ console application. No database, frameworks, or external libraries.

## Run
From the project root:

```bash
javac -d out $(find src -name "*.java")
java -cp out com.corejava.employeepayroll.main.EmployeeManagementApplication
```

On Windows PowerShell, compile with:
```powershell
Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt
javac -d out @sources.txt
java -cp out com.corejava.employeepayroll.main.EmployeeManagementApplication
```

## Included
- Employee types and polymorphic salary calculation
- Employee CRUD/search, skills with HashSet
- Department management and assignment
- ArrayList + HashMap employee storage
- FIFO payroll queue using ArrayDeque
- Reports using LinkedHashMap/TreeMap
- Bulk payroll using ExecutorService, Callable and Future
- ConcurrentHashMap result tracking, synchronized manager operations and AtomicInteger IDs
- Custom exceptions and input validation

## Notes
All data is in memory and is lost when the application exits, as required by the specification.
Salary values are sample business rules: permanent net = basic + HRA + DA + allowances - deductions; contract = hourly rate × hours; intern = stipend + allowance.
