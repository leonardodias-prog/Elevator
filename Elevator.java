public class Elevator{

    private static Elevator   myElevator;

    private boolean           isDoorOpen   = true;
    
    private int               currentFloor = 0; 
    private final int         minFloor     = 0;
    private final int         maxFloor     = 10;

    public Elevator(){
    }

    public void elevatorActions(int destinationFloor){

        System.out.println("Indo para o andar " + destinationFloor);

        if (!isValidFloor(destinationFloor)) {
            System.out.println("O andar " + destinationFloor + " não existe");
            System.out.println("Escolha um andar entre " + minFloor + " e " + maxFloor);
            return;
        }

        if (currentFloor == destinationFloor) {

            System.out.println("O elevador já está no andar " + currentFloor);
            openDoor();
            return;

        }

        checkDoor();
        
        while(currentFloor != destinationFloor){
            if (currentFloor < destinationFloor) {
                moveUpElevator();
                continue;
            }

            moveDownElevator();
        }

        openDoor();
        System.out.println("Porta aberta no andar " + currentFloor);
        
    }

    private void moveUpElevator(){
        if(!isDoorOpen){
            currentFloor++;
            showFloor();
        }
    }

    private void moveDownElevator(){
        if(!isDoorOpen && currentFloor > 0) {
            currentFloor--;
            showFloor();
        }
    }

    private void openDoor(){
        isDoorOpen = true;
    } 

    private void closeDoor(){
        isDoorOpen = false;
    }

    private boolean isValidFloor(int floor) {
       return (floor >= minFloor && floor <= maxFloor);
    }

    private boolean checkDoor(){

        if (isDoorOpen) {
            closeDoor();
            return true;
        }

        return false;
    }

    private void showFloor(){
        System.out.println("Elevador passando pelo andar: " + currentFloor);
    }

    public static void main(String[] args) {
        myElevator = new Elevator();
        myElevator.elevatorActions(100);
        myElevator.elevatorActions(10);
        myElevator.elevatorActions(0);
        myElevator.elevatorActions(0);
    }
}