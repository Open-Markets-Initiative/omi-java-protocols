package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Trading Mode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtTradingMode {

    /**
     * 1 = Undefined Auction
     */
    UNDEFINED_AUCTION((short) 1),

    /**
     * O = Scheduled Opening Auction
     */
    SCHEDULED_OPENING_AUCTION((short) 2),

    /**
     * K = Scheduled Closing Auction
     */
    SCHEDULED_CLOSING_AUCTION((short) 3),

    /**
     * I = Scheduled Intraday Auction
     */
    SCHEDULED_INTRADAY_AUCTION((short) 4),

    /**
     * U = Unscheduled Auction
     */
    UNSCHEDULED_AUCTION((short) 5),

    /**
     * 2 = Continuous Trading
     */
    CONTINUOUS_TRADING((short) 6),

    /**
     * 3 = At Market Close Trading
     */
    AT_MARKET_CLOSE_TRADING((short) 7),

    /**
     * 4 = Out Of Main Session Trading
     */
    OUT_OF_MAIN_SESSION_TRADING((short) 8),

    /**
     * 5 = Trade Reporting (On Exchange)
     */
    TRADE_REPORTING_ON_EXCHANGE((short) 9),

    /**
     * 6 = Trade Reporting (Off Exchange)
     */
    TRADE_REPORTING_OFF_EXCHANGE((short) 10),

    /**
     * 7 = Trade Reporting (Systematic Internaliser)
     */
    TRADE_REPORTING_SYSTEMATIC_INTERNALISER((short) 11);

    private static final MmtTradingMode[] BY_WIRE = new MmtTradingMode[256];

    static {
        for (MmtTradingMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtTradingMode(short wire) {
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
    public static MmtTradingMode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
