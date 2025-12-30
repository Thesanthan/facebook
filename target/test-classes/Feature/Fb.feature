Feature: Facebook Login Functionality

  Scenario: Login with valid credentials
    Given user launches the Facebook application
    When user enters valid username and password
    And clicks on login button
    Then user should be logged in successfully
