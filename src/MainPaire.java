public class MainPaire {
    public static void main(String[] args) {
        Paire <String, Integer> p = new Paire <> ("Alice",42);

        System.out.println(p);
        Paire <Integer, String>  inv = PaireUtils.inverser(p);
        System.out.println(inv);

        Paire <Double, Boolean> p2 = new Paire <> (3.14, true);
        System.out.println(p2.getPremier().getClass().getSimpleName());
        System.out.println(p2.getSecond().getClass().getSimpleName());
    }
}
