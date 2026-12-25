
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main extends JFrame implements KeyListener {

    private final ArrayList<Vektor3f> veclist;

    public Main() {
        veclist = new ArrayList<>();
        ModelLoader.addModel("./models/fighter.csv", false, veclist);
        Console.write(veclist);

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
        System.out.print("\033[H\033[2J");
        System.out.flush();
        switch (KeyEvent.getKeyText(e.getKeyCode())) {
            case "Right":
                Vektor3f.turnY(veclist, 5);
                break;
            case "Left":
                Vektor3f.turnY(veclist, -5);
                break;
            case "Up":
                Vektor3f.turnX(veclist, 5);
                break;
            case "Down":
                Vektor3f.turnX(veclist, -5);
                break;
            default:
                break;
        }
        Console.write(veclist);
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
