package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Contra side open/close indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContraOpenClose {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Open
     */
    OPEN((short) 1),

    /**
     * Close
     */
    CLOSE((short) 2);

    private static final ContraOpenClose[] BY_WIRE = new ContraOpenClose[256];

    static {
        for (ContraOpenClose value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ContraOpenClose(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ContraOpenClose get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
