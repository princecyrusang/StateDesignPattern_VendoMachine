public class ItemSelectedState implements VendingMachineState {

    @Override
    public void selectItem(String item, VendingMachine machine) {
        System.out.println("Item already selected.");
    }

    @Override
    public void insertCoin(double amount, VendingMachine machine) {
        machine.addBalance(amount);
        System.out.println("Inserted: " + amount);
    }

    @Override
    public void dispenseItem(VendingMachine machine) {
        String item = machine.getSelectedItem();
        double price = machine.getItemPrice(item);

        if (machine.getBalance() < price) {
            System.out.println("Insufficient balance.");
            return;
        }

        machine.reduceInventory(item);
        machine.deductBalance(price);

        System.out.println("Dispensing: " + item);
        machine.setState(new DispensingState());
        machine.dispenseItem(); // trigger automatic behavior
    }

    @Override
    public void setOutOfOrder(VendingMachine machine) {
        machine.setState(new OutOfOrderState());
    }
}

