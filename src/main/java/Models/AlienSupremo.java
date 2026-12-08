package Models;

public class AlienSupremo extends Alien {
    private String habilidadeSuprema;
    private int bonusForcaSuprema;

    public AlienSupremo(
            String apelido,
            String raca,
            int pontosDeVida,
            int pontosDeForca,
            String ataque,
            String habilidade,
            String habilidadeSuprema,
            int bonusForcaSuprema
    )
    {
        super(apelido, raca, pontosDeVida, pontosDeForca, ataque, habilidade);
        this.habilidadeSuprema = habilidadeSuprema;
        this.bonusForcaSuprema = bonusForcaSuprema;
    }


    public String getHabilidadeSuprema() {
        return habilidadeSuprema;
    }
    public void setHabilidadeSuprema(String habilidadeSuprema) {
        this.habilidadeSuprema = habilidadeSuprema;
    }


    public int getBonusForcaSuprema() {
        return bonusForcaSuprema;
    }
    public void setBonusForcaSuprema(int bonusForcaSuprema) {
        this.bonusForcaSuprema = bonusForcaSuprema;
    }


    public int getForcaTotal() {
        return getPontosDeForca() + bonusForcaSuprema;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | [SUPREMO] HABILIDADE SUPREMA: " + habilidadeSuprema +
                " | BÔNUS FORÇA: +" + bonusForcaSuprema +
                " (TOTAL: " + getForcaTotal() + ")";
    }
}