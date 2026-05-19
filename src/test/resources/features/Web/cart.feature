@Web @Cart
Feature: Shopping cart functionality
  As a logged-in user
  I want to add and remove items from my cart
  So that I can manage my purchases

  @Smoke
  Scenario Outline: Add product to cart [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And the user is logged in as "standard_user"
    When the user adds the first product to the cart
    Then the cart badge shows "1"
    Examples:
      | ID       | Browser | Version | Resolution |
      | TEST-007 | Chrome  | Latest  | 1920x1080  |

  Scenario Outline: Remove product from cart [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And the user is logged in as "standard_user"
    When the user adds the first product to the cart
    And the user removes the product from the cart
    Then the cart badge is not displayed
    Examples:
      | ID       | Browser | Version | Resolution |
      | TEST-008 | Chrome  | Latest  | 1920x1080  |
      | TEST-008 | Firefox | Latest  | 1920x1080  |

  Scenario Outline: Add product and view cart [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And the user is logged in as "standard_user"
    When the user adds the first product to the cart
    And the user navigates to the cart
    Then the cart contains 1 item
    Examples:
      | ID       | Browser | Version | Resolution |
      | TEST-009 | Chrome  | Latest  | 1920x1080  |
      | TEST-009 | Firefox | Latest  | 1920x1080  |
      | TEST-009 | Edge    | Latest  | 1920x1080  |
