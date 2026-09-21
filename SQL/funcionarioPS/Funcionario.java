package SQL.funcionarioPS;

public class Funcionario{
    private Long id;
    private String nome;
    private Double salario;

    public Funcionario(Long id , String nome , Double salario ){

        this.id = id;
        this.nome = nome;
        setSalario(salario);

    }
    public long getId(){
        return id;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }
    public void setSalario(Double salario){
        if(salario >= 400 ){
            this.salario = salario;
        }
    }
}