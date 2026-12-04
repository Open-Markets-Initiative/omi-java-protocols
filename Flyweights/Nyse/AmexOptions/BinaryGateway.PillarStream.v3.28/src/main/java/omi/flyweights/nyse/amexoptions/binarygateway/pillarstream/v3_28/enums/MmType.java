package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Market maker role/type for the appointed symbol
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmType {

    /**
     * NYSE American Options Market Maker
     */
    NYSE_AMERICAN_OPTIONS_MARKET_MAKER((short) 1),

    /**
     * NYSE American Options Specialist
     */
    NYSE_AMERICAN_OPTIONS_SPECIALIST((short) 2),

    /**
     * NYSE American Options e-Specialist
     */
    NYSE_AMERICAN_OPTIONSE_SPECIALIST((short) 3),

    /**
     * NYSE American Options DOMM
     */
    NYSE_AMERICAN_OPTIONS_DOMM((short) 4),

    /**
     * NYSE American Options Specialist and DOMM
     */
    NYSE_AMERICAN_OPTIONS_SPECIALIST_AND_DOMM((short) 5),

    /**
     * NYSE American Options e-Specialist and DOMM
     */
    NYSE_AMERICAN_OPTIONSE_SPECIALIST_AND_DOMM((short) 6);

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
