package standalone;

import java.util.List;

import org.openqa.selenium.WebElement;

public class RemoteWebDriver implements SearchContext{

	@Override
	public WebElement findElement() {
		System.out.println("this is just a practice");
		return null;
	}

	@Override
	public List<WebElement> findElements() {
		System.out.println("this is just a practice");
		return null;
	}

}
