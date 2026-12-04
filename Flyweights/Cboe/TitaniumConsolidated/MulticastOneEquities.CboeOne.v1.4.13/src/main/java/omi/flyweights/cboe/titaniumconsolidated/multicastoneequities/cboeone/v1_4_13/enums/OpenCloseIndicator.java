package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums;

/**
 * Open/Close indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenCloseIndicator {

    /**
     * Opening Price
     */
    OPENING_PRICE('O'),

    /**
     * Closing Price
     */
    CLOSING_PRICE('C');

    private static final OpenCloseIndicator[] BY_WIRE = new OpenCloseIndicator[256];

    static {
        for (OpenCloseIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenCloseIndicator(char wire) {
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
    public static OpenCloseIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
