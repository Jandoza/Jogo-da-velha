package com.jogovelha.view;

import com.jogovelha.model.Jogo; import com.jogovelha.model.Tabuleiro; import com.jogovelha.ai.Minimax;
import javax.swing.*; import java.awt.*; import java.awt.event.*;

public class JogoVelhaGUI extends JFrame {
    private final Jogo jogo=new Jogo(); private final Minimax ai=new Minimax(); private final JButton[][] b=new JButton[3][3]; private final JLabel status=new JLabel("Jogador X começa",JLabel.CENTER); private String modo="2players";
    public JogoVelhaGUI(){ init(); setup(); }
    private void init(){ setLayout(new BorderLayout()); JPanel top=new JPanel(new FlowLayout()); JButton m2=new JButton("2 Jogadores"), me=new JButton("IA Fácil"), mh=new JButton("IA Difícil"), novo=new JButton("Novo Jogo"), rst=new JButton("Reset Stats"); m2.addActionListener(e->setModo("2players")); me.addActionListener(e->setModo("easy")); mh.addActionListener(e->setModo("hard")); novo.addActionListener(e->novoJogo()); rst.addActionListener(e->{ jogo.resetStats(); atualizarStatus(); }); top.add(m2); top.add(me); top.add(mh); top.add(novo); top.add(rst); add(top,BorderLayout.NORTH); status.setFont(new Font("Arial",Font.BOLD,16)); add(status,BorderLayout.SOUTH);
        JPanel grid=new JPanel(new GridLayout(3,3,5,5)); grid.setBorder(BorderFactory.createEmptyBorder(20,20,20,20)); for(int i=0;i<3;i++) for(int j=0;j<3;j++){ JButton bt=new JButton(""); bt.setFont(new Font("Arial",Font.BOLD,48)); bt.addActionListener(new Click(i,j)); b[i][j]=bt; grid.add(bt);} add(grid,BorderLayout.CENTER); atualizarTabuleiro(); }
    private void setup(){ setTitle("Jogo da Velha - Multiplayer"); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); setSize(500,600); setLocationRelativeTo(null); setResizable(false); }
    private void setModo(String m){ this.modo=m; jogo.setModo(m); novoJogo(); }
    private void novoJogo(){ jogo.novoJogo(); atualizarTabuleiro(); atualizarStatus(); }
    private void atualizarTabuleiro(){ Tabuleiro t=jogo.getTabuleiro(); for(int i=0;i<3;i++) for(int j=0;j<3;j++){ char c=t.getCelula(i,j); b[i][j].setText(c==' ' ? "" : String.valueOf(c)); b[i][j].setEnabled(!jogo.isTerminado() && c==' '); if(c=='X') b[i][j].setForeground(new Color(0,100,200)); else if(c=='O') b[i][j].setForeground(new Color(200,0,0)); } }
    private void atualizarStatus(){ if(jogo.isTerminado()){ char v=jogo.getVencedor(); status.setText(v==' ' ? "Empate!" : ("Jogador "+v+" venceu!")); status.setForeground(v==' ' ? Color.ORANGE : Color.GREEN); } else { status.setText("Vez do jogador: "+jogo.getJogadorAtual()); status.setForeground(Color.BLACK); } }
    private void jogadaIA(){ if(jogo.isTerminado()) return; int[] mv = modo.equals("hard") ? ai.melhorJogada(jogo.getTabuleiro()) : movimentoAleatorio(); if(mv[0]!=-1){ jogo.fazerJogada(mv[0],mv[1]); atualizarTabuleiro(); atualizarStatus(); } }
    private int[] movimentoAleatorio(){ for(int i=0;i<3;i++) for(int j=0;j<3;j++) if(jogo.getTabuleiro().estaVazio(i,j)) return new int[]{i,j}; return new int[]{-1,-1}; }
    private class Click implements ActionListener { private final int i,j; Click(int i,int j){ this.i=i; this.j=j; } public void actionPerformed(ActionEvent e){ if(jogo.fazerJogada(i,j)){ atualizarTabuleiro(); atualizarStatus(); if(!jogo.isTerminado() && !modo.equals("2players")){ SwingUtilities.invokeLater(()->{ try{ Thread.sleep(300);}catch(Exception ignored){} jogadaIA(); }); } } } }
    public static void main(String[] a){ SwingUtilities.invokeLater(()->{ try{ UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }catch(Exception ignored){} new JogoVelhaGUI().setVisible(true); }); }
}


