package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.enums;

/**
 * multiLegReportingType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MultiLegReportingType {

    /**
     * SINGLE_SECURITY
     */
    SINGLE_SECURITY('1'),

    /**
     * INDIVIDUALLEG_OF_MULTILEG_SECURITY
     */
    INDIVIDUALLEG_OF_MULTILEG_SECURITY('2'),

    /**
     * MULTILEG_SECURITY
     */
    MULTILEG_SECURITY('3'),

    /**
     * multiLegReportingType
     */
    NO_VALUE('0');

    private static final MultiLegReportingType[] BY_WIRE = new MultiLegReportingType[256];

    static {
        for (MultiLegReportingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MultiLegReportingType(char wire) {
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
    public static MultiLegReportingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
