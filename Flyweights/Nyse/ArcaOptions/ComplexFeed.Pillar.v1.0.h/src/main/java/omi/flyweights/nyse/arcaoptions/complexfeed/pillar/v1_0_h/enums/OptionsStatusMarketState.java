package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.enums;

/**
 * The current Market State.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionsStatusMarketState {

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Core Session
     */
    CORE_SESSION('O'),

    /**
     * Closed
     */
    CLOSED('X'),

    /**
     * Early Session Eth Eligible Only
     */
    EARLY_SESSION_ETH_ELIGIBLE_ONLY('E'),

    /**
     * Late Session Eth Eligible Only
     */
    LATE_SESSION_ETH_ELIGIBLE_ONLY('L');

    private static final OptionsStatusMarketState[] BY_WIRE = new OptionsStatusMarketState[256];

    static {
        for (OptionsStatusMarketState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionsStatusMarketState(char wire) {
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
    public static OptionsStatusMarketState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
