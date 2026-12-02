package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * The reason the trade was broken.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BrokenTradeReason {

    /**
     * Erroneous (trade deemed clearly erroneous)
     */
    ERRONEOUS('E'),

    /**
     * Consent (both parties agreed to break the trade)
     */
    CONSENT('C'),

    /**
     * Supervisory (manually broken by supervisory)
     */
    SUPERVISORY('S'),

    /**
     * External (trade broken by an external third party)
     */
    EXTERNAL('X');

    private static final BrokenTradeReason[] BY_WIRE = new BrokenTradeReason[256];

    static {
        for (BrokenTradeReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BrokenTradeReason(char wire) {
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
    public static BrokenTradeReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
