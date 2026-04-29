import java.util.List;

public class FormeUtils {

    public static void afficherSurfaces(List<?> formes) {
        for (Object o : formes) {
            Forme f = (Forme) o;
            System.out.println(f + "surface = " + f.surface());
        }
    }

    public static double sommeSurfaces(List<? extends Forme> formes) {
        double total = 0;
        for (Forme f : formes) {
            total += f.surface();
        }
        return total;
    }

    public static void remplirCercles(List<? super Cercle> destination, int n) {
        for (int i = 0; i < n; i++) {
            destination.add(new Cercle(1.0));
        }
    }

    public static <T extends Forme> void copier(List<? extends T> source,
                                                List<? super T> destination) {
        for (T item : source) {
            destination.add(item);
        }
    }
}
