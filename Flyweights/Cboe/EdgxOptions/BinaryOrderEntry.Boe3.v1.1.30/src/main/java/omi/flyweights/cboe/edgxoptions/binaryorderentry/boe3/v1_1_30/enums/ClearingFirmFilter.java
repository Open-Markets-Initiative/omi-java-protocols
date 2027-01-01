package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * Clearing firm filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClearingFirmFilter {

    /**
     * No filtering by clearing firm relationship is performed
     */
    NO_FILTERING_BY_CLEARING_FIRM('A'),

    /**
     * All orders that were sent under the clearing relationship specified in ClearingFirm field
     */
    SPECIFIED_CLEARING_FIRM('F');

    private static final ClearingFirmFilter[] BY_WIRE = new ClearingFirmFilter[256];

    static {
        for (ClearingFirmFilter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClearingFirmFilter(char wire) {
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
    public static ClearingFirmFilter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
