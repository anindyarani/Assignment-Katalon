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

//Untuk Assertion 2
def detailCartVisiable = 'Detail products in cart is visiable, Add to cart Success'

def detailCartNotVisiable = 'Detail products in cart is not visiable, Add to cart Failed'

WebUI.openBrowser('https://www.saucedemo.com/')

WebUI.setText(findTestObject('Login Page/UsernameTextField'), 'standard_user')

WebUI.setText(findTestObject('Login Page/PasswordTextField'), 'secret_sauce')

WebUI.click(findTestObject('Login Page/LoginButton'))

WebUI.waitForElementVisible(findTestObject('Add To Cart/AddToCartButton', [('cart') : 'sauce-labs-backpack']), 60)

WebUI.click(findTestObject('Object Repository/Add to Cart/AddToCartButton', [('cart') : 'sauce-labs-backpack']), FailureHandling.OPTIONAL)

//Assertion 1
WebUI.waitForElementVisible(findTestObject('Add To Cart/RemoveButton', [('removeCart') : 'sauce-labs-backpack']), 50)

WebUI.waitForElementVisible(findTestObject('Add To Cart/Cart'), 10)

WebUI.click(findTestObject('Add To Cart/Cart'))

//Assertion 2
boolean isDetailProductInCartVisible = WebUI.verifyElementVisible(findTestObject('Add To Cart/DetailCart'))

if (isDetailProductInCartVisible) {
    WebUI.comment(detailCartVisiable)
} else {
    WebUI.comment(detailCartNotVisiable)
}

WebUI.closeBrowser()

