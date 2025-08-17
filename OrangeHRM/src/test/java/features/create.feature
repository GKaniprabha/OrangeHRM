Feature: Create Customer on the OrangeHRM Application

@createEmployee
Scenario Outline: Create Profile

#Given Launch the browser
#Then Load the url
#When Click the login
#Then Enter Employee Name
#And Enter Employee Id
#Then Enter supervisor Name
#When Select Job Title
#And Select sub unit
Given Click the PIM Module
And Click Add to create
Then Enter Employee FName "<EmpName>"
And Enter Employee LName "<LName>"
And Enter Employee Id "<EmpId>"
When Click save
#And Submit personalDetail
Then Verify Employee Created

Examples:
|EmpName|LName|EmpId|
|ABC|Z|2601|
|BCD|Y|2602|
|CDE|X|2603|


@editHRM
Scenario: Edit HRM User profile

#Given Click the PIM Module
When Enter Employee Id
Then Click Search
And click edit
Then Edit fName
When Save Edit entry

@deleteHRM
Scenario: Delete HRM User profile

#Given Click the PIM Module
#When Enter Employee Id
#Then Click Search
And click delete
#And delete user












