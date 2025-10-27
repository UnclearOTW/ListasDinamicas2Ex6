package view;

import bibliotecaGen_Lista.ListaGenerica;
import controller.PlayerController;
import model.Musica;
import java.util.Scanner;

public class PrincipalMusica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaGenerica<Musica> playlist = new ListaGenerica<>();
        PlayerController controller = new PlayerController();

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("MENU");
            System.out.println("1 - Adicionar música");
            System.out.println("2 - Remover música");
            System.out.println("3 - Executar playlist");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.println("\nDigite a música no formato: nome;artista;duracao");
                    String musica = sc.nextLine();
                    controller.adicionaMusica(playlist, musica);
                    System.out.println("Música adicionada!");
                    break;

                case 2:
                    if (playlist.isEmpty()) {
                        System.out.println("Playlist vazia.");
                    } else {
                        System.out.println("Digite a posição da música a remover (0 até " + (playlist.size() - 1) + "):");
                        int pos = sc.nextInt();
                        controller.removeMusica(playlist, pos);
                        System.out.println("Música removida!");
                    }
                    break;

                case 3:
                    try {
                        controller.executaPlaylist(playlist);
                    } catch (RuntimeException e) {
                        System.out.println( e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
