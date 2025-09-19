Feature: Adding delivery disposal service request

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
   
    
    And user will click DeliveryDisposal
    #And user will click and select unitNumber
    And user will enter contact person name
    And user will enter contact person number
    And user will select type of request
    And user will select no.Items
    And user will click and select DeliveryDate
    And user will enter item description
    And user will click on submit
    
    
    
    
    Examples:
| email 			  | password |
|d255d6@maila42.com   |EX@logi(123|
             