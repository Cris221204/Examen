import java.util.ArrayList;
import java.util.List;

public class Main {
    static class T {
        char l; int s; int i;
        T(char l, int s, int i) { this.l = l; this.s = s; this.i = i; }
        public String toString() { return "('" + l + "'," + s + "," + i + ")"; }
    }

    static List<T> c(char x, int y, int z) {
        List<T> r = new ArrayList<>();
        for (char m = 'A'; m <= x; m++)
            for (int n = y; n <= 2*z; n++)
                if (n % y == 0)
                    for (int o = 1; o <= z; o++)
                        r.add(new T(m, n, o));
        return r;
    }

    public static void main(String[] args) {
        System.out.println(c('C', 4, 10));
    }
}