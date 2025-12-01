import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class TodoController {
    private TodoModel model;
    private TodoView view;

    public TodoController(TodoModel model, TodoView view) {
        this.model = model;
        this.view = view;

        view.addDodajListener(new DodajListener());
        view.addUsunListener(new UsunListener());
        view.addTableChangeListener(this::aktualizujStatus);

        odswiezWidok();
    }

    private void odswiezWidok() {
        List<Zadanie> lista = model.pobierzWszystkie();
        view.ustawZadania(lista);
    }

    private void aktualizujStatus() {
        // sprawdzamy wszystkie zadania i zapisujemy statusy
        List<Zadanie> lista = model.pobierzWszystkie();
        for (Zadanie z : lista) {
            model.zmienStatus(z.getId(), z.isWykonane());
        }
        odswiezWidok();
    }

    class DodajListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String tresc = view.getNoweZadanie();
            if (!tresc.isEmpty()) {
                model.dodajZadanie(tresc);
                odswiezWidok();
            }
        }
    }

    class UsunListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int wiersz = view.getWybranyWiersz();
            if (wiersz != -1) {
                List<Zadanie> lista = model.pobierzWszystkie();
                int id = lista.get(wiersz).getId();
                model.usunZadanie(id);
                odswiezWidok();
            }
        }
    }
}
