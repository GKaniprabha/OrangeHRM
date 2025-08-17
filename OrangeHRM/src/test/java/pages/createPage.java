package pages;

import org.openqa.selenium.By;

import base.projectSpecificMethod;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class createPage extends projectSpecificMethod{
	
	@Given("Click the PIM Module")
	public createPage clickPim() {
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		return this;
	}
	
	@And("Click Add to create")
	public createPage clickAdd() {
		driver.findElement(By.xpath("(//button[contains(@class,'oxd-button')])[3]")).click();
		return this;
	}
	
	@Then("Enter Employee FName {string}")
	public createPage enterFName(String EmpName) {
		driver.findElement(By.name("firstName")).sendKeys(EmpName);
		return this;
	}
	
	@And("Enter Employee LName {string}")
	public createPage enterLName(String LName) {
		driver.findElement(By.name("lastName")).sendKeys(LName);
		return this;
	}
	
	@And("Enter Employee Id {string}")
	public createPage enterEmpId(String EmpId) {
		driver.findElement(By.xpath("(//input[contains(@class,'oxd-input')])[5]")).sendKeys(EmpId);
		return this;
	}
	
	@When("Click save")
	public createPage saveEntry() {
		driver.findElement(By.xpath("(//button[contains(@class,'oxd-button')])[2]")).click();
		return this;
	}
	
//	@And("Submit personalDetail")
//	public createPage savePD() {
//		driver.findElement(By.xpath("(//button[contains(@class,'oxd-button')])[1]")).click();
//		return this;
//	}
	
	@Then("Verify Employee Created")
	public createPage verify() {
		String Name = driver.findElement(By.xpath("(//div[contains(@class,'employee-name')])/h6")).getText();
		System.out.println("Employee Created Successfully: "+ Name);
		return this;
	}

}





