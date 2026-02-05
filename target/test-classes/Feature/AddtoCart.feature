Feature: Product purchase in SauceDemo

  As a logged-in user
  I want to add products to the cart and complete checkout
  So that I can successfully place an order

  Scenario: Add products and complete purchase
  Given the user is logged into the SauceDemo application with valid credentials
  When the user adds any two products to the cart
  Then the cart badge should display 2 items
  And proceeds to checkout

  And the user enters valid checkout information
  And finishes the purchase

  Then a confirmation message should be displayed