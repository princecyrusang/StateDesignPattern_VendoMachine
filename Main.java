public class Main {

    public static void main(String[] args) {

        VendingMachine machine = new VendingMachine();

        System.out.println("===== VENDING MACHINE FULL DEMO =====\n");

        System.out.println("---- IDLE STATE ----");
        machine.insertCoin(1.0);
        machine.dispenseItem();

        machine.selectItem("Soda");

        System.out.println("\n---- ITEM SELECTED STATE ----");
        machine.selectItem("Chips");
        machine.dispenseItem();

        machine.insertCoin(1.0);
        machine.dispenseItem();

        machine.insertCoin(1.0);
        machine.dispenseItem();

        System.out.println("\n---- DISPENSING STATE ----");
        machine.selectItem("Soda");
        machine.insertCoin(1.0);

        System.out.println("\n---- BACK TO IDLE ----");
        machine.selectItem("Chips");
        machine.insertCoin(2.0);
        machine.dispenseItem();

        System.out.println("\n---- OUT OF ORDER ----");
        machine.setOutOfOrder();

        machine.selectItem("Soda");
        machine.insertCoin(1.0);
        machine.dispenseItem();

        System.out.println("\n===== DEMO COMPLETE =====");
    }
}