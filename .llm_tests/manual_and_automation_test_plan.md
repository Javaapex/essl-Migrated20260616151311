**Test Plan for Migrated Java Project**

**Unit Test Inventory:**

1. `AttendanceController`:
	* `buildSummary` method: assert correct label and count formatting
	* `sendAttendanceEmailHtml` method: assert email content and attachments
2. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert email content and attachments
3. `AttendanceService`:
	* `getAttendanceRecords` method: assert correct attendance records retrieval
4. `WeeklyAttendanceReportService`:
	* `generateWeeklyReport` method: assert correct report generation
5. `SoapClient`:
	* `sendSoapRequest` method: assert correct SOAP request sending
6. `SoapParser`:
	* `parseSoapResponse` method: assert correct SOAP response parsing

**Automated Test Plan:**

1. Integration tests:
	* Test API endpoints (e.g., `/api/attendance`)
	* Test SOAP client interactions
2. Regression suite:
	* Test attendance record retrieval and reporting
	* Test email sending and attachments
	* Test SOAP client interactions

**Manual Test Cases:**

1. User flow 1: Attendance record creation and reporting
	* Steps:
		1. Create attendance record
		2. Generate weekly report
		3. Send daily email
	* Expected results:
		1. Attendance record created successfully
		2. Weekly report generated correctly
		3. Daily email sent successfully
2. User flow 2: SOAP client interaction
	* Steps:
		1. Send SOAP request
		2. Parse SOAP response
	* Expected results:
		1. SOAP request sent successfully
		2. SOAP response parsed correctly

**Version-Migration Focus:**

1. Dependency version changes:
	* Test compatibility with new dependency versions
2. Runtime version changes:
	* Test compatibility with new runtime versions
3. API changes:
	* Test API endpoint changes and compatibility
4. Database changes:
	* Test database schema changes and compatibility

**Test Scenarios:**

1. Happy path:
	* Test successful attendance record creation and reporting
	* Test successful SOAP client interaction
2. Error scenarios:
	* Test attendance record creation with invalid data
	* Test SOAP client interaction with invalid data
3. Edge cases:
	* Test attendance record creation with large data sets
	* Test SOAP client interaction with large data sets