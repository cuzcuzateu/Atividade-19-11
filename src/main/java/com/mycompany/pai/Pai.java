/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pai;

/**
 *
 * @author WILLIAMSEMANUELSÁTIR
 */
public class Pai {
    public String Cor;
    public String Olhos;
    private String Nacionalidade;
    public String Lingua;
    
    public Pai(String cor, String olhos, String nacionalidade){
        this.Cor = cor;
        this.Olhos = olhos;
        this.Nacionalidade = nacionalidade;
        
    }
    //metodos
    public void Personalidade (){
        System.out.println("Você fica envergonhada igual o seu pai");
        
    }
    public void Mania (){
        System.out.println("Você tem a mania de abrir a geladeira, fica olhando e depois de um tempo não pega nada");
        
    }
    public String getCor(){
        return Cor;
    }
    public String getOlhos(){
        return Olhos;
    }
    public String getNacionalidade(){
        return Nacionalidade;
        
        }
    public String getLingua(){
        return Lingua;
    }
    }
