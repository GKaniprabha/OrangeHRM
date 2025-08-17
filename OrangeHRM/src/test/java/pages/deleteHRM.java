package pages;

import org.openqa.selenium.By;

import base.projectSpecificMethod;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class deleteHRM extends projectSpecificMethod{
//	@When("Enter Employee Id")
//	public deleteHRM employeeId() {
//		driver.findElement(By.xpath("(//input[contains(@class,'oxd-input')])[2]")).sendKeys("03892603");
//		return this;
//	}
	
//	@Then("Click Search")
//	public deleteHRM SearchUser() {
//		driver.findElement(By.xpath("(//button[contains(@class,'oxd-button')])[2]")).click();
//		return this;
//	}
	
	@And("click delete")
	public deleteHRM clickdelete() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[contains(@class,'cell-action-space')])[2]")).click();
		System.out.println("User Deleted Successfully");
		return this;
	}
	
//	@And("delete user")
//	public deleteHRM deleteUser() throws InterruptedException {
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//button[contains(@class,'cell-action-space')])[2]")).click();
//		System.out.println("User Deleted Successfully");
//		return this;
//	}
	

}
