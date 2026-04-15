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

WebUI.navigateToUrl('https://login.microsoftonline.com/fe9c4641-3b53-43d0-af72-8f3e64d3aa05/oauth2/v2.0/authorize?client_id=08082d69-39d8-4563-9c45-ac7a2a7e2e79&redirect_uri=https%3A%2F%2Fuat.clm.euris.com%2Fconnectplus%2FAuthAzure%2FClaims&response_type=id_token&scope=openid%20profile&state=OpenIdConnect.AuthenticationProperties%3DKYhcygxxgDC2CtUQ_1h71WuljIkA_PGZQ7RIr42PDMQC9VRDcDFZZC2eECgxaa1UW1iErGjRfqvC-23GAILHVcgyz1WlLAk8AYafIXUJz-5AUbyUpZkytG9muAt8jA2By4bDoFkaqBN-oB-Lh_JKEj8sYV3Dxd0lOrggGdL3mToF5nSPey7CydoQGCg38dQ24eEuijLMPCCXqMDHmbiceDhC4j9cd-zSyVUyrljW68qj4qrXvU_2_CnYO1V1He1fWGXpZNZZmsJQhPycRcnyezVt1TaBXelgG9i4So1W_jolLvgqjz_n3NUd6Pm1Ph4E&response_mode=form_post&nonce=639118201592521772.OTY2NGJmMmMtNTg0YS00NjUyLTgxMTctMjBlYTAwYjA0MmM4NDYzNGVmNmItN2RjZC00YzM2LWJjZmItOTNjNGZhZWFlMzlk&x-client-SKU=ID_NET461&x-client-ver=5.3.0.0')

WebUI.setText(findTestObject('CreateApp/Page_Sign in to your account/input_someonedksh.com'), 'dtpqa.automation.1@dksh.com')

WebUI.click(findTestObject('CreateApp/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('CreateApp/Page_Sign in to your account/input_Password'))

WebUI.setEncryptedText(findTestObject('CreateApp/Page_Sign in to your account/input_Password'), 'dUfPLf7ntUhtLf+PdXar/ptejWI8O8e6')

WebUI.click(findTestObject('CreateApp/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('CreateApp/Page_Sign in to your account/input_KmsiCheckboxField'))

WebUI.click(findTestObject('CreateApp/Page_Sign in to your account/input_idSIButton9_1'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/a_tbPnlCalls'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/a_Calendar'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/button_Agenda_mobileFirst_button_contextMenu_thu'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/a_Appointment'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/button_Nothing selected'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/a_Face-to-Face (HCO Call)'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/button_Nothing selected_1'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/a_Morning'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/button_Nothing selected_2'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/a_07_30'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/li_2Contacts selection'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/td_ACARE PHARMACY'))

WebUI.click(findTestObject('CreateApp/Page_NetReps/li_3Validate'))

