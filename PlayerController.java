package controller;

import bibliotecaGen_Lista.ListaGenerica;
import model.Musica;

public class PlayerController {

    
    public void adicionaMusica(ListaGenerica<Musica> lista, String musica) {
        String[] partes = musica.split(";");
        if (partes.length != 3) {
            throw new IllegalArgumentException("Formato inválido! Use: nome;artista;duracao");
        }

        String nome = partes[0];
        String artista = partes[1];
        int duracao = Integer.parseInt(partes[2]);

        Musica nova = new Musica(nome, artista, duracao);

        if (lista.isEmpty()) {
            lista.addFirst(nova);
        } else {
            lista.addLast(nova);
        }
    }

    
    public void removeMusica(ListaGenerica<Musica> lista, int posicao) {
        if (lista.isEmpty()) {
            throw new RuntimeException("A playlist está vazia! Nada a remover.");
        }
        if (posicao < 0 || posicao >= lista.size()) {
            throw new IndexOutOfBoundsException("Posição inválida.");
        }

        ListaGenerica<Musica> nova = new ListaGenerica<>();
        for (int i = 0; i < lista.size(); i++) {
            if (i != posicao) {
                nova.addLast(lista.get(i));
            }
        }

        lista.clean();
        for (int i = 0; i < nova.size(); i++) {
            lista.addLast(nova.get(i));
        }
    }

   
    public void executaPlaylist(ListaGenerica<Musica> lista) {
        if (lista.isEmpty()) {
            throw new RuntimeException("A playlist está vazia! Não há músicas para reproduzir.");
        }

        System.out.println("\n Iniciando reprodução da playlist:\n");

        for (int i = 0; i < lista.size(); i++) {
            Musica m = lista.get(i);
            System.out.println(m.toString());

            try {
                Thread.sleep(1000); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("\nFim da playlist!");
    }
}
