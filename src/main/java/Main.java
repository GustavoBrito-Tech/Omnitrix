import Exceptions.OmnitrixDescarregadoException;
import Exceptions.OmnitrixJaCarregadoException;
import Models.Alien;
import Models.AlienSupremo;
import Models.OmnitrixClassico;
import Models.Portador;
import services.PersistenciaAlien;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String caminhoArquivo = "dados/aliens.txt";
        String caminhoJs = "web/dados-aliens.js";

        PersistenciaAlien persistencia = new PersistenciaAlien();
        OmnitrixClassico omnitrix = new OmnitrixClassico(100, new ArrayList<>());
        Portador ben = new Portador("Daniel Vieira Tennyson", 18, omnitrix);

        Alien chama = new Alien("Chama", "Pyronita", 100, 85, "Bola de fogo", "Controle térmico");
        Alien xlr8 = new Alien("XLR8", "Kinecelerano", 80, 75, "Investida sônica", "Supervelocidade");
        Alien diamante = new Alien("Diamante", "Petrosapien", 120, 90, "Lançar estacas de Diamante", "Resistência e lâminas de diamante");
        AlienSupremo enormossauroSupremo = new AlienSupremo(
                "Enormossauro Supremo",
                "Vaxasauriano",
                180,
                130,
                "Lançadores de mísseis de fragmentação óssea",
                "Tamanho colossal e superforça",
                "Mãos-canhão que disparam projéteis explosivos de carapaça",
                65
        );

        omnitrix.adicionarAlien(enormossauroSupremo);
        omnitrix.adicionarAlien(chama);
        omnitrix.adicionarAlien(xlr8);
        omnitrix.adicionarAlien(diamante);

        try {
            persistencia.salvarAliens(caminhoArquivo, omnitrix.getAliens());
            List<Alien> carregados = persistencia.carregarAliens(caminhoArquivo);
            System.out.println("Aliens carregados do arquivo:");
            for (Alien a : carregados) {
                System.out.println(a);
            }

            Alien transformado = ben.transformarEm(chama);
            System.out.println("Transformado em: " + transformado.getApelido() + " | Carga: " + omnitrix.getCarga() + "%");

            exportarParaWeb(caminhoJs, ben, omnitrix, carregados);
            System.out.println("Arquivo web gerado em: " + caminhoJs);

            ben.carregar();
            ben.carregar();
        } catch (OmnitrixJaCarregadoException | OmnitrixDescarregadoException | IOException e) {
            System.out.println("Evento/Erro: " + e.getMessage());
        }
    }

    private static void exportarParaWeb(String caminhoJs, Portador portador, OmnitrixClassico omnitrix, List<Alien> aliens) throws IOException {
        File arquivo = new File(caminhoJs);
        if (arquivo.getParentFile() != null) {
            arquivo.getParentFile().mkdirs();
        }

        StringBuilder json = new StringBuilder();
        json.append("window.OMNITRIX_DATA = {\n");
        json.append("  portador: {\n");
        json.append("    nome: ").append(escaparJson(portador.getNome())).append(",\n");
        json.append("    idade: ").append(portador.getIdade()).append("\n");
        json.append("  },\n");
        json.append("  carga: ").append(omnitrix.getCarga()).append(",\n");
        json.append("  aliens: [\n");

        for (int i = 0; i < aliens.size(); i++) {
            Alien a = aliens.get(i);
            boolean supremo = a instanceof AlienSupremo;
            AlienSupremo s = supremo ? (AlienSupremo) a : null;

            json.append("    {\n");
            json.append("      tipo: ").append(escaparJson(supremo ? "SUPREMO" : "COMUM")).append(",\n");
            json.append("      apelido: ").append(escaparJson(a.getApelido())).append(",\n");
            json.append("      raca: ").append(escaparJson(a.getRaca())).append(",\n");
            json.append("      vida: ").append(a.getPontosDeVida()).append(",\n");
            json.append("      forca: ").append(a.getPontosDeForca()).append(",\n");
            json.append("      bonusForca: ").append(supremo ? s.getBonusForcaSuprema() : 0).append(",\n");
            json.append("      forcaTotal: ").append(supremo ? s.getForcaTotal() : a.getPontosDeForca()).append(",\n");
            json.append("      ataque: ").append(escaparJson(a.getAtaque())).append(",\n");
            json.append("      habilidade: ").append(escaparJson(a.getHabilidade())).append(",\n");
            json.append("      habilidadeSuprema: ").append(escaparJson(supremo ? s.getHabilidadeSuprema() : "")).append("\n");
            json.append("    }").append(i < aliens.size() - 1 ? "," : "").append("\n");
        }

        json.append("  ]\n");
        json.append("};\n");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivo))) {
            writer.write(json.toString());
        }
    }

    private static String escaparJson(String texto) {
        if (texto == null) {
            return "\"\"";
        }
        return "\"" + texto
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r") + "\"";
    }
}