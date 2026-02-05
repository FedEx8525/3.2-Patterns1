package conctrete_products;

import abstract_products.Address;

public class SpainAddress extends Address {
    public SpainAddress(String street, String number, String city, String zipcode) {
        super(street, number, city, zipcode);
    }

    @Override
    public String formatAddress() {
        return String.format("%s %s, %s %s",
                street,
                number,
                zipcode,
                city);
    }
}
