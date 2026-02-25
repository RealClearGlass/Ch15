import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.awt.geom.Path2D;
import javafx.animation.*;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

public abstract class RectanglePentagonAnimation extends JPanel implements ActionListener, MouseListener{
   private final int Frame_Width = 600;
   private final int Frame_Height = 600;
   private final int Pentagon_Size = 200;
   private final int Rectangle_Size = 30;

   private Timer timer;
   private boolean IsPaused = false;
   private int currentPointIndex = 0;
   private float opacity = 1.0f;
   private float opacityChangeRate = -0.2f;

   private Point[] pentagonPoints;

   public void PentagonAnimation() {
      setPreferredSize(new Dimension(Frame_Width, Frame_Height));
      setBackground(Color.WHITE);
      addMouseListener(this);
      calculatePentagonVertices();

      timer = new Timer(30, this);
      timer.start();
   }

   private void calculatePentagonVertices() {
      pentagonPoints = new Point[5];
      int centerX = Frame_Width / 2;
      int centerY = Frame_Height / 2;
      double angle = Math.toRadians(-18);

      for(int i = 0; i < 5; i++) {
         int x = (int) (centerX + Pentagon_Size * Math.cos(angle));
         int y = (int) (centerY + Pentagon_Size * Math.sin(angle));
         pentagonPoints[i] = new Point(x, y);
         angle += Math.toRadians(72);
      }
   }

   protected void PaintComponent(Graphics g) {
      super.paintComponent(g);
      Graphics2D g2d = (Graphics2D) g;
      
      g2d.setColor(Color.BLACK);
      Path2D pentagonPath2d = new Path2D.Double();
      pentagonPath2d.moveTo(pentagonPoints[0].x, pentagonPoints[0].y);
      for (int i = 1; i < 5; i++) {
         pentagonPath2d.lineTo(pentagonPoints[i].x, pentagonPoints[i].y);  
      }
      pentagonPath2d.closePath();
      g2d.draw(pentagonPath2d);

      Point currentPoint = pentagonPoints[currentPointIndex];

      AlphaComposite alphaComposite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacity);
      g2d.setComposite(alphaComposite);

      g2d.setColor(Color.RED);

      g2d.fillRect(currentPointIndex, currentPoint.y - Rectangle_Size / 2, WIDTH, HEIGHT);

      g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));

   }

   public void actionProformed(ActionEvent e) {
      if (!IsPaused) {
         currentPointIndex = (currentPointIndex + 1) % 5;

         opacity += opacityChangeRate;
         if (opacity <= 0f || opacity >= 1f) {
            opacityChangeRate *= -1;
         }
         
         repaint();
      }
   }

   public void mouseClicked(MouseEvent e) {
      if (SwingUtilities.isLeftMouseButton(e)) {
         if (IsPaused) {
            timer.start();
            IsPaused = false;
            System.out.println("Animation Continued.");
         }
      } else if (SwingUtilities.isRightMouseButton(e)) {
         if (IsPaused) {
            timer.stop();
            IsPaused = true;
            System.out.println("Animation Paused.");
         }
      }
   }


   public static void main(String[] args) {
      JFrame frame = new JFrame("Rectangle Animation.");
      RectanglePentagonAnimation animation = new RectanglePentagonAnimation() {

   @Override
   public void actionPerformed(ActionEvent e) {
           
         }

   @Override
   public void mousePressed(MouseEvent e) {
            
         }

   @Override
   public void mouseEntered(MouseEvent e) {
            
         }

   @Override
   public void mouseExited(MouseEvent e) {
           
         }

   @Override
   public void mouseReleased(MouseEvent e) {
   
         } 
   };

   frame.add(animation);
   frame.pack();
   frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   frame.setLocationRelativeTo(null);
   frame.setVisible(true);

   }  
         
}