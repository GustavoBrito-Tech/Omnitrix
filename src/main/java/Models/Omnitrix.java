package Models;

import Exceptions.OmnitrixDescarregadoException;
import Exceptions.OmnitrixJaCarregadoException;


public interface  Omnitrix {
    void descarregarOmnitrix()throws OmnitrixDescarregadoException;
    void carregarOmnitrix() throws OmnitrixJaCarregadoException;
    Alien transformar (Alien alienEscolhido)throws OmnitrixDescarregadoException;
    void adicionarAlien(Alien novoAlien);
}
