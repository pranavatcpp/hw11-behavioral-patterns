package vending;

public class DispensingSnackState implements StateOfVendingMachine {
    private final VendingMachine machine;

    public DispensingSnackState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void selectSnack(String name) {
        System.out.println("Finish dispensing before selecting another snack.");
    }

    @Override
    public void insertMoney(int amountInCents) {
        System.out.println("Payment is complete. Returning " + amountInCents + " cents.");
    }

    @Override
    public void dispenseSnack() {
        int balance = machine.getBalanceInCents();
        if (machine.dispenseSelectedSnack()) {
            int change = balance - machine.getSelectedSnack().getPriceInCents();
            if (change > 0) {
                System.out.println("Returning " + change + " cents in change.");
            }
        } else {
            System.out.println("Refunding " + balance + " cents.");
        }
        machine.resetTransaction();
    }
}
