package tests;

import core.DriverFactory;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import java.time.Duration;
import config.ConfigReader;

public abstract class BaseTest {

    // Protected WebDriver so it can be accessed by subclasses
    // WebDriver protegido para ser acessado pelas subclasses
    protected WebDriver driver;

    // Base URL loaded from the config.properties file
    // URL base carregada do arquivo config.properties
    protected String baseUrl = ConfigReader.get("base.url");

    // Method that runs before each test (setup)
    // Método que roda antes de cada teste (preparação)
    @Before
    public void setUp() {
        // Gets the timeout value (in seconds) from config.properties
        // Obtém o valor de timeout (em segundos) do config.properties
        int timeout = ConfigReader.getInt("timeout");

        // Initializes the WebDriver using DriverFactory
        // Inicializa o WebDriver usando o DriverFactory
        driver = DriverFactory.getDriver();

        // Maximizes the browser window
        // Maximiza a janela do navegador
        driver.manage().window().maximize();

        // Sets the implicit wait timeout
        // Define o tempo de espera implícito para encontrar elementos
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));

        // Navigates to the base URL
        // Navega até a URL base configurada
        driver.get(baseUrl);
    }

    // Method that runs after each test (cleanup)
//     Método que roda após cada teste (finalização)
    @After
    public void tearDown() {
        // Quits the WebDriver and closes the browser
        // Encerra o WebDriver e fecha o navegador
        DriverFactory.quitDriver();
    }
}
