import controller.AppController;
import model.EmployeeModel;
import view.ConsoleView;

public class App {
    public static void main(String[] args) {
        EmployeeModel model = new EmployeeModel();
        ConsoleView view = new ConsoleView();
        AppController controller = new AppController(model, view);
        controller.run();
    }
}