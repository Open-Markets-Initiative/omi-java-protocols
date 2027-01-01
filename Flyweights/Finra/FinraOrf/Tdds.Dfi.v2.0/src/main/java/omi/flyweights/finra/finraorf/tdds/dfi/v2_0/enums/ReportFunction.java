package omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums;

/**
 * This Function field denotes if the original trade report is being cancelled or was reported in error
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReportFunction {

    /**
     * Cancel
     */
    CANCEL('C'),

    /**
     * Error
     */
    ERROR('E'),

    /**
     * Correction
     */
    CORRECTION('N');

    private static final ReportFunction[] BY_WIRE = new ReportFunction[256];

    static {
        for (ReportFunction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReportFunction(char wire) {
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
    public static ReportFunction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
