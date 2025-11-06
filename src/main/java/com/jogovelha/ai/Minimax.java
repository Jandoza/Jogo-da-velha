package com.jogovelha.ai;

import com.jogovelha.model.Tabuleiro;

public class Minimax {
    private static final char IA='O', HUM='X';
    public int[] melhorJogada(Tabuleiro t){ int best=Integer.MIN_VALUE; int[] move={-1,-1}; for(int i=0;i<3;i++) for(int j=0;j<3;j++) if(t.estaVazio(i,j)){ Tabuleiro c=t.copiar(); c.fazerJogada(i,j,IA); int p=minimax(c,0,false); if(p>best){ best=p; move=new int[]{i,j}; } } return move; }
    private int minimax(Tabuleiro t,int d,boolean max){ if(t.verificarVitoria(IA)) return 10-d; if(t.verificarVitoria(HUM)) return -10+d; if(t.verificarEmpate()) return 0; if(max){ int best=Integer.MIN_VALUE; for(int i=0;i<3;i++) for(int j=0;j<3;j++) if(t.estaVazio(i,j)){ Tabuleiro c=t.copiar(); c.fazerJogada(i,j,IA); best=Math.max(best,minimax(c,d+1,false)); } return best; } else { int worst=Integer.MAX_VALUE; for(int i=0;i<3;i++) for(int j=0;j<3;j++) if(t.estaVazio(i,j)){ Tabuleiro c=t.copiar(); c.fazerJogada(i,j,HUM); worst=Math.min(worst,minimax(c,d+1,true)); } return worst; } }
}


