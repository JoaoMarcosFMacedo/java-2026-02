public class PokemonCardType extends PokemonCard{

    private String type;

    public PokemonCardType(String nameCard, int hp, String type){
        super(nameCard, hp);
        this.type = type;
    }
    public void SetType(String type){
        this.type = type;
    }
    public String type(){
        return type;
    }
    
}
