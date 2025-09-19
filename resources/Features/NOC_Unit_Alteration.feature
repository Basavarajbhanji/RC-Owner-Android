Feature: NOC for Unit alteration

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
    And user will click on NOC for UnitAlteration
    
  
    And   click and selects the NOC_UA Unit
    
    And user enters type of alteration
    And user enters name of contractor
    And user enters conntacxtPersonName
    And user enters email_NOCUA
     And user enters phoneNumber_NOCUA
     And user enters consultant name
     And user uploads Proposed_Archie_layout
     And user uploads liense of appointed cntractor
     And user enters additional note NOCUA
  
    And user clik submit NOCUA
    
    
Examples:
| email 			  | password |
|d255d6@maila42.com   |EX@logi(123|