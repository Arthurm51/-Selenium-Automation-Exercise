package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    // A static Properties object to store configuration key-value pairs
    // Objeto Properties estático para armazenar pares chave-valor da configuração
    private static final Properties props = new Properties();

    // Static block executed once when the class is loaded
    // Bloco estático executado uma única vez quando a classe é carregada
    static {
        try {
            // Load the config.properties file from the classpath
            // Carrega o arquivo config.properties do classpath
            InputStream file = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            // If file is not found, throw an exception
            // Se o arquivo não for encontrado, lança uma exceção
            if (file == null) {
                throw new RuntimeException("Arquivo config.properties não encontrado no classpath!");
            }

            // Load the properties into the props object
            // Carrega as propriedades no objeto props
            props.load(file);
        } catch (IOException e) {
            // If an error occurs while loading, throw an exception with the cause
            // Se ocorrer um erro ao carregar, lança uma exceção com a causa
            throw new RuntimeException("Erro ao carregar config.properties", e);
        }
    }

    // Retrieves the value of a property as a String
    // Recupera o valor de uma propriedade como String
    public static String get(String key) {
        return props.getProperty(key);
    }

    // Retrieves the value of a property and converts it to an int
    // Recupera o valor de uma propriedade e converte para inteiro
    public static int getInt(String key) {
        return Integer.parseInt(props.getProperty(key));
    }
}
