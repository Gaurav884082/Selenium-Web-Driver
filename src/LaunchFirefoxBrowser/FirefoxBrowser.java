package LaunchFirefoxBrowser;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver", "C:\\SeleniumCompletePrograms\\LaunchFirefox\\FirefoxDriverJars\\geckodriver.exe");
		FirefoxDriver driver1=new FirefoxDriver();
		FirefoxDriver driver2=new FirefoxDriver();
		FirefoxDriver driver3=new FirefoxDriver();
		FirefoxDriver driver4=new FirefoxDriver();
		FirefoxDriver driver5=new FirefoxDriver();
		
		driver1.get("https://opensource-demo.orangehrmlive.com/");
		driver2.get("https://demo.opencart.com/");
		driver3.get("http://www.bing.com");
		driver4.get("https://www.freecrm.com/");
		driver5.get(" http://www.echoecho.com/htmlforms10.htm");
	}

}
