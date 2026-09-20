
import java.util.ArrayList;

public class TurmaP {
    private String nomeTurma;
    private ArrayList<PessoaP> integrantes;
    //isso é uma loucura 

    TurmaP(String nomeTurma){
        this.nomeTurma = nomeTurma;
        this.integrantes = new ArrayList<>();

    }
    public void setNomeTurma(String nomeTurma){
        this.nomeTurma = nomeTurma;
    }
    public String getNomeTurma(){
        return nomeTurma;
    }
    public void addIntegrante(PessoaP integrante){
        this.integrantes.add(integrante);
    }
    public void analisarparticipantes(){
        for(int i = 0; i < integrantes.size(); i+=1){
            PessoaP pessoa = integrantes.get(i);
            if(pessoa instanceof AlunoP){
                AlunoP aluno = (AlunoP) pessoa;
                if(aluno.passouMedia()){
                    System.out.println(aluno.getNome() + " foi aprovado");
                }else{
                    System.out.println(aluno.getNome() + "foi reprovado");
                }
            }
            else if ( pessoa instanceof ProfessorP){
                ProfessorP professor = (ProfessorP) pessoa;
                professor.lecionar();
            }
            else if( pessoa instanceof CoordenadorP){
                CoordenadorP coordenador = (CoordenadorP) pessoa;
                coordenador.administra();   
            }
        }
    }
}
