Feature: Add products to cart and verify details

Scenario: Add two products to cart and verify details
  Given Launch browser
  And Navigate to url 
  Then Verify home page is visible successfully
  When Click Products button
  And Hover over first product and click Add to cart
  And Click Continue Shopping button
  And Hover over second product and click Add to cart
  And Click View Cart button
  Then Verify both products are added to Cart
  And Verify their prices, quantity and total price
