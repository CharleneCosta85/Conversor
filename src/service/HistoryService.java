package service;

import model.Conversion;
import java.util.ArrayList;
import java.util.List;

public class HistoryService {

    private final List<Conversion> history = new ArrayList<>();

    public void add(Conversion conversion) {
        history.add(conversion);
    }

    public void show() {

        if (history.isEmpty()) {
            System.out.println("\nNenhuma conversão realizada.");
            return;
        }

        System.out.println("\n===== HISTÓRICO =====");

        for (Conversion c : history) {
            System.out.println(c);
        }
    }
}