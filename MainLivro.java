/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;


/**
 *
 * @author ana.ccsantos86
 */
public class MainLivro {
    
    public static void main(String[] args) {
        Livro l = new Livro ("Os cinco porquinhos","Adolfo");
        Usuario u = new Usuario("Ana Carolina", 22);     
        
        u.apresentar();
        l.mostrarDados();
        l.Emprestar();
        l.mostrarDados();
       l.devolver();
       l.mostrarDados();

    }
    
}
