public class OutOfOrderState implements VendingMachineState {

    @Override
    public void selectItem(String item, VendingMachine machine) {
        System.out.println("Machine is out of order.");
    }

    @Override
    public void insertCoin(double amount, VendingMachine machine) {
        System.out.println("Machine is out of order.");
    }

    @Override
    public void dispenseItem(VendingMachine machine) {
        System.out.println("Machine is out of order.");
    }

    @Override
    public void setOutOfOrder(VendingMachine machine) {
        System.out.println("Already out of order.");
    }
}