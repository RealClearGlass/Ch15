import javafx.application.Application;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import java.util.Calendar;
import java.util.GregorianCalendar;

public abstract class ClockPane extends Pane{
    private int hour;
    private int min;
    private int sec;
    private boolean hourHandVisible = true;
    private boolean minHandVisible = true;
    private boolean secHandVisible = false;

    public void setCurrentTime() {
        Calendar calendar = new GregorianCalendar();
        this.hour = calendar.get(Calendar.HOUR_OF_DAY);
        this.min = calendar.get(Calendar.MINUTE);
        this.sec = calendar.get(Calendar.SECOND);
        paintClock();

    }
    
    public boolean isHourHandVisible() {
        return hourHandVisible;
    }

    public void setHourHandVisible() {
        this.hourHandVisible = hourHandVisible;
        paintClock();
    }

    public boolean isMinHandVisible() {
        return minHandVisible;
    }

    public void setMinHandVisible() {
        this.minHandVisible = minHandVisible;
        paintClock();
    }

    public boolean issecHandVisible() {
        return secHandVisible;
    }

    public void setsecHandVisible() {
        this.secHandVisible = secHandVisible;
        paintClock();
    }

    private void paintClock() {
         double paneWidth = getWidth();
         double paneHeight = getHeight();
         double clockRadius = Math.min(paneWidth, paneHeight) * 0.8 * 0.5;
         double xCenter = paneWidth / 2;
         double yCenter = paneHeight / 2;

         Circle circle = new Circle(xCenter, yCenter, clockRadius);
         circle.setFill(Color.WHITE);
         circle.setStroke(Color.BLACK);

         if (secHandVisible) {
            double secLength = clockRadius * 0.8;
            double secDegrees = sec * (360.0 / 60);
            double sx = paneWidth / 2;
            double sy = paneHeight / 2;
            Line sLine = new Line(xCenter, yCenter, sx, sy);
            sLine.setStroke(Color.RED);
            getChildren().add(sLine);
         }

         if (minHandVisible) {
            double minLength = clockRadius * 0.65;
            double minDegrees = (min + sec / 60) * (360.0 / 60);
            double mx = paneWidth / 2;
            double my = paneHeight / 2;
            Line mLine = new Line(xCenter, yCenter, mx, my);
            mLine.setStroke(Color.PURPLE);
            mLine.setStrokeWidth(2);
            getChildren().add(mLine);
         }

         if (hourHandVisible) {
            double hourLength = clockRadius * 0.5;
            double hourDegrees = (hour % 12 + min / 60 + sec / 3600.0) * (360.0 / 12);
            double hx = paneWidth / 2;
            double  hy = paneHeight / 2; 
            Line hLine = new Line(xCenter, yCenter, hx, hy);
            hLine.setStroke(Color.FORESTGREEN);
            hLine.setStrokeWidth(3);
            getChildren().add(hLine);

         }
    }

}
