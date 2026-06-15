package app;

import enums.ClasseVoo;
import enums.TipoMotor;
import model.AviaoComercial;

/*
 * Classe principal responsável pelos testes do sistema.
 */
public class Main {

    public static void main(String[] args) {

        AviaoComercial aviao1 = new AviaoComercial(
                "Airbus A350-900",
                350,
                15000,
                TipoMotor.TURBOFAN,
                ClasseVoo.INTERNACIONAL,
                2,
                18
        );

        AviaoComercial aviao2 = new AviaoComercial(
                "Boeing 787 Dreamliner",
                296,
                14140,
                TipoMotor.TURBOFAN,
                ClasseVoo.INTERNACIONAL,
                2,
                17
        );

        System.out.println("===== AVIÃO 1 =====");
        aviao1.exibirFicha();
        aviao1.decolar();
        aviao1.decolar(39000);
        aviao1.pousar();

        System.out.println();

        System.out.println("===== AVIÃO 2 =====");
        aviao2.exibirFicha();
        aviao2.decolar();
        aviao2.decolar(41000);
        aviao2.pousar();

        System.out.println();

        /*
         * Comparação utilizando getters.
         * Exigência do trabalho.
         */
        System.out.println("===== COMPARAÇÃO =====");

        if (aviao1.getAlcanceKm() > aviao2.getAlcanceKm()) {
            System.out.println(
                    aviao1.getModelo()
                            + " possui maior alcance."
            );
        } else {
            System.out.println(
                    aviao2.getModelo()
                            + " possui maior alcance."
            );
        }
    }
}