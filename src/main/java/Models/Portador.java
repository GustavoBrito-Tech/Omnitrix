package Models;

import Exceptions.OmnitrixDescarregadoException;
import Exceptions.OmnitrixJaCarregadoException;

public class Portador {
    private String nome;
    private int idade;
    private Omnitrix omnitrix;

    public Portador(String nome, int idade, Omnitrix omnitrix) {
        this.nome = nome;
        this.idade = idade;
        this.omnitrix = omnitrix;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Omnitrix getOmnitrix() {
        return omnitrix;
    }

    public void setOmnitrix(Omnitrix omnitrix) {
        this.omnitrix = omnitrix;
    }

    public Alien transformarEm(Alien alien) throws OmnitrixDescarregadoException {
        if (this.omnitrix == null) {
            return null;
        }
        return this.omnitrix.transformar(alien);
    }

    public void carregar() throws OmnitrixJaCarregadoException {
        if (this.omnitrix != null) {
            this.omnitrix.carregarOmnitrix();
        }
    }

    public void descarregar() throws OmnitrixDescarregadoException {
        if (this.omnitrix != null) {
            this.omnitrix.descarregarOmnitrix();
        }
    }

    @Override
    public String toString() {
        return "Portador: " + nome + " (" + idade + " anos)";
    }
}