@ecom @cart
Feature: Cart and checkout
  As a shopper
  I want to add products to my cart
  So that I can checkout

  Background:
    Given the ecommerce app is open

  Scenario: Navigate to cart
    When I go to the cart page
    Then I should see the cart page

  Scenario: Add product to cart from product page
    When I open the first product from the catalog
    And I add the product to the cart
    And I go to the cart page
    Then the cart should contain at least one item
