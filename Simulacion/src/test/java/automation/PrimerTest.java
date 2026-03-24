package automation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrimerTest {

    private WebDriver driver;

 
    public void pausa(int segundos) throws InterruptedException {
        Thread.sleep(segundos * 1000);
    }

    @Before
    public void setUp() throws InterruptedException {

        System.setProperty("webdriver.chrome.driver",
                "src/test/resources/Driver/chromedriver.exe");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        pausa(3); // 
    }

    @After
    public void tearDown() throws InterruptedException {

        pausa(8); //
        driver.quit();
    }

    @Test
    public void cp001_loginExitoso() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        pausa(2);

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        pausa(2);

        driver.findElement(By.id("login-button")).click();
        pausa(5); // 

        String titulo = driver.findElement(By.className("title")).getText();
        assertEquals("Products", titulo);
    }

    @Test
    public void cp002_loginFallidoContrasenaIncorrecta() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        pausa(2);

        driver.findElement(By.id("password")).sendKeys("clave_incorrecta");
        pausa(2);

        driver.findElement(By.id("login-button")).click();
        pausa(5); // ver error

        String error = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        assertTrue(error.contains("Username and password"));
    }

    @Test
    public void cp003_agregarProductoAlCarrito() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        pausa(2);

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        pausa(2);

        driver.findElement(By.id("login-button")).click();
        pausa(4);

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        pausa(2);

        int cantidad = driver.findElements(By.className("shopping_cart_badge")).size();
        assertEquals(1, cantidad);

        String carrito = driver.findElement(By.className("shopping_cart_badge")).getText();
        assertEquals("1", carrito);
    }

    @Test
    public void cp004_eliminarProductoDelCarrito() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        pausa(2);

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        pausa(2);

        driver.findElement(By.id("login-button")).click();
        pausa(4);

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        pausa(3);

        driver.findElement(By.id("remove-sauce-labs-backpack")).click();
        pausa(5); 

        boolean badgeExiste = driver.findElements(By.className("shopping_cart_badge")).size() > 0;
        assertTrue(!badgeExiste);
    }

    @Test
    public void cp005_cierreSesionCorrecto() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        pausa(2);

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        pausa(2);

        driver.findElement(By.id("login-button")).click();
        pausa(4);

        driver.findElement(By.id("react-burger-menu-btn")).click();
        pausa(3);

        driver.findElement(By.id("logout_sidebar_link")).click();
        pausa(5); 

        assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
    }

    @Test
    public void cp006_ordenarProductosNombreDescendente() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        pausa(2);

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        pausa(2);

        driver.findElement(By.id("login-button")).click();
        pausa(4);

        driver.findElement(By.className("product_sort_container"))
                .sendKeys("Name (Z to A)");
        pausa(5); 

        assertTrue(driver.getCurrentUrl().contains("inventory"));
    }
}