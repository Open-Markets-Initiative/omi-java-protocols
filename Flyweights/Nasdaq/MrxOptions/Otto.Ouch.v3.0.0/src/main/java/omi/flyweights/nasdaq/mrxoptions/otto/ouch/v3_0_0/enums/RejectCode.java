package omi.flyweights.nasdaq.mrxoptions.otto.ouch.v3_0_0.enums;

/**
 * Reason for the reject. See Reject Codes
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectCode {

    /**
     * Invalid Firm
     */
    INVALID_FIRM(10),

    /**
     * Invalid Instrument
     */
    INVALID_INSTRUMENT(11),

    /**
     * Invalid InstrumentType
     */
    INVALID_INSTRUMENT_TYPE(12),

    /**
     * Invalid Quantity
     */
    INVALID_QUANTITY(13),

    /**
     * Invalid Price
     */
    INVALID_PRICE(14),

    /**
     * Invalid Side
     */
    INVALID_SIDE(15),

    /**
     * Invalid Tif
     */
    INVALID_TIF(16),

    /**
     * Invalid Iso
     */
    INVALID_ISO(17),

    /**
     * Invalid AuctionType
     */
    INVALID_AUCTION_TYPE(18),

    /**
     * Invalid AuctionId
     */
    INVALID_AUCTION_ID(19),

    /**
     * Invalid OrderType
     */
    INVALID_ORDER_TYPE(20),

    /**
     * Invalid PrefParty
     */
    INVALID_PREF_PARTY(21),

    /**
     * Invalid ALO
     */
    INVALID_ALO(22),

    /**
     * Invalid Capacity
     */
    INVALID_CAPACITY(23),

    /**
     * Invalid ReservedInst
     */
    INVALID_RESERVED_INST(24),

    /**
     * Invalid Trade
     */
    INVALID_TRADE(25),

    /**
     * Invalid Format
     */
    INVALID_FORMAT(26),

    /**
     * Invalid CrossType
     */
    INVALID_CROSS_TYPE(27),

    /**
     * Invalid MinQuantity
     */
    INVALID_MIN_QUANTITY(28),

    /**
     * Invalid PriceProtection
     */
    INVALID_PRICE_PROTECTION(29),

    /**
     * Invalid Reserve
     */
    INVALID_RESERVE(30),

    /**
     * Invalid Persist
     */
    INVALID_PERSIST(31),

    /**
     * Invalid ShortSaleInd
     */
    INVALID_SHORT_SALE_IND(32),

    /**
     * Invalid Product
     */
    INVALID_PRODUCT(33),

    /**
     * Invalid Scope
     */
    INVALID_SCOPE(34),

    /**
     * Invalid Clearing Info
     */
    INVALID_CLEARING_INFO(35),

    /**
     * Invalid Position Effect
     */
    INVALID_POSITION_EFFECT(36),

    /**
     * Invalid CrossId
     */
    INVALID_CROSS_ID(37),

    /**
     * Invalid MatchId
     */
    INVALID_MATCH_ID(38),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID(39),

    /**
     * Invalid Killswitch Action
     */
    INVALID_KILLSWITCH_ACTION(40),

    /**
     * Invalid Leg Count
     */
    INVALID_LEG_COUNT(41),

    /**
     * Invalid Leg Type
     */
    INVALID_LEG_TYPE(42),

    /**
     * Invalid Leg Ratio
     */
    INVALID_LEG_RATIO(43),

    /**
     * Invalid Mpid
     */
    INVALID_MPID(44),

    /**
     * Invalid Time
     */
    INVALID_TIME(45),

    /**
     * Invalid Msg Type
     */
    INVALID_MSG_TYPE(46),

    /**
     * Invalid Disclosure Mask
     */
    INVALID_DISCLOSURE_MASK(47),

    /**
     * Post Only Reprice
     */
    POST_ONLY_REPRICE(48),

    /**
     * UnAuthorized GiveUp
     */
    UN_AUTHORIZED_GIVE_UP(49),

    /**
     * InvalidSession
     */
    INVALID_SESSION(50),

    /**
     * Not Authorized for ETH
     */
    NOT_AUTHORIZED_FOR_ETH(51),

    /**
     * Not Free Trading
     */
    NOT_FREE_TRADING(101),

    /**
     * Pref Not Allowed
     */
    PREF_NOT_ALLOWED(102),

    /**
     * Stock Combo Not Allowed
     */
    STOCK_COMBO_NOT_ALLOWED(103),

    /**
     * Instrument Halted
     */
    INSTRUMENT_HALTED(104),

    /**
     * Kill Switch In Effect
     */
    KILL_SWITCH_IN_EFFECT(105),

    /**
     * System Closed
     */
    SYSTEM_CLOSED(106),

    /**
     * Test Mode
     */
    TEST_MODE(107),

    /**
     * Order Not Found
     */
    ORDER_NOT_FOUND(108),

    /**
     * Too Late To Act
     */
    TOO_LATE_TO_ACT(109),

    /**
     * Instrument Closed
     */
    INSTRUMENT_CLOSED(110),

    /**
     * Instrument State
     */
    INSTRUMENT_STATE(111),

    /**
     * Action Not Allowed
     */
    ACTION_NOT_ALLOWED(112),

    /**
     * LULD In Effect
     */
    LULD_IN_EFFECT(113),

    /**
     * Too Many Combos
     */
    TOO_MANY_COMBOS(114),

    /**
     * Request Cancelled
     */
    REQUEST_CANCELLED(115),

    /**
     * Below Minimum Reserve
     */
    BELOW_MINIMUM_RESERVE(116),

    /**
     * Port Rate Breached
     */
    PORT_RATE_BREACHED(117),

    /**
     * Invalid Trader ID
     */
    INVALID_TRADER_ID(118),

    /**
     * Stop Price Not Allowed
     */
    STOP_PRICE_NOT_ALLOWED(119),

    /**
     * Stop Price
     */
    STOP_PRICE(120),

    /**
     * Firm Suspended
     */
    FIRM_SUSPENDED(121),

    /**
     * Trader Suspended
     */
    TRADER_SUSPENDED(122),

    /**
     * Port Suspended
     */
    PORT_SUSPENDED(123),

    /**
     * Invalid Investment Decision
     */
    INVALID_INVESTMENT_DECISION(124),

    /**
     * Invalid Execution Decision
     */
    INVALID_EXECUTION_DECISION(125),

    /**
     * Invalid Dea
     */
    INVALID_DEA(126),

    /**
     * Invalid ClientId
     */
    INVALID_CLIENT_ID(127),

    /**
     * Invalid Party Role Qualifier
     */
    INVALID_PARTY_ROLE_QUALIFIER(128),

    /**
     * Order Expired
     */
    ORDER_EXPIRED(129),

    /**
     * Invalid Good Til Date
     */
    INVALID_GOOD_TIL_DATE(130),

    /**
     * Instrument Expired
     */
    INSTRUMENT_EXPIRED(131),

    /**
     * Invalid Self Match PrevId
     */
    INVALID_SELF_MATCH_PREV_ID(132),

    /**
     * Spread
     */
    SPREAD(133),

    /**
     * Not Permitted
     */
    NOT_PERMITTED(134),

    /**
     * Size
     */
    SIZE(135),

    /**
     * Attribute
     */
    ATTRIBUTE(136),

    /**
     * Reentry Required
     */
    REENTRY_REQUIRED(137),

    /**
     * Opening Rotation
     */
    OPENING_ROTATION(138),

    /**
     * KillSwitch Reentry Required
     */
    KILL_SWITCH_REENTRY_REQUIRED(139),

    /**
     * Auction
     */
    AUCTION(140),

    /**
     * Market Closed
     */
    MARKET_CLOSED(141),

    /**
     * Pending
     */
    PENDING(142),

    /**
     * System Error
     */
    SYSTEM_ERROR(143),

    /**
     * Cancel on Disconnect
     */
    CANCEL_ON_DISCONNECT(144),

    /**
     * Auction Duration
     */
    AUCTION_DURATION(145);

    private static final RejectCode[] VALUES = values();

    private final int wire;

    RejectCode(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RejectCode get(int wire) {
        for (RejectCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
