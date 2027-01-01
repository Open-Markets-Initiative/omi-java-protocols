package omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.enums;

/**
 * Type of summary message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SummaryType {

    /**
     * Start of Day
     */
    SOD('1'),

    /**
     * End of Day
     */
    EOD('2');

    private static final SummaryType[] BY_WIRE = new SummaryType[256];

    static {
        for (SummaryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SummaryType(char wire) {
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
    public static SummaryType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
