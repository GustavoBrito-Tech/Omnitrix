package Models;

public class Alien {
    private String apelido;
    private String raca;
    private int pontosDeVida;
    private int pontosDeForca;
    private String ataque;
    private String habilidade;

    public Alien(String apelido, String raca, int pontosDeVida, int pontosDeForca, String ataque, String habilidade) {
        this.apelido = apelido;
        this.raca = raca;
        this.pontosDeVida = pontosDeVida;
        this.pontosDeForca = pontosDeForca;
        this.ataque = ataque;
        this.habilidade = habilidade;
    }


    public String getApelido() {
        return apelido;
    }
    public void setApelido(String apelido) {
        this.apelido = apelido;
    }


    public String getRaca() {
        return raca;
    }
    public void setRaca(String raca) {
        this.raca = raca;
    }


    public int getPontosDeVida() {
        return pontosDeVida;
    }
    public void setPontosDeVida(int pontosDeVida) {
        this.pontosDeVida = pontosDeVida;
    }


    public int getPontosDeForca() {
        return pontosDeForca;
    }
    public void setPontosDeForca(int pontosDeForca) {
        this.pontosDeForca = pontosDeForca;
    }


    public String getAtaque() {
        return ataque;
    }
    public void setAtaque(String ataque) {
        this.ataque = ataque;
    }


    public String getHabilidade() {
        return habilidade;
    }
    public void setHabilidade(String habilidade) {
        this.habilidade = habilidade;
    }


    @Override
    public String toString() {
        return "ALIEN: " + apelido +
                " | RAÇA: " + raca +
                " | VIDA: " + pontosDeVida +
                " | FORÇA: " + pontosDeForca +
                " | ATAQUE: " + ataque +
                " | HABILIDADE: " + habilidade;
    }
}