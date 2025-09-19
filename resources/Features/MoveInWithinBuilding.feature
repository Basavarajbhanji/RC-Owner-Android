Feature: Move In within building

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
    And user will click on move in within building
    
    And user click on select number of peoples
    And user add number of peoples
    And user click on people done btn mwc
    
    And user click on emergency contact mwc
    And user enters the name mwc
    And user enters email mwc
    And user enters phone number mwc
    And user click and select emirates mwc
    And user click on emergency done btn mwc
    
    And user click on occupncy details mwc
    And user click NO mwc
    And user click and select occupancy start date mwc 
    And user click and select occupancy end date mwc
    And user uploads ID proof mwc
    And user uploads contract agreement copy mwc
    And user click on occupancy submit btn mwc
    
    And user click on move in date and time mwc
    
    And user click on final submit btn mwc    
       
 Examples:
| email 			  | password |
|135070@mail944.com   |EX@logi(123|
             