package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums;

/**
 * allocReportType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllocReportType {

    /**
     * REQUEST_TO_INTERMEDIARY
     */
    REQUEST_TO_INTERMEDIARY('8');

    private static final AllocReportType[] BY_WIRE = new AllocReportType[256];

    static {
        for (AllocReportType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllocReportType(char wire) {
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
    public static AllocReportType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
