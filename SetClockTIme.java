import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class SetClockTime extends Application {
    @Override
    public void start(Stage primaryStage) {
        ClockPane clock = new ClockPane();

        TextField tfHour = new TextField();
        tfHour.setPrefColumnCount(2);
        TextField tfMinute = new TextField();
        tfMinute.setPrefColumnCount(2);
        TextField tfSecond = new TextField();
        tfSecond.setPrefColumnCount(2);

        Button btnSetTime = new Button("Set Time");

        HBox hbox = new HBox(10, new Label("Hour:"), tfHour,
                                 new Label("Minute:"), tfMinute,
                                 new Label("Second:"), tfSecond,
                                 btnSetTime);
        hbox.setAlignment(Pos.CENTER);

        btnSetTime.setOnAction(e -> {
            try {
                int hour = Integer.parseInt(tfHour.getText());
                int minute = Integer.parseInt(tfMinute.getText());
                int second = Integer.parseInt(tfSecond.getText());
                clock.setHour(hour);
                clock.setMinute(minute);
                clock.setSecond(second);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter integers.");
            }
        });

        BorderPane pane = new BorderPane();
        pane.setCenter(clock);
        pane.setBottom(hbox);

        Scene scene = new Scene(pane, 400, 400);
        primaryStage.setTitle("Set Clock Time");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
