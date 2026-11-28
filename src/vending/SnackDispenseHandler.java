package vending;

public class SnackDispenseHandler {
    private final String snackName;
    private SnackDispenseHandler next;

    public SnackDispenseHandler(String snackName) {
        this.snackName = snackName;
    }

    public void setNext(SnackDispenseHandler next) {
        this.next = next;
    }

    public boolean dispenseSnack(Snack snack, int moneyInCents) {
        if (!snackName.equalsIgnoreCase(snack.getName())) {
            if (next != null) {
                return next.dispenseSnack(snack, moneyInCents);
            }
            System.out.println("No dispenser found for " + snack.getName() + ".");
            return false;
        }

        if (!snack.isAvailable()) {
            System.out.println(snack.getName() + " is sold out.");
            return false;
        }
        if (moneyInCents < snack.getPriceInCents()) {
            System.out.println("Not enough money for " + snack.getName() + ".");
            return false;
        }

        snack.removeOne();
        System.out.println("Dispensed " + snack.getName() + ".");
        return true;
    }
}
