package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AccountType {

    /**
     * Customer
     */
    CUSTOMER('1', "Customer"),

    /**
     * House
     */
    HOUSE('2', "House"),

    /**
     * Pro
     */
    PRO('4', "Pro"),

    /**
     * Non Client
     */
    NON_CLIENT('5', "Non Client"),

    /**
     * Non Client Shareholder
     */
    NON_CLIENT_SHAREHOLDER('D', "Non Client Shareholder"),

    /**
     * Customer Shareholder
     */
    CUSTOMER_SHAREHOLDER('H', "Customer Shareholder"),

    /**
     * Customer Insider
     */
    CUSTOMER_INSIDER('I', "Customer Insider"),

    /**
     * Pro Shareholder
     */
    PRO_SHAREHOLDER('L', "Pro Shareholder"),

    /**
     * House Insider
     */
    HOUSE_INSIDER('N', "House Insider"),

    /**
     * House Shareholder
     */
    HOUSE_SHAREHOLDER('O', "House Shareholder"),

    /**
     * Non Client Insider
     */
    NON_CLIENT_INSIDER('R', "Non Client Insider"),

    /**
     * Pro Insider
     */
    PRO_INSIDER('S', "Pro Insider");

    private final char wire;

    private final String description;

    AccountType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<AccountType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(CUSTOMER);
            case '2' -> Optional.of(HOUSE);
            case '4' -> Optional.of(PRO);
            case '5' -> Optional.of(NON_CLIENT);
            case 'D' -> Optional.of(NON_CLIENT_SHAREHOLDER);
            case 'H' -> Optional.of(CUSTOMER_SHAREHOLDER);
            case 'I' -> Optional.of(CUSTOMER_INSIDER);
            case 'L' -> Optional.of(PRO_SHAREHOLDER);
            case 'N' -> Optional.of(HOUSE_INSIDER);
            case 'O' -> Optional.of(HOUSE_SHAREHOLDER);
            case 'R' -> Optional.of(NON_CLIENT_INSIDER);
            case 'S' -> Optional.of(PRO_INSIDER);
            default -> Optional.empty();
        };
    }
}
