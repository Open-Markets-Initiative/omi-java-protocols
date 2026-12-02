package omi.flyweights.currenex.currenexforex.esp.cbp.v9.enums;

/**
 * Subscribe to Trade Ticker message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubscribeToTicker {

    /**
     * Subscribe
     */
    SUBSCRIBE('0'),

    /**
     * Do Not Subscribe
     */
    DO_NOT_SUBSCRIBE('1');

    private static final SubscribeToTicker[] BY_WIRE = new SubscribeToTicker[256];

    static {
        for (SubscribeToTicker value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SubscribeToTicker(char wire) {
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
    public static SubscribeToTicker get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
