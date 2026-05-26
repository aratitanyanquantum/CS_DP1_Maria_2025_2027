
public class POSline{

    private String id;
    private boolean active;
    private Cart[] line;

    public POSline(){
        this.line = new Cart[5];
    }

    public void setId(String id){this.id = id;}
    public void setActive(boolean active){this.active = active;}
    public void setLine(Cart[] line){this.line = line;}

    public String getId(){return id;}
    public Boolean getActive(){return active;}
    public Cart getLine(int n){return line[n];}

    //14.f
    public void joinLine(Cart newCart){
        for(int i = 0; i < 5; ++i){
            if(line[i] == null){line[i] = newCart; return;}
        }
    }

    public void checkoutCar(){line[0] = null;}

    //14.g
    public Cart leaveLine(int n){
        Cart x = line[n];
        for(int i = n; i < 4; ++i){
            line[i] = line[i + 1];
        }
        line[4] = null;
        return x;
    }



}
