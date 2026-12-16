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

"Step 1: Navigate to https://cellphoneshop-truetest-auto.netlify.app/product/samsung-galaxy-s23-ultra"

TrueTestScripts.navigate("/product/${product_id}")

"Step 2: Click on label dynamicObject (storageTwoHundredFiftySixGb)"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject', ['label_dynamicObject_LabelInternalText_1': label_dynamicObject_LabelInternalText, 'label_dynamicObject_css_value_1': label_dynamicObject_css_value]))

"Step 3: Click on label dynamicObject (cream)"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/label_dynamicObject', ['label_dynamicObject_LabelInternalText_1': label_dynamicObject_LabelInternalText_1, 'label_dynamicObject_css_value_1': label_dynamicObject_css_value_1]))

"Step 4: Click on button dynamicObject (increaseQuantity) -> Navigate to page ''"

// Bind values to the variables in the locators of "AI-Generated/Production/Dynamic Objects/Page_product/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Production/Dynamic Objects/Page_product/button_dynamicObject', ['button_dynamicObject_ButtonTitle_1': button_dynamicObject_ButtonTitle, 'button_dynamicObject_css_value_1': button_dynamicObject_css_value]))

"Step 5: Take full page screenshot as checkpoint"

WebUI.takeFullPageScreenshotAsCheckpoint('TC3-Click label Dynamic Object and click button Dynamic Object_visual_checkpoint')

'Terminate test session: Close browser'

@com.kms.katalon.core.annotation.TearDown
def teardown() {
	WebUI.closeBrowser()
}