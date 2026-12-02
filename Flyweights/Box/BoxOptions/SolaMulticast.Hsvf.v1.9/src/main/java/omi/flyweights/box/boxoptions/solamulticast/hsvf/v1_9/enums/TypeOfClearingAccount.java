package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_9.enums;

/**
 * Indicates the account type for which an order was entered using the clearing house member's account typology.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfClearingAccount {

    /**
     * Public Customer
     */
    PUBLIC_CUSTOMER('6'),

    /**
     * Broker Dealer
     */
    BROKER_DEALER('7'),

    /**
     * Market Maker
     */
    MARKET_MAKER('8'),

    /**
     * Professional Customer
     */
    PROFESSIONAL_CUSTOMER('T'),

    /**
     * Broker Dealer Cleared As Customer
     */
    BROKER_DEALER_CLEARED_AS_CUSTOMER('W'),

    /**
     * Away Market Maker
     */
    AWAY_MARKET_MAKER('X');

    private static final TypeOfClearingAccount[] BY_WIRE = new TypeOfClearingAccount[256];

    static {
        for (TypeOfClearingAccount value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfClearingAccount(char wire) {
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
    public static TypeOfClearingAccount get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
