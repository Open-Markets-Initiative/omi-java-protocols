package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_26.enums;

/**
 * Market maker role/type for the appointed symbol
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmType {

    /**
     * NYSE Arca Options Lead Market Maker
     */
    NYSE_ARCA_OPTIONS_LEAD_MARKET_MAKER((short) 1),

    /**
     * NYSE Arca Options Market Maker
     */
    NYSE_ARCA_OPTIONS_MARKET_MAKER((short) 2);

    private static final MmType[] BY_WIRE = new MmType[256];

    static {
        for (MmType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmType(short wire) {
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
    public static MmType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
