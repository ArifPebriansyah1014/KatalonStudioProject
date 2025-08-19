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



class InputFile {

	public static String cardNumber = ''
	
	@Given("user berada di halaman web")
	public void user_berada_di_halaman_web() {
		WebUI.openBrowser('https://testautomationpractice.blogspot.com/')
		WebUI.maximizeWindow()
	}

	@When("user input beberapa field")
	public void user_input_beberapa_field() {

		String name = GlobalVariable.GlobalNama
		String email = GlobalVariable.GlobalEmail
		String phone = GlobalVariable.GlobalPhone
		String address = GlobalVariable.GlobalAddress
		String gender = GlobalVariable.GlobalGender
		String days = GlobalVariable.GlobalDays
		String country = GlobalVariable.GlobalCountry

		WebUI.setText(findTestObject('Object Repository/GUIElement/input_Name'), name)
		WebUI.setText(findTestObject('Object Repository/GUIElement/Input_Email'), email)
		WebUI.setText(findTestObject('Object Repository/GUIElement/input_Phone'), phone)
		WebUI.setText(findTestObject('Object Repository/GUIElement/Input_Address'), address)
		//		WebUI.click(findTestObject('Object Repository/GUIElement/Gender/input_GenderMale'), gender)

		if (gender.equalsIgnoreCase("Male")) {
			WebUI.click(findTestObject('Object Repository/GUIElement/Gender/input_GenderMale')) // Sesuaikan dengan Test Object di OR
			println("Selected: Male")
		} else if (gender.equalsIgnoreCase("Female")) {
			WebUI.click(findTestObject('Object Repository/GUIElement/Gender/input_GenderMale')) // Sesuaikan dengan Test Object di OR
			println("Selected: Female")
		} else {
			println("Invalid Gender Value")
		}

		//		WebUI.selectOptionByLabel(findTestObject('Object Repository/Page_Automation Testing Practice/InputDays'), days, false)

		if (gender.equalsIgnoreCase("Male")) {
			WebUI.click(findTestObject('Object Repository/GUIElement/Gender/input_GenderMale')) // Sesuaikan dengan Test Object di OR
			println("Selected: Male")
		} else if (gender.equalsIgnoreCase("Female")) {
			WebUI.click(findTestObject('Object Repository/GUIElement/Gender/input_GenderMale')) // Sesuaikan dengan Test Object di OR
			println("Selected: Female")
		} else {
			println("Invalid Gender Value")
		}

		WebUI.selectOptionByLabel(findTestObject('Object Repository/GUIElement/Select_Country'), country, false)
		WebUI.setText(findTestObject('Object Repository/GUIElement/StartDate'), '12-02-2025')
		WebUI.setText(findTestObject('Object Repository/GUIElement/EndDate'), '15-02-2025')
	}

	@When("user klik tombol submit")
	public void user_klik_tombol_submit() {
		WebUI.click(findTestObject('Object Repository/GUIElement/button_Submit'))
	}

	@Then("user berhasil submit")
	public void user_berhasil_submit() {
		WebUI.verifyElementPresent(findTestObject('Object Repository/GUIElement/VerifySubmit'), 0)
		WebUI.closeBrowser()
	}
}