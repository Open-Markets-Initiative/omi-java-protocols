package omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v1_0.enums;

/**
 * Market mechanism the trade was executed under.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketMechanism {

    /**
     * Central Limit Order Book
     */
    CENTRAL_LIMIT_ORDER_BOOK('1'),

    /**
     * Request For Quote
     */
    REQUEST_FOR_QUOTE('6');

    private static final MarketMechanism[] BY_WIRE = new MarketMechanism[256];

    static {
        for (MarketMechanism value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketMechanism(char wire) {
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
    public static MarketMechanism get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
