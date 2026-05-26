
public class POSsystem {
    private POSline[] lines;
    
    public POSsystem(int numLines) {
        this.lines = new POSline[numLines];
    }
    
    public POSline getLine(int n) {
        return this.lines[n];
    }
    
    public void setLine(int n, POSline line) {
        this.lines[n] = line;
    }

    //16.b
    public static POSline split(POSline l1){
        POSline l2 = new POSline();
        for(int i = 1; i < 5; i += 2){
            if(l1.getLine(i) != null){
                l2.joinLine(l1.getLine(i));
                l1.leaveLine(i);
                i--;
            }
        }
        return l2;
    } 
}

// 2 3 4 5 6 7
// 1
