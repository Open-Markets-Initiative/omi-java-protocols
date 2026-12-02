package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Settlement price type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementPriceType {

    /**
     * Final settlement price for a day, published within 15 mins after instrument market is closed for a day
     */
    FINAL('F'),

    /**
     * Preliminary. Reserved for future use, not published
     */
    PRELIMINARY('P'),

    /**
     * No price. For multi-leg, or if not calculated yet
     */
    NO_PRICE('N');

    private static final SettlementPriceType[] BY_WIRE = new SettlementPriceType[256];

    static {
        for (SettlementPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementPriceType(char wire) {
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
    public static SettlementPriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
