import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('https://login.microsoftonline.com/fe9c4641-3b53-43d0-af72-8f3e64d3aa05/oauth2/v2.0/authorize?client_id=08082d69-39d8-4563-9c45-ac7a2a7e2e79&redirect_uri=https%3A%2F%2Fuat.clm.euris.com%2Fconnectplus%2FAuthAzure%2FClaims&response_type=id_token&scope=openid%20profile&state=OpenIdConnect.AuthenticationProperties%3D_SthKwJZQkBK8uoc1UvoQ4rhRoA0Q4eFrrPNEDQyhbdg0Y7ev9ZERZ8dzfPGpSMgrL6To-Derj-wCFjgM4wj6XBSG4eiwp1_b_rWeRAMRHgTV_QWF3q6pIJFuVyfBxdLYyIa14l_OEUzWQE6oTs6WXvcbRbMFNHvUHwtDXPP5AwndRPZetcmSCRsAV_L1OtC66AWxEQyfeD2oaVZipOblzloThLXOzaA7e7FPKQK6UjXAUxr9kVph3ndRTS2tfD2s5twtFee4O9-QR1iW-XC16cmCKIEAc3qMOn7cAl0nzVeCGG6j8KYgkyTQHGhfWi5&response_mode=form_post&nonce=639118138460256981.MWE5OWRlMDgtNzVjOC00NmE2LWEyMDAtMjE1N2ZmZjhjZTUzOWI4OGY4OWUtNzZhOC00MGUxLThmYWQtOWU0NThhYzNjZmFh&x-client-SKU=ID_NET461&x-client-ver=5.3.0.0')

WebUI.setText(findTestObject('CreateAppointment/Page_Sign in to your account/input_someonedksh.com'), 'dtpqa.automation.1@dksh.com')

WebUI.click(findTestObject('CreateAppointment/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('CreateAppointment/Page_Sign in to your account/input_Password'))

WebUI.setEncryptedText(findTestObject('CreateAppointment/Page_Sign in to your account/input_Password'), 'dUfPLf7ntUhtLf+PdXar/ptejWI8O8e6')

WebUI.click(findTestObject('CreateAppointment/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('CreateAppointment/Page_Sign in to your account/input_KmsiCheckboxField'))

WebUI.click(findTestObject('CreateAppointment/Page_Sign in to your account/input_idSIButton9_1'))

WebUI.click(findTestObject('CreateAppointment/Appointment/a_tbPnlCalls'))

WebUI.click(findTestObject('CreateAppointment/Appointment/a_Calendar'))

WebUI.click(findTestObject('CreateAppointment/Appointment/button_Agenda_mobileFirst_button_contextMenu_wed'))

WebUI.click(findTestObject('CreateAppointment/Appointment/a_Appointment'))

WebUI.click(findTestObject('CreateAppointment/Appointment/button_Nothing selected'))

WebUI.click(findTestObject('CreateAppointment/Appointment/a_Face-to-Face (HCO Call)'))

WebUI.click(findTestObject('CreateAppointment/Appointment/button_Nothing selected_1'))

WebUI.click(findTestObject('CreateAppointment/Appointment/a_Morning'))

WebUI.click(findTestObject('CreateAppointment/Appointment/button_Nothing selected_2'))

WebUI.click(findTestObject('CreateAppointment/Appointment/a_07_30'))

WebUI.click(findTestObject('CreateAppointment/Appointment/li_2Contacts selection'))

WebUI.click(findTestObject('CreateAppointment/Appointment/td_ACARE PHARMACY'))

WebUI.click(findTestObject('CreateAppointment/Appointment/li_3Validate'))

