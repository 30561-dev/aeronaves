package model;

import enums.ClasseVoo;
import enums.TipoMotor;

/*
 * SUBCLASSE DE AERONAVE.
 * Conceito avaliado: HERANÇA.
 */
public class AviaoComercial extends Aeronave {

    private int qtdMotores;
    private double autonomiaHoras;

    /*
     * Construtor da subclasse.
     * Utiliza super() para enviar os atributos herdados
     * para a superclasse.
     */
    public AviaoComercial(String modelo,
                          int capacidade,
                          double alcanceKm,
                          TipoMotor tipoMotor,
                          ClasseVoo classeVoo,
                          int qtdMotores,
                          double autonomiaHoras) {

        super(modelo, capacidade, alcanceKm, tipoMotor, classeVoo);

        this.qtdMotores = qtdMotores;
        this.autonomiaHoras = autonomiaHoras;
    }

    /*
     * OVERRIDE
     * Implementação do método abstrato da superclasse.
     */
    @Override
    public void decolar() {
        System.out.println("O avião iniciou a decolagem.");
    }

    /*
     * OVERRIDE
     * Sobrescreve o método da superclasse e adiciona
     * informações específicas do avião comercial.
     */
    @Override
    public void exibirFicha() {

        super.exibirFicha();

        System.out.println("Quantidade de motores: " + qtdMotores);
        System.out.println("Autonomia: " + autonomiaHoras + " horas");
    }

    /*
     * OVERLOAD
     * Mesmo nome do método decolar(),
     * porém com parâmetros diferentes.
     */
    public void decolar(int altitudePes) {
        System.out.println(
                "O avião decolou até "
                        + altitudePes
                        + " pés de altitude."
        );
    }

    public int getQtdMotores() {
        return qtdMotores;
    }

    public double getAutonomiaHoras() {
        return autonomiaHoras;
    }
}