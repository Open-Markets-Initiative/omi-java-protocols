package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Matching engine reason code qualifying the event that produced the message.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ReasonCode {

    /**
     * Ok
     */
    OK(0),

    /**
     * Invalid Sender Comp Id
     */
    INVALID_SENDER_COMP_ID(1),

    /**
     * Invalid Sender Sub Id
     */
    INVALID_SENDER_SUB_ID(2),

    /**
     * Invalid Sending Time
     */
    INVALID_SENDING_TIME(3),

    /**
     * Invalid Target Comp Id
     */
    INVALID_TARGET_COMP_ID(4),

    /**
     * Invalid Target Sub Id
     */
    INVALID_TARGET_SUB_ID(5),

    /**
     * Invalid On Behalf Of Comp Id
     */
    INVALID_ON_BEHALF_OF_COMP_ID(6),

    /**
     * Invalid On Behalf Of Sub Id
     */
    INVALID_ON_BEHALF_OF_SUB_ID(7),

    /**
     * Invalid Deliver To Comp Id
     */
    INVALID_DELIVER_TO_COMP_ID(8),

    /**
     * Invalid Deliver To Sub Id
     */
    INVALID_DELIVER_TO_SUB_ID(9),

    /**
     * Invalid Account
     */
    INVALID_ACCOUNT(10),

    /**
     * Invalid Cl Ord Id
     */
    INVALID_CL_ORD_ID(11),

    /**
     * Invalid Exec Inst
     */
    INVALID_EXEC_INST(12),

    /**
     * Invalid Id Source
     */
    INVALID_ID_SOURCE(13),

    /**
     * Invalid Order Qty
     */
    INVALID_ORDER_QTY(14),

    /**
     * Invalid Ord Type
     */
    INVALID_ORD_TYPE(15),

    /**
     * Invalid Price
     */
    INVALID_PRICE(16),

    /**
     * Invalid Order Capacity
     */
    INVALID_ORDER_CAPACITY(17),

    /**
     * Invalid Security Id
     */
    INVALID_SECURITY_ID(18),

    /**
     * Invalid Side
     */
    INVALID_SIDE(19),

    /**
     * Invalid Symbol Series
     */
    INVALID_SYMBOL_SERIES(20),

    /**
     * Invalid Text
     */
    INVALID_TEXT(21),

    /**
     * Invalid Time In Force
     */
    INVALID_TIME_IN_FORCE(22),

    /**
     * Invalid Settlement Type
     */
    INVALID_SETTLEMENT_TYPE(23),

    /**
     * Invalid Fut Sett Date
     */
    INVALID_FUT_SETT_DATE(24),

    /**
     * Invalid Symbol Sfx
     */
    INVALID_SYMBOL_SFX(25),

    /**
     * Invalid Open Close
     */
    INVALID_OPEN_CLOSE(26),

    /**
     * Invalid Stop Px
     */
    INVALID_STOP_PX(27),

    /**
     * Invalid Client Id
     */
    INVALID_CLIENT_ID(28),

    /**
     * Invalid Min Qty
     */
    INVALID_MIN_QTY(29),

    /**
     * Invalid Max Floor
     */
    INVALID_MAX_FLOOR(30),

    /**
     * Invalid Locate Reqd
     */
    INVALID_LOCATE_REQD(31),

    /**
     * Invalid Expire Time
     */
    INVALID_EXPIRE_TIME(32),

    /**
     * Invalid Security Type
     */
    INVALID_SECURITY_TYPE(33),

    /**
     * Invalid Maturity Month Year
     */
    INVALID_MATURITY_MONTH_YEAR(34),

    /**
     * Invalid Put Or Call
     */
    INVALID_PUT_OR_CALL(35),

    /**
     * Invalid Strike Price
     */
    INVALID_STRIKE_PRICE(36),

    /**
     * Invalid Covered Or Uncovered
     */
    INVALID_COVERED_OR_UNCOVERED(37),

    /**
     * Invalid Customer Or Firm
     */
    INVALID_CUSTOMER_OR_FIRM(38),

    /**
     * Invalid Maturity Day
     */
    INVALID_MATURITY_DAY(39),

    /**
     * Invalid Peg Difference
     */
    INVALID_PEG_DIFFERENCE(40),

    /**
     * Invalid Sellers Days
     */
    INVALID_SELLERS_DAYS(41),

    /**
     * Invalid Trading Session Id
     */
    INVALID_TRADING_SESSION_ID(42),

    /**
     * Invalid No Trading Sessions
     */
    INVALID_NO_TRADING_SESSIONS(43),

    /**
     * Invalid Discretion Inst
     */
    INVALID_DISCRETION_INST(44),

    /**
     * Invalid Discretion Offset
     */
    INVALID_DISCRETION_OFFSET(45),

    /**
     * Invalid Price Type
     */
    INVALID_PRICE_TYPE(46),

    /**
     * Invalid Clearing Firm
     */
    INVALID_CLEARING_FIRM(47),

    /**
     * Invalid Clearing Account
     */
    INVALID_CLEARING_ACCOUNT(48),

    /**
     * Invalid Party Id
     */
    INVALID_PARTY_ID(49),

    /**
     * Invalid Optional Data
     */
    INVALID_OPTIONAL_DATA(50),

    /**
     * Invalid Cross Id
     */
    INVALID_CROSS_ID(51),

    /**
     * Invalid Strategy Indicator
     */
    INVALID_STRATEGY_INDICATOR(52),

    /**
     * Invalid Trade Id
     */
    INVALID_TRADE_ID(53),

    /**
     * Invalid No Self Trade
     */
    INVALID_NO_SELF_TRADE(54),

    /**
     * Invalid Cap Strategy
     */
    INVALID_CAP_STRATEGY(55),

    /**
     * Invalid Special Ord Type
     */
    INVALID_SPECIAL_ORD_TYPE(56),

    /**
     * Invalid Routing Inst
     */
    INVALID_ROUTING_INST(57),

    /**
     * Invalid Offset Price
     */
    INVALID_OFFSET_PRICE(58),

    /**
     * Invalid Extended Exec Inst
     */
    INVALID_EXTENDED_EXEC_INST(59),

    /**
     * Invalid Introducing Badge Id
     */
    INVALID_INTRODUCING_BADGE_ID(60),

    /**
     * Invalid Bill To
     */
    INVALID_BILL_TO(61),

    /**
     * Invalid Parent Firm Cl Ord Id
     */
    INVALID_PARENT_FIRM_CL_ORD_ID(62),

    /**
     * Invalid Parent Firm Exchange Ord Id
     */
    INVALID_PARENT_FIRM_EXCHANGE_ORD_ID(63),

    /**
     * Invalid Parent Firm
     */
    INVALID_PARENT_FIRM(64),

    /**
     * Invalid Interest Type
     */
    INVALID_INTEREST_TYPE(65),

    /**
     * Invalid Display Ind
     */
    INVALID_DISPLAY_IND(66),

    /**
     * Invalid Peg Ind
     */
    INVALID_PEG_IND(67),

    /**
     * Invalid Ceiling Floor Price
     */
    INVALID_CEILING_FLOOR_PRICE(68),

    /**
     * Invalid Min Peg Qty
     */
    INVALID_MIN_PEG_QTY(69),

    /**
     * Invalid D Order Auction Price
     */
    INVALID_D_ORDER_AUCTION_PRICE(70),

    /**
     * Invalid Disc Max Vol
     */
    INVALID_DISC_MAX_VOL(71),

    /**
     * Invalid Dics Route Ind
     */
    INVALID_DICS_ROUTE_IND(72),

    /**
     * Invalid Minimum Trigger Vol Mtv
     */
    INVALID_MINIMUM_TRIGGER_VOL_MTV(73),

    /**
     * Invalid Attributed Quote
     */
    INVALID_ATTRIBUTED_QUOTE(74),

    /**
     * Invalid Proactive If Locked
     */
    INVALID_PROACTIVE_IF_LOCKED(75),

    /**
     * System Not Available
     */
    SYSTEM_NOT_AVAILABLE(76),

    /**
     * System Full Meng Rate Exceeded
     */
    SYSTEM_FULL_MENG_RATE_EXCEEDED(77),

    /**
     * Throttle Reject
     */
    THROTTLE_REJECT(78),

    /**
     * Symbol Series Halted
     */
    SYMBOL_SERIES_HALTED(79),

    /**
     * No Symbolseries Permission
     */
    NO_SYMBOLSERIES_PERMISSION(80),

    /**
     * Price Too Far Outside
     */
    PRICE_TOO_FAR_OUTSIDE(81),

    /**
     * Mwcb Halt
     */
    MWCB_HALT(82),

    /**
     * Market Closed
     */
    MARKET_CLOSED(83),

    /**
     * Symbolseries Closed
     */
    SYMBOLSERIES_CLOSED(84),

    /**
     * Luld Cancel Instruction
     */
    LULD_CANCEL_INSTRUCTION(85),

    /**
     * No Price Slide Inst During Ssr
     */
    NO_PRICE_SLIDE_INST_DURING_SSR(86),

    /**
     * Invalid Stock Leg Give Up
     */
    INVALID_STOCK_LEG_GIVE_UP(87),

    /**
     * Invalid No Legs
     */
    INVALID_NO_LEGS(88),

    /**
     * Invalid Leg Position Effect
     */
    INVALID_LEG_POSITION_EFFECT(89),

    /**
     * Invalid Leg Symbol
     */
    INVALID_LEG_SYMBOL_FIELD(90),

    /**
     * Invalid Leg Cfi Code
     */
    INVALID_LEG_CFI_CODE(91),

    /**
     * Invalid Leg Maturity Date
     */
    INVALID_LEG_MATURITY_DATE(92),

    /**
     * Invalid Leg Strike Price
     */
    INVALID_LEG_STRIKE_PRICE(93),

    /**
     * Invalid Leg Contract Multiplier
     */
    INVALID_LEG_CONTRACT_MULTIPLIER(94),

    /**
     * Invalid Leg Ratio Qty
     */
    INVALID_LEG_RATIO_QTY(95),

    /**
     * Invalid Leg Side
     */
    INVALID_LEG_SIDE(96),

    /**
     * Invalid Leg Ref Id
     */
    INVALID_LEG_REF_ID(97),

    /**
     * Unsupported Order Type
     */
    UNSUPPORTED_ORDER_TYPE(98),

    /**
     * Urout
     */
    UROUT(99),

    /**
     * Primary Market Not Available
     */
    PRIMARY_MARKET_NOT_AVAILABLE(100),

    /**
     * No Nbbopbbo For Peg
     */
    NO_NBBOPBBO_FOR_PEG(101),

    /**
     * No Market For Market Order
     */
    NO_MARKET_FOR_MARKET_ORDER(102),

    /**
     * Marketable Price
     */
    MARKETABLE_PRICE(103),

    /**
     * Done For Day
     */
    DONE_FOR_DAY(104),

    /**
     * Credit Limit Violation
     */
    CREDIT_LIMIT_VIOLATION(105),

    /**
     * Cancel Remaining Ioc
     */
    CANCEL_REMAINING_IOC(106),

    /**
     * Too Late To Cancel
     */
    TOO_LATE_TO_CANCEL(107),

    /**
     * Invalid Poss Resend
     */
    INVALID_POSS_RESEND(108),

    /**
     * Cancel Pending
     */
    CANCEL_PENDING(109),

    /**
     * Symbol Series Already Opened
     */
    SYMBOL_SERIES_ALREADY_OPENED(110),

    /**
     * Firm Bulk Cancel
     */
    FIRM_BULK_CANCEL(111),

    /**
     * On Behalf Of Comp Id Blocked
     */
    ON_BEHALF_OF_COMP_ID_BLOCKED(112),

    /**
     * Clearing Firm Blocked
     */
    CLEARING_FIRM_BLOCKED(113),

    /**
     * Cancel Replace Pending
     */
    CANCEL_REPLACE_PENDING(114),

    /**
     * Modify Pending
     */
    MODIFY_PENDING(115),

    /**
     * Cannot Flip Imbalance
     */
    CANNOT_FLIP_IMBALANCE(116),

    /**
     * Cannot Increase Imbalance
     */
    CANNOT_INCREASE_IMBALANCE(117),

    /**
     * Pending Cancel Imbalance Freeze
     */
    PENDING_CANCEL_IMBALANCE_FREEZE(118),

    /**
     * Pending Replace Imbalance Freeze
     */
    PENDING_REPLACE_IMBALANCE_FREEZE(119),

    /**
     * Pending Modify Imbalance Freeze
     */
    PENDING_MODIFY_IMBALANCE_FREEZE(120),

    /**
     * Pending Cancel Routed Interest
     */
    PENDING_CANCEL_ROUTED_INTEREST(121),

    /**
     * Pending Replace Routed Interest
     */
    PENDING_REPLACE_ROUTED_INTEREST(122),

    /**
     * Pending Modify Routed Interest
     */
    PENDING_MODIFY_ROUTED_INTEREST(123),

    /**
     * Pending Auction Running
     */
    PENDING_AUCTION_RUNNING(124),

    /**
     * Duplicative Order Check
     */
    DUPLICATIVE_ORDER_CHECK(125),

    /**
     * Cancelled By Exchange
     */
    CANCELLED_BY_EXCHANGE(126),

    /**
     * New Order
     */
    NEW_ORDER(127),

    /**
     * Fill
     */
    FILL(128),

    /**
     * Partial Fill
     */
    PARTIAL_FILL(129),

    /**
     * Reduced
     */
    REDUCED(130),

    /**
     * Replaced
     */
    REPLACED(131),

    /**
     * No Market For Cross
     */
    NO_MARKET_FOR_CROSS(132),

    /**
     * Stp Cancel
     */
    STP_CANCEL(133),

    /**
     * Invalid Poss Dupe
     */
    INVALID_POSS_DUPE(134),

    /**
     * Tpid Blocked
     */
    TPID_BLOCKED(135),

    /**
     * Invalid Bulk Cancel
     */
    INVALID_BULK_CANCEL(136),

    /**
     * Pending Bulk Cancel
     */
    PENDING_BULK_CANCEL(137),

    /**
     * Symbol Series Not Open
     */
    SYMBOL_SERIES_NOT_OPEN(138),

    /**
     * Symbol Series Suspended
     */
    SYMBOL_SERIES_SUSPENDED(139),

    /**
     * Symbol Ipo Halt
     */
    SYMBOL_IPO_HALT(140),

    /**
     * Invld Inst During Imbalance Freeze
     */
    INVLD_INST_DURING_IMBALANCE_FREEZE(141),

    /**
     * Invld Inst After Cutoff Time
     */
    INVLD_INST_AFTER_CUTOFF_TIME(142),

    /**
     * Cancelled By Primary Market
     */
    CANCELLED_BY_PRIMARY_MARKET(143),

    /**
     * Pending Imbalance Freeze
     */
    PENDING_IMBALANCE_FREEZE(144),

    /**
     * No Rlp Permission
     */
    NO_RLP_PERMISSION(145),

    /**
     * Invalid Instruction For Io Cs
     */
    INVALID_INSTRUCTION_FOR_IO_CS(146),

    /**
     * System Full Cg Rate Exceeded
     */
    SYSTEM_FULL_CG_RATE_EXCEEDED(147),

    /**
     * Pending Cancel Auction Running
     */
    PENDING_CANCEL_AUCTION_RUNNING(148),

    /**
     * Pending Modify Auction Running
     */
    PENDING_MODIFY_AUCTION_RUNNING(149),

    /**
     * Pending Replace Auction Running
     */
    PENDING_REPLACE_AUCTION_RUNNING(150),

    /**
     * Invld Inst For Pending Order
     */
    INVLD_INST_FOR_PENDING_ORDER(151),

    /**
     * Ssh Price Below Nbb On Iso
     */
    SSH_PRICE_BELOW_NBB_ON_ISO(152),

    /**
     * Ioc Received While Auction Running
     */
    IOC_RECEIVED_WHILE_AUCTION_RUNNING(153),

    /**
     * Pending Session Transition
     */
    PENDING_SESSION_TRANSITION(154),

    /**
     * Pending Cancel Session Transition
     */
    PENDING_CANCEL_SESSION_TRANSITION(155),

    /**
     * Pending Modify Session Transition
     */
    PENDING_MODIFY_SESSION_TRANSITION(156),

    /**
     * Pending Replace Session Transition
     */
    PENDING_REPLACE_SESSION_TRANSITION(157),

    /**
     * Invalid For Tick Pilot
     */
    INVALID_FOR_TICK_PILOT(158),

    /**
     * Invalid Mmid
     */
    INVALID_MMID(159),

    /**
     * Invalid Mpid
     */
    INVALID_MPID(160),

    /**
     * Invalid Cancel Instead Of Reprice
     */
    INVALID_CANCEL_INSTEAD_OF_REPRICE(161),

    /**
     * Invalid Retail Indicator
     */
    INVALID_RETAIL_INDICATOR(162),

    /**
     * Sender Comp Id Not Active
     */
    SENDER_COMP_ID_NOT_ACTIVE(163),

    /**
     * Mpid Blocked
     */
    MPID_BLOCKED(164),

    /**
     * Invalid Timestamp
     */
    INVALID_TIMESTAMP(165),

    /**
     * Invalid Permission For Sender Comp Id
     */
    INVALID_PERMISSION_FOR_SENDER_COMP_ID(166),

    /**
     * Invalid User Data
     */
    INVALID_USER_DATA(167),

    /**
     * Pillar Risk Mitigation
     */
    PILLAR_RISK_MITIGATION(168),

    /**
     * No Last Sale For Peg
     */
    NO_LAST_SALE_FOR_PEG(169),

    /**
     * Symbol Pending Closing Auction
     */
    SYMBOL_PENDING_CLOSING_AUCTION(170),

    /**
     * Extreme Closing Order Imbalance
     */
    EXTREME_CLOSING_ORDER_IMBALANCE(171),

    /**
     * Invalid Multi Message
     */
    INVALID_MULTI_MESSAGE(172),

    /**
     * Invalid Request Targeting Manual Sender Comp Id
     */
    INVALID_REQUEST_TARGETING_MANUAL_SENDER_COMP_ID(173),

    /**
     * Invalid Dmm Reject Reason
     */
    INVALID_DMM_REJECT_REASON(174),

    /**
     * Pending Pending Auction State
     */
    PENDING_PENDING_AUCTION_STATE(175),

    /**
     * Pending Cancel Pending Auction State
     */
    PENDING_CANCEL_PENDING_AUCTION_STATE(176),

    /**
     * Pending Modify Pending Auction State
     */
    PENDING_MODIFY_PENDING_AUCTION_STATE(177),

    /**
     * Pending Replace Pending Auction State
     */
    PENDING_REPLACE_PENDING_AUCTION_STATE(178),

    /**
     * Cancelled Dmm Manual Order Reprice
     */
    CANCELLED_DMM_MANUAL_ORDER_REPRICE(179),

    /**
     * Too Early To Open
     */
    TOO_EARLY_TO_OPEN(180),

    /**
     * Too Early To Close
     */
    TOO_EARLY_TO_CLOSE(181),

    /**
     * Symbol Not Frozen By Auction Request
     */
    SYMBOL_NOT_FROZEN_BY_AUCTION_REQUEST(182),

    /**
     * Symbol Is Frozen By Dbk Gui
     */
    SYMBOL_IS_FROZEN_BY_DBK_GUI(183),

    /**
     * Too Late Auction Running
     */
    TOO_LATE_AUCTION_RUNNING(184),

    /**
     * Too Late Symbol Transition
     */
    TOO_LATE_SYMBOL_TRANSITION(185),

    /**
     * No Eligible Crossing Interest
     */
    NO_ELIGIBLE_CROSSING_INTEREST(186),

    /**
     * Book Is Lockedcrossed
     */
    BOOK_IS_LOCKEDCROSSED(187),

    /**
     * No Interest Exists
     */
    NO_INTEREST_EXISTS(188),

    /**
     * Imbalance Too Large
     */
    IMBALANCE_TOO_LARGE(189),

    /**
     * Ssh Price Below Ssr Filing Price
     */
    SSH_PRICE_BELOW_SSR_FILING_PRICE(190),

    /**
     * Symbol Already Closed
     */
    SYMBOL_ALREADY_CLOSED(191),

    /**
     * Opening Template Opened
     */
    OPENING_TEMPLATE_OPENED(192),

    /**
     * Closing Template Opened
     */
    CLOSING_TEMPLATE_OPENED(193),

    /**
     * Prin Entered On Auction Template
     */
    PRIN_ENTERED_ON_AUCTION_TEMPLATE(194),

    /**
     * Mandatory Indication Submitted
     */
    MANDATORY_INDICATION_SUBMITTED(195),

    /**
     * Pending Crowd Exists
     */
    PENDING_CROWD_EXISTS(196),

    /**
     * No Consolidated Last Sale
     */
    NO_CONSOLIDATED_LAST_SALE(197),

    /**
     * Paired Qty Exceeds Max Trade Parameter
     */
    PAIRED_QTY_EXCEEDS_MAX_TRADE_PARAMETER(198),

    /**
     * Luld Or Mwcb Timer Running
     */
    LULD_OR_MWCB_TIMER_RUNNING(199),

    /**
     * Locking Crossing Away Quote
     */
    LOCKING_CROSSING_AWAY_QUOTE(200),

    /**
     * Cross Not Eligible
     */
    CROSS_NOT_ELIGIBLE(201),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_202(202),

    /**
     * Pending Acceptance For Ack On Order Arrival
     */
    PENDING_ACCEPTANCE_FOR_ACK_ON_ORDER_ARRIVAL(203),

    /**
     * Rejected Cancel By Dmm
     */
    REJECTED_CANCEL_BY_DMM(204),

    /**
     * Cancelled By Dmm
     */
    CANCELLED_BY_DMM(205),

    /**
     * Price Is Outside Allowable Range
     */
    PRICE_IS_OUTSIDE_ALLOWABLE_RANGE(206),

    /**
     * Auction Validation In Progress
     */
    AUCTION_VALIDATION_IN_PROGRESS(207),

    /**
     * Invalid Manual Action Id
     */
    INVALID_MANUAL_ACTION_ID(208),

    /**
     * Invalid Auction Sell Indicator
     */
    INVALID_AUCTION_SELL_INDICATOR(209),

    /**
     * Invalid Intraday Sell Short Qty
     */
    INVALID_INTRADAY_SELL_SHORT_QTY(210),

    /**
     * Indication Template Is Open
     */
    INDICATION_TEMPLATE_IS_OPEN(211),

    /**
     * No Prev Closing Price
     */
    NO_PREV_CLOSING_PRICE(212),

    /**
     * Cancelled Due To Trading Collars
     */
    CANCELLED_DUE_TO_TRADING_COLLARS(213),

    /**
     * Underlying Is In Luld State
     */
    UNDERLYING_IS_IN_LULD_STATE(214),

    /**
     * Invalid Manual Response Type
     */
    INVALID_MANUAL_RESPONSE_TYPE(215),

    /**
     * No Nyse Last Sale
     */
    NO_NYSE_LAST_SALE(216),

    /**
     * Symbol Direct Listing State
     */
    SYMBOL_DIRECT_LISTING_STATE(217),

    /**
     * Dmm Gui Reduction In Manual Order Qty
     */
    DMM_GUI_REDUCTION_IN_MANUAL_ORDER_QTY(218),

    /**
     * Cross Eligible
     */
    CROSS_ELIGIBLE(219),

    /**
     * Dry Run
     */
    DRY_RUN(220),

    /**
     * Unsupported By Broker Plex
     */
    UNSUPPORTED_BY_BROKER_PLEX(221),

    /**
     * Cross Blocked By Bbopbbo
     */
    CROSS_BLOCKED_BY_BBOPBBO(222),

    /**
     * Risk Single Ord Max Qty
     */
    RISK_SINGLE_ORD_MAX_QTY(223),

    /**
     * Risk Single Ord Max Notional
     */
    RISK_SINGLE_ORD_MAX_NOTIONAL(224),

    /**
     * Risk Gross Credit Breach
     */
    RISK_GROSS_CREDIT_BREACH(225),

    /**
     * Risk Kill Switch
     */
    RISK_KILL_SWITCH(226),

    /**
     * Invalid Route To Broker
     */
    INVALID_ROUTE_TO_BROKER(227),

    /**
     * Spread Too Wide
     */
    SPREAD_TOO_WIDE(228),

    /**
     * Expire Fok
     */
    EXPIRE_FOK(229),

    /**
     * Locks Displayed Interest
     */
    LOCKS_DISPLAYED_INTEREST(230),

    /**
     * Mm Quote Price Lockcross Contra Side Nbbo
     */
    MM_QUOTE_PRICE_LOCKCROSS_CONTRA_SIDE_NBBO(231),

    /**
     * Invalid Leg Symbol
     */
    INVALID_LEG_SYMBOL(232),

    /**
     * Duplicate Leg Symbol
     */
    DUPLICATE_LEG_SYMBOL(233),

    /**
     * Symbol Not In Underlying
     */
    SYMBOL_NOT_IN_UNDERLYING(234),

    /**
     * Leg Ratios Not In The Most Reduced Form
     */
    LEG_RATIOS_NOT_IN_THE_MOST_REDUCED_FORM(235),

    /**
     * Option Leg Ratio Too High
     */
    OPTION_LEG_RATIO_TOO_HIGH(236),

    /**
     * Stock Leg Ratio Too Low
     */
    STOCK_LEG_RATIO_TOO_LOW(237),

    /**
     * Complex Series Already Exists
     */
    COMPLEX_SERIES_ALREADY_EXISTS(238),

    /**
     * Number Of Legs Incorrect
     */
    NUMBER_OF_LEGS_INCORRECT(239),

    /**
     * Cancel Does Not Set Nbbo Inst
     */
    CANCEL_DOES_NOT_SET_NBBO_INST(240),

    /**
     * Cancel Avoid Reprice Inst
     */
    CANCEL_AVOID_REPRICE_INST(241),

    /**
     * Allow Reprice Once Then Cancel Inst
     */
    ALLOW_REPRICE_ONCE_THEN_CANCEL_INST(242),

    /**
     * Invalid Allocation Pct
     */
    INVALID_ALLOCATION_PCT(243),

    /**
     * Invalid Mm Quote Type
     */
    INVALID_MM_QUOTE_TYPE(244),

    /**
     * Invalid Mm Sent Time
     */
    INVALID_MM_SENT_TIME(245),

    /**
     * Series Expired
     */
    SERIES_EXPIRED(246),

    /**
     * Invalid Give Up Mmid
     */
    INVALID_GIVE_UP_MMID(247),

    /**
     * Invalid No Sides
     */
    INVALID_NO_SIDES(248),

    /**
     * Pending To Acceptance
     */
    PENDING_TO_ACCEPTANCE(249),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_250(250),

    /**
     * Invalid Bulk Action
     */
    INVALID_BULK_ACTION(251),

    /**
     * Invalid Cancel Scope
     */
    INVALID_CANCEL_SCOPE(252),

    /**
     * No Legal Width Spread
     */
    NO_LEGAL_WIDTH_SPREAD(253),

    /**
     * Invalid Target Cancel Mpid
     */
    INVALID_TARGET_CANCEL_MPID(254),

    /**
     * Invalid Target Cancel Sender Comp Id
     */
    INVALID_TARGET_CANCEL_SENDER_COMP_ID(255),

    /**
     * Clear The Book Prev Entered
     */
    CLEAR_THE_BOOK_PREV_ENTERED(256),

    /**
     * Timer Expired Api Allocation
     */
    TIMER_EXPIRED_API_ALLOCATION(257),

    /**
     * Invalid Number Of Quotes
     */
    INVALID_NUMBER_OF_QUOTES(258),

    /**
     * Invalid Order Id
     */
    INVALID_ORDER_ID(259),

    /**
     * Risk Control Event
     */
    RISK_CONTROL_EVENT(260),

    /**
     * To Rejected
     */
    TO_REJECTED(261),

    /**
     * Cancelled Corporate Action
     */
    CANCELLED_CORPORATE_ACTION(262),

    /**
     * Too Late To Replace
     */
    TOO_LATE_TO_REPLACE(263),

    /**
     * Invalid Ref Delta
     */
    INVALID_REF_DELTA(264),

    /**
     * Invalid Stock Price
     */
    INVALID_STOCK_PRICE(265),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_266(266),

    /**
     * Invalid Tied To Stock
     */
    INVALID_TIED_TO_STOCK(267),

    /**
     * Too Late To Allocate
     */
    TOO_LATE_TO_ALLOCATE(268),

    /**
     * Customer Interest On Bbo
     */
    CUSTOMER_INTEREST_ON_BBO(269),

    /**
     * Ido Cannot Be Modified
     */
    IDO_CANNOT_BE_MODIFIED(270),

    /**
     * Cross Outside Bbo
     */
    CROSS_OUTSIDE_BBO(271),

    /**
     * Pending To Approval
     */
    PENDING_TO_APPROVAL(272),

    /**
     * Invalid Leg Open Close
     */
    INVALID_LEG_OPEN_CLOSE(273),

    /**
     * Invalid Risk Control Type
     */
    INVALID_RISK_CONTROL_TYPE(274),

    /**
     * Invalid Risk Control Activation
     */
    INVALID_RISK_CONTROL_ACTIVATION(275),

    /**
     * Invalid Breach Action Request
     */
    INVALID_BREACH_ACTION_REQUEST(276),

    /**
     * Invalid Ioc Attribution
     */
    INVALID_IOC_ATTRIBUTION(277),

    /**
     * Invalid Risk Action Type
     */
    INVALID_RISK_ACTION_TYPE(278),

    /**
     * Invalid Usd Limit
     */
    INVALID_USD_LIMIT(279),

    /**
     * Ido Already Exists
     */
    IDO_ALREADY_EXISTS(280),

    /**
     * Invalid Time Limit
     */
    INVALID_TIME_LIMIT(281),

    /**
     * Invalid Percentage Limit
     */
    INVALID_PERCENTAGE_LIMIT(282),

    /**
     * Invalid Count Limit
     */
    INVALID_COUNT_LIMIT(283),

    /**
     * Risk Roll Transact Breach
     */
    RISK_ROLL_TRANSACT_BREACH(284),

    /**
     * Risk Roll Vol Breach
     */
    RISK_ROLL_VOL_BREACH(285),

    /**
     * Risk Roll Pct Breach
     */
    RISK_ROLL_PCT_BREACH(286),

    /**
     * Risk Roll Grmp Breach
     */
    RISK_ROLL_GRMP_BREACH(287),

    /**
     * Risk Mm Arbitrage Breach
     */
    RISK_MM_ARBITRAGE_BREACH(288),

    /**
     * Risk Mm Intrinsic Breach
     */
    RISK_MM_INTRINSIC_BREACH(289),

    /**
     * Ido Must Exist
     */
    IDO_MUST_EXIST(290),

    /**
     * Invalid Allocation Tag
     */
    INVALID_ALLOCATION_TAG(291),

    /**
     * Invalid Trade Tag
     */
    INVALID_TRADE_TAG(292),

    /**
     * Arbitrage Check
     */
    ARBITRAGE_CHECK(293),

    /**
     * Intrinsic Value Check
     */
    INTRINSIC_VALUE_CHECK(294),

    /**
     * Credit Debit Check
     */
    CREDIT_DEBIT_CHECK(295),

    /**
     * Invalid Risk User
     */
    INVALID_RISK_USER(296),

    /**
     * Invalid Risk Entity
     */
    INVALID_RISK_ENTITY(297),

    /**
     * Invalid Flex Series Already Exists
     */
    INVALID_FLEX_SERIES_ALREADY_EXISTS(298),

    /**
     * Invalid Flex Series Key
     */
    INVALID_FLEX_SERIES_KEY(299),

    /**
     * Invalid Clear The Book
     */
    INVALID_CLEAR_THE_BOOK(300),

    /**
     * Invalid Stock Qty
     */
    INVALID_STOCK_QTY(301),

    /**
     * Invalid Package Link Id
     */
    INVALID_PACKAGE_LINK_ID(302),

    /**
     * Complex Max Series Breach
     */
    COMPLEX_MAX_SERIES_BREACH(303),

    /**
     * Invalid Flex Eod Tag
     */
    INVALID_FLEX_EOD_TAG(304),

    /**
     * Invalid Percentage Price
     */
    INVALID_PERCENTAGE_PRICE(305),

    /**
     * Unknown Issue Encountered
     */
    UNKNOWN_ISSUE_ENCOUNTERED(999),

    /**
     * Invalid Percentage Strike
     */
    INVALID_PERCENTAGE_STRIKE(306),

    /**
     * Cancel Remaining Gtx
     */
    CANCEL_REMAINING_GTX(307),

    /**
     * Auction Not Running
     */
    AUCTION_NOT_RUNNING(308),

    /**
     * Invalid Ord Status
     */
    INVALID_ORD_STATUS(309),

    /**
     * Mmid Blocked
     */
    MMID_BLOCKED(310),

    /**
     * Invalid Catimid
     */
    INVALID_CATIMID(311),

    /**
     * Risk Rej Iso
     */
    RISK_REJ_ISO(312),

    /**
     * Risk Rej Mkt Orders
     */
    RISK_REJ_MKT_ORDERS(313),

    /**
     * Risk Rej Moo Moc
     */
    RISK_REJ_MOO_MOC(314),

    /**
     * Risk Rej Early Trading
     */
    RISK_REJ_EARLY_TRADING(315),

    /**
     * Risk Rej Late Trading
     */
    RISK_REJ_LATE_TRADING(316),

    /**
     * Risk Rej Restricted Symbol
     */
    RISK_REJ_RESTRICTED_SYMBOL(317),

    /**
     * Risk Rej Sell Short For Symbol
     */
    RISK_REJ_SELL_SHORT_FOR_SYMBOL(318),

    /**
     * Risk Rej Sell Short Exempt For Symbol
     */
    RISK_REJ_SELL_SHORT_EXEMPT_FOR_SYMBOL(319),

    /**
     * Risk Rej Ord Max Qty Symbol Adv
     */
    RISK_REJ_ORD_MAX_QTY_SYMBOL_ADV(320),

    /**
     * Risk Max Duplicative Ord
     */
    RISK_MAX_DUPLICATIVE_ORD(321),

    /**
     * Risk Require Locate Broker
     */
    RISK_REQUIRE_LOCATE_BROKER(322),

    /**
     * Invalid Risk Range Id
     */
    INVALID_RISK_RANGE_ID(323),

    /**
     * Invalid Risk Minimum Value
     */
    INVALID_RISK_MINIMUM_VALUE(324),

    /**
     * Invalid Price Scale
     */
    INVALID_PRICE_SCALE(325),

    /**
     * Invalid Max Risk Symbols Exceeded
     */
    INVALID_MAX_RISK_SYMBOLS_EXCEEDED(326),

    /**
     * Invalid Risk Settings Incomplete
     */
    INVALID_RISK_SETTINGS_INCOMPLETE(327),

    /**
     * Invalid Auction Id
     */
    INVALID_AUCTION_ID(328),

    /**
     * Group Id Blocked
     */
    GROUP_ID_BLOCKED(329),

    /**
     * Pending Flex Price Msg
     */
    PENDING_FLEX_PRICE_MSG(330),

    /**
     * Risk Ord Rate Threshold
     */
    RISK_ORD_RATE_THRESHOLD(331),

    /**
     * Inconsistent Percentage Flex Legs
     */
    INCONSISTENT_PERCENTAGE_FLEX_LEGS(332),

    /**
     * Cancelled By Routing Venue
     */
    CANCELLED_BY_ROUTING_VENUE(333),

    /**
     * Invalid Target Strategy
     */
    INVALID_TARGET_STRATEGY(334),

    /**
     * Cancel Ioc Crossing Away Quote
     */
    CANCEL_IOC_CROSSING_AWAY_QUOTE(335),

    /**
     * Routing Venue Not Available
     */
    ROUTING_VENUE_NOT_AVAILABLE(336),

    /**
     * Invalid Leg Price
     */
    INVALID_LEG_PRICE(337),

    /**
     * Invalid Routing Strategy
     */
    INVALID_ROUTING_STRATEGY(338),

    /**
     * Routing Is Not Available
     */
    ROUTING_IS_NOT_AVAILABLE(341),

    /**
     * Repriced
     */
    REPRICED(400),

    /**
     * Cancelled By Ats
     */
    CANCELLED_BY_ATS(500),

    /**
     * Invalid Currency
     */
    INVALID_CURRENCY(501),

    /**
     * Invalid Trf Tag
     */
    INVALID_TRF_TAG(700),

    /**
     * Invalid Reporting Firm
     */
    INVALID_REPORTING_FIRM(701),

    /**
     * Invalid Contra Firm
     */
    INVALID_CONTRA_FIRM(702),

    /**
     * Invalid Reporting Clearing
     */
    INVALID_REPORTING_CLEARING(703),

    /**
     * Invalid Contra Clearing
     */
    INVALID_CONTRA_CLEARING(704),

    /**
     * Invalid Firm Relationship
     */
    INVALID_FIRM_RELATIONSHIP(705),

    /**
     * Unsupported Report Type
     */
    UNSUPPORTED_REPORT_TYPE(706),

    /**
     * Original Trade Not Found
     */
    ORIGINAL_TRADE_NOT_FOUND(707),

    /**
     * Invalid Price Luld
     */
    INVALID_PRICE_LULD(708),

    /**
     * Reject Trade Action Pending
     */
    REJECT_TRADE_ACTION_PENDING(709),

    /**
     * Finra Obr Down
     */
    FINRA_OBR_DOWN(710),

    /**
     * Misc Prism Reject
     */
    MISC_PRISM_REJECT(799),

    /**
     * Broker Reject
     */
    BROKER_REJECT(800),

    /**
     * System Full Cga Rate Exceeded
     */
    SYSTEM_FULL_CGA_RATE_EXCEEDED(906);

    private static final ReasonCode[] VALUES = values();

    private final int wire;

    ReasonCode(int wire) {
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
    public static ReasonCode get(int wire) {
        for (ReasonCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
