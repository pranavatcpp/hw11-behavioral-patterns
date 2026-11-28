package vending;

public class IdleState implements StateOfVendingMachine {
    private final VendingMachine machine;

    public IdleState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void selectSnack(String name) {
        Snack snack = machine.findSnack(name);
        if (snack == null) {
            System.out.println("Snack not found. Please choose another snack.");
            return;
        }
        machine.setSelectedSnack(snack);
        machine.setState(new WaitingForMoneyState(machine));
        System.out.println("Selected " + snack.getName() + ". Insert "
                + snack.getPriceInCents() + " cents.");
    }

    @Override
    public void insertMoney(int amountInCents) {
        System.out.println("Select a snack first. Returning " + amountInCents + " cents.");
    }

    @Override
    public void dispenseSnack() {
        System.out.println("Select a snack first.");
    }
}
