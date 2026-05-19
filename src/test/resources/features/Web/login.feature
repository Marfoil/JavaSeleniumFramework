@Web @Login
Feature: Login functionality
  As a user of the SauceDemo application
  I want to be able to log in with valid credentials
  So that I can access the products page

  @Smoke
  Scenario Outline: Successful login with standard user [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And the user navigates to the login page
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the user is redirected to the products page
    Examples:
      | ID       | Browser | Version | Resolution |
      | TEST-001 | Chrome  | Latest  | 1920x1080  |
      | TEST-001 | Firefox | Latest  | 1920x1080  |
      | TEST-001 | Chrome  | Latest  | 1280x768   |

  Scenario Outline: Login with invalid credentials [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And the user navigates to the login page
    When the user logs in with username "invalid_user" and password "wrong_pass"
    Then an error message "Epic sadface: Username and password do not match any user in this service" is displayed
    Examples:
      | ID       | Browser | Version | Resolution |
      | TEST-002 | Chrome  | Latest  | 1920x1080  |

  Scenario Outline: Login with locked out user [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And the user navigates to the login page
    When the user logs in with username "locked_out_user" and password "secret_sauce"
    Then an error message "Epic sadface: Sorry, this user has been locked out" is displayed
    Examples:
      | ID       | Browser | Version | Resolution |
      | TEST-003 | Chrome  | Latest  | 1920x1080  |
