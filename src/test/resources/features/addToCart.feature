Feature: Select the item

  Scenario: Select an item and add to cart
    Given enter username 'lionking123@gmail.com' and password 'lionking123' and login the page
    When click on Electronics category
    And click on cell phones subcategory
    And select the desired item
    And I add the item to the cart
    Then the item should be added to the cart successfully