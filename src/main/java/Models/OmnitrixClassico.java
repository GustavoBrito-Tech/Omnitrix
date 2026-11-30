package Models;

import Exceptions.OmnitrixJaCarregadoException;
import Exceptions.OmnitrixDescarregadoException;

import java.util.ArrayList;
import java.util.List;

public class OmnitrixClassico implements Omnitrix {
    private int carga;
    private List<Alien> aliens;

    public OmnitrixClassico(int carga, List<Alien> aliens) {
        this.carga = carga;
        this.aliens = (aliens != null) ? aliens : new ArrayList<>();
    }

    public int getCarga() {
        return carga;
    }

    public List<Alien> getAliens() {
        return aliens;
    }

    public void setAliens(List<Alien> aliens) {
        this.aliens = (aliens != null) ? aliens : new ArrayList<>();
    }

    public void setCarga(int carga) {
        this.carga = carga;
    }

    @Override
    public void descarregarOmnitrix() throws OmnitrixDescarregadoException {
        if (this.carga <= 0) {
            throw new OmnitrixDescarregadoException("O Omnitrix já está descarregado (0%).");
        }
        this.carga = 0;
    }

    @Override
    public void carregarOmnitrix() throws OmnitrixJaCarregadoException {
        if (this.carga >= 100) {
            throw new OmnitrixJaCarregadoException("O Omnitrix já está com carga máxima (100%).");
        }
        this.carga = 100;
    }

    @Override
    public Alien transformar(Alien alienEscolhido) throws OmnitrixDescarregadoException {
        if (this.carga <= 0) {
            throw new OmnitrixDescarregadoException("O Omnitrix está descarregado e não pode transformar.");
        }
        return alienEscolhido;
    }


    @Override
    public void adicionarAlien(Alien novoAlien) {
        if (novoAlien != null) {
            this.aliens.add(novoAlien);
        }
    }


}