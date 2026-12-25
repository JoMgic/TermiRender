
import java.util.ArrayList;

public class Vektor3f {

    private static float cosY;
    private static float sinY;
    private static float cosX;
    private static float sinX;

    private float x;
    private float y;
    private float z;

    public Vektor3f(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getZ() {
        return z;
    }

    public void setZ(float z) {
        this.z = z;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + Float.floatToIntBits(this.x);
        hash = 37 * hash + Float.floatToIntBits(this.y);
        hash = 37 * hash + Float.floatToIntBits(this.z);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Vektor3f other = (Vektor3f) obj;
        if (Float.floatToIntBits(this.x) != Float.floatToIntBits(other.x)) {
            return false;
        }
        if (Float.floatToIntBits(this.y) != Float.floatToIntBits(other.y)) {
            return false;
        }
        return Float.floatToIntBits(this.z) == Float.floatToIntBits(other.z);
    }

    public final void add(Vektor3f vec1) {
        this.x += vec1.getX();
        this.y += vec1.getY();
        this.z += vec1.getZ();
    }

    public final void multiply(float f) {
        this.x *= f;
        this.y *= f;
        this.z *= f;
    }

    public final static Vektor3f addition(Vektor3f vec1, Vektor3f vec2) {
        return new Vektor3f(vec1.getX() + vec2.getX(), vec1.getY() + vec2.getY(), vec1.getZ() + vec2.getZ());
    }

    public final static Vektor3f multiply(float f, Vektor3f vec) {
        return new Vektor3f(f * vec.getX(), f * vec.getY(), f * vec.getZ());
    }

    public final static Vektor3f multiply(float[][] matrix, Vektor3f vec) {
        //return new Vektor3f(
        //        (matrix[0][0] * vec.getX() + matrix[1][0] * vec.getY() + matrix[2][0] * vec.getZ()),
        //        (matrix[0][1] * vec.getX() + matrix[1][1] * vec.getY() + matrix[2][1] * vec.getZ()),
        //        (matrix[0][2] * vec.getX() + matrix[1][2] * vec.getY() + matrix[2][2] * vec.getZ())
        //);

        return new Vektor3f(
                (matrix[0][0] * vec.getX() + matrix[0][1] * vec.getY() + matrix[0][2] * vec.getZ()),
                (matrix[1][0] * vec.getX() + matrix[1][1] * vec.getY() + matrix[1][2] * vec.getZ()),
                (matrix[2][0] * vec.getX() + matrix[2][1] * vec.getY() + matrix[2][2] * vec.getZ())
        );
    }

    @Override
    public String toString() {
        return "Vektor \t x: " + x + "; \t y: " + y + "; \t z: " + z;
    }

    public final static Vektor3f turnY(Vektor3f vec, float angle) {
        vec.add(new Vektor3f(-50, 0, 0));
        float[][] matrix = new float[][]{
            {cosY, 0, sinY},
            {0, 1, 0},
            {-sinY, 0, cosY}
        };
        vec = Vektor3f.multiply(matrix, vec);
        vec.add(new Vektor3f(50, 0, 0));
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
        vec.add(new Vektor3f(-50, 0, 0));

        float[][] matrix = new float[][]{
            {1, 0, 0},
            {0, cosX, -sinX},
            {0, sinX, cosX}
        };
        vec = Vektor3f.multiply(matrix, vec);
        vec.add(new Vektor3f(50, 0, 0));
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
