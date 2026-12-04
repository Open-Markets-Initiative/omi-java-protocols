package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums;

/**
 * Why the retransmit was rejected: 1 sequence too low, 2 sequence too high, 3 rate limit exceeded, 4 other error
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Reason {

    /**
     * SEQ_TOO_LOW
     */
    SEQ_TOO_LOW((byte) 1),

    /**
     * SEQ_TOO_HIGH
     */
    SEQ_TOO_HIGH((byte) 2),

    /**
     * RATE_LIMIT_EXCEEDED
     */
    RATE_LIMIT_EXCEEDED((byte) 3),

    /**
     * OTHER_ERROR
     */
    OTHER_ERROR((byte) 4);

    private static final Reason[] BY_WIRE = new Reason[256];

    static {
        for (Reason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    Reason(byte wire) {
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
    public static Reason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
