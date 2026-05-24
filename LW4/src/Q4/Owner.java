package Q4;

import javax.swing.plaf.PanelUI;

public class Owner {
    private String ownerName;
    private String phoneNo;

    public Owner(String name,String phone){
        this.ownerName = name;
        this.phoneNo = phone;
    }

    public  String getOwnerName(){
        return ownerName;
    }

    public String getPhoneNo(){
        return phoneNo;
    }

    public void setOwnerName(String name){
        this.ownerName=name;
    }

    public void setPhoneNo(String phone){
        this.phoneNo=phone;
    }
}
