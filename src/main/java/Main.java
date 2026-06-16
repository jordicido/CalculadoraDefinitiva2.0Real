import service.CalculadoraService;
import ui.Menu;

/**
 * Clase de entrada del programa
 * @author jordicido
 * @version 0.0.1
 */

public class Main {

    public static void main(String[] args) {
        CalculadoraService calculadoraService = new CalculadoraService();
        Menu menu = new Menu(calculadoraService);
        menu.iniciar();
    }
}
