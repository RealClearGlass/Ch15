import java.awt.*;
import java.awt.geom.GeneralPath;
import javax.swing.*;

public class StopSign extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            int width = getWidth();
            int height = getHeight();
            int centerx = width / 2;
            int centery = height / 2;
            int radius = Math.min(width,height) / 3;

            g2d.setColor(Color.RED);
            GeneralPath octagon = new GeneralPath();
            octagon.moveTo(centerx, centery - radius);

            for (int i = 1; i <=8; i++) {
                double angle = Math.PI / 4 * i;
                octagon.lineTo(centerx + radius * Math.sin(angle), centery - radius * Math.cos(angle));

            }
            octagon.closePath();
            g2d.fill(octagon);

            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font ("SansSerif", Font.BOLD, radius / 2));
            FontMetrics fm = g2d.getFontMetrics();
            String text = "STOP";
            int textWidth = fm.stringWidth(text);
            int textHeight = fm.getAscent();

            int textX = centerx - textWidth / 2;
            int textY = centery + textHeight /2 - fm.getDescent();

            g2d.drawString(text, textX, textY);
    }
        public static void main(String[] args) {
            JFrame frame = new JFrame("Stop Sign");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 400);
            frame.add(new StopSign());
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }

}
