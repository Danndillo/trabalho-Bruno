import java.util.Objects;

public class Participante implements Comparable<Participante> {
    private Integer matricula;
    private Integer idade;
    private String nome;

    public Participante(Integer matricula, Integer idade, String nome) {
        this.matricula = matricula;
        this.idade = idade;
        this.nome = nome;
    }

    public Integer getMatricula() {
        return this.matricula;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public Integer getIdade() {
        return this.idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Participante p) {
            return Objects.equals(this.getMatricula(), p.getMatricula());
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hashCode(this.getMatricula());
    }

    public String toString() {
        return this.nome + " - " + this.matricula + " (" + this.idade + " anos)";
    }

    public int compareTo(Participante p) {
        int retorno = this.nome.compareTo(p.getNome());
        return retorno == 0 ? this.matricula.compareTo(p.getMatricula()) : retorno;
    }
}