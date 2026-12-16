import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import truetest.Production.common.clickButtonProceedToAndClickButtonComplete
import truetest.Production.custom.TrueTestScripts


'Initialize test session: Open browser and set view port'

@com.kms.katalon.core.annotation.SetUp
def setup() {
	WebUI.openBrowser('')
	WebUI.setViewPortSize(1280, 720)
	//WebUI.maximizeWindow()
}

"Step 1: Navigate to https://cellphoneshop-truetest-auto.netlify.app/product/apple-iphone-16"

TrueTestScripts.navigate("/product/${product_id}")

"Step 2: Click on label dynamicObject (teal)"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject', ['label_dynamicObject_LabelInternalText_1': label_dynamicObject_LabelInternalText, 'label_dynamicObject_css_value_1': label_dynamicObject_css_value]))

"Step 3: Click on label dynamicObject (storageFiveHundredTwelveGb)"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject', ['label_dynamicObject_LabelInternalText_1': label_dynamicObject_LabelInternalText_1, 'label_dynamicObject_css_value_1': label_dynamicObject_css_value_1]))

"Step 4: Click on button dynamicObject (increaseQuantity)"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/button_dynamicObject', ['button_dynamicObject_ButtonTitle_1': button_dynamicObject_ButtonTitle, 'button_dynamicObject_css_value_1': button_dynamicObject_css_value]))

"Step 5: Click on button buy -> Navigate to page '/cart'"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/button_dynamicObject', ['button_dynamicObject_ButtonTitle_1': button_dynamicObject_ButtonTitle_1, 'button_dynamicObject_css_value_1': button_dynamicObject_css_value_1]))

"Step 6: Click on button dynamicObject (increaseQuantity)"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_cart/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_cart/button_dynamicObject', ['button_dynamicObject_ButtonTitle_2': button_dynamicObject_ButtonTitle_2, 'button_dynamicObject_css_value_2': button_dynamicObject_css_value_2]))

"Step 7: Click on button dynamicObject (decreaseQuantity)"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_cart/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_cart/button_dynamicObject', ['button_dynamicObject_ButtonTitle_2': button_dynamicObject_ButtonTitle_3, 'button_dynamicObject_css_value_2': button_dynamicObject_css_value_3]))

"Step 8: Recorded actions: click button Proceed To Checkout; click button Complete Order"

clickButtonProceedToAndClickButtonComplete.execute(input_addressLineOne, input_city, input_email, input_firstName, input_lastName, input_phone, input_state, input_zipCode)

"Step 9: Take full page screenshot as checkpoint"

WebUI.takeFullPageScreenshotAsCheckpoint('TC6-Click label Dynamic Object and Recorded actions click button Proceed To Checkout click (1)_visual_checkpoint')

'Terminate test session: Close browser'

@com.kms.katalon.core.annotation.TearDown
def teardown() {
	WebUI.closeBrowser()
}