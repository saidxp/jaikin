import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;


public class JaikinPanel extends JPanel {
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    private static final int MAX_STEPS = 7;
    private static final double STEP_DELAY = 0.75;

    private List<Point> points = new ArrayList<>();
    private List<Point> currentPoints = new ArrayList<>();
    private boolean showLines = false;
    private int step = 0;
    private double timer = 0.0;
    private long lastFrameTime = 0;
    private boolean showMessage = false;
    private double messageTimer = 0.0;



    public JaikinPanel() {
      
        setBackground(Color.BLACK);
        setFocusable(true);
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!showLines && e.getButton() == MouseEvent.BUTTON1) {
                    points.add(new Point(e.getX(), e.getY()));
                    repaint();
                }
            }
        });
        
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    System.exit(0);
                } else if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleEnterKey();
                } else if (e.getKeyCode() == KeyEvent.VK_C) {
                    clearAll();
                }
            }
        });
    }



    private void handleEnterKey() {
        if (points.size() > 2) {
            showMessage = false;
            showLines = true;
            step = 0;
            timer = 0.0;
            currentPoints = new ArrayList<>(points);
        } else if (points.size() == 2) {
            showLines = true;
        } else {
            showMessage = true;
            messageTimer = 3.0;
        }
    }



     private void clearAll() {
        points.clear();
        currentPoints.clear();
        showLines = false;
        step = 0;
        timer = 0.0;
        showMessage = false;
    }




    public void update(double deltaTime) {
        if (showLines && points.size() > 2) {
            timer += deltaTime;
            if (timer >= STEP_DELAY && step < MAX_STEPS) {
                currentPoints = ChaikinAlgorithm.apply(currentPoints);
                step++;
                timer = 0.0;
            }

            if (step >= MAX_STEPS) {
                step = 0;
                currentPoints = new ArrayList<>(points);
                timer = 0.0;
            }
        }

        if (showMessage) {
            messageTimer -= deltaTime;
            if (messageTimer <= 0.0) {
                showMessage = false;
            }
        }
    }



    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawInstructions(g2d);
        drawControlPoints(g2d);
        drawLines(g2d);
        drawMessage(g2d);
    }




    private void drawInstructions(Graphics2D g2d) {
        g2d.setColor(Color.GREEN);
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.drawString("> Mouse-Left-Button: Click to place points", 20, 20);
        g2d.drawString("> Enter: Press Enter to start (need at least 2 points)", 20, 40);
        g2d.drawString("> C: Clear all points", 20, 60);
        g2d.drawString("> Esc: Exit the program", 20, 80);
    }




    private void drawControlPoints(Graphics2D g2d) {
        for (Point p : points) {
            g2d.setColor(Color.GRAY);
            g2d.fillOval((int)(p.x - 4), (int)(p.y - 4), 8, 8);
            g2d.setColor(Color.BLACK);
            g2d.fillOval((int)(p.x - 2), (int)(p.y - 2), 4, 4);
        }
    }




    private void drawLines(Graphics2D g2d) {
        if (!showLines) return;

        if (points.size() == 2) {
            g2d.setColor(Color.RED);
            g2d.setStroke(new BasicStroke(2.0f));
            g2d.drawLine((int)points.get(0).x, (int)points.get(0).y, 
                       (int)points.get(1).x, (int)points.get(1).y);
        } else if (currentPoints.size() >= 2) {
            g2d.setColor(Color.WHITE);
            g2d.setStroke(new BasicStroke(1.0f));
            for (int i = 0; i < currentPoints.size() - 1; i++) {
                Point p1 = currentPoints.get(i);
                Point p2 = currentPoints.get(i + 1);
                g2d.drawLine((int)p1.x, (int)p1.y, (int)p2.x, (int)p2.y);
            }
        }

        if (points.size() > 2) {
            g2d.setColor(Color.GREEN);
            g2d.setFont(new Font("Arial", Font.PLAIN, 18));
            String info = String.format("Step: %d/%d | Points: %d", 
                                      step + 1, MAX_STEPS, currentPoints.size());
            g2d.drawString(info, WINDOW_WIDTH - 220, WINDOW_HEIGHT - 40);
        }
    }




    private void drawMessage(Graphics2D g2d) {
        if (!showMessage) return;

        g2d.setColor(Color.RED);
        g2d.setFont(new Font("Arial", Font.PLAIN, 16));
        g2d.drawString("Please place at least Two points before starting the animation !!", 
                     20, WINDOW_HEIGHT - 65);
        
        g2d.setColor(Color.ORANGE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 13));
        g2d.drawString("Info: Two points will display a straight line.", 
                     20, WINDOW_HEIGHT - 45);
    }



     
     public void setLastFrameTime(long time) {
        this.lastFrameTime = time;
    }



    public long getLastFrameTime() {
        return lastFrameTime;
    }
}