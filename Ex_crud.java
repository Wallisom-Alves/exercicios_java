/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package aula.ex_crud;

/**
 *
 * @author 54258530840
 */
import java.util.Scanner; //Permite o usuario digitar
import java.sql.Connection; //Conecta o arquivo
import java.sql.DriverManager; //Liga o BD com o Java
import java.sql.SQLException; //Mostra o erro
import java.sql.ResultSet; //
import java.sql.PreparedStatement; //
public class Ex_crud {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        int opcao;
        
        do {
            System.out.println("\n-----CRUD-----");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Atualizar aluno");
            System.out.println("4 - Excluir aluno");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opcao: ");
            opcao = sc.nextInt();
            
            switch (opcao){
                case 1:
                    cadastrarAluno(sc);
                    break;
                case 2:
                    listarAlunos();
                    break;
                case 3:
                    atualizarAluno(sc);
                    break;
                case 4:
                    excluirAluno(sc);
                    break;
                case 0:
                    System.out.println("Sistema encerrado");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
            
        }while (opcao !=0);
        sc.close();
    }
    public static Connection conectar() throws SQLException{
        String url = "jdbc:mysql://127.0.0.1:3306/escola";
        String usuario = "root";
        String senha = "senai109";
        
        try {
            Connection conn = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conexao realizada com sucesso!");
            conn.close();
        }catch (SQLException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }
    public static void cadastrarAluno (Scanner sc){
        System.out.print("Digite o nome do aluno: ");
        String nome = sc.
    }
}

