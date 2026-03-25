/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;


/**
 *
 * @author ana.ccsantos86
 */
public class Livro {
    private String  titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }
    

    public void Emprestar (){
        if( disponivel ){
            disponivel = false;
            System.out.println(titulo + " Livro emprestado");
            
        } else System.out.println(" Livro ja emprestado");
    }
            
    public void devolver () {
        if (!disponivel) {
            disponivel = true;
            System.out.println(titulo + " Devolvido");
            
        } else{ System.out.println(" Livro não devolvido");
        
        }

    }
    
    public void mostrarDados() {
        
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Disponivel: " + (disponivel ? " Sim" : "Nao"));
    }    

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public boolean isDisponivel() {
        return disponivel;
    }


    
}

   