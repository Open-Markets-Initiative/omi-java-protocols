package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Capacity Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AccountType2 {

    /**
     * Retail Service Specialist
     */
    RETAIL_SERVICE_SPECIALIST('9'),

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
    SPECIALIST('E'),

    /**
     * Retail Customer Supported For Compatibility
     */
    RETAIL_CUSTOMER_SUPPORTED_FOR_COMPATIBILITY('8');

    private static final AccountType2[] BY_WIRE = new AccountType2[256];

    static {
        for (AccountType2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AccountType2(char wire) {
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
    public static AccountType2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
