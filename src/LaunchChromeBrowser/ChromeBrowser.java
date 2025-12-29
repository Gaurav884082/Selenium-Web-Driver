package LaunchChromeBrowser;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\SeleniumCompletePrograms\\LaunchChromeBrowser\\ChromeBrowserJars\\chromedriver.exe");//key value pair
		ChromeDriver driver1 = new ChromeDriver();
		ChromeDriver driver2 = new ChromeDriver();
		ChromeDriver driver3 = new ChromeDriver();
		ChromeDriver driver4 = new ChromeDriver();
		ChromeDriver driver5 = new ChromeDriver();
		driver1.get("https://opensource-demo.orangehrmlive.com/");
		driver2.get("https://demo.opencart.com/");
		driver3.get("http://www.bing.com");
		driver4.get("https://www.freecrm.com/");
		driver5.get(" http://www.echoecho.com/htmlforms10.htm");
	}

}
