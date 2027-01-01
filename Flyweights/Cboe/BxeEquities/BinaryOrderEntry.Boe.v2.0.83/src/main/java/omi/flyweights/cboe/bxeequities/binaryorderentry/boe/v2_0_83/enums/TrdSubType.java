package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums;

/**
 * Defines the TrdSubType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TrdSubType {

    /**
     * Agency Cross trade (deprecated for BXE, CXE, and UK APA)
     */
    AGENCY_CROSS_TRADE((short) 37);

    private static final TrdSubType[] BY_WIRE = new TrdSubType[256];

    static {
        for (TrdSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TrdSubType(short wire) {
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
    public static TrdSubType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
