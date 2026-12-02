package omi.flyweights.eurex.t7.eti.fbe.v8_0.enums;

/**
 * Defines the QuoteQualifier values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteQualifier {

    /**
     * Manual Trade
     */
    NONE((short) 0),

    /**
     * Auto Trade / Eurex EnLight Straight-Through-Processing (STP)
     */
    STP((short) 4),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteQualifier[] BY_WIRE = new QuoteQualifier[256];

    static {
        for (QuoteQualifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteQualifier(short wire) {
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
    public static QuoteQualifier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
