
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ModelLoader {

    public static void addModel(String name, boolean clear, ArrayList<Vektor3f> veclist) {
        File myObj = new File(name);
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String s = myReader.nextLine();
                System.out.println(s);

                veclist.add(extractVec(s));
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    private static Vektor3f extractVec(String s) {
        String x, y, z;
        int pos = s.indexOf(',');
        x = s.substring(0, pos);
        y = s.substring(pos + 1, s.indexOf(',', pos + 1));
        pos = s.indexOf(',', pos + 1);
        z = s.substring(pos + 1);
        return new Vektor3f(Float.parseFloat(x), Float.parseFloat(y), Float.parseFloat(z));
    }
}