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

WebUI.navigateToUrl('https://login.microsoftonline.com/fe9c4641-3b53-43d0-af72-8f3e64d3aa05/oauth2/v2.0/authorize?client_id=08082d69-39d8-4563-9c45-ac7a2a7e2e79&redirect_uri=https%3A%2F%2Fuat.clm.euris.com%2Fconnectplus%2FAuthAzure%2FClaims&response_type=id_token&scope=openid%20profile&state=OpenIdConnect.AuthenticationProperties%3DkkBXXJ3JbLs7_KX3j6lvbjj2TYOs4vdZSqX43p1CQNMzsViI88iC5gKkZcvBlJUdYbg2eeq9pj_NbqLi1UYIRELv5_QJOPZONaaBMXtzvXEiZW22L56xLI4Icm_Yc-cvgjVexazui2_-SUmbVPpaB_PVSzXfmAvEmw67Txg0SGlrMDPX0zv2B0yGiTQh9q6WCz6AI4YIBH2juUcCW6jJb-z8xe8o-D2QNgIJrTJmcqpao-wAMu-Znd3_I1mmGE_UQnqnA-1ZQlSFBUl9brXxo-3qq3YFR-Sb-GOlg6vJm63Qvi_ePOBxnpRCZGVOSs5W&response_mode=form_post&nonce=639123396379783852.YjVkNGRiYjMtODdjNC00MGU3LTlkNTEtNWFlMGZhMmE4YTQxYWUxYTcwOGYtZDI2NC00ZTFiLTkyZjMtNmZmMTdhMzQ0ODgz&x-client-SKU=ID_NET461&x-client-ver=5.3.0.0')

WebUI.setText(findTestObject('CreateActivity/Page_Sign in to your account/input_someonedksh.com'), 'dtpqa.automation.1@dksh.com')

WebUI.click(findTestObject('CreateActivity/Page_Sign in to your account/input_idSIButton9'))

WebUI.setEncryptedText(findTestObject('CreateActivity/Page_Sign in to your account/input_Password'), 'dUfPLf7ntUhtLf+PdXar/ptejWI8O8e6')

WebUI.click(findTestObject('CreateActivity/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('CreateActivity/Page_Sign in to your account/input_KmsiCheckboxField'))

WebUI.click(findTestObject('CreateActivity/Page_Sign in to your account/input_idSIButton9_1'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/a_tbPnlCalls'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/a_Calendar'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/i_fa fa-ellipsis-v'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/a_Activity report'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/button_Nothing selected'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/a_Face-to-Face (HCO Call)'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/button_Nothing selected_1'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/a_Afternoon'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/li_2Contacts selection'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/td_ACARE PHARMACY'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/li_3Validate'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/label_label'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/button_Nothing selected_2'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/a_Detailing on Mar26 Promo  signage of 2026 VI'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/div_PopupCreateReport_Field_SPECIFIC_Customer_sa'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/button_Nothing selected_3'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/a_Positive'))

WebUI.click(findTestObject('CreateActivity/Page_NetReps/button_Validate'))

