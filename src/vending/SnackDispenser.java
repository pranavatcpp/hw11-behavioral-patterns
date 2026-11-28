package vending;

public class SnackDispenser {
    private final SnackDispenseHandler firstHandler;

    public SnackDispenser() {
        SnackDispenseHandler coke = new SnackDispenseHandler("Coke");
        SnackDispenseHandler pepsi = new SnackDispenseHandler("Pepsi");
        SnackDispenseHandler cheetos = new SnackDispenseHandler("Cheetos");
        SnackDispenseHandler doritos = new SnackDispenseHandler("Doritos");
        SnackDispenseHandler kitKat = new SnackDispenseHandler("KitKat");
        SnackDispenseHandler snickers = new SnackDispenseHandler("Snickers");

        coke.setNext(pepsi);
        pepsi.setNext(cheetos);
        cheetos.setNext(doritos);
        doritos.setNext(kitKat);
        kitKat.setNext(snickers);
        firstHandler = coke;
    }

    public boolean dispenseSnack(Snack snack, int moneyInCents) {
        return firstHandler.dispenseSnack(snack, moneyInCents);
    }
}
