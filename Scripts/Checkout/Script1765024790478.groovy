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

//Untuk Assertion

def notificationSuccessIsVisible = 'Notification is visiable, Checkout Success'

def notificationSuccessIsNotVisible = 'Notification is not visiable, Checkout Failed'

WebUI.openBrowser('https://www.saucedemo.com/')

WebUI.setText(findTestObject('Login Page/UsernameTextField'), 'standard_user')

WebUI.setText(findTestObject('Login Page/PasswordTextField'), 'secret_sauce')

WebUI.click(findTestObject('Login Page/LoginButton'))

WebUI.waitForElementClickable(findTestObject('Add To Cart/AddToCartButton', [('cart') : 'sauce-labs-backpack']),30)

WebUI.click(findTestObject('Object Repository/Add to Cart/AddToCartButton', [('cart') : 'sauce-labs-backpack']))

WebUI.waitForElementVisible(findTestObject('Add To Cart/RemoveButton', [('removeCart') : 'sauce-labs-backpack']), 50)

WebUI.waitForElementVisible(findTestObject('Add To Cart/Cart'), 10)

WebUI.click(findTestObject('Add To Cart/Cart'))

WebUI.click(findTestObject('Checkout/CheckoutButton'))

WebUI.setText(findTestObject('Checkout/FirstName'), 'Anindya')

WebUI.setText(findTestObject('Checkout/LastName'), 'Dewi')

WebUI.setText(findTestObject('Checkout/PostalCode'), '1234455')

WebUI.click(findTestObject('Checkout/ContinueButton'))

WebUI.click(findTestObject('Checkout/FinishButton'))

//Assertion

boolean isNotificationSuccessVisible = WebUI.verifyElementVisible(findTestObject('Checkout/ThankYouForYourOrder'), FailureHandling.OPTIONAL)

if (isNotificationSuccessVisible) {
    WebUI.comment(notificationSuccessIsVisible)
} else {
    WebUI.comment(notificationSuccessIsNotVisible)
}

WebUI.closeBrowser()

