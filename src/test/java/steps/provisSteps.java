package steps;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;

import Screens.AccessPass_request;
import Screens.Add_unit;
import Screens.Amenity_Booking;
import Screens.ClassesAndOfferings;
import Screens.Finance_payBills;
import Screens.MS_DeliveryDisposal;
import Screens.MoveInRequest;
import Screens.MoveInWithinBuilding;
import Screens.MoveOutRequest;
import Screens.MyPetRegistration;
import Screens.NOC_TrafficePoliceDamageToProperty;
import Screens.NOC_UnitAlteration;
import Screens.NOC_UnitSale;
import Screens.NOC_Utilitiues;
import Screens.OutOfHome;
import Screens.Registration;
import Screens.ReportAnIssueAgainstAnotherUnit;
import Screens.ReportAnIssueInCommonArea;
import Screens.TawteeqNOC;
import Screens.TawtheekContract;
import Screens.TenacyContractExtension;
import Screens.VisitorMgnt;
import Screens.login;
import base.BaseSteps;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.*;
import utilities.ScrollUtil;

public class provisSteps extends BaseSteps {


	//-------------------------------------screen initialization-------------------------------
	login ln = new login(driver);
	MS_DeliveryDisposal dd= new MS_DeliveryDisposal(driver);
	AccessPass_request ap=new AccessPass_request(driver);
	VisitorMgnt vm = new VisitorMgnt(driver);
	TawteeqNOC tn = new TawteeqNOC (driver);
	TawtheekContract tc=new TawtheekContract(driver);
	NOC_Utilitiues nu = new NOC_Utilitiues(driver);
	Registration re = new Registration(driver);
	ReportAnIssueInCommonArea rc = new ReportAnIssueInCommonArea(driver);
	ReportAnIssueAgainstAnotherUnit ra = new ReportAnIssueAgainstAnotherUnit(driver);
	NOC_UnitAlteration ua = new NOC_UnitAlteration(driver);
	MyPetRegistration mp = new MyPetRegistration(driver);
	NOC_TrafficePoliceDamageToProperty ntp = new NOC_TrafficePoliceDamageToProperty(driver);
	Finance_payBills pb = new Finance_payBills(driver);
	ClassesAndOfferings ca =new ClassesAndOfferings(driver);
	NOC_UnitSale us = new NOC_UnitSale(driver);
	MoveOutRequest mo=new MoveOutRequest(driver);
	MoveInRequest mi = new MoveInRequest(driver);
	OutOfHome oh = new OutOfHome(driver);
	Amenity_Booking ab = new Amenity_Booking(driver);
	Add_unit au = new Add_unit(driver);
	
	TenacyContractExtension tce = new TenacyContractExtension(driver);
	MoveInWithinBuilding mwc = new MoveInWithinBuilding(driver);





	//--------------------------------login and logout---------------------------------
	@Given("User will enters Email as {string} and Password as {string}")
	public void user_will_enters_email_as_and_password_as(String email, String password) {

		ln.user_will_enters_email_as_and_password_as(email, password);

	}

	@And("User will click on Login")
	public void user_will_click_on_login() {

		ln.user_will_click_on_login();


	}

	@Given("Click on the GOT IT")
	public void click_on_the_got_it() throws InterruptedException {
		ln.click_on_the_got_it();
		Thread.sleep(2000);
	}

	@Given("Again Click on the GOT IT")
	public void again_click_on_the_got_it() throws InterruptedException {
		ln.again_click_on_the_got_it();
	}

	@Given("User will click on more")
	public void user_will_click_on_more() throws InterruptedException {
		Thread.sleep(2000);
		ln.user_will_click_on_more();
	}

	@Given("User will click on GOT IT again")
	public void user_will_click_on_got_it_again() {
		ln.user_will_click_on_got_it_again();
	}

	@Given("User will click on logout")
	public void user_will_click_on_logout() throws InterruptedException {
		ln.user_will_click_on_logout();
	}

	//---------------------------------MS Delivery disposal---------------------------------------	
	@Given("user will click on services")
	public void user_will_click_on_services() {
		//ScrollUtil.tap((AndroidDriver) driver);

		dd.user_will_click_on_services();
	}

	@Given("user will click on newServiceRequest")
	public void user_will_click_on_new_service_request() throws InterruptedException {
		dd.user_will_click_on_new_service_request();
		Thread.sleep(2000);

	}

	@Given("user will click DeliveryDisposal")
	public void user_will_click_delivery_disposal() throws InterruptedException {
		dd.user_will_click_delivery_disposal();
		Thread.sleep(2000);

	}

	@Given("user will click and select unitNumber")
	public void user_will_click_and_select_unit_number() throws InterruptedException {
		dd.user_will_click_and_select_unit_number();
		Thread.sleep(2000);

	}

	@Given("user will enter contact person name")
	public void user_will_enter_contact_person_name() throws InterruptedException {
		dd.user_will_enter_contact_person_name();
		Thread.sleep(2000);

	}

	@Given("user will enter contact person number")
	public void user_will_enter_contact_person_number() {
		dd.user_will_enter_contact_person_number();
	}

	@Given("user will select type of request")
	public void user_will_select_type_of_request() {
		dd.user_will_select_type_of_request();
	}

	@Given("user will select no.Items")
	public void user_will_select_no_items() {
		dd.user_will_select_no_items();
	}

	@Given("user will click and select DeliveryDate")
	public void user_will_click_and_select_delivery_date() {
		dd.user_will_click_and_select_delivery_date();
	}

	@Given("user will enter item description")
	public void user_will_enter_item_description() {
		dd.user_will_enter_item_description();
	}

	@Given("user will click on submit")
	public void user_will_click_on_submit() {
		dd.user_will_click_on_submit();
	}


	//-----------------------------------------------Access pass request--------------------------------------

	@Given("User will click on AccessPassRquest")
	public void user_will_click_on_access_pass_rquest() {
		ap.user_will_click_on_access_pass_rquest();
	}

	@Given("user will click and select the unitNumber")
	public void user_will_click_and_select_the_unit_number() {
		ap.user_will_click_and_select_the_unit_number();
	}

