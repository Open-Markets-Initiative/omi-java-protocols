package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * Identifies the type of quote cancellation A: Cancelled by the Trader D: MMP – Percent Of Quote has been reached E: Maximum Triggers Protection Limit Exceeded G: Cancelled By Supervisor I: Eliminated on Disconnect L: Traded Activity Protection Limit Exceeded M: Cancelled by the BOX Market Operations Center (MOC) O: Eliminated Due To Drill Through Protection P: MMP - Max number of trades has been reached Q: Quotes Cancelled R: MMP - Max value has been reached S: Cancelled by the System T: MMP - Max Volume has been reached N: MMP - Max Delta Volume has been reached V: MMP - Max Delta Value has been reached W: Cancel Pending
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCancelReason {

    /**
     * Cancelled By The Trader
     */
    CANCELLED_BY_THE_TRADER('A'),

    /**
     * Mmp Percent Of Quote Has Been Reached
     */
    MMP_PERCENT_OF_QUOTE_HAS_BEEN_REACHED('D'),

    /**
     * Maximum Triggers Protection Limit Exceeded
     */
    MAXIMUM_TRIGGERS_PROTECTION_LIMIT_EXCEEDED('E'),

    /**
     * Cancelled By Supervisor
     */
    CANCELLED_BY_SUPERVISOR('G'),

    /**
     * Eliminated On Disconnect
     */
    ELIMINATED_ON_DISCONNECT('I'),

    /**
     * Traded Activity Protection Limit Exceeded
     */
    TRADED_ACTIVITY_PROTECTION_LIMIT_EXCEEDED('L'),

    /**
     * Cancelled By The Box Market Operations Center Moc
     */
    CANCELLED_BY_THE_BOX_MARKET_OPERATIONS_CENTER_MOC('M'),

    /**
     * Eliminated Due To Drill Through Protection
     */
    ELIMINATED_DUE_TO_DRILL_THROUGH_PROTECTION('O'),

    /**
     * Mmp Max Number Of Trades Has Been Reached
     */
    MMP_MAX_NUMBER_OF_TRADES_HAS_BEEN_REACHED('P'),

    /**
     * Quotes Cancelled
     */
    QUOTES_CANCELLED('Q'),

    /**
     * Mmp Max Value Has Been Reached
     */
    MMP_MAX_VALUE_HAS_BEEN_REACHED('R'),

    /**
     * Cancelled By The System
     */
    CANCELLED_BY_THE_SYSTEM('S'),

    /**
     * Mmp Max Volume Has Been Reached
     */
    MMP_MAX_VOLUME_HAS_BEEN_REACHED('T'),

    /**
     * Mmp Max Delta Volume Has Been Reached
     */
    MMP_MAX_DELTA_VOLUME_HAS_BEEN_REACHED('N'),

    /**
     * Mmp Max Delta Value Has Been Reached
     */
    MMP_MAX_DELTA_VALUE_HAS_BEEN_REACHED('V'),

    /**
     * Cancel Pending
     */
    CANCEL_PENDING('W');

    private static final QuoteCancelReason[] BY_WIRE = new QuoteCancelReason[256];

    static {
        for (QuoteCancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteCancelReason(char wire) {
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
    public static QuoteCancelReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
