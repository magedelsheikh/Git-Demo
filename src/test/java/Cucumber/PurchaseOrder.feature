@tag
Feature: Purchase The  Order from the ecommerce website

    Background:
      Given  I landed on  ecommerce website

    @tag1
    Scenario Outline: Posetive test of submitting the order
      Given login with "<username>" and "<password>"
      When i add the product "<productName>" to the cart
      And Check out the "<productName>" and submit order
      Then "THANKYOU FOR THE ORDER." message is displayed on the ConfirmationPage

      Examples:
        | username              | password  | productName    |
        | magedunix@outlook.com | P@ssw0rd | ZARA COAT 3   |
