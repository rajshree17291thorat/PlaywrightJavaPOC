Feature: Admin - Add User

  Scenario: Add new user from Admin page
    Given User is on login page
    When User enters username and password
    And User navigates to Admin page
    And User clicks on Add button
    And User enters user details
    Then User should be added successfully
