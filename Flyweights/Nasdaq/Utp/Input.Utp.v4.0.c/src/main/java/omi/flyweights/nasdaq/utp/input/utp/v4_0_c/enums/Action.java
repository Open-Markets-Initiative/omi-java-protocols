package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums;

/**
 * Trading Action Code (H/Q/T/P)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Action {

    /**
     * Trading Halt
     */
    TRADING_HALT('H'),

    /**
     * Quotation Resumption Including Revoke Emergency Market Action
     */
    QUOTATION_RESUMPTION_INCLUDING_REVOKE_EMERGENCY_MARKET_ACTION('Q'),

    /**
     * Trading Resumption
     */
    TRADING_RESUMPTION('T'),

    /**
     * Volatility Trading Pause
     */
    VOLATILITY_TRADING_PAUSE('P'),

    /**
     * Wipeout Quote
     */
    WIPEOUT_QUOTE('W'),

    /**
     * Emergency Market Action Wipeout And Reject New Quotes
     */
    EMERGENCY_MARKET_ACTION_WIPEOUT_AND_REJECT_NEW_QUOTES('E'),

    /**
     * Clear Odd Lot Quotes
     */
    CLEAR_ODD_LOT_QUOTES('O');

    private static final Action[] BY_WIRE = new Action[256];

    static {
        for (Action value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Action(char wire) {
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
    public static Action get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
