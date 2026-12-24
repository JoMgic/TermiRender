
import java.util.ArrayList;

public class Matrix3x3f {

    private static float cosY;
    private static float sinY;
    private static float cosX;
    private static float sinX;

    public final static Vektor3f turnY(Vektor3f vec, float angle) {
        //System.out.println(vec);
        vec.add(new Vektor3f(-50, 0, 0));

        float[][] matrix = new float[][]{
            {cosY, 0, sinY},
            {0, 1, 0},
            {-sinY, 0, cosY}
        };
        vec = Vektor3f.multiply(matrix, vec);
        vec.add(new Vektor3f(50, 0, 0));
        //System.out.println(vec);
        return vec;
    }

    public final static ArrayList<Vektor3f> turnY(ArrayList<Vektor3f> veclist, float angle) {
        angle = (float) Math.toRadians(angle);
        cosY = (float) Math.cos(angle);
        sinY = (float) Math.sin(angle);
        for (int i = 0; i < veclist.size(); i++) {
            veclist.set(i, turnY(veclist.get(i), angle));
        }
        return veclist;
    }

    public final static Vektor3f turnX(Vektor3f vec, float angle) {
        //System.out.println(vec);
        vec.add(new Vektor3f(-50, 0, 0));

        float[][] matrix = new float[][]{
            {1, 0, 0},
            {0, cosX, -sinX},
            {0, sinX, cosX}
        };
        vec = Vektor3f.multiply(matrix, vec);
        vec.add(new Vektor3f(50, 0, 0));
        //System.out.println(vec);
        return vec;
    }

    public final static ArrayList<Vektor3f> turnX(ArrayList<Vektor3f> veclist, float angle) {
        angle = (float) Math.toRadians(angle);
        cosX = (float) Math.cos(angle);
        sinX = (float) Math.sin(angle);
        for (int i = 0; i < veclist.size(); i++) {
            veclist.set(i, turnX(veclist.get(i), angle));
        }
        return veclist;
    }
}
