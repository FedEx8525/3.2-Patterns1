package concrete_factory;

import record.ContactData;
import abstract_factory.ContactFactory;
import abstract_products.Phone;
import abstract_products.Address;
import conctrete_products.UsaAddress;
import conctrete_products.UsaPhone;

public class UsaContactFactory implements ContactFactory {

    private final ContactData data;

    public UsaContactFactory(ContactData data) {
        this.data = data;
    }

    public UsaContactFactory(String street, String number, String city, String zipcode, String phoneNumber) {
        this(new ContactData(street, number, city, zipcode, phoneNumber));
    }

    @Override
    public Address createAddress() {
        return new UsaAddress(data.street(), data.number(), data.city(), data.zipcode());
    }

    @Override
    public Phone createPhone() {
        return new UsaPhone(data.phoneNumber());
    }


}
