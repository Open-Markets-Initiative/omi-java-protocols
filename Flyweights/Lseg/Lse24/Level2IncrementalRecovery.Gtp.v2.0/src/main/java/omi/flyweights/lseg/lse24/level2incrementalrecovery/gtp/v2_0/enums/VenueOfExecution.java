package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v2_0.enums;

/**
 * Market Identification Code (MIC) of the venue where the transaction was executed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum VenueOfExecution {

    /**
     * Xloe London Stock Exchange 24
     */
    XLOE_LONDON_STOCK_EXCHANGE_24((short) 26);

    private static final VenueOfExecution[] BY_WIRE = new VenueOfExecution[256];

    static {
        for (VenueOfExecution value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    VenueOfExecution(short wire) {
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
    public static VenueOfExecution get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
