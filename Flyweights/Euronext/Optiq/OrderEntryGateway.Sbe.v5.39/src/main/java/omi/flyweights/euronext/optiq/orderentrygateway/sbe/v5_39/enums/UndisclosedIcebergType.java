package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.enums;

/**
 * undisclosedIcebergType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UndisclosedIcebergType {

    /**
     * Limit
     */
    LIMIT((short) 1),

    /**
     * Peg_Mid_Point
     */
    PEG_MID_POINT((short) 2),

    /**
     * Peg_Primary
     */
    PEG_PRIMARY((short) 3),

    /**
     * Peg_Market
     */
    PEG_MARKET((short) 4),

    /**
     * undisclosedIcebergType
     */
    NO_VALUE((short) 255);

    private static final UndisclosedIcebergType[] BY_WIRE = new UndisclosedIcebergType[256];

    static {
        for (UndisclosedIcebergType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UndisclosedIcebergType(short wire) {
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
    public static UndisclosedIcebergType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
