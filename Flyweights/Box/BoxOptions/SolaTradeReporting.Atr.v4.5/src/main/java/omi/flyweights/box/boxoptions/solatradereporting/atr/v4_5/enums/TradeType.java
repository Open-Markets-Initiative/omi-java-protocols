package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums;

/**
 * Possible values: N: Normal – A regular trade O: CrossedOrders – A trade with the same Firm ID on both sides T: TraderCrossedOrders – A trade with the same Trader ID on both sides M: TPR Trade – A trade done by a Third Party Router P: PIP – A trade done at the end of a PIP auction F: FirmDo – A trade resulting from a Directed Order A: AsOf – A trade entered by the BOX MOC to correct a trade executed on a previous day E: Late – A trade entered by the BOX MOC to correct a trade executed on the same day S: Solicitation – A trade done as part of a Solicitation auction I: Facilitation – A trade done as part of a Facilitation auction R: FloorTrade C: Customer Cross Orders or Qualified Contingent Cross Orders
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Crossed Orders A Trade With The Same Firm Id On Both Sides
     */
    CROSSED_ORDERS_A_TRADE_WITH_THE_SAME_FIRM_ID_ON_BOTH_SIDES('O'),

    /**
     * Trader Crossed Orders A Trade With The Same Trader Id On Both Sides
     */
    TRADER_CROSSED_ORDERS_A_TRADE_WITH_THE_SAME_TRADER_ID_ON_BOTH_SIDES('T'),

    /**
     * Tpr Trade A Trade Done By A Third Party Router
     */
    TPR_TRADE_A_TRADE_DONE_BY_A_THIRD_PARTY_ROUTER('M'),

    /**
     * Pip A Trade Done At The End Of A Pip Auction
     */
    PIP_A_TRADE_DONE_AT_THE_END_OF_A_PIP_AUCTION('P'),

    /**
     * Firm Do A Trade Resulting From A Directed Order
     */
    FIRM_DO_A_TRADE_RESULTING_FROM_A_DIRECTED_ORDER('F'),

    /**
     * As Of A Trade Entered By The Box Moc To Correct A Trade Executed On A Previous Day
     */
    AS_OF_A_TRADE_ENTERED_BY_THE_BOX_MOC_TO_CORRECT_A_TRADE_EXECUTED_ON_A_PREVIOUS_DAY('A'),

    /**
     * Late A Trade Entered By The Box Moc To Correct A Trade Executed On The Same Day
     */
    LATE_A_TRADE_ENTERED_BY_THE_BOX_MOC_TO_CORRECT_A_TRADE_EXECUTED_ON_THE_SAME_DAY('E'),

    /**
     * Solicitation A Trade Done As Part Of A Solicitation Auction
     */
    SOLICITATION_A_TRADE_DONE_AS_PART_OF_A_SOLICITATION_AUCTION('S'),

    /**
     * Facilitation A Trade Done As Part Of A Facilitation Auction
     */
    FACILITATION_A_TRADE_DONE_AS_PART_OF_A_FACILITATION_AUCTION('I'),

    /**
     * Floor Trade
     */
    FLOOR_TRADE('R'),

    /**
     * Customer Cross Orders Or Qualified Contingent Cross Orders
     */
    CUSTOMER_CROSS_ORDERS_OR_QUALIFIED_CONTINGENT_CROSS_ORDERS('C');

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeType(char wire) {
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
    public static TradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
