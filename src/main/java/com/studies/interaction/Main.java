package com.studies.interaction;

import com.studies.logic.*;
import com.studies.save.PersistenceService;
import java.util.List;

public class Main {

    public static void main(String args[]){

        PersistenceService saver = new PersistenceService();

        List<Transaction> initialData = saver.readTransactions();

        FinancialManager manager = new FinancialManager(initialData);
        InterfaceConsole program = new InterfaceConsole(manager);

        program.runProgram();

        saver.saveTransactions(manager.getAllTransactions());
    }

}
