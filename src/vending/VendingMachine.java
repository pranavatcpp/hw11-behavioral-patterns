package vending;

import java.util.List;

public final class VendingMachine {
    private final List<Snack> snacks;
    private final SnackDispenser snackDispenser;
    private Snack selectedSnack;
    private int balanceInCents;
    private StateOfVendingMachine state;

    public VendingMachine(List<Snack> snacks) {
        this.snacks = List.copyOf(snacks);
        this.snackDispenser = new SnackDispenser();
        this.selectedSnack = null;
        this.balanceInCents = 0;
        this.state = new IdleState(this);
    }

    public void selectSnack(String name) {
        state.selectSnack(name);
    }

    public void insertMoney(int amountInCents) {
        if (amountInCents <= 0) {
            throw new IllegalArgumentException("Inserted amount must be positive.");
        }
        state.insertMoney(amountInCents);
    }

    public void dispenseSnack() {
        state.dispenseSnack();
    }

    public StateOfVendingMachine getState() {
        return state;
    }

    void setState(StateOfVendingMachine state) {
        this.state = state;
    }

    void setSelectedSnack(Snack snack) {
        this.selectedSnack = snack;
    }

    void addMoney(int amountInCents) {
        balanceInCents = Math.addExact(balanceInCents, amountInCents);
    }

    boolean dispenseSelectedSnack() {
        return snackDispenser.dispenseSnack(selectedSnack, balanceInCents);
    }

    void resetTransaction() {
        selectedSnack = null;
        balanceInCents = 0;
        state = new IdleState(this);
    }

    public List<Snack> getSnacks() {
        return snacks;
    }

    public Snack findSnack(String name) {
        for (Snack snack : snacks) {
            if (snack.getName().equalsIgnoreCase(name)) {
                return snack;
            }
        }
        return null;
    }

    public Snack getSelectedSnack() {
        return selectedSnack;
    }

    public int getBalanceInCents() {
        return balanceInCents;
    }
}
