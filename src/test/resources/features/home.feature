@ecom @home
Feature: Ecommerce home and catalog
  As a shopper
  I want to browse products on the home page
  So that I can pick items to buy

  Background:
    Given the ecommerce app is open

  Scenario: Home page loads with navbar
    Then I should see the site navbar
    And I should see product listings on the home page

  Scenario: Open a product from the catalog
    When I open the first product from the catalog
    Then I should see the product details page