	@Given("user selects access type")
	public void user_selects_access_type() {
		ap.user_selects_access_type();
	}

	@Given("user will select reason for request")
	public void user_will_select_reason_for_request() {
		ap.user_will_select_reason_for_request();
	}

	@Given("user will enter number of cards")
	public void user_will_enter_number_of_cards() {
		ap.user_will_enter_number_of_cards();
	}

	@Given("user will enter remarks")
	public void user_will_enter_remarks() {
		ap.user_will_enter_remarks();
	}

	@Given("user will click AccessPassSubmit")
	public void user_will_click_access_pass_submit() throws InterruptedException {
		ap.user_will_click_access_pass_submit();
	}

	//--------------------------------------------visitor mgnt------------------------------------------------------------
	@Given("user will click on visitorMgnt")
	public void user_will_click_on_visitor_mgnt() throws InterruptedException {
		vm.user_will_click_on_visitor_mgnt();
	}

	@Given("user will enter mobileNumber")
	public void user_will_enter_mobile_number() {
		vm.user_will_enter_mobile_number();
	}

	@Given("user will enter VisitorName")
	public void user_will_enter_visitor_name() {
		vm.user_will_enter_visitor_name();
	}

	@Given("user will enter VisitorEmail")
	public void user_will_enter_visitor_email() {
		vm.user_will_enter_visitor_email();
	}

	@Given("user will click and select visitorType")
	public void user_will_click_and_select_visitor_type() {
		vm.user_will_click_and_select_visitor_type();
	}

	@Given("user will upload VisitorID")
	public void user_will_upload_visitor_id() throws InterruptedException {
		vm.user_will_upload_visitor_id();
	}

	@Given("user will click and select Community")
	public void user_will_click_and_select_community() {
		vm.user_will_click_and_select_community();
	}

	@Given("user will click and select Precincts")
	public void user_will_click_and_select_precincts() {
		vm.user_will_click_and_select_precincts();
	}

	@Given("user will click and select unitnumber")
	public void user_will_click_and_select_unitnumber() {
		vm.user_will_click_and_select_unitnumber();
	}

	@Given("user will click and select CheckIndate")
	public void user_will_click_and_select_check_indate() {
		vm.user_will_click_and_select_check_indate();
	}

	@Given("user will click and select CheckInTime")
	public void user_will_click_and_select_check_in_time() {
		vm.user_will_click_and_select_check_in_time();
	}

	@Given("user will click and select CheckOutdate")
	public void user_will_click_and_select_check_outdate() {
		vm.user_will_click_and_select_check_outdate();
	}

	@Given("user will select frequest user")
	public void user_will_select_frequest_user() {
		vm.user_will_select_frequest_user();
	}

	@Given("user will add additional note")
	public void user_will_add_additional_note() {
		vm.user_will_add_additional_note();
	}

	@Given("user will click on VisitorSubmit")
	public void user_will_click_on_visitor_submit() {
		vm.user_will_click_on_visitor_submit();
	}

	//--------------------------------Tawteeq NOC----------------------------------------------
	@Given("user will click on TawteeqNOC")
	public void user_will_click_on_tawteeq_noc() throws InterruptedException {
		tn.user_will_click_on_tawteeq_noc();
	}

	@Given("user will clicks and selects the Community")
	public void user_will_clicks_and_selects_the_community() {
		tn.user_will_clicks_and_selects_the_community();
	}

	@Given("user will clicks and selcts the Precincts")
	public void user_will_clicks_and_selcts_the_precincts() {
		tn.user_will_clicks_and_selcts_the_precincts();
	}

	@Given("user will click and selects the Unit")
	public void user_will_click_and_selects_the_unit() {
		tn.user_will_click_and_selects_the_unit();
	}

	@Given("user selects ownerType")
	public void user_selects_owner_type() {
		tn.user_selects_owner_type();
	}

	@Given("user upload titleDeed")
	public void user_upload_title_deed() throws InterruptedException {
		tn.user_upload_title_deed();
	}

	@Given("user uploads EID FrontSideCopy")
	public void user_uploads_eid_front_side_copy() throws InterruptedException {
		tn.user_uploads_eid_front_side_copy();
	}

	@Given("user uploads EID BackSideCopy")
	public void user_uploads_eid_back_side_copy() throws InterruptedException {
		tn.user_uploads_eid_back_side_copy();
	}

	@Given("user upload signed TawteeqNOC")
	public void user_upload_signed_tawteeq_noc() throws InterruptedException {
		tn.user_upload_signed_tawteeq_noc();
	}

	@Given("user uploads ADDBill")
	public void user_uploads_add_bill() throws InterruptedException {
		tn.user_uploads_add_bill();
	}

	@Given("user clik TawteeqSubmit")
	public void user_clik_tawteeq_submit() throws InterruptedException {
		tn.user_clik_tawteeq_submit();
	}

	//---------------------------------Tawteeq Contract--------------------------------------------------

	@Given("user will click on TawteeqContract")
	public void user_will_click_on_tawteeq_contract() throws InterruptedException {
		tc.user_will_click_on_tawteeq_contract();
	}

	@Given("user will selects the community")
	public void user_will_selects_the_community() {
		tc.user_will_selects_the_community();
	}

	@Given("user will selcts the precincts")
	public void user_will_selcts_the_precincts() throws InterruptedException {
		tc.user_will_selcts_the_precincts();
	}

	@Given("user will selects the unit")
	public void user_will_selects_the_unit() {
		tc.user_will_selects_the_unit();
	}

	@Given("user uploads tenant_EID FrontSideCopy")
	public void user_uploads_tenant_eid_front_side_copy() throws InterruptedException {
		tc.user_uploads_tenant_eid_front_side_copy();
	}

	@Given("user uploads tenant_EID BackSideCopy")
	public void user_uploads_tenant_eid_back_side_copy() throws InterruptedException {
		tc.user_uploads_tenant_eid_back_side_copy();
	}

	@Given("user uploads owner_EID FrontSideCopy")
	public void user_uploads_owner_eid_front_side_copy() throws InterruptedException {
		tc.user_uploads_owner_eid_front_side_copy();
	}

