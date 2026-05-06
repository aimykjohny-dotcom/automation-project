package pkg1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class test1 {
	
		WebDriver driver;//instant variable
		By lynk1=By.xpath("//*[@id=\"HeaderMenu-home\"]/span");
		By link2=By.xpath("//*[@id=\"HeaderMenu-products\"]/span");

		
		public test1(WebDriver driver)
		{
			this.driver=driver;
		}
		public void Home() throws InterruptedException
		{
			driver.manage().window().maximize();
			
			
JavascriptExecutor js=(JavascriptExecutor)driver;
js.executeScript("window.scrollBy(0,500)", "");
Thread.sleep(30000);
driver.findElement(By.xpath("//*[@id=\"Slide-template--18107231174874__d2df66fb-c656-487a-9b15-2bb6fc3935a1-1\"]/div/div/div[2]/div/h3/a")).click();

driver.findElement(By.xpath("//*[@id=\"CardLink-template--18107230879962__product-grid-9218502426842\"]")).click();
driver.findElement(By.xpath("//*[@id=\"variant-selects-template--18107231338714__main\"]/fieldset/label[4]")).click();
driver.findElement(By.xpath("//*[@id=\"Quantity-Form-template--18107231338714__main\"]/div[1]/quantity-input/button[2]")).click();
driver.findElement(By.xpath("//*[@id=\"ProductSubmitButton-template--18107231338714__main\"]")).submit();
driver.navigate().back();
driver.navigate().back();
//
driver.findElement(By.xpath("//*[@id=\"Slide-template--18107231174874__d2df66fb-c656-487a-9b15-2bb6fc3935a1-2\"]/div/div/div[2]/div/h3/a")).click();
driver.findElement(By.xpath("//*[@id=\"CardLink-template--18107230879962__product-grid-8779644731610\"]")).click();
driver.findElement(By.xpath("//*[@id=\"variant-selects-template--18107231338714__main\"]/fieldset/label[5]")).click();
driver.findElement(By.xpath("//*[@id=\"Quantity-Form-template--18107231338714__main\"]/div[1]/quantity-input/button[2]")).click();
driver.findElement(By.xpath("//*[@id=\"ProductSubmitButton-template--18107231338714__main\"]")).submit();
driver.navigate().back();
driver.navigate().back();

driver.findElement(By.xpath("//*[@id=\"Slide-template--18107231174874__d2df66fb-c656-487a-9b15-2bb6fc3935a1-3\"]/div/div/div[2]/div/h3/a")).click();
driver.findElement(By.xpath("//*[@id=\"CardLink-template--18107230879962__product-grid-9207457972442\"]")).click();
driver.findElement(By.xpath("//*[@id=\"variant-selects-template--18107231338714__main\"]/fieldset[1]/label[2]")).click();
driver.findElement(By.xpath("//*[@id=\"Quantity-Form-template--18107231338714__main\"]/div[1]/quantity-input/button[2]")).click();
driver.findElement(By.xpath("//*[@id=\"ProductSubmitButton-template--18107231338714__main\"]")).submit();
driver.navigate().back();
driver.navigate().back();

driver.findElement(By.xpath("//*[@id=\"Slide-template--18107231174874__d2df66fb-c656-487a-9b15-2bb6fc3935a1-4\"]/div/div/div[2]/div/h3/a")).click();
driver.findElement(By.xpath("//*[@id=\"CardLink-template--18107230879962__product-grid-9203088261338\"]")).click();
driver.findElement(By.xpath("//*[@id=\"variant-selects-template--18107231338714__main\"]/fieldset/label[3]")).click();
driver.findElement(By.xpath("//*[@id=\"Quantity-Form-template--18107231338714__main\"]/div[1]/quantity-input/button[2]")).click();
driver.findElement(By.xpath("//*[@id=\"ProductSubmitButton-template--18107231338714__main\"]")).submit();
driver.navigate().back();
driver.navigate().back();

js.executeScript("window.scrollBy(0,500)", "");
driver.findElement(By.xpath("//*[@id=\"Slide-template--18107231174874__d2df66fb-c656-487a-9b15-2bb6fc3935a1-5\"]/div/div/div[2]/div/h3/a")).click();
driver.findElement(By.xpath("//*[@id=\"CardLink-template--18107230879962__product-grid-9194229760218\"]")).click();
driver.findElement(By.xpath("//*[@id=\"variant-selects-template--18107231338714__main\"]/fieldset/label[5]")).click();
driver.findElement(By.xpath("//*[@id=\"Quantity-Form-template--18107231338714__main\"]/div[1]/quantity-input/button[2]")).click();
driver.findElement(By.xpath("//*[@id=\"ProductSubmitButton-template--18107231338714__main\"]")).submit();
driver.navigate().back();
driver.navigate().back();

driver.findElement(By.xpath("//*[@id=\"Slide-template--18107231174874__d2df66fb-c656-487a-9b15-2bb6fc3935a1-7\"]/div/div/div[2]/div/h3/a")).click();
driver.findElement(By.xpath("//*[@id=\"CardLink-template--18107230879962__product-grid-8967477199066\"]")).click();
driver.findElement(By.xpath("//*[@id=\"variant-selects-template--18107231338714__main\"]/fieldset/label[4]")).click();
driver.findElement(By.xpath("//*[@id=\"Quantity-Form-template--18107231338714__main\"]/div[1]/quantity-input/button[2]")).click();
driver.findElement(By.xpath("//*[@id=\"ProductSubmitButton-template--18107231338714__main\"]")).submit();
driver.navigate().back();
driver.navigate().back();
		
driver.findElement(By.xpath("//*[@id=\"Slide-template--18107231174874__d2df66fb-c656-487a-9b15-2bb6fc3935a1-8\"]/div/div/div[2]/div/h3/a")).click();
driver.findElement(By.xpath("//*[@id=\"CardLink-template--18107230879962__product-grid-9200907845850\"]")).click();
driver.findElement(By.xpath("//*[@id=\"variant-selects-template--18107231338714__main\"]/fieldset/label[4]")).click();
driver.findElement(By.xpath("//*[@id=\"Quantity-Form-template--18107231338714__main\"]/div[1]/quantity-input/button[2]")).click();
driver.findElement(By.xpath("//*[@id=\"ProductSubmitButton-template--18107231338714__main\"]")).submit();
driver.navigate().back();
driver.navigate().back();

js.executeScript("window.scrollBy(0,500)", "");
driver.findElement(By.xpath("//*[@id=\"collection-template--18107231174874__featured_collection\"]/div[2]/a")).click();
driver.navigate().back();

js.executeScript("window.scrollBy(0,500)", "");
driver.findElement(By.xpath("//*[@id=\"collection-template--18107231174874__753466ac-848d-480e-8162-046a16d0db09\"]/div[2]/a")).click();
driver.navigate().back();

js.executeScript("window.scrollBy(0,500)", "");
driver.findElement(By.xpath("//*[@id=\"collection-template--18107231174874__b054ef75-3aa6-436e-a907-107074cfb0aa\"]/div[2]/a")).click();
driver.navigate().back();

js.executeScript("window.scrollBy(0,700)", "");
driver.findElement(By.xpath("//*[@id=\"collection-template--18107231174874__4fc14a43-04dc-48a6-92b6-6438626b9828\"]/div[2]/a")).click();
driver.navigate().back();

js.executeScript("window.scrollBy(0,700)", "");
driver.findElement(By.xpath("//*[@id=\"collection-template--18107231174874__a944da51-4262-4e95-91c6-35ebca386901\"]/div[2]/a")).click();
driver.navigate().back();
		}






































//products 1st
//public void products() throws InterruptedException 

//{
//	driver.manage().window().maximize();
//	Thread.sleep(3000);
//driver.findElement(link2).click();
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9218501673178"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset/label[4]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
//
//2nd
//
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9195748163802"]")).click();

