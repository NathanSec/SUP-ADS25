package view;

import model.Aluno;
import model.Professor;
import model.Tecnico;

public class App {
    public static void main(String[] args) {
        // Alunos
        Aluno a1 = new Aluno("joao da silva", "joao@uni.com", "A1234", 2022);
        Aluno a2 = new Aluno("maria", "mariauni.com", "B9999", 1999);

        // Professores
        Professor p1 = new Professor("ana", "ana@uni.com", 3000, 20);
        Professor p2 = new Professor("carlos", "carlos@uni.com", 2500, 45);

        // Técnicos
        Tecnico t1 = new Tecnico("bruno", "bruno@uni.com", 2000, "TI");
        Tecnico t2 = new Tecnico("paula aber", "paula@uni.com", -1000, "Administrativo");

        // Exibir todos
        a1.exibir();
        a2.exibir();

        p1.exibir();
        p2.exibir();

        t1.exibir();
        t2.exibir();
    }
}