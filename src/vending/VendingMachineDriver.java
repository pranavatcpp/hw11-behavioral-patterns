package vending;

import java.util.List;

public class VendingMachineDriver {
    public static void main(String[] args) {
        List<Snack> snacks = List.of(
                new Snack("Coke", 150, 3),
                new Snack("Pepsi", 150, 3),
                new Snack("Cheetos", 200, 2),
                new Snack("Doritos", 200, 2),
                new Snack("KitKat", 125, 2),
                new Snack("Snickers", 175, 1));
        VendingMachine machine = new VendingMachine(snacks);

        System.out.println("Buying Coke with exact payment");
        buySnack(machine, "Coke", 150);

        System.out.println("\nBuying Pepsi with extra money");
        buySnack(machine, "Pepsi", 200);

        System.out.println("\nBuying Cheetos with payment in two parts");
        machine.selectSnack("Cheetos");
        machine.insertMoney(100);
        machine.dispenseSnack();
        machine.insertMoney(100);
        machine.dispenseSnack();

        System.out.println("\nBuying Doritos and KitKat");
        buySnack(machine, "Doritos", 200);
        buySnack(machine, "KitKat", 125);

        System.out.println("\nBuying the last Snickers");
        buySnack(machine, "Snickers", 175);
        System.out.println("Snickers remaining: " + machine.findSnack("Snickers").getQuantity());

        System.out.println("\nTrying to buy Snickers when sold out");
        buySnack(machine, "Snickers", 200);

        System.out.println("\nBuying Coke after the refund");
        buySnack(machine, "Coke", 150);

        System.out.println("\nFinal inventory");
        for (Snack snack : machine.getSnacks()) {
            System.out.println(snack.getName() + ": " + snack.getQuantity());
        }
        System.out.println("Final state: " + machine.getState().getClass().getSimpleName());
        System.out.println("Remaining balance: " + machine.getBalanceInCents() + " cents");
    }

    private static void buySnack(VendingMachine machine, String name, int amountInCents) {
        machine.selectSnack(name);
        machine.insertMoney(amountInCents);
        machine.dispenseSnack();
    }
}
