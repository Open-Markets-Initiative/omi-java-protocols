package omi.flyweights.miax.miaxoptions.clearingtradedrop.ctd.v1_8_a.enums;

/**
 * See Appendix A for list of possible values. This is the corrected trade condition if that condition changed in a trade correction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Space = Regular
     */
    REGULAR(' '),

    /**
     * Cancel of Trade previously reported other than as the last or opening for the particular Option
     */
    CANCEL_OF_TRADE_PREVIOUSLY_REPORTED_OTHER_THAN_AS_THE_LAST_OR_OPENING('A'),

    /**
     * Trade that is Late and is out of sequence
     */
    LATE_AND_IS_OUT_OF_SEQUENCE('B'),

    /**
     * Cancel of the last reported Trade for the particular Option
     */
    CANCEL_OF_THE_LAST_REPORTED_TRADE('C'),

    /**
     * Trade that is Late and is in correct sequence
     */
    LATE_AND_IS_IN_CORRECT_SEQUENCE('D'),

    /**
     * Cancel of the first (opening) reported Trade for the particular Option
     */
    CANCEL_OF_THE_FIRST_REPORTED_TRADE('E'),

    /**
     * Trade that is late report of the opening trade and is out of sequence
     */
    LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_OUT_OF_SEQUENCE('F'),

    /**
     * Cancel of the only reported Trade for the particular Option
     */
    CANCEL_OF_THE_ONLY_REPORTED_TRADE('G'),

    /**
     * Trade that is late report of the opening trade and is in correct sequence
     */
    LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_IN_CORRECT_SEQUENCE('H'),

    /**
     * Reserved for future use
     */
    RESERVED_I('I'),

    /**
     * Trade due to reopening of an Option in which trading has been previously halted; process as a regular transaction.
     */
    REOPENING_OF_AN_OPTION('J'),

    /**
     * Reserved for future use
     */
    RESERVED_K('K'),

    /**
     * Reserved for future use
     */
    RESERVED_L('L'),

    /**
     * Reserved for future use
     */
    RESERVED_M('M'),

    /**
     * Reserved for future use
     */
    RESERVED_N('N'),

    /**
     * Reserved for future use
     */
    RESERVED_O('O'),

    /**
     * Reserved for future use
     */
    RESERVED_P('P'),

    /**
     * Reserved for future use
     */
    RESERVED_Q('Q'),

    /**
     * Trade was the execution of an order which was “stopped” at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don’t update “last”.
     */
    EXECUTION_OF_A_STOPPED_ORDER('R'),

    /**
     * Trade was the execution of an order identified as an Intermarket Sweep Order (ISO).
     */
    EXECUTION_OF_AN_ISO_ORDER('S'),

    /**
     * Reserved for future use
     */
    RESERVED_T('T'),

    /**
     * Trade that is Trade Through Exempt. The trade should be treated like a regular sale.
     */
    TRADE_THROUGH_EXEMPT('X');

    private static final TradeCondition[] BY_WIRE = new TradeCondition[256];

    static {
        for (TradeCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCondition(char wire) {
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
    public static TradeCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
