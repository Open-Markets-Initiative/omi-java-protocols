package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.messages.application;

import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.AttributedQuote;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.Capacity;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.CrossTradeFlag;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.DisplayIndicator;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.ExDestination;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.ExecInst;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.ExtExecInst;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.LocateReqd;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.MtpModifier;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.OrdType;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.RoutingModifier;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.RoutingType;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.Side;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.TimeInForce;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.enums.UniqueIdLevel;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.types.Codec;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.types.Flyweight;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.types.Message;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.types.TextView;

/**
 * Represents the NewOrderUsEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Submission of a new order to Cboe
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderUsEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Us Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 141;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 20;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 21;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 25;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 29;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 41;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 42;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 43;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 44;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 48;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 52;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 60;

    /**
     * Where {@link #routingType()} starts, from the message's start.
     */
    public static final int ROUTING_TYPE_OFFSET = 61;

    /**
     * Where {@link #routingModifier()} starts, from the message's start.
     */
    public static final int ROUTING_MODIFIER_OFFSET = 62;

    /**
     * Where {@link #routingReserved()} starts, from the message's start.
     */
    public static final int ROUTING_RESERVED_OFFSET = 63;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 65;

    /**
     * Where {@link #displayIndicator()} starts, from the message's start.
     */
    public static final int DISPLAY_INDICATOR_OFFSET = 81;

    /**
     * Where {@link #discretionAmount()} starts, from the message's start.
     */
    public static final int DISCRETION_AMOUNT_OFFSET = 82;

    /**
     * The decimal places of {@link #discretionAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int DISCRETION_AMOUNT_DECIMALS = 2;

    /**
     * Where {@link #pegDifference()} starts, from the message's start.
     */
    public static final int PEG_DIFFERENCE_OFFSET = 84;

    /**
     * The decimal places of {@link #pegDifference()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_DIFFERENCE_DECIMALS = 6;

    /**
     * Where {@link #mtpModifier()} starts, from the message's start.
     */
    public static final int MTP_MODIFIER_OFFSET = 92;

    /**
     * Where {@link #uniqueIdLevel()} starts, from the message's start.
     */
    public static final int UNIQUE_ID_LEVEL_OFFSET = 93;

    /**
     * Where {@link #tradingGroupId()} starts, from the message's start.
     */
    public static final int TRADING_GROUP_ID_OFFSET = 94;

    /**
     * Where {@link #locateReqd()} starts, from the message's start.
     */
    public static final int LOCATE_REQD_OFFSET = 95;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 96;

    /**
     * Where {@link #attributedQuote()} starts, from the message's start.
     */
    public static final int ATTRIBUTED_QUOTE_OFFSET = 104;

    /**
     * Where {@link #extExecInst()} starts, from the message's start.
     */
    public static final int EXT_EXEC_INST_OFFSET = 105;

    /**
     * Where {@link #displayRange()} starts, from the message's start.
     */
    public static final int DISPLAY_RANGE_OFFSET = 106;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 110;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 6;

    /**
     * Where {@link #routStrategy()} starts, from the message's start.
     */
    public static final int ROUT_STRATEGY_OFFSET = 118;

    /**
     * Where {@link #routeDeliveryMethod()} starts, from the message's start.
     */
    public static final int ROUTE_DELIVERY_METHOD_OFFSET = 124;

    /**
     * Where {@link #exDestination()} starts, from the message's start.
     */
    public static final int EX_DESTINATION_OFFSET = 127;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 128;

    /**
     * Where {@link #crossTradeFlag()} starts, from the message's start.
     */
    public static final int CROSS_TRADE_FLAG_OFFSET = 130;

    /**
     * Where {@link #locateBroker()} starts, from the message's start.
     */
    public static final int LOCATE_BROKER_OFFSET = 131;

    /**
     * Where {@link #stepUpAmount()} starts, from the message's start.
     */
    public static final int STEP_UP_AMOUNT_OFFSET = 135;

    /**
     * The decimal places of {@link #stepUpAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int STEP_UP_AMOUNT_DECIMALS = 6;

    /**
     * Where {@link #cmcSessions()} starts, from the message's start.
     */
    public static final int CMC_SESSIONS_OFFSET = 139;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView routingReservedView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView routStrategyView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView routeDeliveryMethodView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView locateBrokerView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView cmcSessionsView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderUsEquitiesV() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MPID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * MPID that will clear the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Supplemental identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Supplemental identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Execution instruction
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Execution instruction
     *
     * @return the value as it was sent
     */
    public char execInstRaw() {
        return (char) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Order type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Order type
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Time in force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in force
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Minimum fill quantity for non-routable hidden or non-routable IOC orders which only interact with liquidity on the target Cboe Exchange
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Portion of OrderQty to display
     *
     * @return the value
     */
    public long maxFloor() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Entire Cboe format
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Entire Cboe format
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Order capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Order capacity
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * 1st character
     *
     * @return the value, or null when the protocol declares none for {@link #routingTypeRaw()}
     */
    public RoutingType routingType() {
        return RoutingType.get(routingTypeRaw());
    }

    /**
     * 1st character
     *
     * @return the value as it was sent
     */
    public char routingTypeRaw() {
        return (char) (buffer.getByte(offset + ROUTING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * 2nd character, for use with RoutStrategy = DIRC, TRIM, SLIM, SLIM+ only
     *
     * @return the value, or null when the protocol declares none for {@link #routingModifierRaw()}
     */
    public RoutingModifier routingModifier() {
        return RoutingModifier.get(routingModifierRaw());
    }

    /**
     * 2nd character, for use with RoutStrategy = DIRC, TRIM, SLIM, SLIM+ only
     *
     * @return the value as it was sent
     */
    public char routingModifierRaw() {
        return (char) (buffer.getByte(offset + ROUTING_MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * 3rd and 4th characters, not specified
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routingReserved() {
        return routingReservedView.wrap(buffer, offset + ROUTING_RESERVED_OFFSET);
    }

    /**
     * 3rd and 4th characters, not specified
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routingReservedRaw() {
        return (Codec.getShortBE(buffer, offset + ROUTING_RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * Reflected back on execution reports associated with this order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Re-pricing and display options
     *
     * @return the value, or null when the protocol declares none for {@link #displayIndicatorRaw()}
     */
    public DisplayIndicator displayIndicator() {
        return DisplayIndicator.get(displayIndicatorRaw());
    }

    /**
     * Re-pricing and display options
     *
     * @return the value as it was sent
     */
    public char displayIndicatorRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Two implied decimal places (e.g., 10 = $0.10)
     *
     * @return the raw integer, the value times ten to the power of DISCRETION_AMOUNT_DECIMALS
     */
    public short discretionAmount() {
        return Codec.getShortLE(buffer, offset + DISCRETION_AMOUNT_OFFSET);
    }

    /**
     * Optional signed value added to the result of peg calculation
     *
     * @return the raw integer, the value times ten to the power of PEG_DIFFERENCE_DECIMALS
     */
    public long pegDifference() {
        return Codec.getLongLE(buffer, offset + PEG_DIFFERENCE_OFFSET);
    }

    /**
     * 1st character: MTP Modifier
     *
     * @return the value, or null when the protocol declares none for {@link #mtpModifierRaw()}
     */
    public MtpModifier mtpModifier() {
        return MtpModifier.get(mtpModifierRaw());
    }

    /**
     * 1st character: MTP Modifier
     *
     * @return the value as it was sent
     */
    public char mtpModifierRaw() {
        return (char) (buffer.getByte(offset + MTP_MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * 2nd character: Unique ID Level
     *
     * @return the value, or null when the protocol declares none for {@link #uniqueIdLevelRaw()}
     */
    public UniqueIdLevel uniqueIdLevel() {
        return UniqueIdLevel.get(uniqueIdLevelRaw());
    }

    /**
     * 2nd character: Unique ID Level
     *
     * @return the value as it was sent
     */
    public char uniqueIdLevelRaw() {
        return (char) (buffer.getByte(offset + UNIQUE_ID_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * 3rd character: Trading Group ID (optional), Member specified alphanumeric value
     *
     * @return the character
     */
    public char tradingGroupId() {
        return (char) (buffer.getByte(offset + TRADING_GROUP_ID_OFFSET) & 0xFF);
    }

    /**
     * Optional, only processed for Sell Short and Sell Short Exempt orders
     *
     * @return the value, or null when the protocol declares none for {@link #locateReqdRaw()}
     */
    public LocateReqd locateReqd() {
        return LocateReqd.get(locateReqdRaw());
    }

    /**
     * Optional, only processed for Sell Short and Sell Short Exempt orders
     *
     * @return the value as it was sent
     */
    public char locateReqdRaw() {
        return (char) (buffer.getByte(offset + LOCATE_REQD_OFFSET) & 0xFF);
    }

    /**
     * Required for TimeInForce = 6 orders, specifies the date-time (in UTC) that the order expires
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * Allows for an order to be attributed to a firm's MPID or optionally RTAL (for retail firms) in Cboe market data feeds
     *
     * @return the value, or null when the protocol declares none for {@link #attributedQuoteRaw()}
     */
    public AttributedQuote attributedQuote() {
        return AttributedQuote.get(attributedQuoteRaw());
    }

    /**
     * Allows for an order to be attributed to a firm's MPID or optionally RTAL (for retail firms) in Cboe market data feeds
     *
     * @return the value as it was sent
     */
    public char attributedQuoteRaw() {
        return (char) (buffer.getByte(offset + ATTRIBUTED_QUOTE_OFFSET) & 0xFF);
    }

    /**
     * Extended execution instruction
     *
     * @return the value, or null when the protocol declares none for {@link #extExecInstRaw()}
     */
    public ExtExecInst extExecInst() {
        return ExtExecInst.get(extExecInstRaw());
    }

    /**
     * Extended execution instruction
     *
     * @return the value as it was sent
     */
    public char extExecInstRaw() {
        return (char) (buffer.getByte(offset + EXT_EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Used for random replenishment of reserve orders
     *
     * @return the value
     */
    public long displayRange() {
        return Codec.getIntLE(buffer, offset + DISPLAY_RANGE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Stop price
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * Routing strategy
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routStrategy() {
        return routStrategyView.wrap(buffer, offset + ROUT_STRATEGY_OFFSET);
    }

    /**
     * Routing strategy
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routStrategyRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROUT_STRATEGY_OFFSET);
    }

    /**
     * Route delivery method
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routeDeliveryMethod() {
        return routeDeliveryMethodView.wrap(buffer, offset + ROUTE_DELIVERY_METHOD_OFFSET);
    }

    /**
     * Route delivery method
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routeDeliveryMethodRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ROUTE_DELIVERY_METHOD_OFFSET);
    }

    /**
     * Used to specify the designated away venue for RoutStrategy = DIRC and for RoutingInst = A (Post to Away)
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationRaw()}
     */
    public ExDestination exDestination() {
        return ExDestination.get(exDestinationRaw());
    }

    /**
     * Used to specify the designated away venue for RoutStrategy = DIRC and for RoutingInst = A (Post to Away)
     *
     * @return the value as it was sent
     */
    public char exDestinationRaw() {
        return (char) (buffer.getByte(offset + EX_DESTINATION_OFFSET) & 0xFF);
    }

    /**
     * Used to group orders for use in Purge Orders messages where multiple orders can be cancelled by specifying a list of RiskGroupIDs
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortLE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Used to set eligibility for Periodic Auctions
     *
     * @return the value, or null when the protocol declares none for {@link #crossTradeFlagRaw()}
     */
    public CrossTradeFlag crossTradeFlag() {
        return CrossTradeFlag.get(crossTradeFlagRaw());
    }

    /**
     * Used to set eligibility for Periodic Auctions
     *
     * @return the value as it was sent
     */
    public char crossTradeFlagRaw() {
        return (char) (buffer.getByte(offset + CROSS_TRADE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Used for short sale orders to identify the broker that the short seller has identified as the source from which they will borrow the securities they are selling short
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView locateBroker() {
        return locateBrokerView.wrap(buffer, offset + LOCATE_BROKER_OFFSET);
    }

    /**
     * Used for short sale orders to identify the broker that the short seller has identified as the source from which they will borrow the securities they are selling short
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locateBrokerRaw() {
        return (Codec.getIntBE(buffer, offset + LOCATE_BROKER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * StepUpAmount is implicitly added to bid prices and subtracted from offer prices for Enhanced RPI (Retail Price Improvement) orders
     *
     * @return the raw integer, the value times ten to the power of STEP_UP_AMOUNT_DECIMALS
     */
    public int stepUpAmount() {
        return Codec.getIntLE(buffer, offset + STEP_UP_AMOUNT_OFFSET);
    }

    /**
     * Specifies the range of CMC sessions the order is eligible to participate in
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cmcSessions() {
        return cmcSessionsView.wrap(buffer, offset + CMC_SESSIONS_OFFSET);
    }

    /**
     * Specifies the range of CMC sessions the order is eligible to participate in
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cmcSessionsRaw() {
        return (Codec.getShortBE(buffer, offset + CMC_SESSIONS_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(clOrdId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQty=").append(orderQty());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", price=").append(price());
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", minQty=").append(minQty());
        builder.append(", maxFloor=").append(maxFloor());
        builder.append(", symbol=").append(symbol());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        RoutingType routingType = routingType();
        if (routingType == null) {
            builder.append(", routingType=").append(routingTypeRaw());
        }
        else {
            builder.append(", routingType=").append(routingType.name());
        }
        RoutingModifier routingModifier = routingModifier();
        if (routingModifier == null) {
            builder.append(", routingModifier=").append(routingModifierRaw());
        }
        else {
            builder.append(", routingModifier=").append(routingModifier.name());
        }
        builder.append(", routingReserved=").append(routingReserved());
        builder.append(", account=").append(account());
        DisplayIndicator displayIndicator = displayIndicator();
        if (displayIndicator == null) {
            builder.append(", displayIndicator=").append(displayIndicatorRaw());
        }
        else {
            builder.append(", displayIndicator=").append(displayIndicator.name());
        }
        builder.append(", discretionAmount=").append(discretionAmount());
        builder.append(", pegDifference=").append(pegDifference());
        MtpModifier mtpModifier = mtpModifier();
        if (mtpModifier == null) {
            builder.append(", mtpModifier=").append(mtpModifierRaw());
        }
        else {
            builder.append(", mtpModifier=").append(mtpModifier.name());
        }
        UniqueIdLevel uniqueIdLevel = uniqueIdLevel();
        if (uniqueIdLevel == null) {
            builder.append(", uniqueIdLevel=").append(uniqueIdLevelRaw());
        }
        else {
            builder.append(", uniqueIdLevel=").append(uniqueIdLevel.name());
        }
        builder.append(", tradingGroupId=").append(tradingGroupId());
        LocateReqd locateReqd = locateReqd();
        if (locateReqd == null) {
            builder.append(", locateReqd=").append(locateReqdRaw());
        }
        else {
            builder.append(", locateReqd=").append(locateReqd.name());
        }
        builder.append(", expireTime=").append(expireTime());
        AttributedQuote attributedQuote = attributedQuote();
        if (attributedQuote == null) {
            builder.append(", attributedQuote=").append(attributedQuoteRaw());
        }
        else {
            builder.append(", attributedQuote=").append(attributedQuote.name());
        }
        ExtExecInst extExecInst = extExecInst();
        if (extExecInst == null) {
            builder.append(", extExecInst=").append(extExecInstRaw());
        }
        else {
            builder.append(", extExecInst=").append(extExecInst.name());
        }
        builder.append(", displayRange=").append(displayRange());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", routStrategy=").append(routStrategy());
        builder.append(", routeDeliveryMethod=").append(routeDeliveryMethod());
        ExDestination exDestination = exDestination();
        if (exDestination == null) {
            builder.append(", exDestination=").append(exDestinationRaw());
        }
        else {
            builder.append(", exDestination=").append(exDestination.name());
        }
        builder.append(", riskGroupId=").append(riskGroupId());
        CrossTradeFlag crossTradeFlag = crossTradeFlag();
        if (crossTradeFlag == null) {
            builder.append(", crossTradeFlag=").append(crossTradeFlagRaw());
        }
        else {
            builder.append(", crossTradeFlag=").append(crossTradeFlag.name());
        }
        builder.append(", locateBroker=").append(locateBroker());
        builder.append(", stepUpAmount=").append(stepUpAmount());
        builder.append(", cmcSessions=").append(cmcSessions());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
