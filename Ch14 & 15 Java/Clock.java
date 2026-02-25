import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class Clock {
    public void start(Stage primaryStage) {
        ClockPane clockPane = new ClockPane() {

        };

        Scene scene = new Scene(clockPane, 250, 250);
        primaryStage.setTitle("Clock hour and minute: ");
        primaryStage.setScene(scene);
        primaryStage.show();

    }

    public static void main(String[] args) {
        
    }


}
