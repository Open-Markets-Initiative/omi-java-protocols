package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_41.enums;

/**
 * 4th character: the resting book
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestingBook {

    /**
     * Rest on Cboe Integrated Book (default)
     */
    REST_ON_CBOE_INTEGRATED_BOOK('I'),

    /**
     * Rest on Cboe Dark Book
     */
    REST_ON_CBOE_DARK_BOOK('D');

    private static final RestingBook[] BY_WIRE = new RestingBook[256];

    static {
        for (RestingBook value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestingBook(char wire) {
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
    public static RestingBook get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
