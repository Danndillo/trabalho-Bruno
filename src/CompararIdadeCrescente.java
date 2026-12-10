import java.util.Comparator;

public class CompararIdadeCrescente implements Comparator<Participante> {
    public CompararIdadeCrescente() {
    }

    public int compare(Participante o1, Participante o2) {
        if (o1.getIdade() > o2.getIdade()) {
            return 1;
        } else {
            return o2.getIdade() > o1.getIdade() ? -1 : o1.compareTo(o2);
        }
    }
}