import Exceptions.*;
import Models.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;


public class Main {
    public static void main(String[] args) {
        List<Alien> listaAliens = new ArrayList<>();
        Alien alienAtual = null;

        OmnitrixClassico relogio = new OmnitrixClassico(100, listaAliens);

        listaAliens.add(new Alien("Chama", "Pyronita", 100, 80, "Bola de fogo", "Controle térmico e voo por chamas"));
        listaAliens.add(new Alien("Besta", "Vulpimancer", 110, 85, "Garra e investida", "Sentidos aguçados e rastreamento"));
        listaAliens.add(new Alien("Diamante", "Petrosapien", 140, 90, "Lâmina e estilhaços de cristal", "Corpo de cristal resistente e regeneração"));
        listaAliens.add(new Alien("XLR8", "Kineceleran", 90, 70, "Golpe em alta velocidade", "Supervelocidade e reflexos rápidos"));
        listaAliens.add(new Alien("Massa Cinzenta", "Galvaniano", 60, 30, "Dispositivos improvisados", "Intelecto avançado e engenharia"));
        listaAliens.add(new Alien("Quatro Braços", "Tetramand", 150, 100, "Onda de choque com os braços", "Superforça e saltos potentes"));
        listaAliens.add(new Alien("Aquático", "Piscciss Volann", 105, 80, "Mordida e golpe com cauda", "Respiração aquática e natação rápida"));
        listaAliens.add(new Alien("Ultra T", "Mecamorfo Galvânico", 95, 65, "Raio de energia tecnológico", "Fusão e controle de máquinas"));
        listaAliens.add(new Alien("Fantasmático", "Ectonurita", 85, 75, "Posse e rajada espectral", "Invisibilidade e intangibilidade"));
        listaAliens.add(new Alien("Insectóide", "Lepidopterran", 90, 75, "Jato de gosma", "Voo e resistência aérea"));

        String[] opcoes = {
                "1 - Listar Aliens",
                "2 - Transformar",
                "3 - Carregar (100%)",
                "4 - Descarregar (0%)",
                "5 - Cadastrar Alien",
                "6 - Sair"
        };

        boolean rodando = true;
        while (rodando) {
            String statusAlien = (alienAtual == null) ? "Nenhum (Forma Humana)" : alienAtual.getApelido();

            String escolha = (String) JOptionPane.showInputDialog(
                    null,
                    "=== STATUS DO OMNITRIX ===\n"
                            + "Carga: " + relogio.getCarga() + "%\n"
                            + "Alien Ativo: " + statusAlien + "\n\n"
                            + "Escolha uma opção:",
                    "Omnitrix",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            if (escolha == null || escolha.startsWith("6")) {
                rodando = false;

            } else if (escolha.startsWith("1")) {
                if (listaAliens.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Nenhum alien na lista.");
                } else {
                    String texto = "";

                    for (Alien a : listaAliens) {
                        texto += a.toString() + "\n----------------\n";
                    }
                    JOptionPane.showMessageDialog(null, texto);
                }

            } else if (escolha.startsWith("2")) {
                if (listaAliens.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Nenhum alien disponível para transformar.");
                }
                else {
                    String[] nomes = new String[listaAliens.size()];
                    for (int i = 0; i < listaAliens.size(); i++) {
                        nomes[i] = listaAliens.get(i).getApelido();
                    }

                    String escolhido = (String) JOptionPane.showInputDialog(
                            null,
                            "Escolha um alien para transformar:",
                            "Transformar",
                            JOptionPane.PLAIN_MESSAGE,
                            null,
                            nomes,
                            nomes[0]
                    );

                    if (escolhido != null) {
                        Alien alienSelecionado = null;
                        for (Alien a : listaAliens) {
                            if (a.getApelido().equals(escolhido)) {
                                alienSelecionado = a;
                                break;
                            }
                        }

                        if (alienSelecionado != null) {
                            try {
                                relogio.transformar(alienSelecionado);
                                alienAtual = alienSelecionado;
                                JOptionPane.showMessageDialog(
                                        null,
                                        "Transformado em " + alienAtual.getApelido()
                                                + "\nAtaque: " + alienAtual.getAtaque()
                                );
                            } catch (OmnitrixDescarregadoException e) {
                                JOptionPane.showMessageDialog(
                                        null,
                                        e.getMessage(),
                                        "Omnitrix Descarregado",
                                        JOptionPane.WARNING_MESSAGE
                                );
                            } catch (Exception e) {
                                JOptionPane.showMessageDialog(
                                        null,
                                        e.getMessage(),
                                        "Erro",
                                        JOptionPane.ERROR_MESSAGE
                                );
                            }
                        }
                    }
                }

            } else if (escolha.startsWith("3")) {
                try {
                    relogio.carregarOmnitrix();
                    JOptionPane.showMessageDialog(null, "Omnitrix carregado (100%)!");
                } catch (OmnitrixJaCarregadoException e) {
                    JOptionPane.showMessageDialog(
                            null,
                            e.getMessage(),
                            "Já Carregado",
                            JOptionPane.WARNING_MESSAGE
                    );
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                            null,
                            e.getMessage(),
                            "Erro",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } else if (escolha.startsWith("4")) {
                try {
                    relogio.descarregarOmnitrix();
                    alienAtual = null;
                    JOptionPane.showMessageDialog(null, "Omnitrix descarregado (0%)!");
                } catch (OmnitrixDescarregadoException e) {
                    JOptionPane.showMessageDialog(
                            null,
                            e.getMessage(),
                            "Já Descarregado",
                            JOptionPane.WARNING_MESSAGE
                    );
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                            null,
                            e.getMessage(),
                            "Erro",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } else if (escolha.startsWith("5")) {
                String[] tipos = {"Alien Normal", "Alien Supremo"};
                String tipoEscolhido = (String) JOptionPane.showInputDialog(
                        null,
                        "Qual tipo de alien deseja cadastrar?",
                        "Cadastrar Alien",
                        JOptionPane.PLAIN_MESSAGE,
                        null,
                        tipos,
                        tipos[0]
                );

                if (tipoEscolhido != null) {
                    String apelido = JOptionPane.showInputDialog("Apelido do alien:");
                    if (apelido != null && !apelido.isEmpty()) {
                        String raca = JOptionPane.showInputDialog("Raça:");
                        if (raca == null) {
                            raca = "";
                        }

                        String vidaTexto = JOptionPane.showInputDialog("Pontos de vida (inteiro):");
                        String forcaTexto = JOptionPane.showInputDialog("Pontos de força (inteiro):");

                        String ataque = JOptionPane.showInputDialog("Ataque:");
                        if (ataque == null) {
                            ataque = "";
                        }

                        String habilidade = JOptionPane.showInputDialog("Habilidade:");
                        if (habilidade == null) {
                            habilidade = "";
                        }

                        try {
                            int vida = Integer.parseInt(vidaTexto);
                            int forca = Integer.parseInt(forcaTexto);

                            Alien novoAlien;
                            if (tipoEscolhido.equals("Alien Supremo")) {
                                String habilidadeSuprema = JOptionPane.showInputDialog("Habilidade suprema:");
                                if (habilidadeSuprema == null) {
                                    habilidadeSuprema = "";
                                }

                                String bonusTexto = JOptionPane.showInputDialog("Bônus de força suprema (inteiro):");
                                int bonusForcaSuprema = Integer.parseInt(bonusTexto);

                                novoAlien = new AlienSupremo(
                                        apelido,
                                        raca,
                                        vida,
                                        forca,
                                        ataque,
                                        habilidade,
                                        habilidadeSuprema,
                                        bonusForcaSuprema
                                );
                            } else {
                                novoAlien = new Alien(
                                        apelido,
                                        raca,
                                        vida,
                                        forca,
                                        ataque,
                                        habilidade
                                );
                            }

                            listaAliens.add(novoAlien);

                            salvarAliensNoArquivo(listaAliens, "dados/aliens.txt");

                            JOptionPane.showMessageDialog(null, tipoEscolhido + " cadastrado e salvo!");
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Pontos de vida, força e bônus supremo precisam ser números inteiros!",
                                    "Erro de entrada",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        } catch (IOException e) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Erro ao salvar em dados/aliens.txt: " + e.getMessage(),
                                    "Erro de arquivo",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }
                    }
                }
            }
        }
    }

    private static void salvarAliensNoArquivo(List<Alien> aliens, String caminho) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho))) {
            for (Alien a : aliens) {
                String tipo;
                if (a instanceof AlienSupremo) {
                    tipo = "SUPREMO";
                } else {
                    tipo = "NORMAL";
                }

                String linha = tipo
                        + "###" + a.getApelido()
                        + "###" + a.getRaca()
                        + "###" + a.getPontosDeVida()
                        + "###" + a.getPontosDeForca()
                        + "###" + a.getAtaque()
                        + "###" + a.getHabilidade();

                if (a instanceof AlienSupremo) {
                    AlienSupremo supremo = (AlienSupremo) a;
                    linha = linha + "###" + supremo.getHabilidadeSuprema() + "###" + supremo.getBonusForcaSuprema();
                }

                bw.write(linha);
                bw.newLine();
            }
        }
    }
}