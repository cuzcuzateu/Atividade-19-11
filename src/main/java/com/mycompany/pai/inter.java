/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pai;

/**
 *
 * @author WILLIAMSEMANUELSÁTIR
 */
public class inter {
    public static void main(String[]args){
     
        //Criando atributos herdados
        Filha MinhaFilha = new Filha ("Branca", "Castanhos", "Russia", 1.80, "Russo", "imprevissivel", "Irritada");
        
        System.out.println("----Detalhes do Objeto----");
        
        
        System.out.println("Sua Cor é: " +MinhaFilha.getCor());
        System.out.println("Seus olhos são: " +MinhaFilha.getOlhos());
        System.out.println("não sabia que você nasceu na " +MinhaFilha.getNacionalidade());

        //Acessando atributo
        System.out.println("Sua altura é: " +MinhaFilha.getAltura());
        System.out.println("você é igualzinha ao seu pai " +MinhaFilha.getLingua());
        
        //executando o sobrescrito
        MinhaFilha.Mania();
        MinhaFilha.Personalidade();
    }
    
}
