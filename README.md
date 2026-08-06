# RestAssured Practise Project

This project demonstrates API testing using RestAssured and TestNG, with reporting via Allure and ExtentReports.

---

## 1. How to Clone the Project
Open a terminal and run:
git clone https://github.com/your-username/RestAssured_Practise.git
cd RestAssured_Practise

---

## 2. How to Build with Maven
Run the following command in the project root:
mvn clean install
This will compile the code, run unit tests, and package the project.

---

## 3. How to Run Tests
Execute:
mvn clean test
This will run all TestNG test classes under src/test/java.

---

## 4. How to Run Allure Reporting Using Batch File
A batch file (createAllureReport.bat) is provided in the project root.
Double‑click it or run:
createAllureReport.bat
It will generate and serve the Allure report from:
target/allure-results
and open it in your browser.

---

## 5. How to Check Extent Report
After running tests, ExtentReports generates:
target/extent-report.html
Open this file in any browser to view the styled HTML report.

---

## Notes
- Allure requires the allure-testng dependency and listener registration.
- ExtentReports is configured via ReportManager.java.
- Keep dependencies updated in pom.xml.

---

## Author
Pooja Mistri  
Practising API testing with RestAssured + Java + TestNG
