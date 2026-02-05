package client;

import abstract_factory.ContactFactory;
import abstract_products.Address;
import abstract_products.Phone;

public class Contact {
    private Address address;
    private Phone phone;

    public Contact(ContactFactory factory){
        this.address = factory.createAddress();
        this.phone = factory.createPhone();
    }

    @Override
    public String toString() {
        return "Address: " + address.formatAddress() + " | Phone: " + phone.formatPhone();
    }

}
