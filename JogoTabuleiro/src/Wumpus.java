public class Wumpus {
    private int posX;
    private int posY;
    private boolean visivel;

    public Wumpus() {
        // Inicialize o monstro em uma posição aleatória (você pode ajustar os limites)
        posX = (int) (Math.random() * 15); // 15 representa o número de colunas do tabuleiro
        posY = (int) (Math.random() * 15); // 15 representa o número de linhas do tabuleiro
        visivel = false; // O monstro começa escondido
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public boolean isVisivel() {
        return visivel;
    }

    public void tornarVisivel() {
        visivel = true;
    }
}
