/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author ana.ccsantos86
 */
public class MainFuncionario {
    public static void main(String[] args) {
        
    Funcionario f1 = new Bibliotecario("Witoria ", 2000);
    Funcionario f2 = new Gerente("Marcos ", 4500);
       
    f1.mostrarDados();
    f1.processarPagamento(f1.getSalario() + f1.calcularBonus());

        System.out.println("---------------");

    f2.mostrarDados();
    f2.processarPagamento(f2.getSalario() + f2.calcularBonus());
   }
}