	@Given("user uploads owner_EID BackSideCopy")
	public void user_uploads_owner_eid_back_side_copy() throws InterruptedException {
		tc.user_uploads_owner_eid_back_side_copy();
	}

	@Given("user uploads ADDCBill")
	public void user_uploads_addc_bill() throws InterruptedException {
		tc.user_uploads_addc_bill();
	}

	@Given("user upload distractCooling bill")
	public void user_upload_distract_cooling_bill() throws InterruptedException {
		tc.user_upload_distract_cooling_bill();
	}

	@Given("user will upload the Title Deed")
	public void user_will_upload_the_title_deed() throws InterruptedException {
		tc.user_will_upload_the_title_deed();
	}

	@Given("user upload signed Tenacy Contract")
	public void user_upload_signed_tenacy_contract() throws InterruptedException {
		tc.user_upload_signed_tenacy_contract();
	}

	@Given("user upload Tawtheeq waiver liability form")
	public void user_upload_tawtheeq_waiver_liability_form() throws InterruptedException {
		tc.user_upload_tawtheeq_waiver_liability_form();
	}

	@Given("user upload proof of payment")
	public void user_upload_proof_of_payment() throws InterruptedException {
		tc.user_upload_proof_of_payment();
	}

	@Given("user select the request tenant to pay")
	public void user_select_the_request_tenant_to_pay() throws InterruptedException {
		tc.user_select_the_request_tenant_to_pay();
	}

	@Given("user click on TawteeqContract_submit")
	public void user_click_on_tawteeq_contract_submit() throws InterruptedException {
		tc.user_click_on_tawteeq_contract_submit();
	}
	
//------------------------------------NOC for Utilities-----------------------------------------------------
	
	@Given("user will click on NOC for Utilities")
	public void user_will_click_on_noc_for_utilities() throws InterruptedException {
		
		
	  nu.user_will_click_on_noc_for_utilities();
	}

	@Given("clicks and selects the Community")
	public void clicks_and_selects_the_community() {
	   nu.clicks_and_selects_the_community();
	}

	@Given("clicks and selcts the Precincts")
	public void clicks_and_selcts_the_precincts() {
	 nu.clicks_and_selcts_the_precincts();
	}

	@Given("click and selects the Unit")
	public void click_and_selects_the_unit() {
	 nu.click_and_selects_the_unit();
	}

	@Given("user uploads titleDeed")
	public void user_uploads_title_deed() throws InterruptedException {
	   nu.user_uploads_title_deed();
	}

	@Given("user uploads ADDC clearance")
	public void user_uploads_addc_clearance() throws InterruptedException {
	  nu.user_uploads_addc_clearance();
	}

	@Given("user upload owner EID FrontSideCopy")
	public void user_upload_owner_eid_front_side_copy() throws InterruptedException {
	  nu.user_upload_owner_eid_front_side_copy();
	}

	@Given("user upload owner EID BackSideCopy")
	public void user_upload_owner_eid_back_side_copy() throws InterruptedException {
	nu.user_upload_owner_eid_back_side_copy();
	}

	@Given("user clik UtilitiesSubmit")
	public void user_clik_utilities_submit() {
	   nu.user_clik_utilities_submit();
	}

//-------------------------------Registration-------------------------------------------
	@When("User click on Register button")
	public void user_click_on_register_button() {
	  re.user_click_on_register_button();
	}

	@When("user selects user type and click next")
	public void user_selects_user_type_and_click_next() {
	  re.user_selects_user_type_and_click_next();
	}

	@When("user will enter emailID and click verify")
	public void user_will_enter_email_id_and_click_verify() {
	   re.user_will_enter_email_id_and_click_verify();
	}

	@When("user click on close popup")
	public void user_click_on_close_popup() {
	  re.user_click_on_close_popup();
	}

	@When("user click on community details")
	public void user_click_on_community_details() {
	   re.user_click_on_community_details();
	}

	@When("click and select the R_community")
	public void click_and_select_the_r_community() {
	   re.click_and_select_the_r_community();
	}

	@When("click and select the R_Precinct")
	public void click_and_select_the_r_precinct() {
	 re.click_and_select_the_r_precinct();
	}

	@When("click and select the R_unit and click on Done")
	public void click_and_select_the_r_unit_and_click_on_done() {
	    
	    re.click_and_select_the_r_unit_and_click_on_done();
	}

	@When("user enter R_name")
	public void user_enter_r_name() {
	   re.user_enter_r_name();
	}

	@When("user enter R_phoneNumber")
	public void user_enter_r_phone_number() {
	 re.user_enter_r_phone_number();
	}

	@When("user enter PO Box number")
	public void user_enter_po_box_number() {
	  re.user_enter_po_box_number();
	}

	@When("user enter passportORemirates_ID")
	public void user_enter_passport_o_remirates_id() {
	 re.user_enter_passport_o_remirates_id();
	}

	@When("user Enter city_OR_Country")
	public void user_enter_city_or_country() {
	  re.user_enter_city_or_country();
	}

	@When("user clicks and select nationality")
	public void user_clicks_and_select_nationality() throws InterruptedException {
	  re.user_clicks_and_select_nationality();
	}

	@When("user click and selects sales and purchase agreement date")
	public void user_click_and_selects_sales_and_purchase_agreement_date() throws InterruptedException {
	   re.user_click_and_selects_sales_and_purchase_agreement_date();
	}

	@When("user uploads R_titleDeed")
	public void user_uploads_r_title_deed() throws InterruptedException {
	   re.user_uploads_r_title_deed();
	}

	@When("user uploads R_Emirates_ID")
	public void user_uploads_r_emirates_id() throws InterruptedException {
	  re.user_uploads_r_emirates_id();
	}

	@When("user click on R_submit")
	public void user_click_on_r_submit() throws InterruptedException {
	re.user_click_on_r_submit();
	}
	
//---------------------------------------NOC for Unit alteration------------------------
	@Given("user will click on NOC for UnitAlteration")
	public void user_will_click_on_noc_for_unit_alteration() throws InterruptedException {
		Thread.sleep(3000);
		ScrollUtil.swipeUp(2, (AndroidDriver) driver);
		
		ua.user_will_click_on_noc_for_unit_alteration();
		
	}

