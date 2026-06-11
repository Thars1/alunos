package com.orientacaoobjetos.entity;

import java.util.Scanner;

public class Aluno {
// criar atributos e classes referentes aaluno

    private String nome;
    private int idade;
    private double[] nota;
    private int quantidadeProvas;
    private String turma;
    private double total;
    private double media;
    // Construtor
    public Aluno(String nome, int idade){
        this.nome = nome;
        this.idade = idade;

    }

    public String getNome() {
        return nome;
    }


    public void setQuantidadeProvas(int quantidadeProvas) {
        this.quantidadeProvas = quantidadeProvas;
        this.nota = new double[quantidadeProvas];
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) throws Exception {
        this.idade = validarIdade(idade);
    }

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public double getMedia() {
        return media;
    }
    public int validarIdade(int idade) throws Exception {
        if (idade<=5){
            throw new Exception( "A idade "+idade+" não é valida, por favor digite um idade maior que 5");
        }
        return idade;
    }

    public void addNota() throws Exception {
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i <quantidadeProvas ; i++) {
            double notaAtual = 1;

                System.out.println("Fale a nota: ");
                notaAtual = validarNota(scanner.nextDouble());// Nesta parte eu faria com o Do while,
            // mas como aprendemos o throw exception, estou usando ele para treinar


            nota[i]= notaAtual;
            total += notaAtual;
        }
        media = total/quantidadeProvas;
    }
    public double validarNota(double nota) throws Exception {
        if(nota<0|| nota>10){
            throw new Exception("A nota "+nota+" é invalida, por favor tente reiniciar o programa digitando uma nota entre 10 e 0");

        } else {
            return nota;
        }
    }

    @Override
    public String toString() {
        return "\nNome: "+nome+"\nIdade:"+idade+" \nMédia: "+media;
    }
}
