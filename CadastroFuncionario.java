/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ana.ccsantos86
 */
public class CadastroFuncionario {
    
    private static List<Funcionario> funcionario = new ArrayList<>();
    
    public static void adicionar( Funcionario f){
        funcionario.add(f);
    }
    
    public static List<Funcionario> listar(){
        return funcionario;
    }
}