	@Given("click and selects the NOC_UA Unit")
	public void click_and_selects_the_noc_ua_unit() {
	   ua.click_and_selects_the_noc_ua_unit();
	}

	@Given("user enters type of alteration")
	public void user_enters_type_of_alteration() {
	    ua.user_enters_type_of_alteration();
	}

	@Given("user enters name of contractor")
	public void user_enters_name_of_contractor() {
	  ua.user_enters_name_of_contractor();
	}

	@Given("user enters conntacxtPersonName")
	public void user_enters_conntacxt_person_name() {
	ua.user_enters_conntacxt_person_name();
	}

	@Given("user enters email_NOCUA")
	public void user_enters_email_nocua() {
	  ua.user_enters_email_nocua();
	}

	@Given("user enters phoneNumber_NOCUA")
	public void user_enters_phone_number_nocua() {
	  ua.user_enters_phone_number_nocua();
	}

	@Given("user enters consultant name")
	public void user_enters_consultant_name() {
	 ua.user_enters_consultant_name();
	}

	@Given("user uploads Proposed_Archie_layout")
	public void user_uploads_proposed_archie_layout() throws InterruptedException {
	    ua.user_uploads_proposed_archie_layout();
	}

	@Given("user uploads liense of appointed cntractor")
	public void user_uploads_liense_of_appointed_cntractor() throws InterruptedException {
	   ua.user_uploads_liense_of_appointed_cntractor();
	}

	@Given("user enters additional note NOCUA")
	public void user_enters_additional_note_nocua() {
	    ua.user_enters_additional_note_nocua();
	}

	@Given("user clik submit NOCUA")
	public void user_clik_submit_nocua() {
	   ua.user_clik_submit_nocua();
	}

//-------------------------------------NOC for unit sale-------------------------------
	@Given("user will click on NOC for UnitSale")
	public void user_will_click_on_noc_for_unit_sale() throws InterruptedException {
	   us.user_will_click_on_noc_for_unit_sale();
	}

	@Given("click and selects the Community NOC_US")
	public void click_and_selects_the_community_noc_us() {
	   us.click_and_selects_the_community_noc_us();
	}

	@Given("click and selects the precinct NOC_US`")
	public void click_and_selects_the_precinct_noc_us() {
	    us.click_and_selects_the_precinct_noc_us();
	}

	@Given("click and selects the unit NOC_US")
	public void click_and_selects_the_unit_noc_us() {
	   us.click_and_selects_the_unit_noc_us();
	}

	@Given("user enters buyer name")
	public void user_enters_buyer_name() {
	  us.user_enters_buyer_name();
	}

	@Given("user enters buyer email adress NOCUS")
	public void user_enters_buyer_email_adress_NOCUS() {
	   us.user_enters_buyer_email_adress_NOCUS();
	}

	@Given("user enters Contact number NOCUS")
	public void user_enters_contact_number_nocus() {
	   us.user_enters_contact_number_nocus();
	}

	@Given("user uploads ADDC_Certificate")
	public void user_uploads_addc_certificate() throws InterruptedException {
	   us.user_uploads_addc_certificate();
	}

	@Given("user uploads utilities transfer undertaking")
	public void user_uploads_utilities_transfer_undertaking() throws InterruptedException {
	 us.user_uploads_utilities_transfer_undertaking();
	}

	@Given("user uploads title deed NOC_US")
	public void user_uploads_title_deed_noc_us() throws InterruptedException {
	   us.user_uploads_title_deed_noc_us();
	}

	@Given("user uploads buyer front side passport")
	public void user_uploads_buyer_front_side_passport() throws InterruptedException {
	    us.user_uploads_buyer_front_side_passport();
	}

	@Given("user uploads buyer back side passport")
	public void user_uploads_buyer_back_side_passport() throws InterruptedException {
	  us.user_uploads_buyer_back_side_passport();
	}

	@Given("user uploads seller front side passport")
	public void user_uploads_seller_front_side_passport() throws InterruptedException {
	  us.user_uploads_seller_front_side_passport();
	}

	@Given("user uploads seller back side passport")
	public void user_uploads_seller_back_side_passport() throws InterruptedException {
	 us.user_uploads_seller_back_side_passport();
	}

	@Given("user uploads MOU")
	public void user_uploads_mou() throws InterruptedException {
	 us.user_uploads_mou();
	}

	@Given("user uploads Assignment of service charge seller")
	public void user_uploads_assignment_of_service_charge_seller() throws InterruptedException {
	   us.user_uploads_assignment_of_service_charge_seller();
	}

	@Given("user uploads buyer information sheet")
	public void user_uploads_buyer_information_sheet() throws InterruptedException {
	 us.user_uploads_buyer_information_sheet();
	}

	@Given("user uploads district cooling clearance")
	public void user_uploads_district_cooling_clearance() throws InterruptedException {
	  us.user_uploads_district_cooling_clearance();
	}

	@Given("user uploads Gas clearances")
	public void user_uploads_gas_clearances() throws InterruptedException {
	 us.user_uploads_gas_clearances();
	}

	@Given("user uploads undertaking to pay service charges")
	public void user_uploads_undertaking_to_pay_service_charges() throws InterruptedException {
	  us.user_uploads_undertaking_to_pay_service_charges();
	}

	@Given("user clicks submit NOCUS")
	public void user_clicks_submit_nocus() {
	us.user_clicks_submit_nocus();
	}

//----------------------------------NOC for traffic police----------------------------------	
	
	@Given("user will click on NOC traffic police for property damage")
	public void user_will_click_on_noc_traffic_police_for_property_damage() throws InterruptedException {
	   ntp.user_will_click_on_noc_traffic_police_for_property_damage();
	}

	@Given("user click and selects unit NOCTP")
	public void user_click_and_selects_unit_noctp() {
	  ntp.user_click_and_selects_unit_noctp();
	}

	@Given("user uploads Driving license")
	public void user_uploads_driving_license() throws InterruptedException {
	   ntp.user_uploads_driving_license();
	}

