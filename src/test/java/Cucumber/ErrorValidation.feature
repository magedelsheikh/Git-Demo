@tag
  Feature: Error message validation in the login page

    Background:
      Given  I landed on  ecommerce website

    @tag1
    Scenario Outline: Negative test of login with incorrect username and password
      When login with "<username>" and "<password>"
      Then "Incorrect Email or Password." message is displayed

      Examples:
        | username              | password  |
        |magedunix@outlook.com | wrongP@ss  |