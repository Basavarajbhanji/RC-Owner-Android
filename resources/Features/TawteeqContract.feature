Feature: Tawteeq Contract service request

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
    And user will click on TawteeqContract
    And user will selects the community
#    And user will selcts the precincts
    And user will selects the unit
     And user uploads tenant_EID FrontSideCopy
    And user uploads tenant_EID BackSideCopy
     And user uploads owner_EID FrontSideCopy
    And user uploads owner_EID BackSideCopy
     And user uploads ADDCBill
    And user upload distractCooling bill
   And user will upload the Title Deed
   And user upload signed Tenacy Contract
   And user upload Tawtheeq waiver liability form
   And user upload proof of payment
   And user select the request tenant to pay
   And user click on TawteeqContract_submit
    
    
Examples:
| email 			  | password |
|d255d6@maila42.com   |EX@logi(123|