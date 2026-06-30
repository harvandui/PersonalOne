import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class HomeTest {

    Properties properties = new Properties();
    WebDriver driver;
    String url;
    WebElement linkLogin;
    WebElement btnLogin;
    WebElement txtEmail;
    WebElement txtPassword;
    By locatorLogin = By.xpath("//a[@href='javascript:ShowLogin();']");
    By locatorBtnLogin = By.xpath("//input[@name='ctl00$MainContent$LoginControl1$ButtonLogin']");
    By locatorEmail = By.xpath("//input[@name='ctl00$MainContent$LoginControl1$TextBoxEmail']");
    String email;
    By locatorPassword = By.xpath("//input[@name='ctl00$MainContent$LoginControl1$TextBoxPassword']");
    String password;

    @BeforeMethod
    public void setup() throws IOException {
        properties.load(new FileInputStream("src/test/java/resources/config.properties"));
        url = properties.getProperty("url");
        email = properties.getProperty("email");
        password = properties.getProperty("password");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void ingresarATodoly(){
        //navegar a la página
        driver.get(url);

        //Ir al pop up del login
        linkLogin = driver.findElement(locatorLogin);
        linkLogin.click();

        //Ingresar los datos
        txtEmail = driver.findElement(locatorEmail);
        txtEmail.clear();
        txtEmail.sendKeys(email);
        txtPassword = driver.findElement(locatorPassword);
        txtPassword.clear();
        txtPassword.sendKeys(password);

        //Click en ingresar
        btnLogin = driver.findElement(locatorBtnLogin);
        btnLogin.click();
    }

    /*
    @AfterMethod
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }*/


}
