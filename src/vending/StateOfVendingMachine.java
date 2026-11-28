package vending;

public interface StateOfVendingMachine {
    void selectSnack(String name);

    void insertMoney(int amountInCents);

    void dispenseSnack();
}
