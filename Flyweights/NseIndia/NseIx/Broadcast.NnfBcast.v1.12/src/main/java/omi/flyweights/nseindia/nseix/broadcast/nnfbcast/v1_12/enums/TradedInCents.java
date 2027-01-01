package omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.enums;

/**
 * C when the contract is traded in cents
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradedInCents {

    /**
     * Traded In Cents
     */
    TRADED_IN_CENTS('C');

    private static final TradedInCents[] BY_WIRE = new TradedInCents[256];

    static {
        for (TradedInCents value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradedInCents(char wire) {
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
    public static TradedInCents get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
