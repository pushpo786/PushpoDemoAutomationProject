Feature: BestBuy homepage checks

  @bestBuyHomepage1
  Scenario Outline: As a user I should be able to validate home page functionality
    Given User on Best Buy homepage
    When user clicks on search box
    And enters product name as "<ProductName>"
    And clicks on search button
    Then user should see results for product name as "<ProductName>"

    Examples:
    |ProductName|
    |laptop     |
    |Camera     |

    @bestBuyHomepage2
Scenario: As a user I should be able to validate Account create functionality
#    Given User on Best Buy homepage
    When user clicks on Account icon
    And clicks on Create Account button
    Then user should see Create Account page


