
import java.util.ArrayList;

public class Console {

    public static final int WIDTH = 120;
    public static final int HEIGHT = 35;

    private static char[] alphabet = new char[]{'#', '=', '+', '~', '-', '.'};

    /**
     * # = + ~ - .
     *
     * @param vec
     * @return
     */
    private final static char getValue(Vektor3f vec) {
        int entfernung = (int) vec.getZ();
        //if(entfernung > 50) return '#';
        //if(entfernung > 43) return '%';
        //if(entfernung > 36) return '=';
        //if(entfernung > 29) return '+';
        //if(entfernung > 22) return '~';
        //if(entfernung > 15) return '-';
        //if(entfernung > 8) return '\'';
        //return '.';
        ////return alphabet[(int) (vec.getZ() / 10)];
        
        if (entfernung < 0) {
            return getValue(Vektor3f.multiply(-1, vec));
        }
        if (entfernung > 50) {
            return '@';
        }

        if (entfernung > 43) {
            return '#';
        }

        if (entfernung > 36) {
            return '%';
        }

        if (entfernung > 29) {
            return '=';
        }

        if (entfernung > 22) {
            return '+';
        }
        if (entfernung > 15) {
            return '-';
        }
        if (entfernung > 8) {
            return '~';
        }
        if (entfernung > 4) {
            return '.';
        }
        return ' ';
    }

    public final static String computeImage(ArrayList<Vektor3f> veclist) {
        String res = "";
        char[][] bild = new char[HEIGHT][WIDTH];

        for (Vektor3f vec : veclist) {
            if (vec.getX() >= 0 && vec.getX() < WIDTH && vec.getY() >= 0 && vec.getY() < HEIGHT) {
                if (bild[(int) vec.getY()][(int) vec.getX()] != ' ') {
                    //System.out.println(
                    //        "Doppelbelegung: " + (int) vec.getY() + " " + (int) vec.getX()
                    //);
                    //bild[(int) vec.getY()][(int) vec.getX()] = 'x';
                }
                bild[(int) vec.getY()][(int) vec.getX()] = getValue(vec);
                //write(getValue(vec), (int) vec.getY(), (int) vec.getX());
            }
        }
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                res += (bild[y][x] == 0) ? " " : bild[y][x];
            }
            res += "\n";
        }
        return res;
    }

    public final static void write(char c, int y, int x) {
        {
            String res = "\033[" + y + ";" + x + "H";
            System.out.print(res);
        }
        System.out.print(c);
    }

    public final static void write(ArrayList<Vektor3f> veclist) {
        for (Vektor3f vec : veclist) {
            if (vec.getY() >= 0 && vec.getX() >= 0 && vec.getY() < HEIGHT && vec.getX() < WIDTH) {
                write(getValue(vec), (int) vec.getY(), (int) vec.getX());
            }
        }
    }

}
