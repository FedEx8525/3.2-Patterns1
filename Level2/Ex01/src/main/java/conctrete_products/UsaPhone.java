package conctrete_products;

import abstract_products.Phone;

public class UsaPhone extends Phone {
    private static final String PREFIX = "+1";

    public UsaPhone(String number) {
        super(number);
    }

    @Override
    public String formatPhone() {
        if (this.number == null || this.number.length() != 10)
            return "Invalid number";
        return String.format("%s (%s) %s-%s",
                PREFIX,
                number.substring(0, 3),
                number.substring(3, 6),
                number.substring(6));
    }

}
