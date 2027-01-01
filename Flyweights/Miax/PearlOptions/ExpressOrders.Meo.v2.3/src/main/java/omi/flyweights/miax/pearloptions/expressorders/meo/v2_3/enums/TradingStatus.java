package omi.flyweights.miax.pearloptions.expressorders.meo.v2_3.enums;

/**
 * Trading status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Pearl Has Halted Trading For This Underlying Symbol
     */
    PEARL_HAS_HALTED_TRADING_FOR_THIS_UNDERLYING_SYMBOL('H'),

    /**
     * Pearl Will Resume Trading Reopen For This Underlying Symbol
     */
    PEARL_WILL_RESUME_TRADING_REOPEN_FOR_THIS_UNDERLYING_SYMBOL('R'),

    /**
     * Pearl Will Open Trading For This Underlying Symbol
     */
    PEARL_WILL_OPEN_TRADING_FOR_THIS_UNDERLYING_SYMBOL('O'),

    /**
     * Pearl Has Closed Trading For This Underlying Symbol
     */
    PEARL_HAS_CLOSED_TRADING_FOR_THIS_UNDERLYING_SYMBOL('C');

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
