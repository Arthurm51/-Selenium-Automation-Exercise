package core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import config.ConfigReader;

public class DriverFactory {

    // Static WebDriver instance – reused across the test execution
    // Instância estática do WebDriver – reutilizada durante a execução dos testes
    private static WebDriver driver;

    // Returns the WebDriver instance based on the browser configuration
    // Retorna a instância do WebDriver com base na configuração do navegador
    public static WebDriver getDriver() {
        if (driver == null) {
            // Get the browser from system property or from config file (default is Chrome)
            // Obtém o navegador a partir da propriedade do sistema ou do arquivo config (padrão é Chrome)
            String browser = System.getProperty("browser", ConfigReader.get("browser"));

            switch (browser.toLowerCase()) {
                case "firefox": // Usage: -Dbrowser=firefox
                    // Caso para execução com Firefox
                    WebDriverManager.firefoxdriver().setup(); // Auto-configura o driver do Firefox
                    driver = new FirefoxDriver(); // Instancia o FirefoxDriver
                    break;

                case "chrome-headless": // Usage: -Dbrowser=chrome-headless
                    // Caso para execução em modo headless (sem interface gráfica)
                    WebDriverManager.chromedriver().setup(); // Auto-configura o driver do Chrome
                    ChromeOptions options = new ChromeOptions(); // Define opções para o Chrome
                    options.addArguments("--headless=new"); // Executa o Chrome em modo sem interface
                    options.addArguments("--window-size=1920,1080"); // Define o tamanho da janela
                    driver = new ChromeDriver(options); // Instancia o ChromeDriver com as opções
                    break;

                case "chrome":
                default:
                    // Caso padrão: executa no Chrome com interface gráfica
                    WebDriverManager.chromedriver().setup(); // Auto-configura o driver do Chrome
                    driver = new ChromeDriver(); // Instancia o ChromeDriver padrão
                    break;
            }
        }
        return driver; // Retorna a instância do driver
    }

    // Closes and nullifies the WebDriver instance
    // Encerra e limpa a instância do WebDriver
    public static void quitDriver() {
        if (driver != null) {
            driver.quit(); // Fecha o navegador
            driver = null; // Libera a instância para próxima execução
        }
    }
}
