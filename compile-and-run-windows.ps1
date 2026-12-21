Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt
javac -d out @sources.txt
if ($LASTEXITCODE -eq 0) { java -cp out com.corejava.employeepayroll.main.EmployeeManagementApplication }
