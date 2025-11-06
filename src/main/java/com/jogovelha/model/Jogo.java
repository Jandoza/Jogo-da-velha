package com.jogovelha.model;

public class Jogo {
    private final Tabuleiro tabuleiro = new Tabuleiro();
    private char jogadorAtual='X'; private boolean terminado=false; private char vencedor=' ';
    private int vX=0,vO=0,emp=0; private String modo="2players";
    public void novoJogo(){ tabuleiro.limpar(); jogadorAtual='X'; terminado=false; vencedor=' '; }
    public boolean fazerJogada(int i,int j){ if(terminado||!tabuleiro.fazerJogada(i,j,jogadorAtual)) return false; if(tabuleiro.verificarVitoria(jogadorAtual)){ terminado=true; vencedor=jogadorAtual; if(jogadorAtual=='X') vX++; else vO++; return true;} if(tabuleiro.verificarEmpate()){ terminado=true; vencedor=' '; emp++; return true;} alternar(); return true; }
    private void alternar(){ jogadorAtual = (jogadorAtual=='X')?'O':'X'; }
    public Tabuleiro getTabuleiro(){ return tabuleiro; } public char getJogadorAtual(){ return jogadorAtual; } public boolean isTerminado(){ return terminado; } public char getVencedor(){ return vencedor; }
    public int getVX(){ return vX; } public int getVO(){ return vO; } public int getEmp(){ return emp; }
    public String getModo(){ return modo; } public void setModo(String m){ this.modo=m; }
    public void resetStats(){ vX=0; vO=0; emp=0; }
}


