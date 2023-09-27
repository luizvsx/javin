package trabalhofinal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;


import javax.imageio.ImageIO;

public class JogoTabuleiro extends JFrame implements ActionListener {
    private Arqueiro arqueiro;
    private JButton jogar, sair, dificuldade, debug, acender;
    private JButton bAtacar, bSoltar, bPegar, bNorte, bSul, bOeste, bLeste;

    public JogoTabuleiro() {
        
        boasVindas();
        this.arqueiro = new Arqueiro("arqueiro", 0, 7, 100);
        
        
    }
   private void boasVindas() {
        JFrame frame = new JFrame("Boas Vindas Ao Jogo De Tabuleiro");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 100);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        
        // Criar botões
        jogar = new JButton("Jogar");
        debug = new JButton("Debug");
        dificuldade = new JButton("Dificuldade");
        sair = new JButton("Sair");

        // Adicione um ActionListener para cada botão
        jogar.addActionListener(this);
        debug.addActionListener(this);
        dificuldade.addActionListener(this);
        sair.addActionListener(this);

        JPanel panel = new JPanel();

        // Defina o layout do painel como FlowLayout
        panel.setLayout(new FlowLayout());

        // Adicione os botões ao painel
        panel.add(jogar);
        panel.add(debug);
        panel.add(dificuldade);
        panel.add(sair);

        // Adicione o painel ao conteúdo do JFrame
        frame.getContentPane().add(panel);

        // Torne o JFrame visível
        frame.setVisible(true);
        
