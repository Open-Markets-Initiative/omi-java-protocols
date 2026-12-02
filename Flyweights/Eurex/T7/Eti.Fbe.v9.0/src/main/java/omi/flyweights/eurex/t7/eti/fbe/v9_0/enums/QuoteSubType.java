package omi.flyweights.eurex.t7.eti.fbe.v9_0.enums;

/**
 * Defines the QuoteSubType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteSubType {

    /**
     * Working Delta
     */
    WORKING_DELTA((short) 1),

    /**
     * Basis Trade
     */
    BASIS_TRADE((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteSubType[] BY_WIRE = new QuoteSubType[256];

    static {
        for (QuoteSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteSubType(short wire) {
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
    public static QuoteSubType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
