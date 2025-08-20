module Startautomation {
    requires org.seleniumhq.selenium.chrome_driver;
    requires org.seleniumhq.selenium.firefox_driver;
    requires org.seleniumhq.selenium.edge_driver;
    requires org.seleniumhq.selenium.api;
    requires org.seleniumhq.selenium.support;
    requires org.testng;
    exports class1 to org.testng;
    requires org.apache.commons.io; // ✅ this is the correct module name
}
