package omi.flyweights.cme.globex.settlements.sbe.v7_0.enums;

/**
 * High price origin indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HighPxInd {

    /**
     * Ask
     */
    ASK('A'),

    /**
     * Bid
     */
    BID('B'),

    /**
     * Trade
     */
    TRADE('T');

    private static final HighPxInd[] BY_WIRE = new HighPxInd[256];

    static {
        for (HighPxInd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HighPxInd(char wire) {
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
    public static HighPxInd get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
