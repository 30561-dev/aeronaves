package model;

import enums.ClasseVoo;
import enums.TipoMotor;

/*
 * CLASSE ABSTRATA
 * Representa uma aeronave genérica.
 * Conceito avaliado: CLASSE ABSTRATA.
 */
public abstract class Aeronave {

    private String modelo;
    private int capacidade;
    private double alcanceKm;

    // ENUMS utilizados como atributos da superclasse
    private TipoMotor tipoMotor;
    private ClasseVoo classeVoo;

    /*
     * Construtor da superclasse.
     */
    public Aeronave(String modelo,
                    int capacidade,
                    double alcanceKm,
                    TipoMotor tipoMotor,
                    ClasseVoo classeVoo) {

        this.modelo = modelo;
        this.capacidade = capacidade;
        this.alcanceKm = alcanceKm;
        this.tipoMotor = tipoMotor;
        this.classeVoo = classeVoo;
    }

    /*
     * Método abstrato que será implementado pela subclasse.
     * Conceito avaliado: CLASSE ABSTRATA.
     */
    public abstract void decolar();

    /*
     * Método concreto responsável por simular um pouso.
     */
    public void pousar() {
        System.out.println(modelo + " pousou com sucesso.");
    }

    /*
     * Método concreto responsável por exibir as informações
     * básicas da aeronave.
     */
    public void exibirFicha() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Capacidade: " + capacidade + " passageiros");
        System.out.println("Alcance: " + alcanceKm + " km");
        System.out.println("Tipo de Motor: " + tipoMotor);
        System.out.println("Classe do Voo: " + classeVoo.getNomeExibicao());
    }

    public String getModelo() {
        return modelo;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public double getAlcanceKm() {
        return alcanceKm;
    }

    public TipoMotor getTipoMotor() {
        return tipoMotor;
    }

    public ClasseVoo getClasseVoo() {
        return classeVoo;
    }
}