package pages;

import org.openqa.selenium.By;

import base.projectSpecificMethod;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class editHRM extends projectSpecificMethod{
	
	@When("Enter Employee Id")
	public editHRM empId() {
		driver.findElement(By.xpath("(//input[contains(@class,'oxd-input')])[2]")).sendKeys("03872601");
		return this;
	}
	
	@Then("Click Search")
	public editHRM clickSearch() {
		driver.findElement(By.xpath("(//button[contains(@class,'oxd-button')])[2]")).click();
		return this;
	}
	
	@And("click edit")
	public editHRM clickEdit() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[contains(@class,'cell-action-space')])[1]")).click();
		return this;
	}
	
	@Then("Edit fName")
	public editHRM editFname() throws InterruptedException {
		driver.findElement(By.name("lastName")).sendKeys("ZA");
		Thread.sleep(1000);
		return this;
	}
	
	@When("Save Edit entry")
	public editHRM saveEntry() {
		driver.findElement(By.xpath("(//button[contains(@class,'oxd-button')])[2]")).click();
		System.out.println("Profile Edited Successfully");
		return this;
	}

}
