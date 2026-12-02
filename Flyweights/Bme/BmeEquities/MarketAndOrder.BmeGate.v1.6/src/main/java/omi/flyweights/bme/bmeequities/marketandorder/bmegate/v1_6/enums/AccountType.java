package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Capacity Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AccountType {

    /**
     * Retail Service Specialist
     */
    RETAIL_SERVICE_SPECIALIST('9'),

    /**
     * Retail Customer Supported For Compatibility
     */
    RETAIL_CUSTOMER_SUPPORTED_FOR_COMPATIBILITY('8'),

    /**
     * On Behalf Of Third Parties
     */
    ON_BEHALF_OF_THIRD_PARTIES('A'),

    /**
     * House Trader
     */
    HOUSE_TRADER('P'),

    /**
     * Specialist
     */
    SPECIALIST('E');

    private static final AccountType[] BY_WIRE = new AccountType[256];

    static {
        for (AccountType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AccountType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AccountType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
