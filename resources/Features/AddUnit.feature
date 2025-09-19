Feature: Add unit

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
    And user will click on Add unit
    And user click on I am a tenant
    And user click on next au
    And user click on select community unit number dd
    
    
    And click and selects community AU
    And click and selects precinct AU
    And click and selects unit AU
    And user click on unitDetails done 
    
    And user click on resident details1 AU
    And user enters contact number AU
    And user click and select the occupation AU
    And user click and select the nationality AU
    And user click resident Done AU
    
    And user click on occupancy details AU
    And user click and select start date
    And user click and select end date AU
    And user uploads ID proof AU
    And user uploads agreement copy AU
    And user click on occupancy submit AU
    
    And user click on final submit
    
    
    
    
Examples:
| email 			  | password |
|d255d6@maila42.com   |EX@logi(123|
             