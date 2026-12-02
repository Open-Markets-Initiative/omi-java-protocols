package omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.enums;

/**
 * RFQ side
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfqSide {

    /**
     * RFQ side
     */
    NO_VALUE((short) 255),

    /**
     * Buy
     */
    BUY((short) 1),

    /**
     * Sell
     */
    SELL((short) 2),

    /**
     * Cross
     */
    CROSS((short) 8);

    private static final RfqSide[] BY_WIRE = new RfqSide[256];

    static {
        for (RfqSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfqSide(short wire) {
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
    public static RfqSide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
