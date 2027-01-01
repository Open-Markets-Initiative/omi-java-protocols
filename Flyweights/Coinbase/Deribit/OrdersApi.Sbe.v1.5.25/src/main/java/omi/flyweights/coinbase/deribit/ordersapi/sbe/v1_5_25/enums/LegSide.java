package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * legSide
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum LegSide {

    /**
     * BUY
     */
    BUY((byte) 1),

    /**
     * for use as mass cancel filter criteria
     */
    BOTH((byte) 0),

    /**
     * SELL
     */
    SELL((byte) -1);

    private static final LegSide[] BY_WIRE = new LegSide[256];

    static {
        for (LegSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    LegSide(byte wire) {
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
    public static LegSide get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
