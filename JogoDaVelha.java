package JogoDaVelha;

import java.util.Random;
import java.util.Scanner;

class JogoDaVelha {

    static char[][] tabuleiro = new char[3][3];

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        inicializarTabuleiro();

        char jogadorAtual = 'X'; // 'X' = humano, 'O' = robô
        boolean fimDeJogo = false;

        System.out.println("=== JOGO DA VELHA ===");
        System.out.println("Você é o X. O robô é o O.");

        while (!fimDeJogo) {
            exibirTabuleiro();

            if (jogadorAtual == 'X') {
                jogadaHumano(jogadorAtual);
            } else {
                jogadaCPU(jogadorAtual);
            }

            if (verificarVitoria(jogadorAtual)) {
                exibirTabuleiro();
                System.out.println("O jogador " + jogadorAtual + " venceu!");
                fimDeJogo = true;
            }

            else if (tabuleiroCheio()) {
                exibirTabuleiro();
                System.out.println("Empate! O tabuleiro está cheio.");
                fimDeJogo = true;
            } else {
                jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
            }
        }

        scanner.close();
    }

    static void inicializarTabuleiro() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tabuleiro[i][j] = ' ';
            }
        }
    }

    static void exibirTabuleiro() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tabuleiro[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }

    static void jogadaHumano(char jogador) {
        int linha, coluna;

        while (true) {
            System.out.print("Jogador " + jogador + ", digite a linha (0-2): ");
            linha = lerInteiro();
            System.out.print("Jogador " + jogador + ", digite a coluna (0-2): ");
            coluna = lerInteiro();

            if (posicaoValida(linha, coluna) && posicaoLivre(linha, coluna)) {
                tabuleiro[linha][coluna] = jogador;
                break;
            } else {
                System.out.println("Posição inválida ou ocupada. Tente novamente.");
            }
        }
    }

    static int lerInteiro() {
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    static boolean posicaoValida(int linha, int coluna) {
        return linha >= 0 && linha < 3 && coluna >= 0 && coluna < 3;
    }

    static boolean posicaoLivre(int linha, int coluna) {
        return tabuleiro[linha][coluna] == ' ';
    }

    static void jogadaCPU(char jogador) {
        int linha, coluna;
        do {
            linha = random.nextInt(3);
            coluna = random.nextInt(3);
        } while (!posicaoLivre(linha, coluna));

        tabuleiro[linha][coluna] = jogador;
        System.out.println("CPU jogou na posição (" + linha + ", " + coluna + ")");
    }

    static boolean verificarVitoria(char jogador) {
        // Linhas
        for (int i = 0; i < 3; i++) {
            if (tabuleiro[i][0] == jogador && tabuleiro[i][1] == jogador && tabuleiro[i][2] == jogador) {
                return true;
            }
        }

        for (int j = 0; j < 3; j++) {
            if (tabuleiro[0][j] == jogador && tabuleiro[1][j] == jogador && tabuleiro[2][j] == jogador) {
                return true;
            }
        }

        if (tabuleiro[0][0] == jogador && tabuleiro[1][1] == jogador && tabuleiro[2][2] == jogador) {
            return true;
        }

        if (tabuleiro[0][2] == jogador && tabuleiro[1][1] == jogador && tabuleiro[2][0] == jogador) {
            return true;
        }
        return false;
    }

    static boolean tabuleiroCheio() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tabuleiro[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
