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
import org.openqa.selenium.WebElement as WebElement
import java.util.List as List
import java.util.ArrayList as ArrayList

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

assert WebUI.getUrl().contains(expectedPath)

WebUI.comment('Login Succeess and direct to Products Page')

WebUI.click(findTestObject('Sorting/SortIkon'))

WebUI.selectOptionByIndex(findTestObject('Sorting/SortElement'), 3)


//Assertion Sorting

//Select All Price
List<WebElement> priceElements = WebUI.findWebElements(findTestObject('Sorting/PriceList'), 10)

//Buat array baru untuk nampung data bersih
List<Double> actualPrices = new ArrayList<Double>()

for (WebElement priceElement : priceElements) {
	//Hapus Dollar
    String priceText = priceElement.getText().replace('$', '')
	//Convert string ke angka dan masukin ke array baru yang kosong tadi untuk nampung
    actualPrices.add(Double.parseDouble(priceText))
}

//Pengecekan harga
for (int i = 1; i < actualPrices.size(); i++) {
	//Pembandingan harga
    Double previousPrice = actualPrices.get(i - 1)
    Double currentPrice = actualPrices.get(i)
    assert previousPrice >= currentPrice
}

WebUI.comment('Sorting successful, the prices have been sorted from highest to lowest.')

WebUI.closeBrowser()

