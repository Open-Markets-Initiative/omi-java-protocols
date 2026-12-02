package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * contraOpenClose
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ContraOpenClose {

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

    private static final ContraOpenClose[] BY_WIRE = new ContraOpenClose[256];

    static {
        for (ContraOpenClose value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ContraOpenClose(byte wire) {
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
    public static ContraOpenClose get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