        //inicar frame de botoes
        botoes();
        
    }
   private void botoes() {
    JPanel painelDosBotoes = new JPanel();
    painelDosBotoes.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 2));
    painelDosBotoes.setLayout(new GridLayout(0, 2));
    
    // Botoes de comandos
    JPanel comandos = new JPanel();
    comandos.setLayout(new GridLayout(3, 0));
    comandos.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 2));
    bAtacar = new JButton("Atacar");
    bAtacar.addActionListener(this);
    comandos.add(bAtacar);
    bPegar = new JButton("Pegar");
    bPegar.addActionListener(this);
    comandos.add(bPegar);
    bSoltar = new JButton("Soltar");
    bSoltar.addActionListener(this);
    comandos.add(bSoltar);

    // Botão "Acender L"
    acender = new JButton("Acender L");
    acender.addActionListener(this);
    comandos.add(acender);

    painelDosBotoes.add(comandos);

    // Botoes de movimento
    JPanel movimentos = new JPanel();
    movimentos.setLayout(new BorderLayout());
    movimentos.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 2));
    bNorte = new JButton("Norte");
    bNorte.addActionListener(this);
    movimentos.add(bNorte, BorderLayout.NORTH);
    bSul = new JButton("Sul");
    bSul.addActionListener(this);
    movimentos.add(bSul, BorderLayout.SOUTH);
    bLeste = new JButton("Leste");
    bLeste.addActionListener(this);
    movimentos.add(bLeste, BorderLayout.EAST);
    bOeste = new JButton("Oeste");
    bOeste.addActionListener(this);
    movimentos.add(bOeste, BorderLayout.WEST);

    painelDosBotoes.add(movimentos);

    // Adicione o painel de botões à janela principal
    getContentPane().add(painelDosBotoes);
    pack();
}

   
   @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == jogar) {
            // Coloque o código que deseja executar quando o botão "Jogar" for clicado aqui
            jogar();
        } else if (ae.getSource() == debug) {
            // Coloque o código para o botão "Debug" aqui
            System.out.println("Botão 'Debug' foi clicado!");
        } else if (ae.getSource() == dificuldade) {
            // Coloque o código para o botão "Dificuldade" aqui
            Dificuldade();
        } else if (ae.getSource() == sair) {
            // Coloque o código para o botão "Sair" aqui
            Sair();
        }else if(ae.getSource() == bPegar) {
            bPegar();
	} else if (ae.getSource() == bSoltar) {
           bSoltar();
	} else if (ae.getSource() == bNorte) { 
            bNorte();
	} else if (ae.getSource() == bSul) {
            bSul();
	} else if (ae.getSource() == bLeste) {
            bLeste();
	} else if (ae.getSource() == bOeste) {
            bOeste();
	} else if (ae.getSource() == bAtacar) {
            atirarFlecha();
	} else if (ae.getSource() == acender) {
            acender();
	}
        repaint();
        
    }
    private void bNorte() {
        arqueiro.mover(arqueiro.getX(), arqueiro.getY() - 1);
        repaint();
    }

    private void bSul() {
        arqueiro.mover(arqueiro.getX(), arqueiro.getY() + 1);
        repaint();
    }

    private void bLeste() {
        arqueiro.mover(arqueiro.getX() + 1, arqueiro.getY());
        repaint();
    }

    private void bOeste() {
        arqueiro.mover(arqueiro.getX() - 1, arqueiro.getY());
        repaint();
    }


    private void atirarFlecha() {
        // Implemente a lógica para atirar uma flecha aqui
    }

    private void acender() {
        // Implemente a lógica para acender a lanterna aqui
    }

    private void bPegar() {
        // Implemente a lógica para pegar um objetivo aqui
    }

    private void bSoltar() {
        // Implemente a lógica para soltar um objeto aqui
    }
    public void jogar(){
        initGUI();
        
    }
    public void debug(){
        //implementar pra mostrar todo mapa
    }
    public void Dificuldade(){
        JPanel difi = new JPanel();
        difi.setVisible(true);
    }
   public void Sair(){
       //implementar para sair
       dispose();
   }
   public void initGUI() {
        
        JFrame frame = new JFrame();
        frame.setUndecorated(true);
        frame.setBounds(10, 10, 512, 512);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel boardPanel = new JPanel() {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard(g);
                drawCharacter(g, "arqueiro",arqueiro.getX(), arqueiro.getY()); 
               
                
                 
            // Criar o wumpus em uma posição aleatória única
            int x = (int) (Math.random() * 8);
            int y = (int) (Math.random() * 8);
            drawCharacter(g, "wumpus2", x, y);
            Wumpus wumpus = new Wumpus("wumpus", x, y, 100);

            // Criar as posições para o fedor ao redor do wumpus
            int[] offsetsX = {1, -1, 0, 0};
            int[] offsetsY = {0, 0, 1, -1};
            for (int i = 0; i < 4; i++) {
                int newX = x + offsetsX[i];
                int newY = y + offsetsY[i];
                drawCharacter(g, "fedor", newX, newY);
            }

            // Criar o poço em uma posição aleatória única
            do {
                x = (int) (Math.random() * 8);
                y = (int) (Math.random() * 8);
            } while (x == wumpus.getX() && y == wumpus.getY()); // Garante que não seja a mesma posição que o wumpus
            drawCharacter(g, "poço2", x, y);

            // Criar as posições para a brisa ao redor do poço
            for (int i = 0; i < 4; i++) {
                int newX = x + offsetsX[i];
                int newY = y + offsetsY[i];
                drawCharacter(g, "brisa", newX, newY);
            }

            // Criar a madeira em uma posição aleatória única
            do {
                x = (int) (Math.random() * 8);
                y = (int) (Math.random() * 8);
            } while ((x == wumpus.getX() && y == wumpus.getY()) || (x == wumpus.getX() && y == wumpus.getY())); // Garante que não seja a mesma posição que o wumpus nem o poço
            drawCharacter(g, "madeira2", x, y);

            // Criar o ouro em uma posição aleatória única
            do {
             
                x = (int) (Math.random() * 8);
                y = (int) (Math.random() * 8);
            } while ((x == wumpus.getX() && y == wumpus.getY()) || (x == wumpus.getX() && y == wumpus.getY()) || (x == wumpus.getX() && y == wumpus.getY())); // Garante que não seja a mesma posição que o wumpus, o poço nem a madeira
            drawCharacter(g, "ouro", x, y);
                
            }
        };

        frame.add(boardPanel);
        frame.setVisible(true);
    }

    // Método para desenhar o tabuleiro
    public static void drawBoard(Graphics g) {
        boolean white = true;
        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                if (white) {
                    g.setColor(Color.gray);
                } else {
                    g.setColor(Color.WHITE);
                }
                g.fillRect(x * 64, y * 64, 64, 64);
                white = !white;
            }
            white = !white;
        }
    }

    // Método para desenhar um personagem na posição (x, y)
   public static void drawCharacter(Graphics g, String character, int x, int y) {
    try {
        String filePath = ("C:\\Users\\luizv\\Downloads\\aed-main\\TrabalhoFinal\\src\\imagens\\" + character.toLowerCase() + ".png");
        File file = new File(filePath);

        if (file.exists()) {
            BufferedImage characterImage = ImageIO.read(file);
            g.drawImage(characterImage, x * 64, y * 64, 64, 64, null);
        } else {
            System.err.println("Arquivo não encontrado: " + filePath);
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
  }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                JogoTabuleiro jp = new JogoTabuleiro();
                jp.setVisible(true);
            }
        });
    }
}

  
