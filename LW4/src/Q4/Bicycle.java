package Q4;

import java.nio.Buffer;

public class Bicycle {
    private Owner owner;
    public Bicycle(){
        owner = new Owner("Unknown","Unknown");
    }

    public Bicycle(Owner owner){
        this.owner=owner;
    }

    public Owner getOwner(){
        return owner;
    }

    public void setOwner(Owner owner){
        this.owner=owner;
    }
}
