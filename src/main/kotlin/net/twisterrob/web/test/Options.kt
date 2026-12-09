package net.twisterrob.web.test

object Options {

	val headless: Boolean
		get() = System.getProperty("net.twisterrob.test.selenium.headless", "false").toBooleanStrict()

	val chromeBinary: String?
		get() = System.getProperty("net.twisterrob.test.selenium.chrome.binary")

	val chromeDriverBinary: String?
		get() = System.getProperty("net.twisterrob.test.selenium.chromedriver.binary")
}
