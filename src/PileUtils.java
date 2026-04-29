public class PileUtils {
    public static <T> Pile<T> inverser(Pile<T> source) {

        Pile<T> temporaire = new Pile<>();
        Pile<T> inverse = new Pile<>();
        while (!source.estVide()) {
            T x = source.depiler();
            temporaire.empiler(x);
            inverse.empiler(x);
        }

        while (!temporaire.estVide()) {
            source.empiler(temporaire.depiler());
        }

        return inverse;
    }
}
