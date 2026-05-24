package Q4;

public class Main {
    public void main(String[] args) {
        Owner o1 = new Owner("Kumar","0775041123");
        Bicycle bike=new Bicycle(o1);
        System.out.println("Owner:"+bike.getOwner().getOwnerName());
        System.out.println("phone:"+bike.getOwner().getPhoneNo());
    }
}
