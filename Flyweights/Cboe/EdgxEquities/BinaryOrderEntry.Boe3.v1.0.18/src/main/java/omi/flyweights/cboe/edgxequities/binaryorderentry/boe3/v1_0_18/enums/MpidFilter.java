package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.enums;

/**
 * 1st character: MPID Filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MpidFilter {

    /**
     * No filtering by MPID is performed
     */
    NO_FILTERING_BY_MPID('A'),

    /**
     * All orders that were sent under the clearing relationship specified in ClearingFirm field
     */
    SPECIFIED_CLEARING_FIRM('F');

    private static final MpidFilter[] BY_WIRE = new MpidFilter[256];

    static {
        for (MpidFilter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MpidFilter(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MpidFilter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
