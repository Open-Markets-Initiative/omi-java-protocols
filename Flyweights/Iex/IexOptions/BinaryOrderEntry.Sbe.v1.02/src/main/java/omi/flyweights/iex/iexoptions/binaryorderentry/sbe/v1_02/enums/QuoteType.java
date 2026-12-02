package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * Type of quote
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteType {

    /**
     * Standard
     */
    STANDARD((byte) 0),

    /**
     * Reprice
     */
    REPRICE((byte) 1),

    /**
     * Cancel
     */
    CANCEL((byte) 2);

    private static final QuoteType[] BY_WIRE = new QuoteType[256];

    static {
        for (QuoteType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    QuoteType(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
