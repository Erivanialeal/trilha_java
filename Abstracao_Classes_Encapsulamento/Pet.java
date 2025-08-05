package Abstracao_Classes_Encapsulamento;

public class Pet {
    // propriedades
    private final String name;

    private boolean clear;

    // criar um construtor
    public Pet( String name){
        this.name = name;
        this.clear = false;
    }
    public String getName(){
        return name;
    }
    public boolean getClear(){
        return clear;
    }
    public void setClear(boolean clear){
        this.clear= clear;
    }
    
}
