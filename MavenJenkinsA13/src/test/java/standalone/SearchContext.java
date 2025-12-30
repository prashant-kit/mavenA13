package standalone;

import java.util.List;

import org.openqa.selenium.WebElement;

public interface SearchContext {
	public WebElement findElement();
	public List<WebElement> findElements();
	
}
