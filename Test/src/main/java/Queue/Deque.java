package Queue;

public class Deque {

    int size, cap;
    int [] arr;

    Deque(int cap) {
        this.cap = cap;
        size = 0;
        arr = new int[cap];
    }
    public static void main(String[] args) {


    }

    void insertFront(int x){
        if(isFull()) return;
        for(int i= size-1; i>= 0; i--){
             arr[i+1] = arr[i];
        }
        arr[0] = x;
        size++;

    }

    void deleteFront(){
        if(isEmpty())
            return;
        for(int i= 0; i<=cap-1; i++){
            arr[i] = arr[i+1];
        }
        size--;
    }

    private boolean isEmpty() {
        return size == 0;
    }

    void insertRear(int x){
        if(isFull())
            return;
        arr[size] =  x;
        size++;
    }

    void deleteRear(){
        if(isEmpty()) return;
        size--;
    }

    boolean isFull(){
        return size == cap;
    }

    int getRear(){
        if(isEmpty()) return -1;
        return size-1;
    }

    int getFront(){
        if(isEmpty()) return -1;
        return 0;
    }

}
