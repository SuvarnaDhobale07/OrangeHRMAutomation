@quicklaunch
Feature: Quick Launch
  The six dashboard shortcuts and the pages behind them.
  No leave or timesheet is ever submitted, because the demo site is shared.

  Background:
    Given I am logged in

  @TC16 @smoke
  Scenario: All Quick Launch buttons are shown
    Then Quick Launch shows these buttons:
      | Assign Leave |
      | Leave List   |
      | Timesheets   |
      | Apply Leave  |
      | My Leave     |
      | My Timesheet |

  @TC17
  Scenario Outline: Quick Launch opens <button>
    When I open "<button>" from Quick Launch
    Then the page "<path>" opens with the title "<title>"

    Examples:
      | button       | path                        | title           |
      | Assign Leave | /leave/assignLeave          | Assign Leave    |
      | Leave List   | /leave/viewLeaveList        | Leave List      |
      | Timesheets   | /time/viewEmployeeTimesheet | Select Employee |
      | Apply Leave  | /leave/applyLeave           | Apply Leave     |
      | My Leave     | /leave/viewMyLeaveList      | My Leave List   |
      | My Timesheet | /time/viewMyTimesheet       | My Timesheet    |

  @TC18 @negative
  Scenario: Assign Leave mandatory fields
    When I open "Assign Leave" from Quick Launch
    And I submit the form without filling it in
    Then these fields are marked Required:
      | Employee Name |
      | Leave Type    |
      | From Date     |
      | To Date       |

  @TC19 @negative
  Scenario: Apply Leave mandatory fields
    When I open "Apply Leave" from Quick Launch
    Given the user has leave to apply for
    When I submit the form without filling it in
    Then these fields are marked Required:
      | Leave Type |
      | From Date  |
      | To Date    |

  @TC20 @negative
  Scenario: Leave List search for dates without any leave
    When I open "Leave List" from Quick Launch
    And I search the leave list from "2035-01-01" to "2035-01-31"
    Then no leave records are found

  @TC21
  Scenario: My Leave shows the search form and results
    When I open "My Leave" from Quick Launch
    Then the leave search form is shown
    And the leave results are loaded

  @TC22 @negative
  Scenario: Timesheets needs an employee name
    When I open "Timesheets" from Quick Launch
    And I submit the form without filling it in
    Then these fields are marked Required:
      | Employee Name |

  @TC23
  Scenario: My Timesheet shows the current period and status
    When I open "My Timesheet" from Quick Launch
    Then the current timesheet period is shown
    And the timesheet status is shown
