#Author	: Arif Pebri
#Feature: Saucedemo Test

@LoginSaucedemo
Feature: Testing Login Page Saucedemo

   @login
   Scenario Outline: Login with valid credentials
     Given user login to web and input <username> and <password> valid
     And user verify all product in homepage

     Examples: 
      | username  		| password 		 |
      | standard_user | secret_sauce |
      
   @loginInvalid
   Scenario Outline: Login with invalid credentials
   	 Given user login to web and input <username> and <password> invalid
   	 
   	 Examples: 
      | username  			| password 		 |
      | locked_out_user | secret_sauce |
   	 	 
   @addProduct
   Scenario: Add product to checkout
   	And user verify all product in homepage
   	And user add to cart one product and click cart
      
   @checkoutProduct
   Scenario: Checkout Product
   	And user checkout product
   	And user checkout overview
   	
   @successOrder
   Scenario: Success Order
   	And user verify success order
   	
   @logOut
   Scenario: User Log Out
   	Then User Logout from website