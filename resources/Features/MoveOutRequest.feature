Feature: Move out request

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
    And user will click on MoveOutrequest
    
    
    #And   click and selects the Unit MOR
    
    And user enter reason for leaving
    And user enter location for leaving MOR
    And user click and select furniture move out date MOR
    And user click and select preffered time MOR
    
    
#    And user uploads ADDC Bills
#    And user uploads District cooling document
#    And user click and select furniture move out date
    And user click and select move out date MOR
    And user click and selects move out time MOR
   
  
    And user clik submit MOR
    
    
Examples:
| email 			  | password |
|9d09a1@mail9e8.com   |EX@logi(123|
             