	@Given("user uploads local authority report")
	public void user_uploads_local_authority_report() throws InterruptedException {
	    ntp.user_uploads_local_authority_report();
	}

	@Given("user uploads vehicle registration copy")
	public void user_uploads_vehicle_registration_copy() throws InterruptedException {
	  ntp.user_uploads_vehicle_registration_copy();
	  
	}

	@Given("user uploads proof of payment")
	public void user_uploads_proof_of_payment() throws InterruptedException {
	  ntp.user_uploads_proof_of_payment();
	}

	@Given("user enters comment")
	public void user_enters_comment() {
	   ntp.user_enters_comment();
	}

	@Given("user click submit NOCTP")
	public void user_click_submit_noctp() {
	  ntp.user_click_submit_noctp();
	}
	
//---------------------------------------Move out request--------------------------------
	@Given("user will click on MoveOutrequest")
	public void user_will_click_on_move_outrequest() {
	   mo.user_will_click_on_move_outrequest();
	}

	@Given("click and selects the Unit MOR")
	public void click_and_selects_the_unit_mor() {
	mo.click_and_selects_the_unit_mor();
	}

	@Given("user uploads ADDC Bills")
	public void user_uploads_addc_bills() {
	   // mo.user_uploads_addc_bills();
	}

	@Given("user uploads District cooling document")
	public void user_uploads_district_cooling_document() {
	  // mo.user_uploads_district_cooling_document();
	}

	@Given("user click and select furniture move out date")
	public void user_click_and_select_furniture_move_out_date() {
	// mo.user_click_and_select_furniture_move_out_date();
	}

	@Given("user click and select move out date MOR")
	public void user_click_and_select_move_out_date_mor() throws InterruptedException {
	  mo.user_click_and_select_move_out_date_mor();
	}

	@Given("user clik submit MOR")
	public void user_clik_submit_mor() throws InterruptedException {
	   mo.user_clik_submit_mor();
	}
	
	@Given("user enter reason for leaving")
	public void user_enter_reason_for_leaving() {
		mo.user_enter_reason_for_leaving();
	 	}

	@Given("user enter location for leaving MOR")
	public void user_enter_location_for_leaving_mor() {
	   mo.user_enter_location_for_leaving_mor();
	}

	@Given("user click and select furniture move out date MOR")
	public void user_click_and_select_furniture_move_out_date_mor() throws InterruptedException {
	 mo.user_click_and_select_furniture_move_out_date_mor();
	}

	@Given("user click and select preffered time MOR")
	public void user_click_and_select_preffered_time_mor() {
	   mo.user_click_and_select_preffered_time_mor();
	}

	@Given("user click and selects move out time MOR")
	public void user_click_and_selects_move_out_time_mor() throws InterruptedException {
	   mo.user_click_and_selects_move_out_time_mor();
	}



//---------------------------------Move in request---------------------------------
	
	@Given("user will click on MoveInrequest")
	public void user_will_click_on_move_inrequest() {
	  mi.user_will_click_on_move_inrequest();
	}

	@Given("click and selects community MIR")
	public void click_and_selects_community_mir() throws InterruptedException {
	mi.click_and_selects_community_mir();
	}

	@Given("click and selects precinct MIR")
	public void click_and_selects_precinct_mir() {
	    mi.click_and_selects_precinct_mir();
	}

	@Given("click and selects unit MIR")
	public void click_and_selects_unit_mir() throws InterruptedException {
	  mi.click_and_selects_unit_mir();
		Thread.sleep(2000);

	}

	@Given("select No of peoples MIR")
	public void select_no_of_peoples_mir() throws InterruptedException {
	  mi.select_no_of_peoples_mir();
	}

	@Given("click Resident details1 MIR")
	public void click_resident_details1_mir() {
	   mi.click_resident_details1_mir();
	}

	@Given("enter contact number of resident MIR")
	public void enter_contact_number_of_resident_mir() {
	   mi.enter_contact_number_of_resident_mir();
	}

	@Given("click and select the resident occupation MIR")
	public void click_and_select_the_resident_occupation_mir() {
	   mi.click_and_select_the_resident_occupation_mir();
	}

	@Given("click and select nationality MIR")
	public void click_and_select_nationality_mir() throws InterruptedException {
	   mi.click_and_select_nationality_mir();
	}

	@Given("click on done MIR")
	public void click_on_done_mir() {
	 mi.click_on_done_mir();  
	}

	@Given("click on documents")
	public void click_on_documents() throws InterruptedException {
	  mi.click_on_documents();
	}

	@Given("uploads electricity and water receipts MIR")
	public void uploads_electricity_and_water_receipts_mir() throws InterruptedException {
	   mi.uploads_electricity_and_water_receipts_mir();
	}

	@Given("uploads District cooling Receipt")
	public void uploads_district_cooling_receipt() throws InterruptedException {
	   mi.uploads_district_cooling_receipt();
	}

	@Given("click on Done Documents")
	public void click_on_done_documents() {
	   mi.click_on_done_documents();
	}

	@Given("click on emergency contact")
	public void click_on_emergency_contact() {
	   mi.click_on_emergency_contact();
	}

	@Given("enter name MIR")
	public void enter_name_mir() {
	   mi.enter_name_mir();
	}

	@Given("enter email MIR")
	public void enter_email_mir() {
	   mi.enter_email_mir();
	}

	@Given("enter contact number MIR")
	public void enter_contact_number_mir() {
	 mi.enter_contact_number_mir();
	}

	@Given("click and select emirates of residence MIR")
	public void click_and_select_emirates_of_residence_mir() {
	  mi.click_and_select_emirates_of_residence_mir();
	}

	@Given("click on Done for emergency")
	public void click_on_done_for_emergency() {
	   mi.click_on_done_for_emergency();
	}

	@Given("click on occupancy details MIR")
	public void click_on_occupancy_details_mir() {
	   mi.click_on_occupancy_details_mir();
	}

	@Given("click and select inspection date MIR")
	public void click_and_select_inspection_date_mir() throws InterruptedException {
	   mi.click_and_select_inspection_date_mir();
	}

