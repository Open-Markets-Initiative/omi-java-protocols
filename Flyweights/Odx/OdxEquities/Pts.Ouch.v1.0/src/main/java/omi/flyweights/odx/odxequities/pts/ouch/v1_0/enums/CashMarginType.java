package omi.flyweights.odx.odxequities.pts.ouch.v1_0.enums;

/**
 * Cash margin type of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CashMarginType {

    /**
     * Cash
     */
    CASH('1'),

    /**
     * Margin Open Negotiable
     */
    MARGIN_OPEN_NEGOTIABLE('2'),

    /**
     * Margin Close Negotiable
     */
    MARGIN_CLOSE_NEGOTIABLE('3'),

    /**
     * Margin Open Standardized
     */
    MARGIN_OPEN_STANDARDIZED('4'),

    /**
     * Margin Close Standardized
     */
    MARGIN_CLOSE_STANDARDIZED('5');

    private static final CashMarginType[] BY_WIRE = new CashMarginType[256];

    static {
        for (CashMarginType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CashMarginType(char wire) {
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
    public static CashMarginType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
