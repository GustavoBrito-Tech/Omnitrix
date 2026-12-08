package Models;

import Exceptions.OmnitrixDescarregadoException;
import Exceptions.OmnitrixJaCarregadoException;

import java.util.ArrayList;
import java.util.List;


public class OmnitrixClassico implements Omnitrix {
    private int carga;
    private List<Alien> aliens;
    private Alien alienAtivo;

    public OmnitrixClassico(int carga, List<Alien> aliens) {
        this.carga = carga;
        this.aliens = (aliens != null) ? aliens : new ArrayList<>();
        this.alienAtivo = null;
    }

    public int getCarga() {
        return carga;
    }

    public void setCarga(int carga) {
        this.carga = carga;
    }

    public List<Alien> getAliens() {
        return aliens;
    }

    public void setAliens(List<Alien> aliens) {
        this.aliens = (aliens != null) ? aliens : new ArrayList<>();
    }

    public Alien getAlienAtivo() {
        return alienAtivo;
    }

    public void setAlienAtivo(Alien alienAtivo) {
        this.alienAtivo = alienAtivo;
    }

    @Override
    public void descarregarOmnitrix() throws OmnitrixDescarregadoException {
        if (this.carga <= 0) {
            throw new OmnitrixDescarregadoException("O Omnitrix já está descarregado (0%).");
        }
        this.carga = 0;
        this.alienAtivo = null;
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
            throw new OmnitrixDescarregadoException("O Omnitrix está descarregado e não pode realizar transformações.");
        }
        if (alienEscolhido == null) {
            return null;
        }
        if (!this.aliens.contains(alienEscolhido)) {
            this.aliens.add(alienEscolhido);
        }
        this.alienAtivo = alienEscolhido;
        this.carga = Math.max(0, this.carga - 25);
        return this.alienAtivo;
    }

    @Override
    public void adicionarAlien(Alien novoAlien) {
        if (novoAlien != null && !this.aliens.contains(novoAlien)) {
            this.aliens.add(novoAlien);
        }
    }
}