	@Given("click and select movein date and time MIR")
	public void click_and_select_movein_date_and_time_mir() {
	  mi.click_and_select_movein_date_and_time_mir();
	}

	@Given("click on submit Ocuupancy")
	public void click_on_submit_ocuupancy() {
	   mi.click_on_submit_ocuupancy();
	}

	@Given("user clik submit MIR")
	public void user_clik_submit_mir() {
	    mi.user_clik_submit_mir();
	}

//---------------------My pet Registration---------------------------
	@Given("user will click MyPetRegistration")
	public void user_will_click_my_pet_registration() throws InterruptedException {
	   mp.user_will_click_my_pet_registration();
	}

	@Given("user will click and select unitNumber MPR")
	public void user_will_click_and_select_unit_number_mpr() {
	  mp.user_will_click_and_select_unit_number_mpr();
	}

	@Given("user will select PetType")
	public void user_will_select_pet_type() {
	 mp.user_will_select_pet_type();
	}

	@Given("user will select PetGender")
	public void user_will_select_pet_gender() {
	 mp.user_will_select_pet_gender();
	}

	@Given("user will enter breed name")
	public void user_will_enter_breed_name() {
	   mp.user_will_enter_breed_name();
	}

	@Given("user will enter Microchip number")
	public void user_will_enter_microchip_number() {
	   mp.user_will_enter_microchip_number();
	}

	@Given("user will enter petName")
	public void user_will_enter_pet_name() {
	    mp.user_will_enter_pet_name();
	}

	@Given("user will enter petAge")
	public void user_will_enter_pet_age() {
	  mp.user_will_enter_pet_age();
	}

	@Given("user will enter petColour")
	public void user_will_enter_pet_colour() {
	   mp.user_will_enter_pet_colour();
	}

	@Given("user will enter petWeight")
	public void user_will_enter_pet_weight() {
	    mp.user_will_enter_pet_weight();
	}

	@Given("user will upload petPhoto")
	public void user_will_upload_pet_photo() throws InterruptedException {
	   mp.user_will_upload_pet_photo();
	}

	@Given("user will upload medicalReport")
	public void user_will_upload_medical_report() throws InterruptedException {
	   mp.user_will_upload_medical_report();
	}

	@Given("user will upload petID")
	public void user_will_upload_pet_id() throws InterruptedException {
	    mp.user_will_upload_pet_id();
	}

	@Given("user will click on submit MPR")
	public void user_will_click_on_submit_mpr() throws InterruptedException {
	    mp.user_will_click_on_submit_mpr();
	}

//---------------------Report an issue in common area----------------	
	@Given("user click on Report an issue in dashboard")
	public void user_click_on_report_an_issue_in_dashboard() {
	  rc.user_click_on_report_an_issue_in_dashboard();
	}

	@Given("user click on Report an issue RIC")
	public void user_click_on_report_an_issue_ric() {
	   rc.user_click_on_report_an_issue_ric();
	}

	@Given("user click on report a issue in common area RIC")
	public void user_click_on_report_a_issue_in_common_area_ric() {
	   rc.user_click_on_report_a_issue_in_common_area_ric();
	}

	@Given("user upload image RIC")
	public void user_upload_image_ric() throws InterruptedException {
	   rc.user_upload_image_ric();
	}

	@Given("user click and selects precinct RIC")
	public void user_click_and_selects_precinct_ric() {
	   rc.user_click_and_selects_precinct_ric();
	}

	@Given("user click and select floor RIC")
	public void user_click_and_select_floor_ric() {
	   rc.user_click_and_select_floor_ric();
	}

	@Given("user click and select common area RIC")
	public void user_click_and_select_common_area_ric() {
	  rc.user_click_and_select_common_area_ric();  
	}

	@Given("user enters additional ote RIC")
	public void user_enters_additional_ote_ric() {
	   rc.user_enters_additional_ote_ric();
	}

	@Given("user click on Done RIC")
	public void user_click_on_done_ric() {
	    rc.user_click_on_done_ric();
	}

	
//----------------------Report an issue against aothher unit---------------------	
	
	@Given("user click report an issue against another unit RIA")
	public void user_click_report_an_issue_against_another_unit_ria() {
	    ra.user_click_report_an_issue_against_another_unit_ria();
	}

	@Given("user uploads image RIA")
	public void user_uploads_image_ria() throws InterruptedException {
	  ra.user_uploads_image_ria();
	}

	@Given("user click and select category RIA")
	public void user_click_and_select_category_ria() {
	    ra.user_click_and_select_category_ria();
	}

	@Given("user click and select community RIA")
	public void user_click_and_select_community_ria() {
	   ra.user_click_and_select_community_ria();
	}

	@Given("user click and select precinct RIA")
	public void user_click_and_select_precinct_ria() {
	   ra.user_click_and_select_precinct_ria();
	}

	@Given("user click and select unit number RIA")
	public void user_click_and_select_unit_number_ria() {
		ra.user_click_and_select_unit_number_ria();
	}

	@Given("user enters additional note RIA")
	public void user_enters_additional_note_ria() {
	   ra.user_enters_additional_note_ria();
	}

	@Given("user click on Done RIA")
	public void user_click_on_done_ria() {
	  ra.user_click_on_done_ria();
	}

//-----------------------finance pay bills-----------------------------	
	@Given("user click on my finances")
	public void user_click_on_my_finances() {
	   pb.user_click_on_my_finances();
	}

	@Given("user click on pay bills FBP")
	public void user_click_on_pay_bills_fbp() throws InterruptedException {
	   pb.user_click_on_pay_bills_fbp();
	}

	@Given("user click on pay now FPB")
	public void user_click_on_pay_now_fpb() {
	    pb.user_click_on_pay_now_fpb();
	}

//----------------------Booking classes and offerings ------------------------------------------
	@Given("user click on my community")
	public void user_click_on_my_community() {
	   ca.user_click_on_my_community();
	}

	@Given("user select a community")
	public void user_select_a_community() {
	   ca.user_select_a_community();
	}

	@Given("user click on classes and offerings")
	public void user_click_on_classes_and_offerings() {
	  ca.user_click_on_classes_and_offerings();
	}

