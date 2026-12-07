import Exceptions.OmnitrixDescarregadoException;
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
        List<Alien> aliensDaMain = criarAliensDaMain();

        try {
            // Salva exatamente a lista atual da Main no arquivo .txt
            persistencia.salvarAliens(caminhoArquivo, aliensDaMain);

            // Lê do arquivo .txt para provar que a persistência está funcionando
            List<Alien> carregados = persistencia.carregarAliens(caminhoArquivo);

            OmnitrixClassico omnitrix = new OmnitrixClassico(100, carregados);
            Portador novoPortador = new Portador("Daniel Vieira Tennyson", 10, omnitrix);

            System.out.println("=== ALIENS ATIVOS ===");
            for (Alien a : carregados) {
                System.out.println(a);
            }

            // Atualiza o arquivo JS com a lista atual
            exportarParaWeb(caminhoJs, novoPortador, omnitrix, carregados);
            System.out.println("Arquivo .txt e painel web sincronizados!");

            if (!carregados.isEmpty()) {
                Alien transformado = novoPortador.transformarEm(carregados.get(0));
                System.out.println("Teste no console -> Transformado em: " + transformado.getApelido()
                        + " | Carga restante: " + omnitrix.getCarga() + "%");
            }
        } catch (OmnitrixDescarregadoException | IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static List<Alien> criarAliensDaMain() {
        List<Alien> lista = new ArrayList<>();

        lista.add(new AlienSupremo(
                "Enormossauro Supremo",
                "Vaxasauriano",
                180,
                130,
                "Lançadores de mísseis de fragmentação óssea",
                "Tamanho colossal e superforça",
                "Mãos-canhão que disparam projéteis explosivos de carapaça",
                65
        ));
        lista.add(new Alien("Chama", "Pyronita", 100, 85, "Bola de fogo", "Controle térmico"));
        lista.add(new Alien("XLR8", "Kinecelerano", 80, 75, "Investida sônica", "Supervelocidade"));
        lista.add(new Alien("Diamante", "Petrosapien", 120, 90, "Lançar estacas de Diamante", "Resistência e lâminas de diamante"));
        lista.add(new Alien(
                "Bala de Canhão",
                "Pelarota Arburiano",
                130,
                95,
                "Rolamento em esfera blindada",
                "Carapaça altamente resistente a impactos e energia"
        ));


//         lista.add(new Alien(
//                 "Quatro Braços",
//                 "Tetramand",
//                 150,
//                 115,
//                 "Onda de choque com os quatro braços",
//                 "Superforça e agilidade física"
//         ));
//
//
//         lista.add(new AlienSupremo(
//                 "Fogo Fatuo Supremo",
//                 "Methanosiano",
//                 145,
//                 110,
//                 "Explosão de chamas de gel",
//                 "Controle de fogo, regeneração e manipulação de plantas",
//                 "Bombas de gel explosivo com alta potência destrutiva",
//                 55
//         ));

        return lista;
    }

    private static void exportarParaWeb(String caminhoJs, Portador portador, OmnitrixClassico omnitrix, List<Alien> aliens) throws IOException {
        File arquivo = new File(caminhoJs);
        File pastaPai = arquivo.getParentFile();
        if (pastaPai != null && !pastaPai.exists()) {
            boolean criouPasta = pastaPai.mkdirs();
            if (!criouPasta && !pastaPai.exists()) {
                throw new IOException("Não foi possível criar a pasta: " + pastaPai.getPath());
            }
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