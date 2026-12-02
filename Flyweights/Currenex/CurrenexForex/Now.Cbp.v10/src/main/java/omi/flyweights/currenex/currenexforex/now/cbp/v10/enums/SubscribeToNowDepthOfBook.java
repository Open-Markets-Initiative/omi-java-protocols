package omi.flyweights.currenex.currenexforex.now.cbp.v10.enums;

/**
 * Subscribe to price updates with full depth of the book
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubscribeToNowDepthOfBook {

    /**
     * Subscribe
     */
    SUBSCRIBE('0'),

    /**
     * Do Not Subscribe
     */
    DO_NOT_SUBSCRIBE('1');

    private static final SubscribeToNowDepthOfBook[] BY_WIRE = new SubscribeToNowDepthOfBook[256];

    static {
        for (SubscribeToNowDepthOfBook value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SubscribeToNowDepthOfBook(char wire) {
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
    public static SubscribeToNowDepthOfBook get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
