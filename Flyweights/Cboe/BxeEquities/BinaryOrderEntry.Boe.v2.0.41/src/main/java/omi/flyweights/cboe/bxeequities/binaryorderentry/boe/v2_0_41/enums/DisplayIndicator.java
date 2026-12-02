package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_41.enums;

/**
 * Defines the DisplayIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisplayIndicator {

    /**
     * Displayed Order
     */
    DISPLAYED_ORDER('X'),

    /**
     * Invisible Invisible orders must meet the MiFID ESMA requirements for Large in Scale (LIS) unless routed to the Cboe Dark Book.
     */
    INVISIBLE('I');

    private static final DisplayIndicator[] BY_WIRE = new DisplayIndicator[256];

    static {
        for (DisplayIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisplayIndicator(char wire) {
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
    public static DisplayIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
