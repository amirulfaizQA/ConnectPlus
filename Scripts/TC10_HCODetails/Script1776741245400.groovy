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

WebUI.navigateToUrl('https://login.microsoftonline.com/fe9c4641-3b53-43d0-af72-8f3e64d3aa05/oauth2/v2.0/authorize?client_id=08082d69-39d8-4563-9c45-ac7a2a7e2e79&redirect_uri=https%3A%2F%2Fuat.clm.euris.com%2Fconnectplus%2FAuthAzure%2FClaims&response_type=id_token&scope=openid%20profile&state=OpenIdConnect.AuthenticationProperties%3DcttBQe3UFSTQHutm-vw0OvG3DDMmDHprnlZIBkSCsacM9CaDiCCNA_zJOE67zl1pCn6aB4YmZDNuv_dAfipXc55ZxsnYze1GuCnwXQNti_16ZObWDNetTZf3Nr5fkO-LJmxwK_Pp599Tit_TKorzRDMp0NEjtqsTGSy8r8oURJ5DN0_gCo7MU_kR2bs49vzW5mpztTWCvEoMEfcPbP11Q_74ycGbunQJYGTzhs2EZTsiO-F-Vdt8cPpqPta6GmjZSHl8fv3EVRGjpni37OXO7Yvbl0XHMPklZfJjDVUhwib-q5jFIwpuafwpe75siDO5&response_mode=form_post&nonce=639123378142996364.MDgwY2ZlODktMDljZS00MzM2LWJhMDktOGUyMTJkODNkNzQ3ZGMyMDU0YjctYWM2Yi00Y2I0LWEwYmUtNjdhMzM4MDkzNDhk&x-client-SKU=ID_NET461&x-client-ver=5.3.0.0')

WebUI.setText(findTestObject('HCO Details/Page_Sign in to your account/input_someonedksh.com'), 'dtpqa.automation.1@dksh.com')

WebUI.click(findTestObject('HCO Details/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('HCO Details/Page_Sign in to your account/input_Password'))

WebUI.setEncryptedText(findTestObject('HCO Details/Page_Sign in to your account/input_Password'), 'dUfPLf7ntUhtLf+PdXar/ptejWI8O8e6')

WebUI.click(findTestObject('HCO Details/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('HCO Details/Page_Sign in to your account/input_KmsiCheckboxField'))

WebUI.click(findTestObject('HCO Details/Page_Sign in to your account/input_idSIButton9_1'))

WebUI.click(findTestObject('HCO Details/Page_NetReps/a_tbPnlClient'))

WebUI.click(findTestObject('HCO Details/Page_NetReps/a_Customers (HCO)'))

WebUI.click(findTestObject('HCO Details/Page_NetReps/button_ImajPersonSearche_Grid_toolbar_mobileFirs'))

WebUI.click(findTestObject('HCO Details/Page_NetReps/a_HCO details'))

WebUI.click(findTestObject('HCO Details/Page_NetReps/a_Profiling _ Frequency'))

WebUI.click(findTestObject('HCO Details/Page_NetReps/a_Activity'))

WebUI.click(findTestObject('HCO Details/Page_NetReps/a_Hierarchy'))

WebUI.click(findTestObject('HCO Details/Page_NetReps/a_Influence Sphere'))

WebUI.click(findTestObject('HCO Details/Page_NetReps/button_Close'))

