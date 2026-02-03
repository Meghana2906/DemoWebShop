Feature: Login to the demo webshop

  Scenario: Login to the demo webshop

    Given click on the login
    When enter username 'lionking123@gmail.com' and password 'lionking123'
    And click login button to enter
    Then validate the login


