@Web @Products
Feature: Products page functionality
  As a logged-in user
  I want to browse and sort products
  So that I can find what I need

  @Smoke
  Scenario Outline: Products are displayed after login [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And the user is logged in as "standard_user"
    Then the products page displays at least 1 product
    And each product has a name and a price
    Examples:
      | ID       | Browser | Version | Resolution |
      | TEST-004 | Chrome  | Latest  | 1920x1080  |

  Scenario Outline: Sort products by name A to Z [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And the user is logged in as "standard_user"
    When the user sorts products by "Name (A to Z)"
    Then the products are sorted correctly
    Examples:
      | ID       | Browser | Version | Resolution |
      | TEST-005 | Chrome  | Latest  | 1920x1080  |
      | TEST-005 | Firefox | Latest  | 1920x1080  |

  Scenario Outline: Sort products by price low to high [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And the user is logged in as "standard_user"
    When the user sorts products by "Price (low to high)"
    Then the products are sorted correctly
    Examples:
      | ID       | Browser | Version | Resolution |
      | TEST-006 | Chrome  | Latest  | 1920x1080  |
      | TEST-006 | Firefox | Latest  | 1920x1080  |
