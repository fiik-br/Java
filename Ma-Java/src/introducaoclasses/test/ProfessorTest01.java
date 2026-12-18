package introducaoclasses.test;

import introducaoclasses.dominio.Professor;

public class ProfessorTest01 {
    public static void main(String[] args) {
        Professor professor = new Professor();
        professor.nome = "julho";
        professor.idade = 37;
        professor.sexo = 'M';

        System.out.println("nome: " + professor.nome + ", Idade: " + professor.idade + ", Sexo: " + professor.sexo);
    }
}
