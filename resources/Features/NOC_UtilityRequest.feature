Feature: NOC for Utility request

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
    And user will click on NOC for Utilities
    
    And   clicks and selects the Community
    And   clicks and selcts the Precincts
    And   click and selects the Unit   
    And user uploads titleDeed
    And user uploads ADDC clearance
    And user upload owner EID FrontSideCopy
    And user upload owner EID BackSideCopy
  
   And user clik UtilitiesSubmit
    
    
Examples:
| email 			        | password |
|d255d6@maila42.com   |EX@logi(123|
             