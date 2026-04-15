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

WebUI.navigateToUrl('https://login.microsoftonline.com/fe9c4641-3b53-43d0-af72-8f3e64d3aa05/oauth2/v2.0/authorize?client_id=08082d69-39d8-4563-9c45-ac7a2a7e2e79&redirect_uri=https%3A%2F%2Fuat.clm.euris.com%2Fconnectplus%2FAuthAzure%2FClaims&response_type=id_token&scope=openid%20profile&state=OpenIdConnect.AuthenticationProperties%3DUFY6bvlU551YGJSOCtvo-NXNmyzr39MmyvmhoJZ6K0mu18G3qWjlmPx1RRqCI2kokyQW-gdDo6Ztz8LC5FYX8MGYuhD64375OOQF8XnLFII4EpSHjhKvbS3n4x-5C82m3z5uveFW800agaCu1TdshNyG-AgoPm69b1O0pWZSikampCPy9uJVzMBvAT2MPvgDyAuDR3CJrnv-8x9c1XhWfxDFrZtvzD4hrQcogLh906HLcdsbgvrrlcCUY48e183MSwIBXv_62M8juueuDPwLqwqRucWqjufWFjqUHkQZJ2mA5sjlJt337wRJSQTESTvV&response_mode=form_post&nonce=639117481214707615.MTVjMmY3MjEtMjQ1NC00MWNlLWIwNDItNWZmMTQ1OTMxMDYwOGU1NDIxNzQtY2NjNC00ZjA5LTllMzgtZWYzZGQ0YmUxZjQ0&x-client-SKU=ID_NET461&x-client-ver=5.3.0.0')

WebUI.setText(findTestObject('Login/Page_Sign in to your account/input_someonedksh.com'), 'amirulfaiz.azian@dksh.com')

WebUI.click(findTestObject('Login/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('Login/Page_Sign in to your account/input_Password'))

WebUI.setEncryptedText(findTestObject('Login/Page_Sign in to your account/input_Password'), '0qdtdtb2qpGm3armEKSz+eY3M4/JmgaJ')

WebUI.click(findTestObject('Login/Page_Sign in to your account/input_idSIButton9'))

WebUI.click(findTestObject('Login/Page_Sign in to your account/input_KmsiCheckboxField'))

WebUI.click(findTestObject('Login/Page_Sign in to your account/input_idSIButton9_1'))

