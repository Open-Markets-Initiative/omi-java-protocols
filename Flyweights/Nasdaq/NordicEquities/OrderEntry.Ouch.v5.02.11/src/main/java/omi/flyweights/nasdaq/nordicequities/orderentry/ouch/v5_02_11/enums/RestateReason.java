package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * The reason for this order being restated
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestateReason {

    /**
     * Refresh Of Display
     */
    REFRESH_OF_DISPLAY('R'),

    /**
     * Update Of Displayed Price
     */
    UPDATE_OF_DISPLAYED_PRICE('P'),

    /**
     * Posted In Lit Orderbook
     */
    POSTED_IN_LIT_ORDERBOOK('B');

    private static final RestateReason[] BY_WIRE = new RestateReason[256];

    static {
        for (RestateReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestateReason(char wire) {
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
    public static RestateReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
