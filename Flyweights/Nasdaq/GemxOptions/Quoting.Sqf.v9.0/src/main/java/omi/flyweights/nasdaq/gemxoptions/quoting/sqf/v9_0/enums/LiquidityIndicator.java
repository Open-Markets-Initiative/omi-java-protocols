package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums;

/**
 * Liquidity Indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LiquidityIndicator {

    /**
     * None
     */
    NONE((short) 0),

    /**
     * Maker
     */
    MAKER((short) 1),

    /**
     * Taker
     */
    TAKER((short) 2),

    /**
     * Response
     */
    RESPONSE((short) 4),

    /**
     * Hidden
     */
    HIDDEN((short) 5),

    /**
     * Opening Rotation
     */
    OPENING_ROTATION((short) 6),

    /**
     * Cross
     */
    CROSS((short) 7),

    /**
     * Flashed Order
     */
    FLASHED_ORDER((short) 8),

    /**
     * Flash Response
     */
    FLASH_RESPONSE((short) 9),

    /**
     * Routed Out
     */
    ROUTED_OUT((short) 10),

    /**
     * Trade Report
     */
    TRADE_REPORT((short) 11),

    /**
     * Combo Maker Against Combo
     */
    COMBO_MAKER_AGAINST_COMBO((short) 12),

    /**
     * Combo Taker Against Combo
     */
    COMBO_TAKER_AGAINST_COMBO((short) 13),

    /**
     * Combo Response Against Combo
     */
    COMBO_RESPONSE_AGAINST_COMBO((short) 14),

    /**
     * Combo Hidden Against Combo
     */
    COMBO_HIDDEN_AGAINST_COMBO((short) 15),

    /**
     * Combo Opening Rotation
     */
    COMBO_OPENING_ROTATION((short) 16),

    /**
     * Combo Cross
     */
    COMBO_CROSS((short) 17),

    /**
     * Combo Taker Against Regular
     */
    COMBO_TAKER_AGAINST_REGULAR((short) 18),

    /**
     * Regular Maker Against Combo
     */
    REGULAR_MAKER_AGAINST_COMBO((short) 19),

    /**
     * Combo Taker Against IO
     */
    COMBO_TAKER_AGAINST_IO((short) 20),

    /**
     * Regular (incl. PIM) Taker Against IO
     */
    REGULAR_INCL_PIM_TAKER_AGAINST_IO((short) 21),

    /**
     * IO Maker Against Combo
     */
    IO_MAKER_AGAINST_COMBO((short) 22),

    /**
     * IO Maker Against Regular
     */
    IO_MAKER_AGAINST_REGULAR((short) 23),

    /**
     * Regular Maker Against IO Participant
     */
    REGULAR_MAKER_AGAINST_IO_PARTICIPANT((short) 24),

    /**
     * IO Participant Taker Against Regular
     */
    IO_PARTICIPANT_TAKER_AGAINST_REGULAR((short) 25),

    /**
     * Broken Price Improvement
     */
    BROKEN_PRICE_IMPROVEMENT((short) 26),

    /**
     * Broken Facilitation
     */
    BROKEN_FACILITATION((short) 27),

    /**
     * Broken Solicitation
     */
    BROKEN_SOLICITATION((short) 28),

    /**
     * Combo Broken Price Improvement
     */
    COMBO_BROKEN_PRICE_IMPROVEMENT((short) 29),

    /**
     * Combo Broken Facilitation
     */
    COMBO_BROKEN_FACILITATION((short) 30),

    /**
     * Combo Broken Solicitation
     */
    COMBO_BROKEN_SOLICITATION((short) 31),

    /**
     * Block
     */
    BLOCK((short) 32),

    /**
     * Block Response
     */
    BLOCK_RESPONSE((short) 33),

    /**
     * Directed Response
     */
    DIRECTED_RESPONSE((short) 34),

    /**
     * Facilitation
     */
    FACILITATION((short) 35),

    /**
     * Facilitation Response
     */
    FACILITATION_RESPONSE((short) 36),

    /**
     * Price Improvement
     */
    PRICE_IMPROVEMENT((short) 37),

    /**
     * Price improvement Response
     */
    PRICE_IMPROVEMENT_RESPONSE((short) 38),

    /**
     * Solicitation
     */
    SOLICITATION((short) 39),

    /**
     * Solicitation Response
     */
    SOLICITATION_RESPONSE((short) 40),

    /**
     * Qualified Contingent Cross
     */
    QUALIFIED_CONTINGENT_CROSS((short) 41),

    /**
     * Customer to Customer
     */
    CUSTOMER_TO_CUSTOMER((short) 42),

    /**
     * Combo Facilitation
     */
    COMBO_FACILITATION((short) 43),

    /**
     * Combo Facilitation Response
     */
    COMBO_FACILITATION_RESPONSE((short) 44),

    /**
     * Combo Price Improvement
     */
    COMBO_PRICE_IMPROVEMENT((short) 45),

    /**
     * Combo Price Improvement Response
     */
    COMBO_PRICE_IMPROVEMENT_RESPONSE((short) 46),

    /**
     * Combo Solicitation
     */
    COMBO_SOLICITATION((short) 47),

    /**
     * Combo Solicitation Response
     */
    COMBO_SOLICITATION_RESPONSE((short) 48),

    /**
     * Combo Qualified Contingent Cross
     */
    COMBO_QUALIFIED_CONTINGENT_CROSS((short) 49),

    /**
     * Combo Customer to Customer
     */
    COMBO_CUSTOMER_TO_CUSTOMER((short) 50),

    /**
     * Sweep Routed Out
     */
    SWEEP_ROUTED_OUT((short) 51),

    /**
     * Sweep Trade Report
     */
    SWEEP_TRADE_REPORT((short) 52),

    /**
     * Combo Taker Against Regular - Thru NBBO
     */
    COMBO_TAKER_AGAINST_REGULAR_THRU_NBBO((short) 53),

    /**
     * Combo Taker Against IO - Thru NBBO
     */
    COMBO_TAKER_AGAINST_IO_THRU_NBBO((short) 54),

    /**
     * Simple Exposure Order - Upon Receipt
     */
    SIMPLE_EXPOSURE_ORDER_UPON_RECEIPT((short) 55),

    /**
     * Simple Exposure Order - Subsequent
     */
    SIMPLE_EXPOSURE_ORDER_SUBSEQUENT((short) 56),

    /**
     * Simple Exposure Order - Responder
     */
    SIMPLE_EXPOSURE_ORDER_RESPONDER((short) 57),

    /**
     * Flex Auction
     */
    FLEX_AUCTION((short) 58),

    /**
     * Flex Auction Responder
     */
    FLEX_AUCTION_RESPONDER((short) 59),

    /**
     * Flex Price Improvement
     */
    FLEX_PRICE_IMPROVEMENT((short) 60),

    /**
     * Flex Price Improvement Responder
     */
    FLEX_PRICE_IMPROVEMENT_RESPONDER((short) 61),

    /**
     * Flex Broken Price Improvement
     */
    FLEX_BROKEN_PRICE_IMPROVEMENT((short) 62),

    /**
     * Flex Solicitation
     */
    FLEX_SOLICITATION((short) 63),

    /**
     * Flex Solicitation Responder
     */
    FLEX_SOLICITATION_RESPONDER((short) 64),

    /**
     * Flex Broken Solicitation
     */
    FLEX_BROKEN_SOLICITATION((short) 65),

    /**
     * Combo Flex Auction
     */
    COMBO_FLEX_AUCTION((short) 66),

    /**
     * Combo Flex Auction Responder
     */
    COMBO_FLEX_AUCTION_RESPONDER((short) 67),

    /**
     * Combo Flex Price Improvement
     */
    COMBO_FLEX_PRICE_IMPROVEMENT((short) 68),

    /**
     * Combo Flex Price Improvement Responder
     */
    COMBO_FLEX_PRICE_IMPROVEMENT_RESPONDER((short) 69),

    /**
     * Combo Flex Broken Price Improvement
     */
    COMBO_FLEX_BROKEN_PRICE_IMPROVEMENT((short) 70),

    /**
     * Combo Flex Solicitation
     */
    COMBO_FLEX_SOLICITATION((short) 71),

    /**
     * Combo Flex Solicitation Responder
     */
    COMBO_FLEX_SOLICITATION_RESPONDER((short) 72),

    /**
     * Combo Flex Broken Solicitation
     */
    COMBO_FLEX_BROKEN_SOLICITATION((short) 73);

    private static final LiquidityIndicator[] BY_WIRE = new LiquidityIndicator[256];

    static {
        for (LiquidityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LiquidityIndicator(short wire) {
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
    public static LiquidityIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
