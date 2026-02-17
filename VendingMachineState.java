public interface VendingMachineState {
    void selectItem(String item, VendingMachine machine);
    void insertCoin(double amount, VendingMachine machine);
    void dispenseItem(VendingMachine machine);
    void setOutOfOrder(VendingMachine machine);
}
