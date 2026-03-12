/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercicio2;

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
        
        Pessoa pessoa = new Pessoa();
        
        
        double IMC;
        String FMC;
        
        
        System.out.println("Digite o seu nome");
        pessoa.setNome(entrada.next());
        
        System.out.println("Digite o seu sobrenome");
        pessoa.setSobrenome(entrada.next());
        
        System.out.println("Digite a sua idade");
        pessoa.setIdade(entrada.nextInt());
        
        System.out.println("Digite a sua altura");
        pessoa.setAltura(entrada.nextDouble());
        
        System.out.println("Digite o seu peso");
        pessoa.setPeso(entrada.nextDouble());
        
        
        IMC = pessoa.CalculaIMC();
        
        FMC = pessoa.InformaObesidade();
        
        
        System.out.println(pessoa.getNome() +" " +pessoa.getSobrenome() +", o seu valor de IMC é "+ IMC);
        System.out.println("Faixa de massa corporal = "+ FMC);
         
    }
    
}
