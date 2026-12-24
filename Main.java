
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

    public static void addFighter(ArrayList<Vektor3f> veclist, boolean clear) {
        if(clear) veclist = new ArrayList<>();
// Rumpf
        veclist.add(new Vektor3f(50, 5, 30));
        veclist.add(new Vektor3f(50, 10, 30));
        veclist.add(new Vektor3f(50, 15, 30));
        veclist.add(new Vektor3f(50, 20, 30));
        veclist.add(new Vektor3f(50, 25, 30));
        veclist.add(new Vektor3f(50, 30, 30));

// Spitze
        veclist.add(new Vektor3f(50, 2, 30));

// Linker Flügel
        veclist.add(new Vektor3f(45, 15, 25));
        veclist.add(new Vektor3f(40, 20, 25));
        veclist.add(new Vektor3f(35, 25, 25));
        veclist.add(new Vektor3f(45, 20, 30));
        veclist.add(new Vektor3f(40, 25, 30));
        veclist.add(new Vektor3f(35, 30, 30));

// Rechter Flügel
        veclist.add(new Vektor3f(55, 15, 25));
        veclist.add(new Vektor3f(60, 20, 25));
        veclist.add(new Vektor3f(65, 25, 25));
        veclist.add(new Vektor3f(55, 20, 30));
        veclist.add(new Vektor3f(60, 25, 30));
        veclist.add(new Vektor3f(65, 30, 30));

// Triebwerkeelse
        veclist.add(new Vektor3f(47, 32, 30));
        veclist.add(new Vektor3f(50, 34, 30));
        veclist.add(new Vektor3f(53, 32, 30));

        // Rumpf – mittlere Linie
        veclist.add(new Vektor3f(50, 5, 30));
        veclist.add(new Vektor3f(50, 10, 30));
        veclist.add(new Vektor3f(50, 15, 30));
        veclist.add(new Vektor3f(50, 20, 30));
        veclist.add(new Vektor3f(50, 25, 30));
        veclist.add(new Vektor3f(50, 30, 30));

// Rumpf – Breite
        veclist.add(new Vektor3f(48, 7, 30));
        veclist.add(new Vektor3f(52, 7, 30));
        veclist.add(new Vektor3f(47, 12, 30));
        veclist.add(new Vektor3f(53, 12, 30));
        veclist.add(new Vektor3f(47, 17, 30));
        veclist.add(new Vektor3f(53, 17, 30));
        veclist.add(new Vektor3f(47, 22, 30));
        veclist.add(new Vektor3f(53, 22, 30));
        veclist.add(new Vektor3f(48, 27, 30));
        veclist.add(new Vektor3f(52, 27, 30));

// Spitze
        veclist.add(new Vektor3f(50, 2, 30));
        veclist.add(new Vektor3f(49, 4, 30));
        veclist.add(new Vektor3f(51, 4, 30));

// Cockpit
        veclist.add(new Vektor3f(49, 10, 27));
        veclist.add(new Vektor3f(50, 8, 25));
        veclist.add(new Vektor3f(51, 10, 27));
        veclist.add(new Vektor3f(49, 13, 27));
        veclist.add(new Vektor3f(50, 14, 25));
        veclist.add(new Vektor3f(51, 13, 27));

// Linker Flügel
        veclist.add(new Vektor3f(45, 15, 25));
        veclist.add(new Vektor3f(40, 20, 25));
        veclist.add(new Vektor3f(35, 25, 25));
        veclist.add(new Vektor3f(45, 20, 30));
        veclist.add(new Vektor3f(40, 25, 30));
        veclist.add(new Vektor3f(35, 30, 30));

// Linker Flügel – zusätzliche Punkte
        veclist.add(new Vektor3f(43, 17, 27));
        veclist.add(new Vektor3f(41, 19, 27));
        veclist.add(new Vektor3f(39, 21, 27));
        veclist.add(new Vektor3f(37, 23, 27));
        veclist.add(new Vektor3f(33, 27, 27));
        veclist.add(new Vektor3f(38, 27, 30));
        veclist.add(new Vektor3f(42, 22, 30));
        veclist.add(new Vektor3f(46, 18, 30));

// Rechter Flügel
        veclist.add(new Vektor3f(55, 15, 25));
        veclist.add(new Vektor3f(60, 20, 25));
        veclist.add(new Vektor3f(65, 25, 25));
        veclist.add(new Vektor3f(55, 20, 30));
        veclist.add(new Vektor3f(60, 25, 30));
        veclist.add(new Vektor3f(65, 30, 30));

// Rechter Flügel – zusätzliche Punkte
        veclist.add(new Vektor3f(57, 17, 27));
        veclist.add(new Vektor3f(59, 19, 27));
        veclist.add(new Vektor3f(61, 21, 27));
        veclist.add(new Vektor3f(63, 23, 27));
        veclist.add(new Vektor3f(67, 27, 27));
        veclist.add(new Vektor3f(62, 27, 30));
        veclist.add(new Vektor3f(58, 22, 30));
        veclist.add(new Vektor3f(54, 18, 30));

// Heck
        veclist.add(new Vektor3f(46, 28, 30));
        veclist.add(new Vektor3f(54, 28, 30));
        veclist.add(new Vektor3f(45, 30, 30));
        veclist.add(new Vektor3f(55, 30, 30));

// Triebwerke
        veclist.add(new Vektor3f(47, 32, 30));
        veclist.add(new Vektor3f(50, 34, 30));
        veclist.add(new Vektor3f(53, 32, 30));
        veclist.add(new Vektor3f(47, 34, 28));
        veclist.add(new Vektor3f(50, 36, 28));
        veclist.add(new Vektor3f(53, 34, 28));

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
