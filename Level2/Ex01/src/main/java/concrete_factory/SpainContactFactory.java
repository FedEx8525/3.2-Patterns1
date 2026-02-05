package concrete_factory;

import record.ContactData;
import abstract_factory.ContactFactory;
import abstract_products.Phone;
import abstract_products.Address;
import conctrete_products.SpainAddress;
import conctrete_products.SpainPhone;

public class SpainContactFactory implements ContactFactory {

    private final ContactData data;

    public SpainContactFactory(ContactData data) {
        this.data = data;
    }

    public SpainContactFactory(String street, String number, String city, String zipcode, String phoneNumber) {
        this(new ContactData(street, number, city, zipcode, phoneNumber));
    }

    @Override
    public Address createAddress() {
        return new SpainAddress(data.street(), data.number(), data.city(), data.zipcode());
    }

    @Override
    public Phone createPhone() {
        return new SpainPhone(data.phoneNumber());
    }

}
