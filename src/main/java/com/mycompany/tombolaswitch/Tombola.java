/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.tombolaswitch;

/**
 *
 * @author rcg
 */
import java.util.Scanner;
public class Tombola {
    public static void main(String args[]){
        double montoCompra;
        int numeroBola;
        String premio;
        Scanner leer = new Scanner(System.in);
        System.out.println("Ingresa la cantidad de la compra");
        montoCompra = leer.nextDouble();
        if(montoCompra > 500){
            System.out.println("Ingresa el número de bola");
            numeroBola = leer.nextInt();
            switch(numeroBola){
                case 1:
                    premio = "un shampoo Caprice";
                    break;
                case 2:
                    premio = "un paquete de jabones Rosa Venus";
                    break;
                case 3: 
                    premio = "una pasta de dientes Colgate";
                    break;
                case 4:
                    premio = "una bolsa de detergente Más Color";
                    break;
                case 5:
                    premio = "una caja de cereal Zucaritas";
                    break;
                default:
                    premio = "nada (número de bola invalido)";
            }
            System.out.println("Has ganado : "+premio);
        }
        System.out.println("Gracias por tu compra");        
    }
}
