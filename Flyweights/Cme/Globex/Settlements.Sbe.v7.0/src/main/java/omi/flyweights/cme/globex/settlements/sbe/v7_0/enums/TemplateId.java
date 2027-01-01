package omi.flyweights.cme.globex.settlements.sbe.v7_0.enums;

/**
 * Defines the TemplateId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * MDIncrementalRefreshSettle
     */
    MD_INCREMENTAL_REFRESH_SETTLE(401),

    /**
     * MDIncrementalRefreshVOI
     */
    MD_INCREMENTAL_REFRESH_VOI(402),

    /**
     * MDIncrementalRefreshHighLow
     */
    MD_INCREMENTAL_REFRESH_HIGH_LOW(403),

    /**
     * AdminHeartbeat
     */
    ADMIN_HEARTBEAT(407);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
