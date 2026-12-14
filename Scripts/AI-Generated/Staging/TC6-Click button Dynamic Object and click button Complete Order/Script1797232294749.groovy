import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import truetest.Staging.custom.TrueTestScripts


'Initialize test session: Open browser and set view port'

@com.kms.katalon.core.annotation.SetUp
def setup() {
	WebUI.openBrowser('')
	WebUI.setViewPortSize(1280, 720)
	//WebUI.maximizeWindow()
}

"Step 1: Navigate to https://cellphoneshop-truetest-auto-staging.netlify.app/product/apple-airpods-pro-2 with params (category)"

TrueTestScripts.navigate("/product/${product_id}", ["category": product_category])

"Step 2: Click on button dynamicObject (increaseQuantity2)"

// Bind values to the variables in the locators of "AI-Generated/Staging/Dynamic Objects/Page_product/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Staging/Dynamic Objects/Page_product/button_dynamicObject', ['button_dynamicObject_ButtonTitle_1': button_dynamicObject_ButtonTitle, 'button_dynamicObject_css_value_1': button_dynamicObject_css_value]))

"Step 3: Click on button buy -> Navigate to page '/cart'"

// Bind values to the variables in the locators of "AI-Generated/Staging/Dynamic Objects/Page_product/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Staging/Dynamic Objects/Page_product/button_dynamicObject', ['button_dynamicObject_ButtonTitle_1': button_dynamicObject_ButtonTitle_1, 'button_dynamicObject_css_value_1': button_dynamicObject_css_value_1]))

"Step 4: Click on button dynamicObject (increaseQuantity)"

// Bind values to the variables in the locators of "AI-Generated/Staging/Dynamic Objects/Page_cart/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Staging/Dynamic Objects/Page_cart/button_dynamicObject', ['button_dynamicObject_ButtonTitle_2': button_dynamicObject_ButtonTitle_2, 'button_dynamicObject_css_value_2': button_dynamicObject_css_value_2]))

"Step 5: Click on button dynamicObject (decreaseQuantity)"

// Bind values to the variables in the locators of "AI-Generated/Staging/Dynamic Objects/Page_cart/button_dynamicObject"
TrueTestScripts.click(findTestObject('AI-Generated/Staging/Dynamic Objects/Page_cart/button_dynamicObject', ['button_dynamicObject_ButtonTitle_2': button_dynamicObject_ButtonTitle_3, 'button_dynamicObject_css_value_2': button_dynamicObject_css_value_3]))

"Step 6: Click on button proceedToCheckout -> Navigate to page '/checkout/info'"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_cart/button_proceedToCheckout'))

"Step 7: Click on input email"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_info/input_email'))

"Step 8: Enter input value in input email"

TrueTestScripts.setText(findTestObject('AI-Generated/Staging/Page_checkout_info/input_email'), input_email)

"Step 9: Click on button continueToShipping -> Navigate to page '/checkout/shipping-address'"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_info/button_continueToShipping'))

"Step 10: Click on input firstName"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_firstName'))

"Step 11: Enter input value in input firstName"

TrueTestScripts.setText(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_firstName'), input_firstName)

"Step 12: Click on input lastName"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_lastName'))

"Step 13: Enter input value in input lastName"

TrueTestScripts.setText(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_lastName'), input_lastName)

"Step 14: Click on input addressLineOne"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_addressLineOne'))

"Step 15: Enter input value in input addressLineOne"

TrueTestScripts.setText(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_addressLineOne'), input_addressLineOne)

"Step 16: Click on input zipCode"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_zipCode'))

"Step 17: Enter input value in input zipCode"

TrueTestScripts.setText(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_zipCode'), input_zipCode)

"Step 18: Click on input city"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_city'))

"Step 19: Enter input value in input city"

TrueTestScripts.setText(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_city'), input_city)

"Step 20: Click on input state"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_state'))

"Step 21: Enter input value in input state"

TrueTestScripts.setText(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_state'), input_state)

"Step 22: Click on input phone"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_phone'))

"Step 23: Enter input value in input phone"

TrueTestScripts.setText(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/input_phone'), input_phone)

"Step 24: Click on button continueToPayment -> Navigate to page '/checkout/payment'"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_shipping_address/button_continueToPayment'))

"Step 25: Click on button completeOrder -> Navigate to page '/thank-you/*'"

TrueTestScripts.click(findTestObject('AI-Generated/Staging/Page_checkout_payment/button_completeOrder'))

"Step 26: Take full page screenshot as checkpoint"

WebUI.takeFullPageScreenshotAsCheckpoint('TC6-Click button Dynamic Object and click button Complete Order_visual_checkpoint')

'Terminate test session: Close browser'

@com.kms.katalon.core.annotation.TearDown
def teardown() {
	WebUI.closeBrowser()
}