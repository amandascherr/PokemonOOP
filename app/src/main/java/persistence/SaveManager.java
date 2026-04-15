package persistence;

import java.io.FileReader;
import java.io.FileWriter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * Classe responsável por gerenciar carregamento e salvamento de estado
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public class SaveManager {

    private static String path = "../saves/state.json";
    private static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Construtor padrão da Classe SaveManager
     */
    public SaveManager() {
    }

    /**
     * Salva o estado atual em um arquivo json
     * 
     * @param data Dados a serem salvos
     */ 
    public static void save(Save data) {
        try (FileWriter writer = new FileWriter(path)) {
            gson.toJson(data, writer);
            System.out.println("O estado atual foi salvo");
        } catch (Exception e) {
            System.out.println("Não foi possível salvar o progresso");
            System.out.println(e);
        }
    }

    /**
     * Carrega um salvamento
     * 
     * @return Dados do último salvamento, ou NULL caso ocorra alguma exceção
     */ 
    public static Save load() {
        try (FileReader reader = new FileReader(path)) {
            return gson.fromJson(reader, Save.class);
        } catch (Exception e) {
            return null;
        }
    }
}