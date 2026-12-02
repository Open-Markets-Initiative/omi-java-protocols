package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.enums;

/**
 * Indicates the current session state for the contract.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Pending
     */
    PENDING('p'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Pre-Open (or first price discovery)
     */
    PRE_OPEN('P'),

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Levelling
     */
    LEVELLING('l'),

    /**
     * Locked
     */
    LOCKED('L'),

    /**
     * Opened
     */
    OPENED('O'),

    /**
     * End Lock or Unavailable
     */
    UNAVAILABLE('U'),

    /**
     * Pre-Price Discovery
     */
    PRE_PRICE_DISCOVERY('d'),

    /**
     * Inactive or deactivated single session option
     */
    INACTIVE('I'),

    /**
     * Price Discovery (a subsequent price discovery)
     */
    PRICE_DISCOVERY('D'),

    /**
     * Activated or re-activated single session option
     */
    ACTIVATED('A'),

    /**
     * Regulatory Halt (an ad hoc price discovery)
     */
    REGULATORY_HALT('R');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
