package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.AttributedQuote;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.Capacity;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.ComboOrder;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.Compression;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.DisplayIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.ExDestination;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.ExecInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.FloorRoutingInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.Held;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.MtpModifier;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.OpenClose;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.OrdType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.PriceType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.PutOrCall;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.RoutingModifier;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.RoutingType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.SessionEligibility;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.StrategyId;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.TimeInForce;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.UniqueIdLevel;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.TextView;

/**
 * Represents the CarriedRestatementMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * The Carried Restatement message is used to indicate the restoration of a multi-day GTC or GTD order at the start of a new business day
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CarriedRestatementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Carried Restatement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 240;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 30;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 38;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 39;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 47;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 48;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 49;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 50;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 54;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 62;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 63;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 79;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 83;

    /**
     * Where {@link #displayIndicator()} starts, from the message's start.
     */
    public static final int DISPLAY_INDICATOR_OFFSET = 87;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 88;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 92;

    /**
     * Where {@link #mtpModifier()} starts, from the message's start.
     */
    public static final int MTP_MODIFIER_OFFSET = 96;

    /**
     * Where {@link #uniqueIdLevel()} starts, from the message's start.
     */
    public static final int UNIQUE_ID_LEVEL_OFFSET = 97;

    /**
     * Where {@link #tradingGroupId()} starts, from the message's start.
     */
    public static final int TRADING_GROUP_ID_OFFSET = 98;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 99;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 103;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 111;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 112;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 113;

    /**
     * Where {@link #displayPrice()} starts, from the message's start.
     */
    public static final int DISPLAY_PRICE_OFFSET = 117;

    /**
     * The decimal places of {@link #displayPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_PRICE_DECIMALS = 4;

    /**
     * Where {@link #workingPrice()} starts, from the message's start.
     */
    public static final int WORKING_PRICE_OFFSET = 125;

    /**
     * The decimal places of {@link #workingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int WORKING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 133;

    /**
     * Where {@link #attributedQuote()} starts, from the message's start.
     */
    public static final int ATTRIBUTED_QUOTE_OFFSET = 141;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 142;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * Where {@link #routingType()} starts, from the message's start.
     */
    public static final int ROUTING_TYPE_OFFSET = 150;

    /**
     * Where {@link #routingModifier()} starts, from the message's start.
     */
    public static final int ROUTING_MODIFIER_OFFSET = 151;

    /**
     * Where {@link #routingReserved()} starts, from the message's start.
     */
    public static final int ROUTING_RESERVED_OFFSET = 152;

    /**
     * Where {@link #routStrategy()} starts, from the message's start.
     */
    public static final int ROUT_STRATEGY_OFFSET = 154;

    /**
     * Where {@link #routeDeliveryMethod()} starts, from the message's start.
     */
    public static final int ROUTE_DELIVERY_METHOD_OFFSET = 160;

    /**
     * Where {@link #exDestination()} starts, from the message's start.
     */
    public static final int EX_DESTINATION_OFFSET = 163;

    /**
     * Where {@link #targetPartyId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_OFFSET = 164;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 168;

    /**
     * Where {@link #cmtaNumber()} starts, from the message's start.
     */
    public static final int CMTA_NUMBER_OFFSET = 176;

    /**
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 180;

    /**
     * Where {@link #clearingOptionalData()} starts, from the message's start.
     */
    public static final int CLEARING_OPTIONAL_DATA_OFFSET = 184;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 200;

    /**
     * Where {@link #drillThruProtection()} starts, from the message's start.
     */
    public static final int DRILL_THRU_PROTECTION_OFFSET = 204;

    /**
     * The decimal places of {@link #drillThruProtection()}: its raw integer is the value times ten to this power.
     */
    public static final int DRILL_THRU_PROTECTION_DECIMALS = 4;

    /**
     * Where {@link #equityPartyId()} starts, from the message's start.
     */
    public static final int EQUITY_PARTY_ID_OFFSET = 212;

    /**
     * Where {@link #clientIdAttr()} starts, from the message's start.
     */
    public static final int CLIENT_ID_ATTR_OFFSET = 216;

    /**
     * Where {@link #frequentTraderId()} starts, from the message's start.
     */
    public static final int FREQUENT_TRADER_ID_OFFSET = 220;

    /**
     * Where {@link #sessionEligibility()} starts, from the message's start.
     */
    public static final int SESSION_ELIGIBILITY_OFFSET = 226;

    /**
     * Where {@link #comboOrder()} starts, from the message's start.
     */
    public static final int COMBO_ORDER_OFFSET = 227;

    /**
     * Where {@link #compression()} starts, from the message's start.
     */
    public static final int COMPRESSION_OFFSET = 228;

    /**
     * Where {@link #floorDestination()} starts, from the message's start.
     */
    public static final int FLOOR_DESTINATION_OFFSET = 229;

    /**
     * Where {@link #floorRoutingInst()} starts, from the message's start.
     */
    public static final int FLOOR_ROUTING_INST_OFFSET = 233;

    /**
     * Where {@link #orderOrigin()} starts, from the message's start.
     */
    public static final int ORDER_ORIGIN_OFFSET = 234;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 237;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 238;

    /**
     * Where {@link #held()} starts, from the message's start.
     */
    public static final int HELD_OFFSET = 239;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingReservedView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView routStrategyView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView routeDeliveryMethodView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingOptionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView equityPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clientIdAttrView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView floorDestinationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView orderOriginView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CarriedRestatementMessage() {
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
     * Total number of messages "in-flight" from the port
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The exchange timestamp of the transaction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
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
     * Order identifier supplied by Cboe
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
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
     * ExecInst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * ExecInst
     *
     * @return the value as it was sent
     */
    public char execInstRaw() {
        return (char) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * OrdType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * OrdType
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * TimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * TimeInForce
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Minimum fill quantity for IOC orders which only interact with liquidity
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Entire Cboe format symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Entire Cboe format symbol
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
     * The capacity of the order
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * The capacity of the order
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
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
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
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
     * Corresponds to OnBehalfOfSubID (116) and ClearingAccount (440) in
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Corresponds to OnBehalfOfSubID (116) and ClearingAccount (440) in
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
     * DisplayIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #displayIndicatorRaw()}
     */
    public DisplayIndicator displayIndicator() {
        return DisplayIndicator.get(displayIndicatorRaw());
    }

    /**
     * DisplayIndicator
     *
     * @return the value as it was sent
     */
    public char displayIndicatorRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_INDICATOR_OFFSET) & 0xFF);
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
     * Order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument type filter
     *
     * @return the value, or null when the protocol declares none for {@link #mtpModifierRaw()}
     */
    public MtpModifier mtpModifier() {
        return MtpModifier.get(mtpModifierRaw());
    }

    /**
     * Instrument type filter
     *
     * @return the value as it was sent
     */
    public char mtpModifierRaw() {
        return (char) (buffer.getByte(offset + MTP_MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * Gtc Order Filter
     *
     * @return the value, or null when the protocol declares none for {@link #uniqueIdLevelRaw()}
     */
    public UniqueIdLevel uniqueIdLevel() {
        return UniqueIdLevel.get(uniqueIdLevelRaw());
    }

    /**
     * Gtc Order Filter
     *
     * @return the value as it was sent
     */
    public char uniqueIdLevelRaw() {
        return (char) (buffer.getByte(offset + UNIQUE_ID_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Trading Group Id
     *
     * @return the character
     */
    public char tradingGroupId() {
        return (char) (buffer.getByte(offset + TRADING_GROUP_ID_OFFSET) & 0xFF);
    }

    /**
     * When sending Cboe native symbology, set MaturityDate to zero
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Strike Price for option
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * When sending Cboe native symbology, set PutOrCall to ASCII NUL (0x00)
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * When sending Cboe native symbology, set PutOrCall to ASCII NUL (0x00)
     *
     * @return the value as it was sent
     */
    public char putOrCallRaw() {
        return (char) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Indicates status of member position in the option
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Indicates status of member position in the option
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Quantity still open for further execution
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Only present when order is fully or partially booked
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_PRICE_DECIMALS
     */
    public long displayPrice() {
        return Codec.getLongLE(buffer, offset + DISPLAY_PRICE_OFFSET);
    }

    /**
     * If price had to be adjusted to a less aggressive value for some reason, the adjusted price will be reported here, otherwise equals price
     *
     * @return the raw integer, the value times ten to the power of WORKING_PRICE_DECIMALS
     */
    public long workingPrice() {
        return Codec.getLongLE(buffer, offset + WORKING_PRICE_OFFSET);
    }

    /**
     * Required for TimeInForce = 6 orders, specifies the date-time (in UTC)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * Allows for an order to be attributed to a firm's Executing Broker ID in Cboe market data feeds
     *
     * @return the value, or null when the protocol declares none for {@link #attributedQuoteRaw()}
     */
    public AttributedQuote attributedQuote() {
        return AttributedQuote.get(attributedQuoteRaw());
    }

    /**
     * Allows for an order to be attributed to a firm's Executing Broker ID in Cboe market data feeds
     *
     * @return the value as it was sent
     */
    public char attributedQuoteRaw() {
        return (char) (buffer.getByte(offset + ATTRIBUTED_QUOTE_OFFSET) & 0xFF);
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
     * 2nd character (C1, C2, and EDGX only for simple instruments)
     *
     * @return the value, or null when the protocol declares none for {@link #routingModifierRaw()}
     */
    public RoutingModifier routingModifier() {
        return RoutingModifier.get(routingModifierRaw());
    }

    /**
     * 2nd character (C1, C2, and EDGX only for simple instruments)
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
     * Routing Strategy
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routStrategy() {
        return routStrategyView.wrap(buffer, offset + ROUT_STRATEGY_OFFSET);
    }

    /**
     * Routing Strategy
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
     * RouteDeliveryMethod
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routeDeliveryMethod() {
        return routeDeliveryMethodView.wrap(buffer, offset + ROUTE_DELIVERY_METHOD_OFFSET);
    }

    /**
     * RouteDeliveryMethod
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
     * Used to specify the designated away venue
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationRaw()}
     */
    public ExDestination exDestination() {
        return ExDestination.get(exDestinationRaw());
    }

    /**
     * Used to specify the designated away venue
     *
     * @return the value as it was sent
     */
    public char exDestinationRaw() {
        return (char) (buffer.getByte(offset + EX_DESTINATION_OFFSET) & 0xFF);
    }

    /**
     * A valid Parent ID of the Directed Market Maker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyId() {
        return targetPartyIdView.wrap(buffer, offset + TARGET_PARTY_ID_OFFSET);
    }

    /**
     * A valid Parent ID of the Directed Market Maker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyIdRaw() {
        return (Codec.getIntBE(buffer, offset + TARGET_PARTY_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Auction order identifier supplied by Cboe
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongLE(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * CMTA Number of the firm that will clear the trade
     *
     * @return the value
     */
    public long cmtaNumber() {
        return Codec.getIntLE(buffer, offset + CMTA_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used to optionally convey the routing firm of the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routingFirmId() {
        return routingFirmIdView.wrap(buffer, offset + ROUTING_FIRM_ID_OFFSET);
    }

    /**
     * Used to optionally convey the routing firm of the order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routingFirmIdRaw() {
        return (Codec.getIntBE(buffer, offset + ROUTING_FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Clearing optional data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingOptionalData() {
        return clearingOptionalDataView.wrap(buffer, offset + CLEARING_OPTIONAL_DATA_OFFSET);
    }

    /**
     * The total quantity traded by the order
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntLE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Amount sender is willing to trade through the SNBBO
     *
     * @return the raw integer, the value times ten to the power of DRILL_THRU_PROTECTION_DECIMALS
     */
    public long drillThruProtection() {
        return Codec.getLongLE(buffer, offset + DRILL_THRU_PROTECTION_OFFSET);
    }

    /**
     * MPID used to clear the equity leg being cleared via the Exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView equityPartyId() {
        return equityPartyIdView.wrap(buffer, offset + EQUITY_PARTY_ID_OFFSET);
    }

    /**
     * MPID used to clear the equity leg being cleared via the Exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long equityPartyIdRaw() {
        return (Codec.getIntBE(buffer, offset + EQUITY_PARTY_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * User defined identifier for quote attribution
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientIdAttr() {
        return clientIdAttrView.wrap(buffer, offset + CLIENT_ID_ATTR_OFFSET);
    }

    /**
     * User defined identifier for quote attribution
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clientIdAttrRaw() {
        return (Codec.getIntBE(buffer, offset + CLIENT_ID_ATTR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies the frequent trader program in which the order is participating
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView frequentTraderId() {
        return frequentTraderIdView.wrap(buffer, offset + FREQUENT_TRADER_ID_OFFSET);
    }

    /**
     * Identifies the frequent trader program in which the order is participating
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long frequentTraderIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + FREQUENT_TRADER_ID_OFFSET);
    }

    /**
     * Session Eligibility
     *
     * @return the value, or null when the protocol declares none for {@link #sessionEligibilityRaw()}
     */
    public SessionEligibility sessionEligibility() {
        return SessionEligibility.get(sessionEligibilityRaw());
    }

    /**
     * Session Eligibility
     *
     * @return the value as it was sent
     */
    public char sessionEligibilityRaw() {
        return (char) (buffer.getByte(offset + SESSION_ELIGIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Declare the order as a Combo
     *
     * @return the value, or null when the protocol declares none for {@link #comboOrderRaw()}
     */
    public ComboOrder comboOrder() {
        return ComboOrder.get(comboOrderRaw());
    }

    /**
     * Declare the order as a Combo
     *
     * @return the value as it was sent
     */
    public char comboOrderRaw() {
        return (char) (buffer.getByte(offset + COMBO_ORDER_OFFSET) & 0xFF);
    }

    /**
     * Order is a compression trade
     *
     * @return the value, or null when the protocol declares none for {@link #compressionRaw()}
     */
    public Compression compression() {
        return Compression.get(compressionRaw());
    }

    /**
     * Order is a compression trade
     *
     * @return the value as it was sent
     */
    public char compressionRaw() {
        return (char) (buffer.getByte(offset + COMPRESSION_OFFSET) & 0xFF);
    }

    /**
     * Specifies a default PAR workstation (ex
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView floorDestination() {
        return floorDestinationView.wrap(buffer, offset + FLOOR_DESTINATION_OFFSET);
    }

    /**
     * Specifies a default PAR workstation (ex
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long floorDestinationRaw() {
        return (Codec.getIntBE(buffer, offset + FLOOR_DESTINATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * FloorRoutingInst
     *
     * @return the value, or null when the protocol declares none for {@link #floorRoutingInstRaw()}
     */
    public FloorRoutingInst floorRoutingInst() {
        return FloorRoutingInst.get(floorRoutingInstRaw());
    }

    /**
     * FloorRoutingInst
     *
     * @return the value as it was sent
     */
    public char floorRoutingInstRaw() {
        return (char) (buffer.getByte(offset + FLOOR_ROUTING_INST_OFFSET) & 0xFF);
    }

    /**
     * Floor acronym of Market Maker on whose behalf this order is being
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderOrigin() {
        return orderOriginView.wrap(buffer, offset + ORDER_ORIGIN_OFFSET);
    }

    /**
     * Floor acronym of Market Maker on whose behalf this order is being
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderOriginRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ORDER_ORIGIN_OFFSET);
    }

    /**
     * PriceType
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * PriceType
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Used to declare when a strategy is used
     *
     * @return the value, or null when the protocol declares none for {@link #strategyIdRaw()}
     */
    public StrategyId strategyId() {
        return StrategyId.get(strategyIdRaw());
    }

    /**
     * Used to declare when a strategy is used
     *
     * @return the value as it was sent
     */
    public char strategyIdRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_ID_OFFSET) & 0xFF);
    }

    /**
     * Indicates if order should be designated as 'Held' upon order entry
     *
     * @return the value, or null when the protocol declares none for {@link #heldRaw()}
     */
    public Held held() {
        return Held.get(heldRaw());
    }

    /**
     * Indicates if order should be designated as 'Held' upon order entry
     *
     * @return the value as it was sent
     */
    public char heldRaw() {
        return (char) (buffer.getByte(offset + HELD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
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
        builder.append(", symbol=").append(symbol());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        builder.append(", account=").append(account());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clearingAccount=").append(clearingAccount());
        DisplayIndicator displayIndicator = displayIndicator();
        if (displayIndicator == null) {
            builder.append(", displayIndicator=").append(displayIndicatorRaw());
        }
        else {
            builder.append(", displayIndicator=").append(displayIndicator.name());
        }
        builder.append(", maxFloor=").append(maxFloor());
        builder.append(", orderQty=").append(orderQty());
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
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", strikePrice=").append(strikePrice());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", displayPrice=").append(displayPrice());
        builder.append(", workingPrice=").append(workingPrice());
        builder.append(", expireTime=").append(expireTime());
        AttributedQuote attributedQuote = attributedQuote();
        if (attributedQuote == null) {
            builder.append(", attributedQuote=").append(attributedQuoteRaw());
        }
        else {
            builder.append(", attributedQuote=").append(attributedQuote.name());
        }
        builder.append(", stopPx=").append(stopPx());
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
        builder.append(", routStrategy=").append(routStrategy());
        builder.append(", routeDeliveryMethod=").append(routeDeliveryMethod());
        ExDestination exDestination = exDestination();
        if (exDestination == null) {
            builder.append(", exDestination=").append(exDestinationRaw());
        }
        else {
            builder.append(", exDestination=").append(exDestination.name());
        }
        builder.append(", targetPartyId=").append(targetPartyId());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        builder.append(", cmtaNumber=").append(cmtaNumber());
        builder.append(", routingFirmId=").append(routingFirmId());
        builder.append(", clearingOptionalData=").append(clearingOptionalData());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", drillThruProtection=").append(drillThruProtection());
        builder.append(", equityPartyId=").append(equityPartyId());
        builder.append(", clientIdAttr=").append(clientIdAttr());
        builder.append(", frequentTraderId=").append(frequentTraderId());
        SessionEligibility sessionEligibility = sessionEligibility();
        if (sessionEligibility == null) {
            builder.append(", sessionEligibility=").append(sessionEligibilityRaw());
        }
        else {
            builder.append(", sessionEligibility=").append(sessionEligibility.name());
        }
        ComboOrder comboOrder = comboOrder();
        if (comboOrder == null) {
            builder.append(", comboOrder=").append(comboOrderRaw());
        }
        else {
            builder.append(", comboOrder=").append(comboOrder.name());
        }
        Compression compression = compression();
        if (compression == null) {
            builder.append(", compression=").append(compressionRaw());
        }
        else {
            builder.append(", compression=").append(compression.name());
        }
        builder.append(", floorDestination=").append(floorDestination());
        FloorRoutingInst floorRoutingInst = floorRoutingInst();
        if (floorRoutingInst == null) {
            builder.append(", floorRoutingInst=").append(floorRoutingInstRaw());
        }
        else {
            builder.append(", floorRoutingInst=").append(floorRoutingInst.name());
        }
        builder.append(", orderOrigin=").append(orderOrigin());
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        StrategyId strategyId = strategyId();
        if (strategyId == null) {
            builder.append(", strategyId=").append(strategyIdRaw());
        }
        else {
            builder.append(", strategyId=").append(strategyId.name());
        }
        Held held = held();
        if (held == null) {
            builder.append(", held=").append(heldRaw());
        }
        else {
            builder.append(", held=").append(held.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
