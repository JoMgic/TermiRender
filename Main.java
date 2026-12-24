
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class Main extends JFrame implements KeyListener {

    private ArrayList<Vektor3f> veclist;

    public Main() {

        // veclist.add(new Vektor3f(10, 10, 25));
        // veclist.add(new Vektor3f(15, 10, 25));
        // veclist.add(new Vektor3f(20, 10, 25));
        // veclist.add(new Vektor3f(25, 10, 25));
        // System.out.println(Console.computeImage(veclist));
        // System.out.println(Console.computeImage(Matrix3x3f.turnY(veclist, -45)));
        veclist = new ArrayList<>();
        Blueprints.addFighter(veclist, false);
        //Blueprints.addChristmasTree(veclist, true);
        System.out.println(Console.computeImage(veclist));
        //System.out.println(veclist.size() + " Anzahl Vektoren");

        //Matrix3x3f.turnY(veclist, -45);
        //System.out.println(Console.computeImage(veclist));
        //System.out.println(veclist.size() + " Anzahl Vektoren");
        setTitle("Keyboard Listener");
        setSize(1, 1);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLocation(0, 0);

        addKeyListener(this);
        setFocusable(true);
        requestFocusInWindow();

        setVisible(true);
    }

    

    @Override
    public void keyPressed(KeyEvent e) {
        //System.out.println("Pressed: " + KeyEvent.getKeyText(e.getKeyCode()));
        System.out.print("\033[H\033[2J");
        System.out.flush();
        switch (KeyEvent.getKeyText(e.getKeyCode())) {
            case "Right":
                Matrix3x3f.turnY(veclist, 5);
                System.out.println(Console.computeImage(veclist));
                break;
            case "Left":
                Matrix3x3f.turnY(veclist, -5);
                System.out.println(Console.computeImage(veclist));
                break;
            case "Up":
                Matrix3x3f.turnX(veclist, 5);
                System.out.println(Console.computeImage(veclist));
                break;
            case "Down":
                Matrix3x3f.turnX(veclist, -5);
                System.out.println(Console.computeImage(veclist));
                break;
            
            default:
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // System.out.println("Released: " + KeyEvent.getKeyText(e.getKeyCode()));
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // System.out.println("Typed: " + e.getKeyChar());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
