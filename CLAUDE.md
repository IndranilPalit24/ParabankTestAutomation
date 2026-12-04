@AGENTS.md

## Commands
- Compile only:      mvn -q test-compile
- Check step binding: mvn test -Dtest=<Name>PageRunner -Dcucumber.execution.dry-run=true
- Run one feature:   mvn test -Dtest=<Name>PageRunner