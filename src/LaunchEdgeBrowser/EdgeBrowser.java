package LaunchEdgeBrowser;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.edge.driver","C:\\SeleniumCompletePrograms\\LaunchEdgeBrowser\\EdgeDriverJars\\msedgedriver.exe");//key value pair
		EdgeDriver driver1 = new EdgeDriver();
		EdgeDriver driver2 = new EdgeDriver();
		EdgeDriver driver3 = new EdgeDriver();
		EdgeDriver driver4 = new EdgeDriver();
		EdgeDriver driver5 = new EdgeDriver();
		
		driver1.get("https://opensource-demo.orangehrmlive.com/");
		driver2.get("https://demo.opencart.com/");
		driver3.get("http://www.bing.com");
		driver4.get("https://www.freecrm.com/");
		driver5.get(" http://www.echoecho.com/htmlforms10.htm");
	}

}
