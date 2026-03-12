/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercicio1;

import java.util.Scanner;

/**
 *
 * @author RAFAEL
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        TrianguloRetangulo triangulo = new TrianguloRetangulo();
        
       
       double area, h;
       
  
       System.out.println("Digite o cateto do triangulo");
       
       triangulo.setC1(entrada.nextDouble());
       
        
       System.out.println("Digite o outro cateto do triangulo");
       
       triangulo.setC2(entrada.nextDouble());
       
       
       
       
       h = triangulo.CalculaHipotenusa();
       
       triangulo.setH(h);
       
       
       System.out.println("Hipotenusa = "+ h);
       
       
       area = triangulo.CalculaArea();
       
       System.out.println("Area = " + area);
       
    }
    
}
