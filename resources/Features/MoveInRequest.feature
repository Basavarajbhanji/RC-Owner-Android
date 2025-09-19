Feature: Move In request

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
    And user will click on MoveInrequest
    
    
    And click and selects community MIR
    And click and selects precinct MIR
    And click and selects unit MIR
    And select No of peoples MIR
    And click Resident details1 MIR
    And enter contact number of resident MIR
    And click and select the resident occupation MIR
    And click and select nationality MIR
    And click on done MIR
    
    And click on documents
    And uploads electricity and water receipts MIR
    And uploads District cooling Receipt
    And click on Done Documents
    
    
    And click on emergency contact
    And enter name MIR
    And enter email MIR
    And enter contact number MIR
    And click and select emirates of residence MIR
    And click on Done for emergency
    
    And click on occupancy details MIR
    And click and select inspection date MIR 
    And click and select movein date and time MIR
    And click on submit Ocuupancy
    
     And user clik submit MIR
    
    
Examples:
| email 			  | password |
|d6729a@mail012.com   |EX@logi(123|
             