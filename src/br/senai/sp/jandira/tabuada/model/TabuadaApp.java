package br.senai.sp.jandira.tabuada.model;

import java.util.Scanner;

public class TabuadaApp {

    public int multiplicando;
    public int multiplicadorInicial;
    public int multiplicadorFinal;
    public String[] tabuada;


    public void receberDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("-------------------------");
        System.out.println("CALCULADORA DE TABUADA");
        System.out.println("-------------------------");

        System.out.print("Insira o multiplicando: ");
        multiplicando = leitor.nextInt();

        System.out.print("Insira o multiplicador inicial: ");
        multiplicadorInicial = leitor.nextInt();

        System.out.print("Insira o multiplicador final: ");
        multiplicadorFinal = leitor.nextInt();


        calcularTabuada();
    }

        public String[] calcularTabuada() {
        int apoio = 0;

        if (multiplicadorFinal < multiplicadorInicial){
        apoio = multiplicadorFinal;
        multiplicadorFinal = multiplicadorInicial;
        multiplicadorInicial = apoio;
        }

        int tamanho = multiplicadorFinal - multiplicadorInicial + 1;
        tabuada = new String[tamanho];

        int i = 0;
        while (i < tamanho) {
            int produto = multiplicando * multiplicadorInicial;
            tabuada[i] = multiplicando + " X " + multiplicadorInicial + " = " + produto;
            multiplicadorInicial = multiplicadorInicial + 1;
            i = i + 1;

        }

        return tabuada;
        //exibirTabuada();
        }

        public void exibirTabuada(){

        System.out.println();
        System.out.println("********** RESULTADOS **********");
        System.out.println();

            int i = 0;
            while (i < tabuada.length){
                System.out.println(tabuada[i]);
                i++; // Mesma coisa que o i = i + 1 //
                System.out.println("---------------------");
            }

            }

    }


