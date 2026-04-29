import java.util.List;

public class MainStats {
    public static void main(String[] args) {
        List<Integer> entiers = List.of(2, 5, 7, 10, 14);
        Stats<Integer> statsInt = new Stats<>(entiers);
        System.out.println("Moyenne : " + statsInt.moyenne());
        System.out.println("Min : " + statsInt.min());
        System.out.println("Max : " + statsInt.max());
        System.out.println("Écart-type : " + statsInt.ecartType());
        System.out.println("Somme : " + Stats.somme(entiers));

        List<Double> reels = List.of(1.5, 2.5, 3.5, 4.5);
        Stats<Double> statsDouble = new Stats<>(reels);
        System.out.println("Moyenne (Double) : " + statsDouble.moyenne());
        System.out.println("Somme (Double) : " + Stats.somme(reels));

        // Question 3.3 : Stats<String> ne marche pas car T doit  être un number et là on dit que c'est un String donc ca ne fonctionne pas
    }
}
