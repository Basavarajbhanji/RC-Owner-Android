Feature: Adding AccessPassRquest service request

  

 
  Scenario Outline: Successfull login
   Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
   And user will click on newServiceRequest
    
   
    And User will click on AccessPassRquest
    And user will click and select the unitNumber
    And user selects access type
    And user will select reason for request
    And user will enter number of cards
    And user will enter remarks
    And user will click AccessPassSubmit
    
    
    
    
    
    
    
    
    Examples:
| email 			  | password |
|d255d6@maila42.com   |EX@logi(123|
             