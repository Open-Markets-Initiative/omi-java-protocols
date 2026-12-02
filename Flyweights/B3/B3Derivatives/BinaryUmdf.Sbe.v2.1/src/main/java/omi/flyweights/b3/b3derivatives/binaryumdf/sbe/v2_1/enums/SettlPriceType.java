package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.enums;

/**
 * settlPriceType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SettlPriceType {

    /**
     * Final.
     */
    FINAL((short) 1),

    /**
     * Theoretical / Preview.
     */
    THEORETICAL((short) 2),

    /**
     * Updated.
     */
    UPDATED((short) 3);

    private static final SettlPriceType[] BY_WIRE = new SettlPriceType[256];

    static {
        for (SettlPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SettlPriceType(short wire) {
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
    public static SettlPriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
