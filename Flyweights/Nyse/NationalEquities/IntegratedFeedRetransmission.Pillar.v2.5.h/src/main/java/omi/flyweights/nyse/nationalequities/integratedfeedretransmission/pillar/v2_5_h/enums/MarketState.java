package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.enums;

/**
 * The current Market State, which this msg updates if the Security Status field contains a Market State Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketState {

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Overnight Session
     */
    OVERNIGHT_SESSION('N'),

    /**
     * Early Session
     */
    EARLY_SESSION('E'),

    /**
     * Core Session
     */
    CORE_SESSION('O'),

    /**
     * Late Session Non Nyse Only
     */
    LATE_SESSION_NON_NYSE_ONLY('L'),

    /**
     * Closed
     */
    CLOSED('X');

    private static final MarketState[] BY_WIRE = new MarketState[256];

    static {
        for (MarketState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketState(char wire) {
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
    public static MarketState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
