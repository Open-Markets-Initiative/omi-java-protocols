package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * Category 3: Extended Hours Or Sequence Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExtendedHoursOrSequenceType {

    /**
     * Not Extended Hours Or Sold Out Of Sequence
     */
    NOT_EXTENDED_HOURS_OR_SOLD_OUT_OF_SEQUENCE(' '),

    /**
     * Sold Last
     */
    SOLD_LAST('L'),

    /**
     * Extended Hours Trade
     */
    EXTENDED_HOURS_TRADE('T'),

    /**
     * Extended Hours Sold
     */
    EXTENDED_HOURS_SOLD('U'),

    /**
     * Sold Out Of Sequence
     */
    SOLD_OUT_OF_SEQUENCE('Z');

    private static final ExtendedHoursOrSequenceType[] BY_WIRE = new ExtendedHoursOrSequenceType[256];

    static {
        for (ExtendedHoursOrSequenceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExtendedHoursOrSequenceType(char wire) {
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
    public static ExtendedHoursOrSequenceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
