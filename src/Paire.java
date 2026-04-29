public class Paire<A, B> {
    private A premier;
    private B second;

    /// Constructuer
    public Paire(A premier, B second) {
        this.premier = premier;
        this.second = second;
    }

    /// Getter
    public A getPremier() {
        return premier;
    }

    public B getSecond() {
        return second;
    }

    @Override
    public String toString() {
        return "(" + premier + ", " + second + ")";
    }
}
