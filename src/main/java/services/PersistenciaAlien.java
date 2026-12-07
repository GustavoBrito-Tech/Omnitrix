package services;

import Models.Alien;
import Models.AlienSupremo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class PersistenciaAlien {
    private static final String SEPARADOR = "###";

    public void salvarAliens(String caminhoArquivo, List<Alien> aliens) throws IOException {
        File arquivo = new File(caminhoArquivo);
        if (arquivo.getParentFile() != null) {
            arquivo.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivo))) {
            for (Alien alien : aliens) {
                String linha;
                if (alien instanceof AlienSupremo supremo) {
                    linha = String.join(
                            SEPARADOR,
                            "SUPREMO",
                            supremo.getApelido(),
                            supremo.getRaca(),
                            String.valueOf(supremo.getPontosDeVida()),
                            String.valueOf(supremo.getPontosDeForca()),
                            supremo.getAtaque(),
                            supremo.getHabilidade(),
                            supremo.getHabilidadeSuprema(),
                            String.valueOf(supremo.getBonusForcaSuprema())
                    );
                } else {
                    linha = String.join(
                            SEPARADOR,
                            "COMUM",
                            alien.getApelido(),
                            alien.getRaca(),
                            String.valueOf(alien.getPontosDeVida()),
                            String.valueOf(alien.getPontosDeForca()),
                            alien.getAtaque(),
                            alien.getHabilidade()
                    );
                }
                writer.write(linha);
                writer.newLine();
            }
        }
    }

    public List<Alien> carregarAliens(String caminhoArquivo) throws IOException {
        List<Alien> aliens = new ArrayList<>();
        File arquivo = new File(caminhoArquivo);
        if (!arquivo.exists()) {
            return aliens;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.isBlank()) {
                    continue;
                }
                String[] partes = linha.split(Pattern.quote(SEPARADOR));

                if (partes.length >= 7 && "SUPREMO".equals(partes[0].trim())) {
                    if (partes.length == 9) {
                        String apelido = partes[1].trim();
                        String raca = partes[2].trim();
                        int vida = Integer.parseInt(partes[3].trim());
                        int forca = Integer.parseInt(partes[4].trim());
                        String ataque = partes[5].trim();
                        String habilidade = partes[6].trim();
                        String habilidadeSuprema = partes[7].trim();
                        int bonusForca = Integer.parseInt(partes[8].trim());
                        aliens.add(new AlienSupremo(apelido, raca, vida, forca, ataque, habilidade, habilidadeSuprema, bonusForca));
                    }
                } else if (partes.length >= 7 && "COMUM".equals(partes[0].trim())) {
                    String apelido = partes[1].trim();
                    String raca = partes[2].trim();
                    int vida = Integer.parseInt(partes[3].trim());
                    int forca = Integer.parseInt(partes[4].trim());
                    String ataque = partes[5].trim();
                    String habilidade = partes[6].trim();
                    aliens.add(new Alien(apelido, raca, vida, forca, ataque, habilidade));
                } else if (partes.length == 6) {
                    // Compatibilidade caso exista arquivo antigo sem o prefixo COMUM/SUPREMO
                    String apelido = partes[0].trim();
                    String raca = partes[1].trim();
                    int vida = Integer.parseInt(partes[2].trim());
                    int forca = Integer.parseInt(partes[3].trim());
                    String ataque = partes[4].trim();
                    String habilidade = partes[5].trim();
                    aliens.add(new Alien(apelido, raca, vida, forca, ataque, habilidade));
                }
            }
        }

        return aliens;
    }
}