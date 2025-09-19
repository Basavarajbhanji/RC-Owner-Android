Feature: Tenacy contract extension

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
    And user will click on teacy contract extension
    And user will click and select contract start date TCE
    And user will clicks and selcts contract end date TCE
    And user uploads Tawtheeq contract TCE
    And user uploads tenacy contract TCE
    And user clik submit TCE
    
    
Examples:
| email 			  | password |
|7285ad@mail707.com  |EX@logi(123|