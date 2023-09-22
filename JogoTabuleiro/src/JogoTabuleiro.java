
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class JogoTabuleiro extends JFrame {
    private JPanel tabuleiro;
    private JButton[][] cells;
    private int jogadorX;
    private int jogadorY;
    private Wumpus wumpus;
   // private boolean lanternaAcesa;
    //private boolean objetoPego;

    public JogoTabuleiro() {
        setTitle("Tabuleiro com Jogador");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(150, 150); // Aumentamos a altura para acomodar os botões

        tabuleiro = new JPanel(new GridLayout(15, 15));
        cells = new JButton[15][15];

        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 15; j++) {
                cells[i][j] = new JButton("?");
                tabuleiro.add(cells[i][j]);
            }
        }

        add(tabuleiro);

        jogadorX = 14;
        jogadorY = 0;
        cells[jogadorX][jogadorY].setText("P"); // O jogador é representado por "P"

        //lanternaAcesa = false;
        //  objetoPego = false;

        // Adicionando botões para interações do jogador
        JPanel botoes = new JPanel();
        JButton moverCima = new JButton("Mover Cima");
        JButton moverBaixo = new JButton("Mover Baixo");
        JButton moverEsquerda = new JButton("Mover Esquerda");
        JButton moverDireita = new JButton("Mover Direita");
        JButton atirarFlecha = new JButton("Atirar Flecha");
        JButton acenderLanterna = new JButton("Acender Lanterna");
        JButton pegarObjetivo = new JButton("Pegar Objetivo");
        JButton soltarObjeto = new JButton("Soltar Objeto");
        JButton debug = new JButton("Debug");

        debug.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                debug();
            }
        });

        moverCima.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                moveJogador(KeyEvent.VK_UP);
            }
        });
        moverBaixo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                moveJogador(KeyEvent.VK_DOWN);
            }
        });
        moverEsquerda.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                moveJogador(KeyEvent.VK_LEFT);
            }
        });
        moverDireita.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                moveJogador(KeyEvent.VK_RIGHT);
            }
        });
        atirarFlecha.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                atirarFlecha();
            }
        });
        acenderLanterna.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                acenderLanterna();
            }
        });
        pegarObjetivo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pegarObjetivo();
            }
        });
        soltarObjeto.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                soltarObjeto();
            }
        });

        botoes.add(moverCima);
        botoes.add(moverBaixo);
        botoes.add(moverEsquerda);
        botoes.add(moverDireita);
        botoes.add(atirarFlecha);
        botoes.add(acenderLanterna);
        botoes.add(pegarObjetivo);
        botoes.add(soltarObjeto);
        botoes.add(debug);

        add(botoes, BorderLayout.SOUTH);

        tabuleiro.setFocusable(true);
        tabuleiro.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                moveJogador(key);
            }
        });
    }

    private void moveJogador(int key) {
        // Implemente a lógica para mover o jogador aqui, similar à versão anterior
        //mover jogador
        if (key == KeyEvent.VK_UP) {
            if (jogadorX > 0) {
                cells[jogadorX][jogadorY].setText("?");
                jogadorX--;
                cells[jogadorX][jogadorY].setText("P");
            }
        } else if (key == KeyEvent.VK_DOWN) {
            if (jogadorX < 14) {
                cells[jogadorX][jogadorY].setText("?");
                jogadorX++;
                cells[jogadorX][jogadorY].setText("P");
            }
        } else if (key == KeyEvent.VK_LEFT) {
            if (jogadorY > 0) {
                cells[jogadorX][jogadorY].setText("?");
                jogadorY--;
                cells[jogadorX][jogadorY].setText("P");
            }
        } else if (key == KeyEvent.VK_RIGHT) {
            if (jogadorY < 14) {
                cells[jogadorX][jogadorY].setText("?");
                jogadorY++;
                cells[jogadorX][jogadorY].setText("P");
            }
        }

    }

    private void atirarFlecha() {
        // Implemente a lógica para atirar uma flecha aqui
    }

    private void acenderLanterna() {
        // Implemente a lógica para acender a lanterna aqui
    }

    private void pegarObjetivo() {
        // Implemente a lógica para pegar um objetivo aqui
    }

    private void soltarObjeto() {
        // Implemente a lógica para soltar um objeto aqui
    }
    
    private void debug() {
        // Implemente a lógica para revelar a posição do wumpus aqui
        wumpus.tornarVisivel();
        // Atualize a interface gráfica de acordo com a posição visível do wumpus
        atualizarTabuleiro();
    }

    private void atualizarTabuleiro() {
        // Itere por todas as células do tabuleiro
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 15; j++) {
                if (wumpus.isVisivel() && i == wumpus.getPosX() && j == wumpus.getPosY()) {
                    // Se o wumpus estiver visível e estiver na posição (i, j), mostre uma imagem de wumpus
                    cells[i][j].setText("W");
                } else {
                    // Caso contrário, mostre uma imagem padrão ou mantenha em branco
                    cells[i][j].setText("P");
                }
            }
        }
    }
    
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JogoTabuleiro jogo = new JogoTabuleiro();
            jogo.setVisible(true);
        });
    }
}
