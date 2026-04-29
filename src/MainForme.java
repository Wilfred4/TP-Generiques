import java.util.ArrayList;
import java.util.List;

public class MainForme {
    public static void main(String[] args) {
        List<Cercle> cercles = new ArrayList<>();
        cercles.add(new Cercle(2.0));
        cercles.add(new Cercle(3.0));

        List<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle(2.0, 3.0));
        rectangles.add(new Rectangle(4.0, 5.0));

        System.out.println("4.1 afficherSurfaces");
        FormeUtils.afficherSurfaces(cercles);
        FormeUtils.afficherSurfaces(rectangles);

        System.out.println("4.2 sommerSurfaces");
        System.out.println("Somme cercles: " + FormeUtils.sommeSurfaces(cercles));
        System.out.println("Somme rectangles: " + FormeUtils.sommeSurfaces(rectangles));

        System.out.println("4.3 remplirCercles");
        List<Forme> formes = new ArrayList<>();
        FormeUtils.remplirCercles(formes, 3);
        System.out.println("Liste après remplissage " + formes);

        System.out.println("4.4 copier");
        List<Forme> destination = new ArrayList<>();
        FormeUtils.copier(cercles, destination);
        FormeUtils.copier(rectangles, destination);
        System.out.println("Destination: " + destination);
    }
}
