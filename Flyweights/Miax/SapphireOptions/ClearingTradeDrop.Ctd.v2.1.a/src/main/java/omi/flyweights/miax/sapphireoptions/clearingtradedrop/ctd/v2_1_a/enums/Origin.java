package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Origin
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Origin {

    /**
     * Priority Customer
     */
    PRIORITY_CUSTOMER('C'),

    /**
     * Non Priority Customer
     */
    NON_PRIORITY_CUSTOMER('N'),

    /**
     * Firm
     */
    FIRM('F'),

    /**
     * Broker Dealer
     */
    BROKER_DEALER('B'),

    /**
     * Sapphire member Market Maker or Floor Market Maker
     */
    MEMBER_MARKET_MAKER('M'),

    /**
     * Away Exchange Market Maker
     */
    AWAY_EXCHANGE_MARKET_MAKER('A');

    private static final Origin[] BY_WIRE = new Origin[256];

    static {
        for (Origin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Origin(char wire) {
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
    public static Origin get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
