package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Indicates whether the series is standard or another type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SeriesType {

    /**
     * Standard option series
     */
    STANDARD((short) 0),

    /**
     * Binary option series
     */
    BINARY((short) 4);

    private static final SeriesType[] BY_WIRE = new SeriesType[256];

    static {
        for (SeriesType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SeriesType(short wire) {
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
    public static SeriesType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
