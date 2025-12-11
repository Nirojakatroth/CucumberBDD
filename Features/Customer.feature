Feature: Add New User in OrangeHRM

  Background: below are the commen steps every scenario
    Given I launch chrome browser
    When I open OrangeHRM url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
    And User enters Username as "Admin" and Password as "admin123"
    And Click on Login button
    And Validate login result "success"

  Scenario: Successfully Add a New User
    And Click Admin menu
    And Click Add button
    And Select User Role as "Admin"
    And Select Status as "Enabled"
    And Enter Employee Name "ABC  DEF"
    And Enter New Username "TestUser001"
    And Enter New Password "Test@123"
    And Enter Confirm Password "Test@123"
    Then Click Save button
    And Close browser

    @Smoke
  Scenario: Search User by UserName
    And Click Admin menu
    And Enter the userName as "Admin"
    And Select the User Role as "Admin"
    And Enter Employee Name "Ranga  Akunuri"
    And Select the Status as "Enabled"
    Then Click Search
      Then Validate Record or No Record



