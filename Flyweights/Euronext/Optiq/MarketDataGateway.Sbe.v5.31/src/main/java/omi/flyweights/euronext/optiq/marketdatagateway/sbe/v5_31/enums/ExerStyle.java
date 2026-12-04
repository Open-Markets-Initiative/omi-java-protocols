package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.enums;

/**
 * exerStyle
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExerStyle {

    /**
     * European
     */
    EUROPEAN((short) 0),

    /**
     * American
     */
    AMERICAN((short) 1),

    /**
     * Asian
     */
    ASIAN((short) 2),

    /**
     * Bermudan
     */
    BERMUDAN((short) 3),

    /**
     * Other
     */
    OTHER((short) 4),

    /**
     * Periodic
     */
    PERIODIC((short) 5),

    /**
     * exerStyle
     */
    NO_VALUE((short) 255);

    private static final ExerStyle[] BY_WIRE = new ExerStyle[256];

    static {
        for (ExerStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExerStyle(short wire) {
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
    public static ExerStyle get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
