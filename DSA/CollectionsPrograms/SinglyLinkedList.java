 public class SinglyLinkedList {
    public static void main(String[] args) {
        SingleLinkedList<Integer> list = new SingleLinkedList<Integer>();
        
        System.out.println(list.size());       // 0
        System.out.println(list.isEmpty());    // true
        
        list.add(10);
        list.add(20);
        list.add(30);
        
        System.out.println(list.size());       // 3
        System.out.println(list.isEmpty());    // false
        
        list.display(); // prints: 10->20->30->null
    }
}

class Node<T>{
    T data;
    Node<T> next;

    public Node(T data){
        this.data = data;
        this.next = null;
    }
}

class SingleLinkedList<T>{
    Node<T> head;
    int size;

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public void add(T data){
        Node<T> current = new Node<T>(data);
        if(head == null){
            head = current;
        } else {
            Node<T> temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = current;
        }
        size++;
    }

    public void display(){
        Node<T> temp = head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public T get(int index){
        if(index>0 && index<size){
            Node<T> temp=head;
            for(int i=0;i<index;i++){
                temp=temp.next;
            }
            return temp.data;
        }
        else{
            throw new IndexOutOfBoundsException();
        }
    }

    
    }
        

    

