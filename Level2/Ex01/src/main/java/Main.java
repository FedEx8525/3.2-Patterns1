import abstract_factory.ContactFactory;
import client.Contact;
import concrete_factory.SpainContactFactory;
import concrete_factory.UsaContactFactory;
import record.ContactData;

public class Main {
    public static void main(String[] args) {

        ContactFactory spainFactory = new SpainContactFactory(
                "Carrer Major", "34", "Barcelona", "08001", "123456789"
        );
        Contact spainContact = new Contact(spainFactory);
        System.out.println(spainContact.toString());

        ContactData usaData = new ContactData("5th Avenue", "154", "New York", "NY 10001", "9807654321");
        ContactFactory usaFactory = new UsaContactFactory(usaData);
        Contact usaContact = new Contact(usaFactory);
        System.out.println(usaContact.toString());

    }
}
