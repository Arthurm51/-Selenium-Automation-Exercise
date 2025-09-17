package utils;


import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

import pages.BasePage;

public class GeneralUtils extends BasePage {


    public GeneralUtils(WebDriver driver) {
        super(driver);
    }

    public static void silentSleep(long milissegundos) {
        try {
            Thread.sleep(milissegundos); // Pause execution
            // Pausa a execução
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Good practice: restore interrupted status
            // Boa prática: restaura o estado de interrupção da thread
            // Or suppress the error silently:
            // Ou suprimir silenciosamente: // e.printStackTrace();
        }
    }

    public Alert getAlertBox(){
        return driver.switchTo().alert();
    }





}
