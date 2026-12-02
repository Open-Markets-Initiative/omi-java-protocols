package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * openClose
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OpenClose {

    /**
     * Open
     */
    OPEN((byte) 0),

    /**
     * Close
     */
    CLOSE((byte) 1),

    /**
     * NotApplicable
     */
    NOT_APPLICABLE((byte) 2);

    private static final OpenClose[] BY_WIRE = new OpenClose[256];

    static {
        for (OpenClose value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    OpenClose(byte wire) {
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
    public static OpenClose get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
