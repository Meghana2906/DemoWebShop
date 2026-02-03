Feature: Coupon Code Validation
  As a user of DemoWebShop
  I want to login, add a book to the cart, apply a coupon code, and validate its acceptance

  Scenario: Login, add book to cart, apply coupon code and validate
    Given I login to the DemoWebShop with username "<username>" and password "<password>"
    When I add a book item to the cart
    And I go to the cart
    And I apply the coupon code "<couponCode>"
    Then the coupon code should be accepted or rejected accordingly
