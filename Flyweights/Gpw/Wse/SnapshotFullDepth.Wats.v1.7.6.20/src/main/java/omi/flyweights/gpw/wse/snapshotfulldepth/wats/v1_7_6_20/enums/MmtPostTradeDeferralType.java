package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Post-Trade Deferral Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtPostTradeDeferralType {

    /**
     * 1 = Limited Details Trade
     */
    LIMITED_DETAILS_TRADE((short) 1),

    /**
     * 2 = Daily Aggregated Trade
     */
    DAILY_AGGREGATED_TRADE((short) 2),

    /**
     * 3 = Volume Omission Trade
     */
    VOLUME_OMISSION_TRADE((short) 3),

    /**
     * 4 = Four Weeks Aggregation Trade
     */
    FOUR_WEEKS_AGGREGATION_TRADE((short) 4),

    /**
     * 5 = Indefinite Aggregation Trade
     */
    INDEFINITE_AGGREGATION_TRADE((short) 5),

    /**
     * 6 = Volume Omission Trade, eligible for subsequent enrichment in aggregated form
     */
    VOLUME_OMISSION_TRADE_AGGREGATED((short) 6),

    /**
     * - = Not applicable / No relevant deferral or enrichment type
     */
    NOT_APPLICABLE((short) 7);

    private static final MmtPostTradeDeferralType[] BY_WIRE = new MmtPostTradeDeferralType[256];

    static {
        for (MmtPostTradeDeferralType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtPostTradeDeferralType(short wire) {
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
    public static MmtPostTradeDeferralType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
