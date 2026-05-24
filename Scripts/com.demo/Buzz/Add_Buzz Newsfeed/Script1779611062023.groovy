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

CustomKeywords.'com.demo.Auth.open_OrangeHrm'()

CustomKeywords.'com.demo.Auth.login'(GlobalVariable.gv_username, GlobalVariable.gv_password)

CustomKeywords.'com.demo.Dashboard.menu_Navigation_LeftBar'(menu)

WebUI.waitForElementPresent(findTestObject('Object Repository/com.demo/Buzz/in_WhatsOnYouMind'), 10)

WebUI.setText(findTestObject('Object Repository/com.demo/Buzz/in_WhatsOnYouMind'), whats_on_your_mind)

WebUI.click(findTestObject('Object Repository/com.demo/Buzz/btn_Post'))

String post_msg = WebUI.getText(findTestObject('Object Repository/com.demo/Buzz/verity_PostMessage'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.verifyMatch(post_msg, whats_on_your_mind, false, FailureHandling.CONTINUE_ON_FAILURE)


