package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * Defines the PrivateQuote values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PrivateQuote {

    /**
     * Private Quote
     */
    PRIVATE_QUOTE((short) 2);

    private static final PrivateQuote[] BY_WIRE = new PrivateQuote[256];

    static {
        for (PrivateQuote value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PrivateQuote(short wire) {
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
    public static PrivateQuote get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
