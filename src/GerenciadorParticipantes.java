import java.util.HashSet;
import java.util.TreeSet;

public class GerenciadorParticipantes {
    private final HashSet<Participante> participantes = new HashSet<>();
    private final TreeSet<Participante> participantesOrdem = new TreeSet<>(new CompararIdadeCrescente());

    public void addParticipante(Participante p) throws ParticipanteDuplicadoException {
        if (!participantes.contains(p)) {
            participantes.add(p);
            participantesOrdem.add(p);
        } else
            throw new ParticipanteDuplicadoException("Participante já cadastrado!");
    }

    public HashSet<Participante> getParticipantes() {
        return participantes;
    }

    public TreeSet<Participante> getParticipantesOrdem() {
        return participantesOrdem;
    }

    public Participante buscarPorMatricula(Integer matricula) throws ParticipanteNaoEncontradoException {

        for (Participante p : participantes) {
            if (p.getMatricula().equals(matricula)) {
                return p;
            }
        }
        throw new ParticipanteNaoEncontradoException("Participante não encontrado!");
    }

    public void consultarEExibir(Integer matricula)
            throws ParticipanteNaoEncontradoException {
        Participante p = buscarPorMatricula(matricula);
        System.out.println(p);
    }

    public TreeSet<Participante> getParticipantesOrdemNatural() {
        TreeSet<Participante> ordem = new TreeSet<>();
        ordem.addAll(participantes);
        return ordem;
    }
}