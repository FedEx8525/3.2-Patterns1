package abstract_factory;

import abstract_products.Address;
import abstract_products.Phone;

public interface ContactFactory {
    Address createAddress();
    Phone createPhone();


}
