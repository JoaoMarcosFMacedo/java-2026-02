public class Main {
    public static void main(String[] args) {

        TurmaP turma = new TurmaP("3ºP - SIN");

        AlunoP aluno1 = new AlunoP("João", 17, 8.5);
        AlunoP aluno2 = new AlunoP("Maria", 16, 6.0);
        AlunoP aluno3 = new AlunoP("Pedro", 17, 7.2);

        ProfessorP professor1 = new ProfessorP("Carlos", 40, "Programação");
        ProfessorP professor2 = new ProfessorP("Ana", 35, "Banco de Dados");

        CoordenadorP coordenador = new CoordenadorP("Roberto", 50, "k");

        turma.addIntegrante(aluno1);
        turma.addIntegrante(aluno2);
        turma.addIntegrante(aluno3);

        turma.addIntegrante(professor1);
        turma.addIntegrante(professor2);

        turma.addIntegrante(coordenador);

        turma.analisarparticipantes();
    }
}