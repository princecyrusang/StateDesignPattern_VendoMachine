import java.util.HashMap;
import java.util.Map;

public class VendingMachine {

    private VendingMachineState currentState;
    private Map<String, Integer> inventory = new HashMap<>();
    private Map<String, Double> prices = new HashMap<>();
    private double balance = 0;
    private String selectedItem;

    public VendingMachine() {
        currentState = new IdleState();

        inventory.put("Soda", 5);
        inventory.put("Chips", 3);

        prices.put("Soda", 2.0);
        prices.put("Chips", 1.5);
    }

    public void selectItem(String item) {
        currentState.selectItem(item, this);
    }

    public void insertCoin(double amount) {
        currentState.insertCoin(amount, this);
    }

    public void dispenseItem() {
        currentState.dispenseItem(this);
    }

    public void setOutOfOrder() {
        currentState.setOutOfOrder(this);
    }

    // State management
    public void setState(VendingMachineState state) {
        this.currentState = state;
    }

    // Business logic helpers
    public boolean isItemAvailable(String item) {
        return inventory.containsKey(item) && inventory.get(item) > 0;
    }

    public void reduceInventory(String item) {
        inventory.put(item, inventory.get(item) - 1);
    }

    public double getItemPrice(String item) {
        return prices.get(item);
    }

    public void addBalance(double amount) {
        balance += amount;
    }

    public void deductBalance(double amount) {
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    public void setSelectedItem(String item) {
        selectedItem = item;
    }

    public String getSelectedItem() {
        return selectedItem;
    }

    public void resetSelection() {
        selectedItem = null;
        balance = 0;
    }
}

