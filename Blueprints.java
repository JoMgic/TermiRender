
import java.util.ArrayList;

public class Blueprints {

    public static void addFighter(ArrayList<Vektor3f> veclist, boolean clear) {
        if (clear) {
            veclist = new ArrayList<>();
        }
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

    public static void addTree(ArrayList<Vektor3f> veclist) {
        // Stern an der Spitze
        veclist.add(new Vektor3f(50, 2, 30));
        veclist.add(new Vektor3f(48, 4, 30));
        veclist.add(new Vektor3f(52, 4, 30));
        veclist.add(new Vektor3f(50, 4, 27));
        veclist.add(new Vektor3f(50, 4, 33));
        veclist.add(new Vektor3f(49, 5, 28));
        veclist.add(new Vektor3f(51, 5, 32));

// Baumspitze
        veclist.add(new Vektor3f(50, 6, 30));
        veclist.add(new Vektor3f(49, 8, 29));
        veclist.add(new Vektor3f(51, 8, 31));

// Erste Etage – oberer Bereich
        veclist.add(new Vektor3f(48, 10, 28));
        veclist.add(new Vektor3f(50, 10, 25));
        veclist.add(new Vektor3f(52, 10, 28));
        veclist.add(new Vektor3f(46, 12, 27));
        veclist.add(new Vektor3f(48, 12, 25));
        veclist.add(new Vektor3f(50, 12, 23));
        veclist.add(new Vektor3f(52, 12, 25));
        veclist.add(new Vektor3f(54, 12, 27));

// Zweite Etage
        veclist.add(new Vektor3f(45, 15, 25));
        veclist.add(new Vektor3f(47, 15, 22));
        veclist.add(new Vektor3f(50, 15, 20));
        veclist.add(new Vektor3f(53, 15, 22));
        veclist.add(new Vektor3f(55, 15, 25));
        veclist.add(new Vektor3f(43, 17, 26));
        veclist.add(new Vektor3f(46, 17, 22));
        veclist.add(new Vektor3f(50, 17, 18));
        veclist.add(new Vektor3f(54, 17, 22));
        veclist.add(new Vektor3f(57, 17, 26));

// Dritte Etage
        veclist.add(new Vektor3f(41, 20, 25));
        veclist.add(new Vektor3f(44, 20, 21));
        veclist.add(new Vektor3f(47, 20, 17));
        veclist.add(new Vektor3f(50, 20, 15));
        veclist.add(new Vektor3f(53, 20, 17));
        veclist.add(new Vektor3f(56, 20, 21));
        veclist.add(new Vektor3f(59, 20, 25));
        veclist.add(new Vektor3f(39, 22, 27));
        veclist.add(new Vektor3f(43, 22, 22));
        veclist.add(new Vektor3f(50, 22, 13));
        veclist.add(new Vektor3f(57, 22, 22));
        veclist.add(new Vektor3f(61, 22, 27));

// Vierte Etage – unterer Bereich
        veclist.add(new Vektor3f(37, 25, 28));
        veclist.add(new Vektor3f(42, 25, 21));
        veclist.add(new Vektor3f(46, 25, 15));
        veclist.add(new Vektor3f(50, 25, 11));
        veclist.add(new Vektor3f(54, 25, 15));
        veclist.add(new Vektor3f(58, 25, 21));
        veclist.add(new Vektor3f(63, 25, 28));
        veclist.add(new Vektor3f(35, 28, 30));
        veclist.add(new Vektor3f(40, 28, 23));
        veclist.add(new Vektor3f(45, 28, 16));
        veclist.add(new Vektor3f(50, 28, 10));
        veclist.add(new Vektor3f(55, 28, 16));
        veclist.add(new Vektor3f(60, 28, 23));
        veclist.add(new Vektor3f(65, 28, 30));

// Stamm
        veclist.add(new Vektor3f(48, 30, 28));
        veclist.add(new Vektor3f(49, 30, 28));
        veclist.add(new Vektor3f(50, 30, 28));
        veclist.add(new Vektor3f(51, 30, 28));
        veclist.add(new Vektor3f(52, 30, 28));

        veclist.add(new Vektor3f(48, 33, 28));
        veclist.add(new Vektor3f(49, 33, 28));
        veclist.add(new Vektor3f(50, 33, 28));
        veclist.add(new Vektor3f(51, 33, 28));
        veclist.add(new Vektor3f(52, 33, 28));

        veclist.add(new Vektor3f(48, 36, 28));
        veclist.add(new Vektor3f(49, 36, 28));
        veclist.add(new Vektor3f(50, 36, 28));
        veclist.add(new Vektor3f(51, 36, 28));
        veclist.add(new Vektor3f(52, 36, 28));

// Weihnachtskugeln
        veclist.add(new Vektor3f(46, 13, 23));
        veclist.add(new Vektor3f(54, 13, 23));
        veclist.add(new Vektor3f(43, 19, 23));
        veclist.add(new Vektor3f(57, 19, 23));
        veclist.add(new Vektor3f(40, 24, 24));
        veclist.add(new Vektor3f(60, 24, 24));
        veclist.add(new Vektor3f(47, 23, 14));
        veclist.add(new Vektor3f(53, 23, 14));
    }

    /**
     * Fügt einer {@link ArrayList<Vektor3f>} die Punkte eines
     * 3‑D‑Weihnachtsbaums ein.
     *
     * <p>
     * Die Methode ist vollständig analog zu deiner
     * {@code addFighter(...)}‑Methode:
     * <ul>
     * <li>Bei {@code clear==true} wird die übergebene Liste geleert (nicht neu
     * zugewiesen).</li>
     * <li>Alle Punkte werden relativ zu einem Mittelpunkt (x=50, z=30) erzeugt
     * – das ist das gleiche Koordinatensystem wie in deinem
     * Fighter‑Modell.</li>
     * <li>Der Baum besteht aus:
     * <ol>
     * <li>Einem geraden Stamm.</li>
     * <li>Vier konischen Schichten (jeweils ein Kreis‑Polygon mit
     * {@code SEGMENTS} Eckpunkten).</li>
     * <li>Einer Spitze (ein einzelner Punkt).</li>
     * <li>Einem kleinen Stern‑Kreuz über der Spitze.</li>
     * </ol>
     * </li>
     * </ul>
     *
     * @param veclist die Liste, die die Punkte erhalten soll
     * @param clear wenn {@code true}, wird die übergebene Liste zuerst geleert
     */
    public static void addChristmasTree(ArrayList<Vektor3f> veclist, boolean clear) {
        if (clear) {
            veclist.clear();                 // Original‑Objekt leeren – nicht neu zuweisen
        }
        // 1) Stern – die vier „Striche“ auf der Rückseite ergänzen
        addMirror(veclist, 48, 4, 30, 30);   // (48,4,30) → (48,4,30)  (steht bereits, aber für Vollständigkeit)
        addMirror(veclist, 52, 4, 30, 30);
        addMirror(veclist, 50, 4, 27, 30);
        addMirror(veclist, 50, 4, 33, 30);
        addMirror(veclist, 49, 5, 28, 30);
        addMirror(veclist, 51, 5, 32, 30);

// 2) Baumspitze – ein zweites „Dreieck“ hinter die vordere Spitze
        addMirror(veclist, 49, 8, 29, 30);
        addMirror(veclist, 51, 8, 31, 30);

// 3) Erste Etage – Rückseite (Z‑Offset = +2 → ‑2)
        addMirror(veclist, 48, 10, 28, 30);
        addMirror(veclist, 52, 10, 28, 30);
        addMirror(veclist, 46, 12, 27, 30);
        addMirror(veclist, 50, 12, 23, 30);
        addMirror(veclist, 54, 12, 27, 30);

// 4) Zweite Etage – Rückseite
        addMirror(veclist, 45, 15, 25, 30);
        addMirror(veclist, 55, 15, 25, 30);
        addMirror(veclist, 43, 17, 26, 30);
        addMirror(veclist, 57, 17, 26, 30);
        addMirror(veclist, 46, 17, 22, 30);
        addMirror(veclist, 54, 17, 22, 30);
        addMirror(veclist, 50, 17, 18, 30);   // Mittelpunkt bleibt, aber ein Gegenstück erzeugt keinen Schaden

// 5) Dritte Etage – Rückseite
        addMirror(veclist, 41, 20, 25, 30);
        addMirror(veclist, 59, 20, 25, 30);
        addMirror(veclist, 44, 20, 21, 30);
        addMirror(veclist, 56, 20, 21, 30);
        addMirror(veclist, 47, 20, 17, 30);
        addMirror(veclist, 53, 20, 17, 30);
        addMirror(veclist, 39, 22, 27, 30);
        addMirror(veclist, 61, 22, 27, 30);
        addMirror(veclist, 43, 22, 22, 30);
        addMirror(veclist, 57, 22, 22, 30);
        addMirror(veclist, 50, 22, 13, 30);

// 6) Vierte Etage – Rückseite
        addMirror(veclist, 37, 25, 28, 30);
        addMirror(veclist, 63, 25, 28, 30);
        addMirror(veclist, 42, 25, 21, 30);
        addMirror(veclist, 58, 25, 21, 30);
        addMirror(veclist, 46, 25, 15, 30);
        addMirror(veclist, 54, 25, 15, 30);
        addMirror(veclist, 50, 25, 11, 30);
        addMirror(veclist, 35, 28, 30, 30);
        addMirror(veclist, 65, 28, 30, 30);
        addMirror(veclist, 40, 28, 23, 30);
        addMirror(veclist, 60, 28, 23, 30);
        addMirror(veclist, 45, 28, 16, 30);
        addMirror(veclist, 55, 28, 16, 30);

// 7) Stamm – Rückseite (Z‑Offset = +2 → ‑2)
        addMirror(veclist, 48, 30, 28, 30);
        addMirror(veclist, 49, 30, 28, 30);
        addMirror(veclist, 50, 30, 28, 30);
        addMirror(veclist, 51, 30, 28, 30);
        addMirror(veclist, 52, 30, 28, 30);
        addMirror(veclist, 48, 33, 28, 30);
        addMirror(veclist, 49, 33, 28, 30);
        addMirror(veclist, 50, 33, 28, 30);
        addMirror(veclist, 51, 33, 28, 30);
        addMirror(veclist, 52, 33, 28, 30);
        addMirror(veclist, 48, 36, 28, 30);
        addMirror(veclist, 49, 36, 28, 30);
        addMirror(veclist, 50, 36, 28, 30);
        addMirror(veclist, 51, 36, 28, 30);
        addMirror(veclist, 52, 36, 28, 30);

// 8) Weihnachtskugeln – ein paar Punkte auf der Rückseite, damit die Kugeln rundum sichtbar sind
        addMirror(veclist, 46, 13, 23, 30);
        addMirror(veclist, 54, 13, 23, 30);
        addMirror(veclist, 43, 19, 23, 30);
        addMirror(veclist, 57, 19, 23, 30);
        addMirror(veclist, 40, 24, 24, 30);
        addMirror(veclist, 60, 24, 24, 30);
        addMirror(veclist, 47, 23, 14, 30);
        addMirror(veclist, 53, 23, 14, 30);
    }
    private static void addMirror(ArrayList<Vektor3f> list,
                               float x, float y, float z,
                               float centreZ) {
    float offset = z - centreZ;               // wie weit wir von der Mittel­ebene abweichen
    list.add(new Vektor3f(x, y, centreZ - offset));
}
}
