# OrangeHRM Test Automation

UI test automation for the public [OrangeHRM demo](https://opensource-demo.orangehrmlive.com/web/index.php/auth/login),
built with **Selenium WebDriver, Java, Cucumber (BDD), TestNG and Maven** using the **Page Object Model**.

## How it fits together

```
testng.xml -> TestRunner -> feature file -> step definition -> page object -> browser
                                  Hooks: open browser before / screenshot + close after
```

| Folder | Purpose |
|---|---|
| `src/main/java/.../config` | `Config` reads `config.properties`; `-Dkey=value` overrides it |
| `src/main/java/.../driver` | `DriverFactory` starts Chrome, Edge or Firefox, one per thread |
| `src/main/java/.../pages` | Page objects: locators and actions. `BasePage` holds the shared waits |
| `src/test/resources/features` | Test cases in Gherkin |
| `src/test/java/.../steps` | Step definitions: connect Gherkin to pages, and hold the assertions |
| `src/test/java/.../hooks` | Setup and teardown for each scenario |
| `src/test/java/.../runner` | Runs Cucumber through TestNG |

## Test cases

| ID | Test case | Type | Tags |
|---|---|---|---|
| TC01 | Login page shows logo and fields | Positive | smoke, public |
| TC02 | Password is masked | Positive | public |
| TC03 | Both login fields empty | Negative | public |
| TC04 | Password left empty | Negative | public |
| TC05 | Forgot password opens the reset page | Positive | public |
| TC06 | Login with valid credentials | Positive | smoke |
| TC07 | Login refused for invalid credentials (3 data sets) | Negative | |
| TC08 | Dashboard needs a login | Negative | smoke, public |
| TC09 | Logout ends the session | Positive | smoke |
| TC10 | Open modules from the side menu (5 data sets) | Positive | |
| TC11 | Search in the side menu | Positive | |
| TC12 | Add, search and delete an employee | End to end | smoke |
| TC13 | Employee first and last name are mandatory | Negative | |
| TC14 | Search with an unknown employee id | Negative | |
| TC15 | Search a system user | Positive | |
| TC16 | All 6 Quick Launch buttons are shown | Positive | smoke |
| TC17 | Each Quick Launch button opens its page (6 data sets) | Positive | |
| TC18 | Assign Leave mandatory fields | Negative | |
| TC19 | Apply Leave mandatory fields | Negative | |
| TC20 | Leave List search for dates without leave | Negative | |
| TC21 | My Leave shows search form and results | Positive | |
| TC22 | Timesheets needs an employee name | Negative | |
| TC23 | My Timesheet shows period and status | Positive | |

23 test cases, 34 executions including data sets. `@public` tests do not log in.

## Run

Needs JDK 17 or later, Maven and a browser. The browser driver is downloaded automatically.

```
mvn clean test
mvn clean test "-Dcucumber.filter.tags=@smoke"
mvn clean test -Dbrowser=edge -Dheadless=true
```

On Windows without Java or Maven installed, `run-tests.cmd` takes the same options and uses the copies
bundled with IntelliJ IDEA. In IntelliJ, right-click `testng.xml` and choose Run.

## Reports

`reports/ExtentReport.html` and `reports/cucumber-report.html`. Failed scenarios include a screenshot.

## Notes

- **One login per run:** the first scenario that needs a login signs in and `SavedLogin` keeps its cookies in memory.
  Later scenarios put them into their own new browser. An expired login is detected and renewed.
  TC06, TC07 and TC09 use the real login page, because login and logout are what they test.
- The demo site is shared and reset regularly. TC12 creates its own employee with a unique id and deletes
  only that one. If the test stops halfway, that employee stays until the site is reset.
- TC18 to TC23 never submit leave or a timesheet. TC19 is skipped if the demo user has no leave balance.
- The username and password in `config.properties` are the public ones printed on the demo login page.
