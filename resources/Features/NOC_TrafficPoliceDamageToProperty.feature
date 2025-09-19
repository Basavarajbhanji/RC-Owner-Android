Feature: NOC for traffic police for property damage

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
    And user will click on NOC traffic police for property damage
#    And user click and selects unit NOCTP
    And user uploads Driving license 
    And user uploads local authority report
    And user uploads vehicle registration copy
    And user uploads proof of payment
    And user enters comment
    And user click submit NOCTP
    

    
  
    
    
    
Examples:
| email 			  | password |
|d255d6@maila42.com   |EX@logi(123|