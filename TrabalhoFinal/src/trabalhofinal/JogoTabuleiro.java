package trabalhofinal;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.LinkedList;

public class JogoTabuleiro extends JFrame implements ActionListener{
    LinkedList<Personagem> ps = new LinkedList<>();
    private JPanel tabuleiro;
    private Boolean[][] cells;  
    private boolean lanternaAcesa;
    private boolean objetoPego;

    public JogoTabuleiro() {
        
       initGUI();
       createPersonagem();
    }
    public void createPersonagem(){
        Personagem wumpus = new Wumpus("wumpus",5,6, ps,100);
        Personagem arqueiro = new Arqueiro("arqueiro",0,14, ps,100);
    }
    
    public void initGUI(){
        JFrame frame = new JFrame();
        frame.setBounds(10, 10, 512, 512);
        frame.setUndecorated(true);
        tabuleiro = new JPanel(){
            @Override
            public void paint(Graphics g){
                for(int i = 0; i < 15; i++){
                    for(int j = 0; j < 15; j++){
                    g.setColor(Color.white);
                    
                     g.fillRect(i*64, j*64, 64, 64);
                }
                }
            }
        };
        frame.add(tabuleiro);
        frame.setDefaultCloseOperation(3);
        frame.setVisible(true);
       
        lanternaAcesa = false;
        objetoPego = false;

        // Adicionando botões para interações do jogador
        JPanel botoes = new JPanel();
        botoes.setSize(300, 300);
        botoes.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 2));
	botoes.setLayout(new GridLayout(0, 2));
        JButton moverCima = new JButton("Mover Cima");
        JButton moverBaixo = new JButton("Mover Baixo");
        JButton moverEsquerda = new JButton("Mover Esquerda");
        JButton moverDireita = new JButton("Mover Direita");
        JButton atirarFlecha = new JButton("Atirar Flecha");
        JButton acenderLanterna = new JButton("Acender Lanterna");
        JButton pegarObjetivo = new JButton("Pegar Objetivo");
        JButton soltarObjeto = new JButton("Soltar Objeto");
        add(botoes);
        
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

   public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
        
            @Override
            public void run() {
            	JogoTabuleiro jp = new JogoTabuleiro();
                jp.setVisible(true);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}

