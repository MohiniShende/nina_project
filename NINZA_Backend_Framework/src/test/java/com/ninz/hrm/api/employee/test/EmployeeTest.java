package com.ninz.hrm.api.employee.test;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.ninja.hrm.api.pojoclass.EmployeePojo;
import com.ninja.hrm.api.pojoclass.ProjectPojo;
import com.ninja.hrm.constant.endpoints.IEndPoint;
import com.ninza.hrm.api.baseClass.BaseApiClass;
import com.ninza.hrm.api.genericutility.DataBaseUtility;
import com.ninza.hrm.api.genericutility.JavaUtility;
import com.ninza.hrm.api.genericutility.fileUtility;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class EmployeeTest  extends BaseApiClass{
	
	@Test
	public void addEmploye() throws Throwable {


		// create an object to pojo class
	  /*  Random random = new Random();
	  int ranNum= random.nextInt(5000);
	  */
	  String  projectName= "Airtel_"+jlib.getRandomNumber();
	  String userName ="user_"+jlib.getRandomNumber();
	  String BASEURI=flib.getDataFromPropertiesFile("BASEUri");
		
	  
	  // API request 1---> add a project in inside the server
		ProjectPojo pobj = new ProjectPojo(projectName, "Created", "Deepak", 0);
		given()
		//.contentType(ContentType.JSON)
		.spec(specReqObj)
		.body(pobj)// convert java into jSON file before sending the request , rest assured will take of  serialization because of JACKSON
		.when()
	   //.post(BASEURI+IEndPoint.ADD_Emp);
		.post(IEndPoint.ADD_Emp)
		 .then()
		 .spec(responsespecObj)
		  .log().all();
		
		
		//API request2 ----> add employee to same project
		
		EmployeePojo empojo= new EmployeePojo("Architect", "24/04/1983", "deepak@gmail.com", "Deepak", 18, "8080926451", "projectName", "ROLE_EMPLOYEE",userName);
		
		given()
		.spec(specReqObj)
		//.contentType(ContentType.JSON)
		.body(empojo)
		.when()
		//.post(BASEURI+IEndPoint.ADD_Emp)
		.post(IEndPoint.ADD_Emp)
		.then()
		.assertThat().statusCode(201)
		//.assertThat().contentType(ContentType.JSON)
		.spec(responsespecObj)
		.and()
		.and()
		.time(Matchers.lessThan(3000L))
		.log()
		.all();
		
		
		//verify employee name in Database
	/*	boolean flag= false;
		Driver driverRef= new Driver();
	  DriverManager.registerDriver(driverRef);
		Connection con= DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninja_hrm","root@%","root");
		ResultSet result=con.createStatement().executeQuery("select* from employee");
		while(result.next()) {
			if(result.getString(5).equals(userName)) {
				flag= true;
				break;
				
			}
		}
		con.close();
		*/
		boolean flag=dblib.executeQueryVerifyAndGetData("select * from project", 5,userName);
		Assert.assertTrue(flag,"employee in DB is not verified");
		Assert.assertTrue(flag,"project in DB is not verified");
}
	@Test
	public void addEmployeewithoutEmail() throws Throwable {


		// create an object to pojo class
	    Random random = new Random();
	  int ranNum= random.nextInt(5000);
	  String  projectName= "Airtel_"+ranNum;
	  String userName ="user_"+random;
	  
		
	  
	  // API request 1---> add a project in inside the server
	  String BASEURI=flib.getDataFromPropertiesFile("BASEUri");
		ProjectPojo pobj = new ProjectPojo(projectName, "Created", "Deepak", 0);
		Response resp =given()
		.contentType(ContentType.JSON)
		.body(pobj)// convert java into jSON file before sending the request , rest assured will take of  serialization because of JACKSON
		.when()
	  // .post(BASEURI+"/addProject");
		.post("/addProject");
		resp .then()
	  
	   .log().all();
		
		// add employee without email

		EmployeePojo empojo= new EmployeePojo("Architect", "24/04/1983", "", "user_"+random, 18, "8080926451", "projectName", "ROLE_EMPLOYEE",userName);
		
		given()
		//.contentType(ContentType.JSON)
		.spec(specReqObj)
		.body(empojo)
		.when()
		.post("/employees")
		.then()
		.assertThat().statusCode(201)
		//.assertThat().contentType(ContentType.JSON)
		.spec(responsespecObj)
		.and()
		.log()
		.all();

		
		

		

	}
	 

}
