import service.CalculadoraService;
import ui.Menu;


public class Main {

    public static void main(String[] args) {
        CalculadoraService calculadoraService = new CalculadoraService();
        Menu menu = new Menu(calculadoraService);
        menu.iniciar();
    }
}
