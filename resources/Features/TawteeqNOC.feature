Feature: Tawteeq NOC service request

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
    And user will click on TawteeqNOC
    And user will clicks and selects the Community
#    And user will clicks and selcts the Precincts
    And user will click and selects the Unit
#    And user selects ownerType
    And user upload titleDeed
    And user uploads EID FrontSideCopy
    And user uploads EID BackSideCopy
    And user upload signed TawteeqNOC
    And user uploads ADDBill
    And user clik TawteeqSubmit
    
    
Examples:
| email 			  | password |
|d255d6@maila42.com  |EX@logi(123|
             