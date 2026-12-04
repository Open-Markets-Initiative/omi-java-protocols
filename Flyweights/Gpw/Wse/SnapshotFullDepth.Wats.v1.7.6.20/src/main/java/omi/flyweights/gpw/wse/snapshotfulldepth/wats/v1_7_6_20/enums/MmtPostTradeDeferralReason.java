package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Post-Trade Deferral Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtPostTradeDeferralReason {

    /**
     * - = Immediate Publication
     */
    IMMEDIATE_PUBLICATION((short) 1),

    /**
     * 1 = Non-Immediate Publication
     */
    NON_IMMEDIATE_PUBLICATION((short) 2),

    /**
     * 2 = Non-Immediate Publication : Deferral for 'Large in Scale'
     */
    NON_IMMEDIATE_PUBLICATION_LARGE_IN_SCALE((short) 3),

    /**
     * 3 = Non-Immediate Publication : Deferral for 'Illiquid Instrument' (for RTS 2 only)
     */
    NON_IMMEDIATE_PUBLICATION_ILLIQUID_INSTRUMENT((short) 4),

    /**
     * 4 = Non-Immediate Publication : Deferral for 'Size Specific' (for RTS 2 only)
     */
    NON_IMMEDIATE_PUBLICATION_SIZE_SPECIFIC((short) 5),

    /**
     * 5 = Non-Immediate Publication : Deferrals of ILQD and SIZE (for RTS 2 use only)
     */
    NON_IMMEDIATE_PUBLICATION_ILQD_AND_SIZE((short) 6),

    /**
     * 6 = Non-Immediate Publication : Deferrals of ILQD and LRGS (for RTS 2 use only)
     */
    NON_IMMEDIATE_PUBLICATION_ILQD_AND_LRGS((short) 7);

    private static final MmtPostTradeDeferralReason[] BY_WIRE = new MmtPostTradeDeferralReason[256];

    static {
        for (MmtPostTradeDeferralReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtPostTradeDeferralReason(short wire) {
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
    public static MmtPostTradeDeferralReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
