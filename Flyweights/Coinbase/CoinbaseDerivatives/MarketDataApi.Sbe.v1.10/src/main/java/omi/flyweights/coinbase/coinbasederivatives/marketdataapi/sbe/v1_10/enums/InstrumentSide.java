package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums;

/**
 * 1 buy, -1 sell, 0 opening fill, and -128 where side does not apply to the message
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentSide {

    /**
     * Buy
     */
    BUY((byte) 1),

    /**
     * Sell
     */
    SELL((byte) -1),

    /**
     * Opening fill
     */
    OPENING_FILL((byte) 0),

    /**
     * Null value, used in messages in which side is not applicable
     */
    NO_VALUE((byte) -128);

    private static final InstrumentSide[] BY_WIRE = new InstrumentSide[256];

    static {
        for (InstrumentSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    InstrumentSide(byte wire) {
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
    public static InstrumentSide get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
