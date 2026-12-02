package omi.flyweights.nasdaq.mrxoptions.otto.ouch.v3_0_0.enums;

/**
 * N=Normal Hours, L=Late Hours, W=WCO Early Closing at 12:00 Noon, E=Extended Close (extended trading hours edition)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClosingType {

    /**
     * Normal Hours
     */
    NORMAL_HOURS('N'),

    /**
     * Late Hours
     */
    LATE_HOURS('L'),

    /**
     * WCO Early Closing at 12:00 Noon
     */
    WCO_EARLY_CLOSING('W'),

    /**
     * Extended Close (extended trading hours edition)
     */
    EXTENDED_CLOSE('E');

    private static final ClosingType[] BY_WIRE = new ClosingType[256];

    static {
        for (ClosingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClosingType(char wire) {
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
    public static ClosingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