	@Given("click on book now")
	public void click_on_book_now() throws InterruptedException {
	  ca.click_on_book_now();
	}

	@Given("user selects week")
	public void user_selects_week() {
	    ca.user_selects_week();
	}

	@Given("user selects Schedules")
	public void user_selects_schedules() {
	   ca.user_selects_schedules();
	}

	@Given("user click and selects unit CA")
	public void user_click_and_selects_unit_ca() {
	    ca.user_click_and_selects_unit_ca();
	}

	@Given("user enters number of applicants")
	public void user_enters_number_of_applicants() throws InterruptedException {
	    ca.user_enters_number_of_applicants();
	}

	@Given("user click on pay and book")
	public void user_click_on_pay_and_book() {
	   ca.user_click_on_pay_and_book(); 
	}
	
	
	
	//---------------------------out of home--------------------------------------
	@Given("user click on out home")
	public void user_click_on_out_home() {
	   oh.user_click_on_out_home();
	}

	@Given("user click on new")
	public void user_click_on_new() {
	   oh.user_click_on_new();
	}

	@Given("user click go date")
	public void user_click_go_date() {
	   oh.user_click_go_date();
	}

	@Given("user click on go next button")
	public void user_click_on_go_next_button() {
	    oh.user_click_on_go_next_button();
	}

	@Given("user click and select hour")
	public void user_click_and_select_hour() {
	   oh.user_click_and_select_hour();
	}

	@Given("user click and select minutes")
	public void user_click_and_select_minutes() {
	    oh.user_click_and_select_minutes();
	}

	@Given("user click go time next button")
	public void user_click_go_time_next_button() {
	    oh.user_click_go_time_next_button();
	}

	@Given("user clcik back date")
	public void user_clcik_back_date() {
	    oh.user_clcik_back_date();
	}

	@Given("user click on back next button")
	public void user_click_on_back_next_button() {
	    oh.user_click_on_back_next_button();
	}

	@Given("user clcik and select back hours")
	public void user_clcik_and_select_back_hours() {
	   oh.user_clcik_and_select_back_hours();
	}

	@Given("user clcik and select back minutes")
	public void user_clcik_and_select_back_minutes() {
	    oh.user_clcik_and_select_back_minutes();
	}

	@Given("user clcik back time next button")
	public void user_clcik_back_time_next_button() {
	   oh.user_clcik_back_time_next_button();
	}

	@Given("user clcik and select unit number dropdown")
	public void user_clcik_and_select_unit_number_dropdown() {
	   oh.user_clcik_and_select_unit_number_dropdown();
	}

	@Given("user enter Emergency contact name OOH")
	public void user_enter_emergency_contact_name_ooh() {
	   oh.user_enter_emergency_contact_name_ooh();
	}

	@Given("user enter emergency cotact email OOH")
	public void user_enter_emergency_cotact_email_ooh() {
	    oh.user_enter_emergency_cotact_email_ooh();
	}

	@Given("user enter emergency contact number OOH")
	public void user_enter_emergency_contact_number_ooh() {
	    oh.user_enter_emergency_contact_number_ooh();
	}

	@Given("user enter emergency contact emirates ID OOH")
	public void user_enter_emergency_contact_emirates_id_ooh() {
	   oh.user_enter_emergency_contact_emirates_id_ooh();
	}

	@Given("user enter note OOH")
	public void user_enter_note_ooh() {
	   oh.user_enter_note_ooh();
	}

	@Given("user click on submit button OOH")
	public void user_click_on_submit_button_ooh() {
	   oh.user_click_on_submit_button_ooh();
	}
	
	//-----------------------------Amenity booking-------------------------------
	@Given("user click on Amenity booking")
	public void user_click_on_amenity_booking() throws InterruptedException {
	  ab.user_click_on_amenity_booking();
	}

	@Given("user click on book now AB")
	public void user_click_on_book_now_ab() {
	   ab.user_click_on_book_now_ab();
	}

	@Given("user enters number of attendees AB")
	public void user_enters_number_of_attendees_ab() throws InterruptedException {
	   ab.user_enters_number_of_attendees_ab();
	}

	@Given("user click and select the date AB")
	public void user_click_and_select_the_date_ab() throws InterruptedException {
	   ab.user_click_and_select_the_date_ab();
	}

	@Given("user click and select time AB")
	public void user_click_and_select_time_ab() throws InterruptedException {
	    ab.user_click_and_select_time_ab();
	}

	@Given("user click on pay and book AB")
	public void user_click_on_pay_and_book_ab() throws InterruptedException {
	   ab.user_click_on_pay_and_book_ab();
	}
	//---------------------------Add unit---------------------------------------
	@Given("user will click on Add unit")
	public void user_will_click_on_add_unit() throws InterruptedException {
	   au.user_will_click_on_add_unit();
	}

	@Given("user click on I am a tenant")
	public void user_click_on_i_am_a_tenant() {
	   au.user_click_on_i_am_a_tenant();
	}

	@Given("user click on next au")
	public void user_click_on_next_au() throws InterruptedException {
	   au.user_click_on_next_au();
	}

	@Given("user click on select community unit number dd")
	public void user_click_on_select_community_unit_number_dd() throws InterruptedException {
	    au.user_click_on_select_community_unit_number_dd();
	}

	@Given("click and selects community AU")
	public void click_and_selects_community_au() throws InterruptedException {
	    au.click_and_selects_community_au();
	}

	@Given("click and selects precinct AU")
	public void click_and_selects_precinct_au() throws InterruptedException {
	   au.click_and_selects_precinct_au();
	}

	@Given("click and selects unit AU")
	public void click_and_selects_unit_au() throws InterruptedException {
	    au.click_and_selects_unit_au();
	}

	@Given("user click on unitDetails done")
	public void user_click_on_unit_details_done() throws InterruptedException {
	    au.user_click_on_unit_details_done();
	}

	@Given("user click on resident details1 AU")
	public void user_click_on_resident_details1_au() throws InterruptedException {
	   au.user_click_on_resident_details1_au();
	}

	@Given("user enters contact number AU")
	public void user_enters_contact_number_au() {
	    au.user_enters_contact_number_au();
	}

