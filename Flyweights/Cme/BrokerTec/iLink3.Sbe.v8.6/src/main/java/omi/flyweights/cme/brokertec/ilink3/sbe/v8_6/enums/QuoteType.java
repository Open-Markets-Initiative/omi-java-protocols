package omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.enums;

/**
 * Type of quote requested
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteType {

    /**
     * Type of quote requested
     */
    NO_VALUE((short) 255),

    /**
     * Tradeable
     */
    TRADEABLE((short) 1);

    private static final QuoteType[] BY_WIRE = new QuoteType[256];

    static {
        for (QuoteType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteType(short wire) {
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
    public static QuoteType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
