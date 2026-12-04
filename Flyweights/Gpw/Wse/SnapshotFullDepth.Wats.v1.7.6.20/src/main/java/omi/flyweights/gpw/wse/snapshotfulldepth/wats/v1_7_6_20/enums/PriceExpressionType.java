package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Price expression type for the financial instrument
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceExpressionType {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 3),

    /**
     * Price expressed as absolute value
     */
    PRICE((short) 1),

    /**
     * Price expressed as percentage
     */
    PERCENTAGE((short) 2);

    private static final PriceExpressionType[] BY_WIRE = new PriceExpressionType[256];

    static {
        for (PriceExpressionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceExpressionType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PriceExpressionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
