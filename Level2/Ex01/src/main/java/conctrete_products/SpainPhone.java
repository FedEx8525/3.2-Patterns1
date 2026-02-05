package conctrete_products;

import abstract_products.Phone;

public class SpainPhone extends Phone {
    private static final String PREFIX = "+34";

    public SpainPhone(String number) {
        super(number);
    }

    @Override
    public String formatPhone() {
        if (this.number == null || this.number.length() != 9)
            return "Invalid number";
        return String.format("%s %s %s %s %s",
                PREFIX,
                number.substring(0, 3),
                number.substring(3, 5),
                number.substring(5, 7),
                number.substring(7));
    }
}
