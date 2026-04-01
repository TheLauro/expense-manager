package com.studies.save;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import com.google.gson.*;
import com.studies.logic.*;
import java.time.LocalDate;
import java.util.ArrayList;
import com.google.gson.typeadapters.RuntimeTypeAdapterFactory;

public class PersistenceService {

    private static final String FILE_PATH = "data/transactions.json";
    private final Type typeOfList = new TypeToken<List<Transaction>>() {
    }.getType();
    private final Gson gson;

    public PersistenceService() {

        RuntimeTypeAdapterFactory<Transaction> adapterFactory = RuntimeTypeAdapterFactory.of(Transaction.class, "type")
                .registerSubtype(Expense.class, "EXPENSE")
                .registerSubtype(Income.class, "INCOME");

        this.gson = new GsonBuilder()
                .registerTypeAdapterFactory(adapterFactory)
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .setPrettyPrinting()
                .create();
    }

    private void createDirectory(){

        File dir = new File("data");

        if(!dir.exists()){
            
            dir.mkdirs();
        }
    }

    public void saveTransactions(List<Transaction> transactions) {

        try (FileWriter writer = new FileWriter(FILE_PATH)) {

            gson.toJson(transactions, typeOfList, writer);

        } catch (IOException e) {

            e.printStackTrace();
        }
        ;

    }

    public List<Transaction> readTransactions() {

        try (FileReader reader = new FileReader(FILE_PATH)) {

            List<Transaction> transactions = gson.fromJson(reader, typeOfList);

            if (transactions == null) {
                return new ArrayList<>();
            }

            return transactions;

        } catch(FileNotFoundException e){

            createDirectory();
            return new ArrayList<>();

        } catch (IOException e) {

            e.printStackTrace();
            return new ArrayList<>();
        }
    }

}
