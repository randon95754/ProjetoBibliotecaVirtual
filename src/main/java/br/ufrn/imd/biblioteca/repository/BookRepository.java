package br.ufrn.imd.biblioteca.repository;

import br.ufrn.imd.biblioteca.model.Book;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    private final String FILE_PATH = "library_data.json";

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private final Type listType = new TypeToken<List<Book>>() {}.getType();

    public List<Book> loadAll() {

        File file = new File(FILE_PATH);

        if (!file.exists()) {
            System.out.println("Nenhum arquivo encontrado. Criando novo arquivo JSON.");
            saveAll(new ArrayList<>());
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(FILE_PATH)) {

            List<Book> list = gson.fromJson(reader, listType);

            if (list == null) {
                System.out.println("Arquivo JSON vazio.");
                return new ArrayList<>();
            }

            return list;

        } catch (Exception e) {
            System.out.println("Erro ao carregar JSON: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void saveAll(List<Book> books) {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            gson.toJson(books, listType, writer);
            System.out.println("JSON salvo com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro ao salvar JSON!");
            e.printStackTrace();
        }
    }
}
