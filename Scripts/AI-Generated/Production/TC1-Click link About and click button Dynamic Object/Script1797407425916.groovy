import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import truetest.Production.custom.TrueTestScripts


'Initialize test session: Open browser and set view port'

@com.kms.katalon.core.annotation.SetUp
def setup() {
	WebUI.openBrowser('')
	WebUI.setViewPortSize(1280, 720)
	//WebUI.maximizeWindow()
}

"Step 1: Navigate to https://cellphoneshop-truetest-auto.netlify.app"

TrueTestScripts.navigate("/")

"Step 2: Click on link about -> Navigate to page '/about'"

TrueTestScripts.click(findTestObject('AI-Generated/Production/Page_home/link_about'))

"Step 3: Click on link phone -> Navigate to page '/category/phone'"

TrueTestScripts.click(findTestObject('AI-Generated/Production/Page_about/link_phone'))

"Step 4: Click on link apple -> Navigate to page '/category/phone-apple'"

TrueTestScripts.click(findTestObject('AI-Generated/Production/Page_category_phone/link_apple'))

"Step 5: Click on link iphoneSixteenE -> Navigate to page '/product/*'"

TrueTestScripts.click(findTestObject('AI-Generated/Production/Page_category_phone_apple/link_iphoneSixteenE'))

"Step 6: Click on label dynamicObject (black)"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject', ['label_dynamicObject_LabelInternalText_1': label_dynamicObject_LabelInternalText, 'label_dynamicObject_css_value_1': label_dynamicObject_css_value]))

"Step 7: Click on label dynamicObject (256Gb)"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject', ['label_dynamicObject_LabelInternalText_1': label_dynamicObject_LabelInternalText_1, 'label_dynamicObject_css_value_1': label_dynamicObject_css_value_1]))

"Step 8: Click on button dynamicObject (increaseQuantity)"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/button_dynamicObject', ['button_dynamicObject_ButtonTitle_1': button_dynamicObject_ButtonTitle, 'button_dynamicObject_css_value_1': button_dynamicObject_css_value]))

"Step 9: Click on button dynamicObject (decreaseQuantity) -> Navigate to page ''"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/button_dynamicObject', ['button_dynamicObject_ButtonTitle_1': button_dynamicObject_ButtonTitle_1, 'button_dynamicObject_css_value_1': button_dynamicObject_css_value_1]))

"Step 10: Take full page screenshot as checkpoint"

WebUI.takeFullPageScreenshotAsCheckpoint('TC1-Click link About and click button Dynamic Object_visual_checkpoint')

'Terminate test session: Close browser'

@com.kms.katalon.core.annotation.TearDown
def teardown() {
	WebUI.closeBrowser()
}