package omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums;

/**
 * The current Market State, which this msg updates if the Security Status field contains a Market State Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketState {

    /**
     * Pre-opening
     */
    PRE_OPENING('P'),

    /**
     * Early session
     */
    EARLY_SESSION('E'),

    /**
     * Core session
     */
    CORE_SESSION('O'),

    /**
     * Late session (Non-NYSE only)
     */
    LATE_SESSION('L'),

    /**
     * Closed
     */
    CLOSED('X'),

    /**
     * NULL (0x00), default when the field is not populated
     */
    NO_VALUE('0');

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
