# DemoQA Selenium TestNG Framework

A Java 17+ UI automation framework for the [DemoQA](https://demoqa.com/) Buttons and Text Box pages. It uses Selenium WebDriver, Maven, and TestNG, follows the Page Object Model, reads data-driven tests from CSV, and generates an Extent Reports HTML report.

## Technology

- Java 17+
- Maven
- Selenium 4 with Selenium Manager for driver resolution
- TestNG
- OpenCSV
- Extent Reports 5 (`ExtentSparkReporter`)

## Prerequisites

- JDK 17 or newer
- Maven 3.9 or newer
- An installed browser: Chrome (default), Firefox, or Microsoft Edge
- Internet access to download Maven dependencies and access DemoQA

WebDriverManager is not used. Selenium Manager resolves the browser driver automatically.

## Run the tests

Run the complete TestNG suite from the project root:

```shell
mvn test
```

Run headlessly with Chrome:

```shell
mvn test -Dheadless=true
```

Chrome is the default browser. Choose another supported browser with the `browser` system property:

```shell
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

Headless mode is configured for Chrome and Firefox. The test suite is configured in the root `testng.xml` and runs through Maven Surefire.

## Test coverage

### Buttons page

`https://demoqa.com/buttons`

- Double-clicks the button with Selenium `Actions` and checks its confirmation message.
- Right-clicks the button with Selenium `Actions` and checks its confirmation message.
- Clicks the dynamically identified button and checks its confirmation message.

### Text Box page

`https://demoqa.com/text-box`

- Reads multiple test cases from `src/test/resources/testdata.csv` using TestNG's `@DataProvider`.
- Submits each row and checks that the name, email, current address, and permanent address match the input.
- Scrolls the Submit button into view before clicking to avoid page overlays.

## Screenshots

The Buttons page screenshot shows all three interactions and their confirmation messages:

![DemoQA Buttons page with double-click, right-click, and dynamic-click confirmations](docs/screenshots/buttons-page.png)

The Text Box screenshot shows a completed form and the submitted output:

![DemoQA Text Box form and submitted output](docs/screenshots/text-box-submission.png)

The CSV file includes a header row and must use these columns in order:

```csv
fullName,email,currentAddress,permanentAddress
```

Add test cases as additional rows using the same four-column format. OpenCSV handles quoted CSV values.

## Project layout

```text
.
├── pom.xml
├── testng.xml
└── src
    └── test
        ├── java
        │   ├── base
        │   │   └── BaseTest.java
        │   ├── pages
        │   │   ├── ButtonsPage.java
        │   │   └── TextBoxPage.java
        │   ├── tests
        │   │   ├── ButtonsTest.java
        │   │   └── TextBoxTest.java
        │   └── utils
        │       ├── CSVUtils.java
        │       └── ExtentListener.java
        └── resources
            └── testdata.csv
```

`BaseTest` creates and quits a thread-local WebDriver for each test. Page objects contain browser interactions and waits; assertions live in the test classes. The TestNG listener records pass, fail, and skip results and attaches a Base64 screenshot to failures when a screenshot is available.

## Reports

After a test run, open the Extent report at:

```text
test-output/ExtentReport.html
```

Maven Surefire also writes its test results under `target/surefire-reports/`. Both output directories are generated locally and excluded from version control.
