package vending;

public class WaitingForMoneyState implements StateOfVendingMachine {
    private final VendingMachine machine;

    public WaitingForMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void selectSnack(String name) {
        System.out.println("Finish the current purchase before selecting another snack.");
    }

    @Override
    public void insertMoney(int amountInCents) {
        machine.addMoney(amountInCents);
        int remaining = machine.getSelectedSnack().getPriceInCents() - machine.getBalanceInCents();
        if (remaining > 0) {
            System.out.println("Insert " + remaining + " more cents.");
        } else {
            machine.setState(new DispensingSnackState(machine));
            System.out.println("Payment received. Ready to dispense.");
        }
    }

    @Override
    public void dispenseSnack() {
        System.out.println("Insert enough money before dispensing.");
    }
}
