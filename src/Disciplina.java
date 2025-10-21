public class Disciplina implements Comparable<Disciplina> {
    private String codigo;
    private String nome;

    //CONSTRUTOR
    public Disciplina(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public int compareTo(Disciplina d) {
        return this.codigo.compareTo(d.codigo);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Disciplina)) return false;
        Disciplina d = (Disciplina) obj;
        return codigo.equals(d.codigo);
    }

//GERANDO ID
    @Override
    public int hashCode() {
        return codigo.hashCode();
    }

    @Override
    public String toString() {
        return codigo + " ... " + nome;
    }
}
