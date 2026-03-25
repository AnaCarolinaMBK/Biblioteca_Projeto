/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author ana.ccsantos86
 */
abstract class Funcionario  implements Pagamento{
    String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }
    
    abstract double calcularBonus();
    
   public void mostrarDados() {
        double bonus = calcularBonus();          
        double total = salario + bonus;

        System.out.println("Nome: " + nome);
        System.out.println("Salário: " + salario);
        System.out.println("Bônus: " + bonus);
        System.out.println("Salário com bônus: " + total);
        System.out.println("-------------------------");
    }

   public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}

class Bibliotecario extends Funcionario{
    
    
    public Bibliotecario (String nome, double salario) {
        super(nome,salario);
    } 
    
    
      @Override
    public double calcularBonus() {
        return getSalario() * 0.1;
    }
    

      @Override
    public double processarPagamento(double valor) {
        double valorTotal = valor + calcularBonus();  
        System.out.println("Pagamento precessado para " +  nome + " : R$ " + valorTotal);
        return valorTotal;
    }

}

class Gerente extends Funcionario{
    
    public Gerente (String nome, double salario) {
        super(nome,salario);
    }
    
     @Override
    public double calcularBonus() {
        return getSalario() * 0.1;
    }
    
    
      @Override
    public double processarPagamento(double valor) {
        double valorTotal = valor + calcularBonus();  
        System.out.println("Pagamento precessado para " +  nome + " : R$ " + valorTotal);
        return valorTotal;
    }
   
}