package vending;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

public class VendingMachineTest {
    public static void main(String[] args) {
        invalidActionsWhileIdle();
        invalidPayments();
        partialPaymentAndSelection();
        extraPaymentAndRepeatedDispensing();
        soldOutRefundAndNextPurchase();
        allSnackHandlers();
        unsupportedSnackRefund();
        System.out.println("All 7 vending machine tests passed.");
    }

    private static void invalidActionsWhileIdle() {
        Snack coke = new Snack("Coke", 150, 2);
        VendingMachine machine = new VendingMachine(List.of(coke));
        machine.selectSnack("Unknown");
        machine.selectSnack(null);
        machine.selectSnack("");
        String output = captureOutput(() -> machine.insertMoney(100));
        check(output.contains("Returning 100 cents"), "Idle payment should be returned");
        machine.dispenseSnack();
        checkIdle(machine);
        check(coke.getQuantity() == 2, "Idle actions should not change inventory");
    }

    private static void invalidPayments() {
        VendingMachine machine = new VendingMachine(List.of(new Snack("Coke", 150, 1)));
        machine.selectSnack("Coke");
        machine.insertMoney(50);
        for (int amount : new int[] {0, -25}) {
            try {
                machine.insertMoney(amount);
                throw new AssertionError("Nonpositive payment should be rejected");
            } catch (IllegalArgumentException expected) {
                check(machine.getBalanceInCents() == 50, "Invalid payment changed the balance");
                check(machine.getState() instanceof WaitingForMoneyState,
                        "Invalid payment changed the state");
            }
        }
    }

    private static void partialPaymentAndSelection() {
        Snack coke = new Snack("Coke", 150, 2);
        Snack pepsi = new Snack("Pepsi", 150, 2);
        VendingMachine machine = new VendingMachine(List.of(coke, pepsi));
        machine.selectSnack("coke");
        machine.insertMoney(50);
        machine.selectSnack("Pepsi");
        machine.dispenseSnack();
        check(machine.getSelectedSnack() == coke, "Selection changed during payment");
        check(machine.getBalanceInCents() == 50, "Partial payment was lost");
        check(coke.getQuantity() == 2, "Snack dispensed before full payment");
        machine.insertMoney(100);
        String output = captureOutput(machine::dispenseSnack);
        check(output.contains("Dispensed Coke."), "Exact payment should dispense Coke");
        check(!output.contains("change") && !output.contains("Refunding"),
                "Exact payment should not return money");
        check(coke.getQuantity() == 1 && pepsi.getQuantity() == 2, "Wrong stock changed");
        checkIdle(machine);
    }

    private static void extraPaymentAndRepeatedDispensing() {
        Snack coke = new Snack("Coke", 150, 2);
        VendingMachine machine = new VendingMachine(List.of(coke));
        machine.selectSnack("Coke");
        machine.insertMoney(200);
        machine.selectSnack("Unknown");
        String extra = captureOutput(() -> machine.insertMoney(25));
        check(extra.contains("Returning 25 cents"), "Extra payment should be returned");
        check(machine.getBalanceInCents() == 200, "Extra payment changed completed payment");
        String output = captureOutput(machine::dispenseSnack);
        check(output.contains("Returning 50 cents in change"), "Incorrect change");
        machine.dispenseSnack();
        check(coke.getQuantity() == 1, "Repeated dispense removed another snack");
        checkIdle(machine);
    }

    private static void soldOutRefundAndNextPurchase() {
        Snack snickers = new Snack("Snickers", 175, 1);
        Snack coke = new Snack("Coke", 150, 1);
        VendingMachine machine = new VendingMachine(List.of(snickers, coke));
        buy(machine, "Snickers", 175);
        check(snickers.getQuantity() == 0, "Last Snickers should reduce stock to zero");
        String output = captureOutput(() -> buy(machine, "Snickers", 200));
        check(output.contains("Refunding 200 cents"), "Sold-out purchase needs a full refund");
        check(snickers.getQuantity() == 0, "Sold-out stock should stay at zero");
        checkIdle(machine);
        buy(machine, "Coke", 150);
        check(coke.getQuantity() == 0, "Machine should accept a purchase after a refund");
        checkIdle(machine);
    }

    private static void allSnackHandlers() {
        for (String name : List.of("Coke", "Pepsi", "Cheetos", "Doritos", "KitKat", "Snickers")) {
            Snack snack = new Snack(name, 100, 1);
            VendingMachine machine = new VendingMachine(List.of(snack));
            buy(machine, name, 100);
            check(snack.getQuantity() == 0, "Handler did not dispense " + name);
            checkIdle(machine);
        }
    }

    private static void unsupportedSnackRefund() {
        Snack snack = new Snack("Pretzels", 100, 1);
        VendingMachine machine = new VendingMachine(List.of(snack));
        String output = captureOutput(() -> buy(machine, "Pretzels", 150));
        check(output.contains("Refunding 150 cents"), "Missing handler should refund payment");
        check(snack.getQuantity() == 1, "Unsupported snack stock should not change");
        checkIdle(machine);
    }

    private static void buy(VendingMachine machine, String name, int amount) {
        machine.selectSnack(name);
        machine.insertMoney(amount);
        machine.dispenseSnack();
    }

    private static void checkIdle(VendingMachine machine) {
        check(machine.getState() instanceof IdleState, "Machine should be idle");
        check(machine.getSelectedSnack() == null, "Selection should be cleared");
        check(machine.getBalanceInCents() == 0, "Balance should be cleared");
    }

    private static String captureOutput(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(buffer)) {
            System.setOut(output);
            action.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString();
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
