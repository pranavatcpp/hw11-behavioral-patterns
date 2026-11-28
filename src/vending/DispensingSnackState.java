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
        // The snack handler chain will complete the purchase in the next step.
        System.out.println("Dispensing handler is not connected yet for "
                + machine.getSelectedSnack().getName() + ".");
    }
}