//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset/label[5]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
//
//// 3rd 
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9160924070106"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset/label[4]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
//
//// 4th

//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9207183343834"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset[1]/label[2]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
		
////5th 
//
//jd.executeScript("window.scrollBy(0,600)", "");
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9212667232474"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset/label[5]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
//
////6th 
//
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9146837434586"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset/label[5]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//Thread.sleep(3000);
//driver.navigate().back();
//
////7th
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9207173742810"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset[1]/label[4]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
//
//
////8th
//
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9184754991322"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset/label[5]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
//
////9th
//
//jd.executeScript("window.scrollBy(0,800)", "");
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9200899195098"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset/label[4]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
////10th
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9155096936666"]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();

//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
//
////11th
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9207174660314"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset[1]/label[3]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
////12th
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9155097002202"]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();

//driver.findElement(By.xpath("//*[@id=\"ProductSubmitButton-template--18107231338714__main\"]")).submit();
//driver.navigate().back();
//
//
////13th
//
//jd.executeScript("window.scrollBy(0,800)", "");
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9152745046234"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset/label[3]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
		//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
////14th
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-8831114313946"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset/label[4]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
////15th
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9207175381210"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset[1]/label[2]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
////16th
//driver.findElement(By.xpath("//*[@id="CardLink-template--18107230879962__product-grid-9189534433498"]")).click();
//driver.findElement(By.xpath("//*[@id="variant-selects-template--18107231338714__main"]/fieldset[1]/label[4]")).click();
//driver.findElement(By.xpath("//*[@id="Quantity-Form-template--18107231338714__main"]/div[1]/quantity-input/button[2]")).click();
//driver.findElement(By.xpath("//*[@id="ProductSubmitButton-template--18107231338714__main"]")).submit();
//driver.navigate().back();
//}
//contact module
//public void contact()
//{
//driver.findElement(By.xpath("//*[@id=\"HeaderMenu-contact\"]/span")).click();
//driver.findElement(By.xpath("//*[@id=\"ContactForm-name\"]")).sendKeys("Aimy");
//driver.findElement(By.xpath("//*[@id=\"ContactForm-email\"]")).sendKeys("aimykjony@gmail.com");
//driver.findElement(By.xpath("//*[@id=\"ContactForm-phone\"]")).sendKeys("8921128794");
//driver.findElement(By.xpath("//*[@id=\"ContactForm-body\"]")).sendKeys("dress is super");
//
//driver.findElement(By.xpath("//*[@id=\"ContactForm\"]/div[5]/button")).submit();
////Thread.sleep(5000);
////driver.close();
//
//
////email id
//driver.findElement(By.xpath("//*[@id=\"NewsletterForm--sections--18107227111642__footer\"]")).sendKeys("aimykjohny@gmail.com");
//
////instagram
//driver.findElement(By.xpath("//*[@id=\"shopify-section-sections--18107227111642__footer\"]/footer/div[1]/div/ul/li/a/svg")).click();
//driver.navigate().back();
//
////search
//driver.findElement(By.xpath("//*[@id=\"shopify-section-sections--18107227177178__header\"]/sticky-header/header/div/details-modal/details/summary/span/svg[1]")).sendKeys("kurthi");
//driver.navigate().back();
}
	
