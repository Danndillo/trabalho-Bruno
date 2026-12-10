public class Main {

    public static void cadastroAuxiliar(GerenciadorParticipantes g, Participante p){
        try {
            g.addParticipante(p);
        } catch (ParticipanteDuplicadoException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        GerenciadorParticipantes gerenciadorParticipantes = new GerenciadorParticipantes();

        Participante p1 = new Participante(2025200001, 26, "Amélia");
        Participante p2 = new Participante(2025200002, 32, "Glória");
        Participante p3 = new Participante(2025200003, 18, "Lennon");
        Participante p4 = new Participante(2025200004, 22, "Donato");
        Participante p5 = new Participante(2025200005, 27, "Melina");

        //Cadastro padrão de 5 participantes diferentes

        cadastroAuxiliar(gerenciadorParticipantes,p1);
        cadastroAuxiliar(gerenciadorParticipantes,p2);
        cadastroAuxiliar(gerenciadorParticipantes,p3);
        cadastroAuxiliar(gerenciadorParticipantes,p4);
        cadastroAuxiliar(gerenciadorParticipantes,p5);

        System.out.println("Tentativa de adicionar um participante com matrícula inválida:");
        try {
            gerenciadorParticipantes.addParticipante(
                    new Participante(2025200002, 30, "Outro participante")
            );
        } catch (ParticipanteDuplicadoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nBusca de Participante com matrícula = 2025200005:");
        try {
            gerenciadorParticipantes.consultarEExibir(2025200005);
        } catch (ParticipanteNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nBusca de Participante com matrícula = 2026200001:");
        try {
            gerenciadorParticipantes.consultarEExibir(2026200001);
        } catch (ParticipanteNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nParticipantes cadastrados:");
        for(Participante p : gerenciadorParticipantes.getParticipantes()) {
            System.out.println(p);
        }

        System.out.println("\nOrdem alfabética:");
        for(Participante p : gerenciadorParticipantes.getParticipantesOrdemNatural()) {
            System.out.println(p);
        }

        System.out.println("\nOrdem crescente de idade:");
        for(Participante p : gerenciadorParticipantes.getParticipantesOrdem()) {
            System.out.println(p);
        }
    }
}