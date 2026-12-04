package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * xRolling Closing Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum XRollingClosingType {

    /**
     * M: Market (Default value). Value to be used in FLEX xRolling with a closed expiry date and no possibility to modify it.
     */
    MARKET('M'),

    /**
     * By Buyer
     */
    BY_BUYER('1'),

    /**
     * By Seller
     */
    BY_SELLER('2'),

    /**
     * A: By both
     */
    BY_BOTH('A');

    private static final XRollingClosingType[] BY_WIRE = new XRollingClosingType[256];

    static {
        for (XRollingClosingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    XRollingClosingType(char wire) {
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
    public static XRollingClosingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
