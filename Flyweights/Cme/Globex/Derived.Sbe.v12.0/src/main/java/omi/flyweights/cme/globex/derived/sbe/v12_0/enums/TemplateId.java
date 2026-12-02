package omi.flyweights.cme.globex.derived.sbe.v12_0.enums;

/**
 * Defines the TemplateId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * AdminHeartbeat
     */
    ADMIN_HEARTBEAT(302),

    /**
     * MDIncrementalRefreshSpectrum
     */
    MD_INCREMENTAL_REFRESH_SPECTRUM(303),

    /**
     * MDIncrementalRefreshTicker
     */
    MD_INCREMENTAL_REFRESH_TICKER(304),

    /**
     * MDSnapshotRefreshSpectrum
     */
    MD_SNAPSHOT_REFRESH_SPECTRUM(305),

    /**
     * MDSnapshotRefreshTicker
     */
    MD_SNAPSHOT_REFRESH_TICKER(306),

    /**
     * GlobalDayRoll
     */
    GLOBAL_DAY_ROLL(307);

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
