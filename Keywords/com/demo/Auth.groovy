package com.demo

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

// For Auth operation purpose
public class Auth {
	
	@Keyword
	def open_OrangeHrm()
	{
		WebUI.openBrowser('')
		WebUI.navigateToMaskedUrl(GlobalVariable.web_url)
		WebUI.maximizeWindow()
		WebUI.comment("Open Browser and navigated to Orange HRM Web Application with maximized window")
		
		WebUI.waitForPageLoad(10)
	}
	
	
	
	@Keyword
	def login(String username, String password)
	{
		//entered username
		WebUI.waitForElementPresent(findTestObject('Object Repository/com.demo/Auth/Login/in_userName'),10)
		WebUI.setText(findTestObject('Object Repository/com.demo/Auth/Login/in_userName'), username, FailureHandling.STOP_ON_FAILURE)
		WebUI.comment("Username Entered : " + username)
		
		//entered pass
		WebUI.setText(findTestObject('Object Repository/com.demo/Auth/Login/in_password'), password)
		WebUI.comment("Encrypted Password entered : " + password)
		
		//Login btn clk
		WebUI.click(findTestObject('Object Repository/com.demo/Auth/Login/btn_Login'))
	}
	
	
	@Keyword
	def logout()
	{
		WebUI.waitForElementPresent(findTestObject('Object Repository/com.demo/Dashboard/btn_Profle'), 10)
		WebUI.click(findTestObject('Object Repository/com.demo/Dashboard/btn_Profle'))
		
		WebUI.waitForElementPresent(findTestObject('Object Repository/com.demo/Auth/Logout/btn_logout'), 10)
		WebUI.click(findTestObject('Object Repository/com.demo/Auth/Logout/btn_logout'))
		WebUI.comment("Clicked on Logout  Button")
		
	}

}
