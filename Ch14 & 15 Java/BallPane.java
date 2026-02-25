import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;

public class BallPane extends Pane{
    private final Circle circle = new Circle(20,20,20);
    private static final double MOVE_AMOUNT = 20;

    public BallPane() {
        circle.setFill(Color.BLUE);
        getChildren().add(circle);
        this.setFocusTraversable(true);
    }

    public void moveLeft() {
        if (circle.getCenterX() > circle.getRadius() + MOVE_AMOUNT) {
            circle.setCenterX(circle.getCenterX() - MOVE_AMOUNT);
        } else {
            circle.setCenterX((circle.getRadius()));
        }
    }

    public void moveRight() {
        if (circle.getCenterX() < getWidth() - circle.getRadius() - MOVE_AMOUNT) {
            circle.setCenterX(circle.getCenterX() - MOVE_AMOUNT);
        } else {
            circle.setCenterX(getWidth() - circle.getRadius());
        }
    }

    public void moveDown() {
        if (circle.getCenterY() > getHeight() - circle.getRadius() - MOVE_AMOUNT) {
            circle.setCenterY(circle.getCenterY() + MOVE_AMOUNT);
        } else {
            circle.setCenterY(getHeight() - circle.getRadius());
        }
    }

    public void moveUp() {
        if (circle.getCenterY() > circle.getRadius() + MOVE_AMOUNT) {
            circle.setCenterY(circle.getCenterY() - MOVE_AMOUNT);
        } else {
            circle.setCenterY(circle.getRadius());
        }
    }



}