	@Given("user click and select the occupation AU")
	public void user_click_and_select_the_occupation_au() throws InterruptedException {
	   au.user_click_and_select_the_occupation_au();
	}

	@Given("user click and select the nationality AU")
	public void user_click_and_select_the_nationality_au() throws InterruptedException {
	   au.user_click_and_select_the_nationality_au();
	}

	@Given("user click resident Done AU")
	public void user_click_resident_done_au() throws InterruptedException {
	    au.user_click_resident_done_au();
	}

	@Given("user click on occupancy details AU")
	public void user_click_on_occupancy_details_au() throws InterruptedException {
	    au.user_click_on_occupancy_details_au();
	}

	@Given("user click and select start date")
	public void user_click_and_select_start_date() throws InterruptedException {
	    au.user_click_and_select_start_date();
	}

	@Given("user click and select end date AU")
	public void user_click_and_select_end_date_au() throws InterruptedException {
	    au.user_click_and_select_end_date_au();
	}

	@Given("user uploads ID proof AU")
	public void user_uploads_id_proof_au() throws InterruptedException {
	   au.user_uploads_id_proof_au();
	}

	@Given("user uploads agreement copy AU")
	public void user_uploads_agreement_copy_au() throws InterruptedException {
	    au.user_uploads_agreement_copy_au();
	}

	@Given("user click on occupancy submit AU")
	public void user_click_on_occupancy_submit_au() {
	   au.user_click_on_occupancy_submit_au();
	}

	@Given("user click on final submit")
	public void user_click_on_final_submit() throws InterruptedException {
	    au.user_click_on_final_submit();
	}

	
	//----------------------------------------------Tenants--------------------------------
	//--------------------------------------Tenacy contract extension--------------------------------
	@Given("user will click on teacy contract extension")
	public void user_will_click_on_teacy_contract_extension() {
	   tce.user_will_click_on_teacy_contract_extension();
	}

	@Given("user will click and select contract start date TCE")
	public void user_will_click_and_select_contract_start_date_tce() {
	    tce.user_will_click_and_select_contract_start_date_tce();
	}

	@Given("user will clicks and selcts contract end date TCE")
	public void user_will_clicks_and_selcts_contract_end_date_tce() {
	    tce.user_will_clicks_and_selcts_contract_end_date_tce();
	}

	@Given("user uploads Tawtheeq contract TCE")
	public void user_uploads_tawtheeq_contract_tce() throws InterruptedException {
	   tce.user_uploads_tawtheeq_contract_tce();
	}

	@Given("user uploads tenacy contract TCE")
	public void user_uploads_tenacy_contract_tce() throws InterruptedException {
	    tce.user_uploads_tenacy_contract_tce();
	}

	@Given("user clik submit TCE")
	public void user_clik_submit_tce() {
	    tce.user_clik_submit_tce();
	}
	
	//-------------------------------Movein within building--------------------------
	@Given("user will click on move in within building")
	public void user_will_click_on_move_in_within_building() {
	  mwc.user_will_click_on_move_in_within_building();  
	}

	@Given("user click on select number of peoples")
	public void user_click_on_select_number_of_peoples() {
	  mwc.user_click_on_select_number_of_peoples(); 
	}

	@Given("user add number of peoples")
	public void user_add_number_of_peoples() {
	mwc.user_add_number_of_peoples();
	}

	@Given("user click on people done btn mwc")
	public void user_click_on_people_done_btn_mwc() throws InterruptedException {
	    mwc.user_click_on_people_done_btn_mwc();
	}

	@Given("user click on emergency contact mwc")
	public void user_click_on_emergency_contact_mwc() {
	  mwc.user_click_on_emergency_contact_mwc();
	}

	@Given("user enters the name mwc")
	public void user_enters_the_name_mwc() {
	    mwc.user_enters_the_name_mwc();
	}

	@Given("user enters email mwc")
	public void user_enters_email_mwc() {
	    mwc.user_enters_email_mwc();
	}

	@Given("user enters phone number mwc")
	public void user_enters_phone_number_mwc() {
	    mwc.user_enters_phone_number_mwc();
	}

	@Given("user click and select emirates mwc")
	public void user_click_and_select_emirates_mwc() {
	mwc.user_click_and_select_emirates_mwc();
	}

	@Given("user click on emergency done btn mwc")
	public void user_click_on_emergency_done_btn_mwc() {
	  mwc.user_click_on_emergency_done_btn_mwc();
	}

	@Given("user click on occupncy details mwc")
	public void user_click_on_occupncy_details_mwc() {
	   mwc.user_click_on_occupncy_details_mwc();
	}

	@Given("user click NO mwc")
	public void user_click_no_mwc() {
	  mwc.user_click_no_mwc();
	}

	@Given("user click and select occupancy start date mwc")
	public void user_click_and_select_occupancy_start_date_mwc() {
	  mwc.user_click_and_select_occupancy_start_date_mwc();
	}

	@Given("user click and select occupancy end date mwc")
	public void user_click_and_select_occupancy_end_date_mwc() {
	    mwc.user_click_and_select_occupancy_end_date_mwc();
	}

	@Given("user uploads ID proof mwc")
	public void user_uploads_id_proof_mwc() throws InterruptedException {
	    mwc.user_uploads_id_proof_mwc();
	}

	@Given("user uploads contract agreement copy mwc")
	public void user_uploads_contract_agreement_copy_mwc() throws InterruptedException {
	    mwc.user_uploads_contract_agreement_copy_mwc();
	}

	@Given("user click on occupancy submit btn mwc")
	public void user_click_on_occupancy_submit_btn_mwc() {
	   mwc.user_click_on_occupancy_submit_btn_mwc();
	}

	@Given("user click on move in date and time mwc")
	public void user_click_on_move_in_date_and_time_mwc() throws InterruptedException {
	   mwc.user_click_on_move_in_date_and_time_mwc();
	}

	@Given("user click on final submit btn mwc")
	public void user_click_on_final_submit_btn_mwc() throws InterruptedException {
	   mwc.user_click_on_final_submit_btn_mwc();
	}



	
	

	
	
	
	








}
