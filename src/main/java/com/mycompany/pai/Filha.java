/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pai;
public class Filha extends Pai{
    private double Altura;
    
public Filha(String Cor, String Olhos, String Nacionalidade, double Altura, String Lingua, String Mania, String Personalidade){
    super (Cor, Nacionalidade, Olhos);
    this.Altura = Altura;
    
}
@Override
public void Mania(){
    System.out.println("Você tem a feia mania que seu pai");
}
public void Nacionalidade(){
    System.out.println(this.getNacionalidade()+ "lá faz muito frio");
       
}
public void Lingua(){
    System.out.println("Você fala "+this.getLingua());
}
public double getAltura(){
    return Altura;
}


  


}
