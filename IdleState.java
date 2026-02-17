public class IdleState implements VendingMachineState {

    @Override
    public void selectItem(String item, VendingMachine machine) {
        if (!machine.isItemAvailable(item)) {
            System.out.println("Item not available.");
            return;
        }

        machine.setSelectedItem(item);
        System.out.println("Item selected: " + item);
        machine.setState(new ItemSelectedState());
    }

    @Override
    public void insertCoin(double amount, VendingMachine machine) {
        System.out.println("Select item first.");
    }

    @Override
    public void dispenseItem(VendingMachine machine) {
        System.out.println("No item selected.");
    }

    @Override
    public void setOutOfOrder(VendingMachine machine) {
        machine.setState(new OutOfOrderState());
    }
}