package ui;

import shapes.*;
import shapes.Rectangle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class PaintPanel extends JPanel {

    public ArrayList<MyShape> shapesList = new ArrayList<>();

    public MyShape currentPreview;

    // default
    public String currentTool = "LINE";
    public Color currentColor = Color.BLACK;
    public boolean fillOption = false;
    public boolean dottedOption = false;

    private int startX, startY;

    public PaintPanel() {
        setBackground(Color.WHITE);

        MouseAdapter handler = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                startX = e.getX();
                startY = e.getY();


                if (currentTool.equals("FREE")) {
                    FreeHand fh = new FreeHand(currentColor);
                    fh.addPoint(startX, startY);
                    currentPreview = fh;
                    shapesList.add(fh);
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {

                if (!currentTool.equals("FREE") && !currentTool.equals("ERASER")) {
                    saveShape(e.getX(), e.getY());
                }
                currentPreview = null;
                repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {

                updatePreview(e.getX(), e.getY());
                repaint();
            }
        };

        addMouseListener(handler);
        addMouseMotionListener(handler);
    }


    private void updatePreview(int x, int y) {
        switch (currentTool) {
            case "LINE" -> currentPreview = new Line(startX, startY, x, y, currentColor, dottedOption);
            case "RECT" -> currentPreview = new Rectangle(startX, startY, x, y, currentColor, fillOption, dottedOption);
            case "OVAL" -> currentPreview = new Oval(startX, startY, x, y, currentColor, fillOption, dottedOption);
            case "FREE" -> {
                if (currentPreview instanceof FreeHand) {
                    ((FreeHand) currentPreview).addPoint(x, y);
                }
            }
            case "ERASER" -> {
                shapesList.removeIf(s -> s.contains(x, y));
            }
        }
    }


    private void saveShape(int x, int y) {
        switch (currentTool) {
            case "LINE" -> shapesList.add(new Line(startX, startY, x, y, currentColor, dottedOption));
            case "RECT" -> shapesList.add(new Rectangle(startX, startY, x, y, currentColor, fillOption, dottedOption));
            case "OVAL" -> shapesList.add(new Oval(startX, startY, x, y, currentColor, fillOption, dottedOption));
        }
    }


    public void undo() {
        if (!shapesList.isEmpty()) {
            shapesList.remove(shapesList.size() - 1);
            repaint();
        }
    }


    public void clearAll() {
        shapesList.clear();
        repaint();
    }


    public java.awt.image.BufferedImage getImage() {
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(
                getWidth(), getHeight(), java.awt.image.BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = img.createGraphics();


        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, getWidth(), getHeight());

        this.paint(g2);
        g2.dispose();
        return img;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;


        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);


        for (MyShape s : shapesList) {
            s.draw(g2);
        }


        if (currentPreview != null) {
            currentPreview.draw(g2);
        }
    }
}