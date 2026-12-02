package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * mpidFilter
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MpidFilter {

    /**
     * Take BulkAction explicitly for this MPID on this session.
     */
    EXPLICIT_MPID((short) 0),

    /**
     * Take BulkAction across MPIDs on this session.
     */
    ACROSS_MPI_DS((short) 1);

    private static final MpidFilter[] BY_WIRE = new MpidFilter[256];

    static {
        for (MpidFilter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MpidFilter(short wire) {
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
    public static MpidFilter get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
