package omi.flyweights.miax.miaxoptions.ais.mach.v2_6_b.enums;

/**
 * Origin of either the single liquidity which initiated the event or origins of multiple liquidities which initiated the event if they are all of identical origin.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Origin {

    /**
     * Market Maker
     */
    MARKET_MAKER('1'),

    /**
     * Away Market Maker
     */
    AWAY_MARKET_MAKER('2'),

    /**
     * Broker Dealer
     */
    BROKER_DEALER('3'),

    /**
     * Firm
     */
    FIRM('4'),

    /**
     * Priority Customer
     */
    PRIORITY_CUSTOMER('5'),

    /**
     * Non Priority Customer
     */
    NON_PRIORITY_CUSTOMER('6'),

    /**
     * Multiple Initiators Of Varying Origin
     */
    MULTIPLE_INITIATORS_OF_VARYING_ORIGIN(' ');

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
