Feature: Click on Place Order and complete the order process

  Background:
    Given enter username 'lionking123@gmail.com' and password 'lionking123' and login

  @order
  Scenario: Place an order for the items in the cart

    When click on electronics and select cell phones subcategory
    And select the desired item and add to cart
    And click on cart icon and proceed to checkout
    And enter shipping details and select shipping method
    And enter payment information and review the order
    Then click on Place Order and the order should be placed successfully


  @coupon
  Scenario Outline: Login, add book to cart, apply coupon code and validate

    When I add a book item to the cart
    And I go to the cart
    And I apply the coupon code "<couponCode>"
    Then the coupon code should be accepted or rejected accordingly
    Examples:
      | couponCode |
      | BOOK10OFF  |

