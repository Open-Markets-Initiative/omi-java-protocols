package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_13.enums;

/**
 * instrumentCategory
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentCategory {

    /**
     * Equities
     */
    EQUITIES((short) 1),

    /**
     * Fixed_Income
     */
    FIXED_INCOME((short) 2),

    /**
     * Warrants_And_Certificates
     */
    WARRANTS_AND_CERTIFICATES((short) 3),

    /**
     * Trackers
     */
    TRACKERS((short) 6),

    /**
     * Futures
     */
    FUTURES((short) 7),

    /**
     * Options
     */
    OPTIONS((short) 10),

    /**
     * Indices
     */
    INDICES((short) 11),

    /**
     * Euronext_Funds_Services
     */
    EURONEXT_FUNDS_SERVICES((short) 12),

    /**
     * iNAV_Indicative_Net_Asset_Value
     */
    INAV_INDICATIVE_NET_ASSET_VALUE((short) 14),

    /**
     * Fund
     */
    FUND((short) 15),

    /**
     * Forex
     */
    FOREX((short) 16),

    /**
     * Miscellaneous
     */
    MISCELLANEOUS((short) 254);

    private static final InstrumentCategory[] BY_WIRE = new InstrumentCategory[256];

    static {
        for (InstrumentCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrumentCategory(short wire) {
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
    public static InstrumentCategory get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
