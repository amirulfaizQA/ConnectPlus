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

WebUI.navigateToUrl('https://login.microsoftonline.com/fe9c4641-3b53-43d0-af72-8f3e64d3aa05/oauth2/v2.0/authorize?client_id=08082d69-39d8-4563-9c45-ac7a2a7e2e79&redirect_uri=https%3A%2F%2Fuat.clm.euris.com%2Fconnectplus%2FAuthAzure%2FClaims&response_type=id_token&scope=openid%20profile&state=OpenIdConnect.AuthenticationProperties%3DbqMDGUpdCUNaDaidV0M55wHYj20GuP-108UDp0Uu1AdOE1fl_skBI6gLsLoBa35XsNU_TDvwNKvg2nQ2oxoCAibfTh3A044hkRuAayQjr6wulRmtByY1OCPyVgMyUbTgLTRUY7bNj9Sj1tXvzPk0KEg6r3L_0ggFD-dPdcDry0KH8nfUf2AfQ6EWzzXfJvf8lGRpXWqy5SbsP3KWF-Sz52HeIPsK-rsHuGE5-HdhOc0Nk8FHUpWvBNd02zrdJkNfG51LTzAVpnM0Xc2A1lU40-cE87yQ7BqbXAo4lW_NsCaMGJigD3KhIOsiv6Z9y1fh&response_mode=form_post&nonce=639117488286049310.YmQ1NTBkMTgtZWQ3YS00MjZjLTkyY2YtNzljMTcwNTg3NTMzYWRjNzU0ZDEtODVkNC00M2RmLTkwMzAtMjQ3NzcwM2Q5MzNk&x-client-SKU=ID_NET461&x-client-ver=5.3.0.0')

WebUI.setText(findTestObject('Hierachy/Page_Sign in to your account/input_someonedksh.com'), 'amirulfaiz.azian@dksh.com')

WebUI.click(findTestObject('Hierachy/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('Hierachy/Page_Sign in to your account/input_Password'))

WebUI.setEncryptedText(findTestObject('Hierachy/Page_Sign in to your account/input_Password'), '0qdtdtb2qpGm3armEKSz+eY3M4/JmgaJ')

WebUI.click(findTestObject('Hierachy/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('Hierachy/Page_Sign in to your account/input_KmsiCheckboxField'))

WebUI.click(findTestObject('Hierachy/Page_Sign in to your account/input_idSIButton9_1'))

WebUI.click(findTestObject('Hierachy/Page_NetReps/b_caret'))

WebUI.click(findTestObject('Hierachy/Page_NetReps/div_User Hierarchy'))

WebUI.click(findTestObject('Hierachy/Page_NetReps/div_User Hierarchy'))

WebUI.click(findTestObject('Hierachy/Page_NetReps/a_Search'))

WebUI.setText(findTestObject('Hierachy/Page_NetReps/input_textFieldAutoComplete'), 'Cindy')

WebUI.click(findTestObject('Hierachy/Page_NetReps/td_REP MY_10000111 CINDY OO SIEW BEE'))

