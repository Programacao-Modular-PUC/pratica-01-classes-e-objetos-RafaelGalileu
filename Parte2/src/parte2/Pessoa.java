/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parte2;

import java.util.Calendar;

/**
 *
 * @author RAFAEL
 */
public class Pessoa {
    
    private String nome;
    private String sobrenome;
    private int idade;
    private double altura;
    private double peso;
    private double IMC;
    private Data data_nascimento;
           
    public double CalculaIMC()
    {
        this.IMC = this.peso / (this.altura * this.altura);
        return IMC;
  
    }
    
    public String  InformaObesidade()
    {
        if (this.IMC < 18.5)
        {
            return "abaixo do peso";
        }
        else if (this.IMC >= 18.5 && this.IMC<= 24.9)
        {
            return "Peso normal";
        }
        else if (this.IMC >= 25 && this.IMC <= 29.9)
        {
            return "Sobrepeso";
        }
        else if (this.IMC >= 30 && this.IMC <= 34.9)
        {
            return "Obesidade grau 1";
        }
        else if (this.IMC >= 35 && this.IMC <= 39.9)
        {
            return "Obesidade grau 2";
        }
        else if (this.IMC >= 40)
        {
            return "Obesidade grau 3";
        }
        
        else
        {
            return "Erro";
        }
        
    }
    
    public int calculaIdade(Data data_nascimento)
    {
        Calendar hoje = Calendar.getInstance();
        
        int diaAtual = hoje.get(Calendar.DAY_OF_MONTH);
        int mesAtual = hoje.get(Calendar.MONTH);
        int anoAtual = hoje.get(Calendar.YEAR);
        
        int idade = anoAtual - data_nascimento.getAno();
        
        if (mesAtual < data_nascimento.getMes())
        {
            idade --;
        }
        else if (mesAtual == data_nascimento.getMes())
        {
            if (diaAtual < data_nascimento.getDia())
            {
                idade--;
            }
        }
        
        
        
        return idade;
        
    }
    
    
    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the sobrenome
     */
    public String getSobrenome() {
        return sobrenome;
    }

    /**
     * @param sobrenome the sobrenome to set
     */
    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    /**
     * @return the idade
     */
    public int getIdade() {
        return idade;
    }

    /**
     * @param idade the idade to set
     */
    public void setIdade(int idade) {
        this.idade = idade;
    }

    /**
     * @return the altura
     */
    public double getAltura() {
        return altura;
    }

    /**
     * @param altura the altura to set
     */
    public void setAltura(double altura) {
        this.altura = altura;
    }

    /**
     * @return the peso
     */
    public double getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * @return the IMC
     */
    public double getIMC() {
        return IMC;
    }

    /**
     * @param IMC the IMC to set
     */
    public void setIMC(double IMC) {
        this.IMC = IMC;
    }

    /**
     * @return the data_nascimento
     */
    public Data getData_nascimento() {
        return data_nascimento;
    }

    /**
     * @param data_nascimento the data_nascimento to set
     */
    public void setData_nascimento(Data data_nascimento) {
        this.data_nascimento = data_nascimento;
    }
    
        
    
}
