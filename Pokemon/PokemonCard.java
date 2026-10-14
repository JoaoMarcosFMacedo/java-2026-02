public class PokemonCard {

    private String nameCard;
    
    //hits points
    private int hp;

    public PokemonCard( String nameCard, int hp){

        this.nameCard = nameCard;
        this.hp = hp;
    }
    public void SetNameCard(String nameCard){
        this.nameCard = nameCard;
    }
    public String GetNameCard(){
        return nameCard;
    }
    public void SetHp(int hp){
        this.hp = hp;
    }
    public int GetHp(){
        return hp;
    }
    
}
