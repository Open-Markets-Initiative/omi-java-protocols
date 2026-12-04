package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

/**
 * The allocation model used by the MIAX Futures Onyx Trading Platform for the Product
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MatchAlgorithm {

    /**
     * Price Time
     */
    PRICE_TIME('P');

    private static final MatchAlgorithm[] BY_WIRE = new MatchAlgorithm[256];

    static {
        for (MatchAlgorithm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MatchAlgorithm(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MatchAlgorithm get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
