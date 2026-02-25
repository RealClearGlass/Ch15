import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public abstract class BallProgram extends Application {
    
    public void start(Stage primaryStage) {
        BallPane ballpane = new BallPane();

        Button Leftb = new Button("Left");
        Button Rightb = new Button("Right");
        Button Upb = new Button("Up");
        Button Downb = new Button("Down");

        HBox hbox = new HBox(10);
        hbox.getChildren().addAll(Leftb, Rightb, Upb, Downb);
        hbox.setAlignment(Pos.CENTER);

        BorderPane borderPane = new BorderPane();
        borderPane.setCenter(ballpane);
        borderPane.setBottom(hbox);
        BorderPane.setAlignment(ballpane, Pos.CENTER);

        Leftb.setOnAction(e -> ballpane.moveLeft());
        Rightb.setOnAction(e -> ballpane.moveRight());
        Upb.setOnAction(e -> ballpane.moveUp());
        Downb.setOnAction(e -> ballpane.moveDown());

        Scene scene = new Scene(borderPane, 400, 300);
        primaryStage.setTitle("Move the ball!");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
