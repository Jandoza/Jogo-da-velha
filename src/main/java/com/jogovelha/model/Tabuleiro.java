package com.jogovelha.model;

public class Tabuleiro {
    private final char[][] t = new char[3][3];
    private static final char V = ' ';
    public Tabuleiro(){ limpar(); }
    public void limpar(){ for(int i=0;i<3;i++) for(int j=0;j<3;j++) t[i][j]=V; }
    public boolean fazerJogada(int i,int j,char s){ if(i<0||i>=3||j<0||j>=3) return false; if(t[i][j]!=V) return false; t[i][j]=s; return true; }
    public boolean verificarVitoria(char s){ for(int i=0;i<3;i++){ if(t[i][0]==s&&t[i][1]==s&&t[i][2]==s) return true; if(t[0][i]==s&&t[1][i]==s&&t[2][i]==s) return true; } if(t[0][0]==s&&t[1][1]==s&&t[2][2]==s) return true; return t[0][2]==s&&t[1][1]==s&&t[2][0]==s; }
    public boolean verificarEmpate(){ for(int i=0;i<3;i++) for(int j=0;j<3;j++) if(t[i][j]==V) return false; return true; }
    public boolean estaVazio(int i,int j){ return t[i][j]==V; }
    public char getCelula(int i,int j){ return t[i][j]; }
    public Tabuleiro copiar(){ Tabuleiro c=new Tabuleiro(); for(int i=0;i<3;i++) for(int j=0;j<3;j++) c.t[i][j]=this.t[i][j]; return c; }
}


