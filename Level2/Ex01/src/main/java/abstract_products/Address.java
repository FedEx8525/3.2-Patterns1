package abstract_products;

public abstract class Address {
    protected String street;
    protected String number;
    protected String city;
    protected String zipcode;

    public Address(String street, String number, String city, String zipcode) {
        this.street = street;
        this.number = number;
        this.city = city;
        this.zipcode = zipcode;
    }

    public abstract String formatAddress();
}
