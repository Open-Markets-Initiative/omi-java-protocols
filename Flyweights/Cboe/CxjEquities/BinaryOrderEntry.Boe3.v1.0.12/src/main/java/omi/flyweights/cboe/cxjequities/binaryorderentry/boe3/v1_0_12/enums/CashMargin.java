package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums;

/**
 * Indicates the type of cash or margin order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CashMargin {

    /**
     * Cash
     */
    CASH('1'),

    /**
     * Margin Open
     */
    MARGIN_OPEN('2'),

    /**
     * Margin Close
     */
    MARGIN_CLOSE('3');

    private static final CashMargin[] BY_WIRE = new CashMargin[256];

    static {
        for (CashMargin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CashMargin(char wire) {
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
    public static CashMargin get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
