
public class LinkedList{
    private Node head;

    public LinkedList(){
        this.head = null;
    }

    public void traverse(){

        Node x = head;
        while (x != null) {
            System.out.print(x.key + " ");
            x = x.next;
        }
    }

    public Node search(int k){
        Node x = head;
        while (x != null) {
            if (x.key == k) return x;
            x = x.next;
        }

        return null;
    }

    public void insert(Node x){
        x.next = head;
        head = x;
    }

    public void delete(Node x){
        Node i = head;
        while(i.next != null){
            if(i.next == x){
                i.next = x.next;
                return;
            }
        }
    }

    public void deleteByKey(int k){
        Node x = head;
        while(x.next != null){
            if(x.next.key == k){
                x.next = x.next.next;
            }
        }

    }
}
