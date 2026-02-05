package conctrete_products;

import abstract_products.Address;

public class UsaAddress extends Address {

    public UsaAddress(String street, String number, String city, String zipcode) {
        super(street, number, city, zipcode);
    }

    @Override
    public String formatAddress() {
        return String.format("%s %s, %s %s",
                number,
                street,
                city,
                zipcode);
    }
}
