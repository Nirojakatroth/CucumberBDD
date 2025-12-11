Feature: OrangeHRM login

  @Regression
  Scenario: Successful login with credentials

    Given I launch chrome browser
    When I open OrangeHRM url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
    And  User enters Username as "Admin" and Password as "admin123"
    And Click on Login button
    Then Validate login result "success"
    When User clicks on logout button
    And Close browser

  Scenario Outline: login Data Driven
    Given I launch chrome browser
    When I open OrangeHRM url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
    And  User enters Username as "<username>" and Password as "<password>"
    And Click on Login button
    Then Validate login result "<expected>"
    And Close browser

    Examples:
      | username | password | expected   |
      | Admin    | admin123 | success    |
      | Wrong    | wrong123 | failure    |

