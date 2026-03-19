/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parte2;

import java.util.Scanner;

import java.util.Calendar;
import java.util.Set;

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
        
        Calendar c = Calendar.getInstance();
        
        int dia = c.get(Calendar.DAY_OF_MONTH);       
        int mes = c.get(Calendar.MONTH);
        int ano = c.get(Calendar.YEAR);
        
        Data data = new Data(dia, mes, ano);
        Data data_nascimento = new Data (dia, mes, ano);
        
        double IMC;
        String FMC;
        int idade;

        
        System.out.println("Digite o seu nome");
        pessoa.setNome(entrada.next());
        
        System.out.println("Digite o seu sobrenome");
        pessoa.setSobrenome(entrada.next());
        
        System.out.println("Digite a sua altura");
        pessoa.setAltura(entrada.nextDouble());
        
        System.out.println("Digite o seu peso");
        pessoa.setPeso(entrada.nextDouble());
        
        System.out.println("Digite a sua data de nascimento");
        
        data_nascimento.setDia(entrada.nextInt());
        data_nascimento.setMes(entrada.nextInt());
        data_nascimento.setAno(entrada.nextInt());
        
        pessoa.setData_nascimento(data_nascimento);
        
        idade = pessoa.calculaIdade(data_nascimento);
        
        pessoa.setIdade(idade);
        
        IMC = pessoa.CalculaIMC();
        
        FMC = pessoa.InformaObesidade();
        
        
        System.out.println("Nome completo: " +pessoa.getNome() +" " +pessoa.getSobrenome());
        System.out.println("Nome de referencia: " +pessoa.getSobrenome() +", " +pessoa.getNome().toUpperCase());
        System.out.println("Idade: (" +pessoa.getIdade() +")");
        System.out.println("Peso: (" +pessoa.getPeso() +")");
        System.out.println("Altura: (" +pessoa.getAltura() +")");
        System.out.printf("IMC: (%.2f)", pessoa.getIMC());
        System.out.printf("%nClassificação: (%s)", FMC);
        
    }
    
}
