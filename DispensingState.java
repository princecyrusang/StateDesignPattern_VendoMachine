public class DispensingState implements VendingMachineState {

    @Override
    public void selectItem(String item, VendingMachine machine) {
        System.out.println("Currently dispensing. Please wait.");
    }

    @Override
    public void insertCoin(double amount, VendingMachine machine) {
        System.out.println("Currently dispensing. Please wait.");
    }

    @Override
    public void dispenseItem(VendingMachine machine) {
        System.out.println("Item dispensed successfully.");
        machine.resetSelection();
        machine.setState(new IdleState());
    }

    @Override
    public void setOutOfOrder(VendingMachine machine) {
        machine.setState(new OutOfOrderState());
    }
}