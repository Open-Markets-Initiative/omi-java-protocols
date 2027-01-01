package omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums;

/**
 * 1 : Real-Time 2 : Closing price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DataType {

    /**
     * Real Time
     */
    REAL_TIME('1'),

    /**
     * Closing Price
     */
    CLOSING_PRICE('2');

    private static final DataType[] BY_WIRE = new DataType[256];

    static {
        for (DataType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DataType(char wire) {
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
    public static DataType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
