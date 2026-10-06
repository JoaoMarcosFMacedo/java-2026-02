
public class Exemplo implements IExemplo{


    public Exemplo(){
        
    }

    @Override
    public void metodoVoid(){
        System.out.println("Metodo 01");
    }
    @Override
    public int metodoInt(){
        return 250;
    }
    @Override
    public String metodoString(String n){
        return "Mas o mago " + n + "é implacavel!! ";
    }
    public void grito(){
        System.out.print("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

}