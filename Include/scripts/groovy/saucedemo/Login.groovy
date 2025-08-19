package saucedemo
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.checkpoint.CheckpointFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testcase.TestCaseFactory
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
import org.openqa.selenium.By

import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.webui.driver.DriverFactory

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import com.kms.katalon.core.mobile.helper.MobileElementCommonHelper
import com.kms.katalon.core.util.KeywordUtil

import com.kms.katalon.core.webui.exception.WebElementNotFoundException

import cucumber.api.java.en.And
import cucumber.api.java.en.Given
import cucumber.api.java.en.Then
import cucumber.api.java.en.When
import com.kms.katalon.core.webui.common.WebUiCommonHelper
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.chrome.ChromeDriver
import variableModel.modelPage


class Login extends modelPage{

		

	@Given("user login to web and input (.*) and (.*) valid")
	def userLoginSaucedemo(String username, String password) {

		// Login dengan valid user
		WebUI.openBrowser("https://www.saucedemo.com/v1/")
		WebUI.maximizeWindow()
		WebUI.verifyElementPresent(new TestObject().addProperty('xpath', ConditionType.EQUALS, "/html/body/div[1]"), 3)
		WebUI.setText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="user-name"]'), username)
		WebUI.setText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="password"]'), password)
		WebUI.click(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="login-button"]'))

		WebUI.waitForElementPresent(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="inventory_filter_container"]/div'), 30)
		KeywordUtil.logInfo("Berhasil Login dengan Username :" +username)
		WebUI.takeFullPageScreenshot()

	}

	@Given("user login to web and input (.*) and (.*) invalid")
	def userLoginInvalid(String username, String password) {

		// Login dengan invalid user
		WebUI.openBrowser("https://www.saucedemo.com/v1/")
		WebUI.maximizeWindow()
		WebUI.verifyElementPresent(new TestObject().addProperty('xpath', ConditionType.EQUALS, "/html/body/div[1]"), 3)
		WebUI.setText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="user-name"]'), username)
		WebUI.setText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="password"]'), password)
		WebUI.click(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="login-button"]'))

		TestObject popUpFailed = new TestObject()
		popUpFailed.addProperty('xpath', ConditionType.EQUALS, '//*[@id="login_button_container"]/div/form/h3')

		String textPopUp = WebUI.getText(popUpFailed)
		boolean elementPresent = WebUI.waitForElementPresent(popUpFailed, 30)

		// kondisi jika username salah
		if (elementPresent) {

			KeywordUtil.logInfo("Pop Up :" +textPopUp)
			WebUI.setText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="user-name"]'), 'standard_user')
			WebUI.click(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="login-button"]'))

		}  else {
			KeywordUtil.markFailed("Pop up error tidak muncul, kemungkinan login berhasil padahal seharusnya gagal")
		}

	}

	@And("user verify all product in homepage")
	def userVerifyAllProduct() {

		// verify semua produk yang ada di homepage
		TestObject productItem = new TestObject()
		productItem.addProperty('xpath', ConditionType.EQUALS, '//*[@class="inventory_item"]')

		List<WebElement> productList = WebUiCommonHelper.findWebElements(productItem, 30)

		KeywordUtil.logInfo("Jumlah Produk Pada Halaman Web : " +productList.size())

	}

	@And("user add to cart one product and click cart")
	def userAddToCart() {

		// user menambahkan produk ke keranjang
		TestObject addProduct = new TestObject()
		addProduct.addProperty('xpath', ConditionType.EQUALS, "//div[contains(text(), '${product}')]/ancestor::div[contains(@class, 'inventory_item')]//button")

		WebUI.click(addProduct)
		WebUI.click(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="shopping_cart_container"]'))

		String namaProduct = WebUI.getText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@class="inventory_item_name"]'))
		String harga = WebUI.getText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@class="inventory_item_price"]'))

		KeywordUtil.logInfo("Nama Produk yang dipilih : " +namaProduct)
		KeywordUtil.logInfo("Harga Produk : " +harga)
	}

	@And("user checkout product")
	def userCheckoutProduct() {

		// Verify Halaman Checkout
		TestObject elementCheckout = new TestObject()
		elementCheckout.addProperty('xpath', ConditionType.EQUALS, '//*[@id="contents_wrapper"]/div[2]')

		WebUI.click(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="cart_contents_container"]/div/div[2]/a[2]'))
		WebUI.verifyElementPresent(elementCheckout, 10)

		String textCheckoutPage = WebUI.getText(elementCheckout)

		KeywordUtil.logInfo("User berada di " +textCheckoutPage)

		// User isi data
		WebUI.setText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="first-name"]'), firstName)
		WebUI.setText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="last-name"]'), lastName)
		WebUI.setText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="postal-code"]'), postalCode)

		WebUI.click(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="checkout_info_container"]/div/form/div[2]/input'))

	}

	@And("user checkout overview")
	def userCheckoutOverview() {

		TestObject elementCheckoutOverview = new TestObject()
		elementCheckoutOverview.addProperty('xpath', ConditionType.EQUALS, '//*[@id="contents_wrapper"]/div[2]')

		WebUI.verifyElementPresent(elementCheckoutOverview, 10)

		String textOverviewPage = WebUI.getText(elementCheckoutOverview)
		String textInformation = WebUI.getText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@class="summary_info"]'))

		KeywordUtil.logInfo("User berada di " +textOverviewPage)
		KeywordUtil.logInfo("Information : " +textInformation)

		WebUI.click(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="checkout_summary_container"]/div/div[2]/div[8]/a[2]'))

	}

	@And("user verify success order")
	def userVerifySuccessOrder() {

		TestObject elementSuccessOrder = new TestObject()
		elementSuccessOrder.addProperty('xpath', ConditionType.EQUALS, '//*[@id="checkout_complete_container"]')

		WebUI.verifyElementPresent(elementSuccessOrder, 10)

		String textOverviewPage = WebUI.getText(elementSuccessOrder)
		String textInformation = WebUI.getText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="checkout_complete_container"]/h2'))
		String textInformation2 = WebUI.getText(new TestObject().addProperty('xpath', ConditionType.EQUALS, '//*[@id="checkout_complete_container"]/div'))

		KeywordUtil.logInfo("User berada di " +textOverviewPage)
		KeywordUtil.logInfo("Information : " +textInformation)
		KeywordUtil.logInfo(textInformation2)
		WebUI.takeScreenshot('Sukses Order')

	}

	@Then("User Logout from website")
	def userLogoutFromWebsite() {

		WebUI.delay(2)
		WebUI.closeBrowser()

	}

}