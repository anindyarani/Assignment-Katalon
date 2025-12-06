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

//Untuk Assertion pindah halaman
String expectedPath = '/inventory.html'

// Untuk Asssertion Text Products
def productTextVisiable = 'Element Text Products is visiable, Login Success'

def productTextNotVisiable = 'Element Text Products is not visiable, Login Failed'

WebUI.openBrowser('https://www.saucedemo.com/')

WebUI.setText(findTestObject('Login Page/UsernameTextField'), 'standard_user')

WebUI.setText(findTestObject('Login Page/PasswordTextField'), 'secret_sauce')

WebUI.click(findTestObject('Login Page/LoginButton'))

//Assertion Text Element Products
boolean isProductTextVisiable = WebUI.verifyElementText(findTestObject('Login Page/ProductsTextElement'), 'Products', FailureHandling.OPTIONAL)

if (isProductTextVisiable) {
    WebUI.comment(productTextVisiable)
} else {
    WebUI.comment(productTextNotVisiable)
}

assert WebUI.getUrl().contains(expectedPath) : "Login failed and Not in the products page. Current URL:  ${WebUI.getUrl()}"

WebUI.comment('Login Succeess and direct to Products Page')

WebUI.closeBrowser()

