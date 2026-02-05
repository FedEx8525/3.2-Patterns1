package abstract_products;

public abstract class Phone {
    protected String number;

    public Phone(String number) {
        this.number = number;
    }

    public abstract  String formatPhone();

}
