package omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.enums;

/**
 * SecurityTradingStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingStatus {

    /**
     * Trading halt
     */
    TRADING_HALT((short) 2),

    /**
     * Ready to trade
     */
    READY_TO_TRADE((short) 17),

    /**
     * Not available for trading
     */
    NOT_AVAILABLE_FOR_TRADING((short) 18),

    /**
     * Not traded on this market
     */
    NOT_TRADED_ON_THIS_MARKET((short) 19),

    /**
     * Unknown or Invalid status
     */
    UNKNOWN_OR_INVALID((short) 20),

    /**
     * Pre-open
     */
    PRE_OPEN((short) 21),

    /**
     * Discrete auction started
     */
    DISCRETE_AUCTION_OPEN((short) 119),

    /**
     * Discrete auction ended
     */
    DISCRETE_AUCTION_CLOSE((short) 121),

    /**
     * Instrument halt
     */
    INSTRUMENT_HALT((short) 122),

    /**
     * Ready to trade. Close position
     */
    CLOSE_POSITION((short) 123),

    /**
     * Discrete auction. Close position
     */
    DISCRETE_AUCTION_CLOSE_POSITION((short) 124);

    private static final SecurityTradingStatus[] BY_WIRE = new SecurityTradingStatus[256];

    static {
        for (SecurityTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTradingStatus(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SecurityTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
