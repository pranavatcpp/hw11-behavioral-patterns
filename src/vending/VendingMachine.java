package vending;

import java.util.List;

public class VendingMachine {
    private final List<Snack> snacks;
    private Snack selectedSnack;
    private int balanceInCents;

    public VendingMachine(List<Snack> snacks) {
        this.snacks = List.copyOf(snacks);
        this.selectedSnack = null;
        this.balanceInCents = 0;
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
