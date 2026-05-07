import java.util.*;
 
class Security {
    private int pin = 1234; // encapsulated
    protected boolean verify(int p){
        return p == pin;
    }
}
 
class DoorLock extends Security {
    void access(int p){
        if(verify(p)) System.out.println("Unlocked");
        else System.out.println("Access Denied");
    }
}
 
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();
        DoorLock d = new DoorLock();
        d.access(pin);
    }
}
