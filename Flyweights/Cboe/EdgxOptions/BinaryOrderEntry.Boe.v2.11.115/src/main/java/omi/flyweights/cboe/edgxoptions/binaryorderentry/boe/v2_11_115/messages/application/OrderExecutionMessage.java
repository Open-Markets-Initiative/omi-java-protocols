package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.AttributedQuote;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Capacity;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ComboOrder;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Compression;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.CrossExclusionIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.CrossPrioritization;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.CrossType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.DisplayIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ExDestination;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ExecInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.FloorRoutingInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Held;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.MultiClassSprd;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.MultilegReportingType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OpenClose;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OrdType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PriceType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PutOrCall;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.SenderLocationId;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.StrategyId;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.TimeInForce;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.TradeThroughAlertType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the OrderExecutionMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Execution Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execution Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 60;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 28;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 36;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 40;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 48;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 52;

    /**
     * Where {@link #subLiquidityIndicator()} starts, from the message's start.
     */
    public static final int SUB_LIQUIDITY_INDICATOR_OFFSET = 53;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 54;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 59;

    /**
     * Where {@link #orderExecutionReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_EXECUTION_RETURN_BITFIELD_1_OFFSET = 60;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #avgPx()}: its raw integer is the value times ten to this power.
     */
    public static final int AVG_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #dayAvgPx()}: its raw integer is the value times ten to this power.
     */
    public static final int DAY_AVG_PX_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView contraBrokerView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView contraTraderView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView echoTextView = new TextView(64, (byte) '\u0000', false, true);

    private final TextView routingInstView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routStrategyView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView routeDeliveryMethodView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView marketingFeeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView giveUpFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingOptionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView equityPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clientIdAttrView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView floorDestinationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView orderOriginView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView execLegCfiCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView crossInitiatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView crossOnBehalfOfIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield21()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSide()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPriceLong()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrdType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTimeInForce()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMinQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbolLong()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCapacity()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasContraTrader()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAccount()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingFirm()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingAccount()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDisplayIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMaxFloor()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderQtyLong()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPreventMatch()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMaturityDate()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStrikePrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPutOrCall()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOpenClose()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCorrectedSize()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasContraCapacity()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAttributedQuote()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFeeCode()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEchoText()) {
            length += 64;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStopPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRoutingInst()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRoutStrategy()) {
            length += 6;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRouteDeliveryMethod()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExDestination()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketingFeeCode()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTargetPartyId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAuctionId()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCmtaNumber()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossPrioritization()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossId()) {
            length += 20;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAllocQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasGiveUpFirmId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRoutingFirmId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossExclusionIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeDate()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingOptionalData()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCumQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDayOrderQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDayCumQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAvgPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDayAvgPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMultilegReportingType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecondaryExecId()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquityPartyId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClientIdAttr()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFrequentTraderId()) {
            length += 6;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComboOrder()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCompression()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFloorDestination()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFloorRoutingInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMultiClassSprd()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderOrigin()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPriceType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStrategyId()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeThroughAlertType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSenderLocationId()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecLegCfiCode()) {
            length += 6;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossInitiator()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasHeld()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFloorTradeTime()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOnBehalfOfId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStopPxType()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Report send time (for audit).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to ClOrdID (11) in Cboe FIX. ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol (@) and double quotes. If the ClOrdID matches a live order, the order will be rejected as duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live orders, which includes long-lived, persisting GTC/GTD orders. However, we strongly recommend that you keep your ClOrdID values unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to ExecID (17) in Cboe FIX. Execution ID. Unique across all matching units on a given day. Note: ExecIDs will be represented on ODROP and FIXDROP ports as nine character, base 36 ASCII. Leading zeros should be added if the converted base 36 value is shorter than nine characters. Table 2. Example Conversion Decimal Base 36 28294005440239 A1234B567 76335905726621 R248BC23H 728557228187 09AP05V2Z
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Last Shares
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Leaves Qty
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #subLiquidityIndicatorRaw()}
     */
    public SubLiquidityIndicator subLiquidityIndicator() {
        return SubLiquidityIndicator.get(subLiquidityIndicatorRaw());
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value as it was sent
     */
    public char subLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + SUB_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Corresponds to ContraBroker (375) in Cboe FIX. Simple Instrument Fills Internally matched simple executions will identify the clearing number of the contra on the execution. This includes leg fill reports (MultilegReportingType=2) that are sent as a result of a complex trade. Executions matched on the C1 trading floor will contain a value of ‘FBKR’ for ContraBroker for the first reporter of a Broker to Broker floor trade otherwise, this will identify the OCC clearing number of the contra (C1 only). Complex Package Fills ContraBroker will be sent and populated on electronic, complex package fills (MultilegReportingType=3) when the contra side is also a complex order. When legging in to the simple books ContraBroker will be blank. ContraBroker will be blank on complex package fills (MultilegReportingType=3) executed on the Cboe Options trading floor (C1 only). Routed Fills All externally matched (routed, BaseLiquidityIndicator = X) executions will identify the away exchange with the following possible values. AMEX = Routed to NYSE American ARCA = Routed to NYSE Arca BATS = Routed to Cboe BZX Options BOX = Routed to BOX CBOE = Routed to Cboe Options CTWO = Routed to C2 Options EDGX = Routed to Cboe EDGX Options EMLD = Routed to MIAX Emerald GMNI = Routed to Nasdaq GEMX IEX = Routed to IEX Options ISE = Routed to Nasdaq ISE MEMX = Routed to MEMX MERC = Routed to Nasdaq MRX MIAX = Routed to MIAX Options Exchange MXTO = Routed to MX2 Options NOMX = Routed to Nasdaq NOBX = Routed to Nasdaq Texas PERL = Routed to MIAX PEARL PHLX = Routed to Nasdaq PHLX SPHR = Routed to MIAX Sapphire
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraBroker() {
        return contraBrokerView.wrap(buffer, offset + CONTRA_BROKER_OFFSET);
    }

    /**
     * Corresponds to ContraBroker (375) in Cboe FIX. Simple Instrument Fills Internally matched simple executions will identify the clearing number of the contra on the execution. This includes leg fill reports (MultilegReportingType=2) that are sent as a result of a complex trade. Executions matched on the C1 trading floor will contain a value of ‘FBKR’ for ContraBroker for the first reporter of a Broker to Broker floor trade otherwise, this will identify the OCC clearing number of the contra (C1 only). Complex Package Fills ContraBroker will be sent and populated on electronic, complex package fills (MultilegReportingType=3) when the contra side is also a complex order. When legging in to the simple books ContraBroker will be blank. ContraBroker will be blank on complex package fills (MultilegReportingType=3) executed on the Cboe Options trading floor (C1 only). Routed Fills All externally matched (routed, BaseLiquidityIndicator = X) executions will identify the away exchange with the following possible values. AMEX = Routed to NYSE American ARCA = Routed to NYSE Arca BATS = Routed to Cboe BZX Options BOX = Routed to BOX CBOE = Routed to Cboe Options CTWO = Routed to C2 Options EDGX = Routed to Cboe EDGX Options EMLD = Routed to MIAX Emerald GMNI = Routed to Nasdaq GEMX IEX = Routed to IEX Options ISE = Routed to Nasdaq ISE MEMX = Routed to MEMX MERC = Routed to Nasdaq MRX MIAX = Routed to MIAX Options Exchange MXTO = Routed to MX2 Options NOMX = Routed to Nasdaq NOBX = Routed to Nasdaq Texas PERL = Routed to MIAX PEARL PHLX = Routed to Nasdaq PHLX SPHR = Routed to MIAX Sapphire
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraBrokerRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_BROKER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfReturnBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderExecution byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield1()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield1() {
        if (!hasOrderExecutionReturnBitfield1()) {
            throw new IllegalStateException("Order Execution Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_EXECUTION_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Execution Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1Side() {
        return (orderExecutionReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1PegDifference() {
        return ((orderExecutionReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1Price() {
        return ((orderExecutionReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1ExecInst() {
        return ((orderExecutionReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1OrdType() {
        return ((orderExecutionReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1TimeInForce() {
        return ((orderExecutionReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1MinQty() {
        return ((orderExecutionReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1Reserved() {
        return ((orderExecutionReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderExecution byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield2()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield2() {
        if (!hasOrderExecutionReturnBitfield2()) {
            throw new IllegalStateException("Order Execution Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield2());
    }

    /**
     * Order Execution Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2Symbol() {
        return (orderExecutionReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2SymbolSfx() {
        return ((orderExecutionReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2Currency() {
        return ((orderExecutionReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2IdSource() {
        return ((orderExecutionReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2SecurityId() {
        return ((orderExecutionReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2SecurityExchange() {
        return ((orderExecutionReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2Capacity() {
        return ((orderExecutionReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2ContraTrader() {
        return ((orderExecutionReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield2() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderExecution byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield3()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield3() {
        if (!hasOrderExecutionReturnBitfield3()) {
            throw new IllegalStateException("Order Execution Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield3());
    }

    /**
     * Order Execution Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3Account() {
        return (orderExecutionReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3ClearingFirm() {
        return ((orderExecutionReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3ClearingAccount() {
        return ((orderExecutionReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3DisplayIndicator() {
        return ((orderExecutionReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3MaxFloor() {
        return ((orderExecutionReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3DiscretionAmount() {
        return ((orderExecutionReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3OrderQty() {
        return ((orderExecutionReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3PreventMatch() {
        return ((orderExecutionReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield3() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderExecution byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield4()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield4() {
        if (!hasOrderExecutionReturnBitfield4()) {
            throw new IllegalStateException("Order Execution Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield4());
    }

    /**
     * Order Execution Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4MaturityDate() {
        return (orderExecutionReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4StrikePrice() {
        return ((orderExecutionReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4PutOrCall() {
        return ((orderExecutionReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4OpenClose() {
        return ((orderExecutionReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4ClOrdIdBatch() {
        return ((orderExecutionReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4CorrectedSize() {
        return ((orderExecutionReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4PartyId() {
        return ((orderExecutionReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4AccessFee() {
        return ((orderExecutionReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield4() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderExecution byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield5()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield5() {
        if (!hasOrderExecutionReturnBitfield5()) {
            throw new IllegalStateException("Order Execution Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield5());
    }

    /**
     * Order Execution Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5OrigClOrdId() {
        return (orderExecutionReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5LeavesQty() {
        return ((orderExecutionReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5LastShares() {
        return ((orderExecutionReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5LastPx() {
        return ((orderExecutionReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5DisplayPrice() {
        return ((orderExecutionReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5WorkingPrice() {
        return ((orderExecutionReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5BaseLiquidityIndicator() {
        return ((orderExecutionReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5ExpireTime() {
        return ((orderExecutionReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield5() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderExecution byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield6()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield6() {
        if (!hasOrderExecutionReturnBitfield6()) {
            throw new IllegalStateException("Order Execution Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield6());
    }

    /**
     * Order Execution Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6SecondaryOrderId() {
        return (orderExecutionReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6Ccp() {
        return ((orderExecutionReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6ContraCapacity() {
        return ((orderExecutionReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6AttributedQuote() {
        return ((orderExecutionReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6ExtExecInst() {
        return ((orderExecutionReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6BulkOrderIds() {
        return ((orderExecutionReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6BulkRejectReasons() {
        return ((orderExecutionReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6PartyRole() {
        return ((orderExecutionReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield6() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderExecution byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield7()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield7() {
        if (!hasOrderExecutionReturnBitfield7()) {
            throw new IllegalStateException("Order Execution Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield7());
    }

    /**
     * Order Execution Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7SubLiquidityIndicator() {
        return (orderExecutionReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7TradeReportTypeReturn() {
        return ((orderExecutionReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7TradePublishIndReturn() {
        return ((orderExecutionReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7Text() {
        return ((orderExecutionReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7Bid() {
        return ((orderExecutionReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7Offer() {
        return ((orderExecutionReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7LargeSize() {
        return ((orderExecutionReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7LastMkt() {
        return ((orderExecutionReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield7() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderExecution byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield8()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield8() {
        if (!hasOrderExecutionReturnBitfield8()) {
            throw new IllegalStateException("Order Execution Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield8());
    }

    /**
     * Order Execution Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8FeeCode() {
        return (orderExecutionReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8EchoText() {
        return ((orderExecutionReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8StopPx() {
        return ((orderExecutionReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RoutingInst() {
        return ((orderExecutionReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RoutStrategy() {
        return ((orderExecutionReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RouteDeliveryMethod() {
        return ((orderExecutionReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8ExDestination() {
        return ((orderExecutionReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8TradeReportRefId() {
        return ((orderExecutionReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield8() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderExecution byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield9()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield9() {
        if (!hasOrderExecutionReturnBitfield9()) {
            throw new IllegalStateException("Order Execution Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield9());
    }

    /**
     * Order Execution Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9MarketingFeeCode() {
        return (orderExecutionReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9TargetPartyId() {
        return ((orderExecutionReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9AuctionId() {
        return ((orderExecutionReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9OrderCategory() {
        return ((orderExecutionReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9LiquidityProvision() {
        return ((orderExecutionReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9CmtaNumber() {
        return ((orderExecutionReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9CrossType() {
        return ((orderExecutionReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9CrossPrioritization() {
        return ((orderExecutionReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield9() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderExecution byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield10()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield10() {
        if (!hasOrderExecutionReturnBitfield10()) {
            throw new IllegalStateException("Order Execution Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield10());
    }

    /**
     * Order Execution Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10CrossId() {
        return (orderExecutionReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10AllocQty() {
        return ((orderExecutionReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10GiveUpFirmId() {
        return ((orderExecutionReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10RoutingFirmId() {
        return ((orderExecutionReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10WaiverType() {
        return ((orderExecutionReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10CrossExclusionIndicator() {
        return ((orderExecutionReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10PriceFormation() {
        return ((orderExecutionReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10ClientQualifiedRole() {
        return ((orderExecutionReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield10() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderExecution byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield11()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield11() {
        if (!hasOrderExecutionReturnBitfield11()) {
            throw new IllegalStateException("Order Execution Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield11());
    }

    /**
     * Order Execution Return Bitfield 11 Client Id Attr
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11ClientIdAttr() {
        return (orderExecutionReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11InvestorId() {
        return ((orderExecutionReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11ExecutorId() {
        return ((orderExecutionReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11OrderOrigination() {
        return ((orderExecutionReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11Algo() {
        return ((orderExecutionReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11DeferralReason() {
        return ((orderExecutionReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11InvestorQualifiedRole() {
        return ((orderExecutionReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11ExecutorQualifiedRole() {
        return ((orderExecutionReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield11() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderExecution byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield12()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield12() {
        if (!hasOrderExecutionReturnBitfield12()) {
            throw new IllegalStateException("Order Execution Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield12());
    }

    /**
     * Order Execution Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12CtiCode() {
        return (orderExecutionReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ManualOrderIndicator() {
        return ((orderExecutionReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12OperatorId() {
        return ((orderExecutionReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12TradeDate() {
        return ((orderExecutionReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ClearingPrice() {
        return ((orderExecutionReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ClearingSize() {
        return ((orderExecutionReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ClearingSymbol() {
        return ((orderExecutionReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ClearingOptionalData() {
        return ((orderExecutionReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield12() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderExecution byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield13()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield13() {
        if (!hasOrderExecutionReturnBitfield13()) {
            throw new IllegalStateException("Order Execution Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield13());
    }

    /**
     * Order Execution Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13CumQty() {
        return (orderExecutionReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DayOrderQty() {
        return ((orderExecutionReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DayCumQty() {
        return ((orderExecutionReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13AvgPx() {
        return ((orderExecutionReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DayAvgPx() {
        return ((orderExecutionReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13PendingStatus() {
        return ((orderExecutionReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Drill Thru Protection O
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DrillThruProtectionO() {
        return ((orderExecutionReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13MultilegReportingType() {
        return ((orderExecutionReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield13() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderExecution byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield14()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield14() {
        if (!hasOrderExecutionReturnBitfield14()) {
            throw new IllegalStateException("Order Execution Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield14());
    }

    /**
     * Order Execution Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14LegCfiCode() {
        return (orderExecutionReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14LegMaturityDate() {
        return ((orderExecutionReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14LegStrikePrice() {
        return ((orderExecutionReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14RoomId() {
        return ((orderExecutionReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14SecondaryExecId() {
        return ((orderExecutionReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14UserRequestId() {
        return ((orderExecutionReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14SisUsername() {
        return ((orderExecutionReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14UserStatus() {
        return ((orderExecutionReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield14() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderExecution byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield15()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield15() {
        if (!hasOrderExecutionReturnBitfield15()) {
            throw new IllegalStateException("Order Execution Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield15());
    }

    /**
     * Order Execution Return Bitfield 15 Trade Reporting Indicato
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15TradeReportingIndicato() {
        return (orderExecutionReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15EquityPartyId() {
        return ((orderExecutionReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15EquityNbboProtect() {
        return ((orderExecutionReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15MassCancelId() {
        return ((orderExecutionReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15TradePublishInd() {
        return ((orderExecutionReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15ReportTime() {
        return ((orderExecutionReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15LegSymbolSfx() {
        return ((orderExecutionReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15ClientIdAttr() {
        return ((orderExecutionReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield15() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderExecution byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield16()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield16() {
        if (!hasOrderExecutionReturnBitfield16()) {
            throw new IllegalStateException("Order Execution Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield16());
    }

    /**
     * Order Execution Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16FrequentTraderId() {
        return (orderExecutionReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16SessionEligibility() {
        return ((orderExecutionReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16ComboOrder() {
        return ((orderExecutionReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16Compression() {
        return ((orderExecutionReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16FloorDestination() {
        return ((orderExecutionReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16FloorRoutingInst() {
        return ((orderExecutionReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16MultiClassSprd() {
        return ((orderExecutionReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16OrderOrigin() {
        return ((orderExecutionReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield16() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderExecution byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield17()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield17() {
        if (!hasOrderExecutionReturnBitfield17()) {
            throw new IllegalStateException("Order Execution Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield17());
    }

    /**
     * Order Execution Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17PriceType() {
        return (orderExecutionReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17StrategyId() {
        return ((orderExecutionReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17TradingSessionId() {
        return ((orderExecutionReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17TradeThroughAlertType() {
        return ((orderExecutionReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17SenderLocationId() {
        return ((orderExecutionReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Floor Trader Acronym O
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17FloorTraderAcronymO() {
        return ((orderExecutionReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17ExecLegCfiCode() {
        return ((orderExecutionReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17CustOrderHandlingInst() {
        return ((orderExecutionReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield17() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderExecution byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield18()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield18() {
        if (!hasOrderExecutionReturnBitfield18()) {
            throw new IllegalStateException("Order Execution Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield18());
    }

    /**
     * Order Execution Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Reserved1() {
        return (orderExecutionReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18CrossInitiator() {
        return ((orderExecutionReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Subreason() {
        return ((orderExecutionReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18CrossTradeFlag() {
        return ((orderExecutionReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Reserved16() {
        return ((orderExecutionReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Held() {
        return ((orderExecutionReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18LocateBroker() {
        return ((orderExecutionReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Reserved128() {
        return ((orderExecutionReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield18() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderExecution byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield19()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield19() {
        if (!hasOrderExecutionReturnBitfield19()) {
            throw new IllegalStateException("Order Execution Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield19());
    }

    /**
     * Order Execution Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19FloorTradeTime() {
        return (orderExecutionReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Equity Ex Destination O
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19EquityExDestinationO() {
        return ((orderExecutionReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19CrossOnBehalfOfId() {
        return ((orderExecutionReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19CmcSessions() {
        return ((orderExecutionReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19IntraFirmTradeInd() {
        return ((orderExecutionReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19CmcMatchQty() {
        return ((orderExecutionReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Stop Px Type
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19StopPxType() {
        return ((orderExecutionReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19Reserved() {
        return ((orderExecutionReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield19() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet OrderExecution byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield20()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield20() {
        if (!hasOrderExecutionReturnBitfield20()) {
            throw new IllegalStateException("Order Execution Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield20());
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved1() {
        return (orderExecutionReturnBitfield20() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved2() {
        return ((orderExecutionReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved4() {
        return ((orderExecutionReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved8() {
        return ((orderExecutionReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved16() {
        return ((orderExecutionReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved32() {
        return ((orderExecutionReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved64() {
        return ((orderExecutionReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved128() {
        return ((orderExecutionReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield20() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet OrderExecution byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield21()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield21() {
        if (!hasOrderExecutionReturnBitfield21()) {
            throw new IllegalStateException("Order Execution Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield21());
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved1() {
        return (orderExecutionReturnBitfield21() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved2() {
        return ((orderExecutionReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved4() {
        return ((orderExecutionReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved8() {
        return ((orderExecutionReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved16() {
        return ((orderExecutionReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved32() {
        return ((orderExecutionReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved64() {
        return ((orderExecutionReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved128() {
        return ((orderExecutionReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield21() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1Side());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public char sideRaw() {
        if (!hasSide()) {
            throw new IllegalStateException("Side is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSide()) & 0xFF);
    }

    private int offsetOfSide() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceLong() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1Price());
    }

    /**
     * Price Long
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     * @throws IllegalStateException when {@link #hasPriceLong()} says it is not on the wire
     */
    public long priceLong() {
        if (!hasPriceLong()) {
            throw new IllegalStateException("Price Long is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfPriceLong());
    }

    private int offsetOfPriceLong() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1ExecInst());
    }

    /**
     * Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Exec Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public char execInstRaw() {
        if (!hasExecInst()) {
            throw new IllegalStateException("Exec Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExecInst()) & 0xFF);
    }

    private int offsetOfExecInst() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1OrdType());
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     * @throws IllegalStateException when {@link #hasOrdType()} says it is not on the wire
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrdType()} says it is not on the wire
     */
    public char ordTypeRaw() {
        if (!hasOrdType()) {
            throw new IllegalStateException("Ord Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOrdType()) & 0xFF);
    }

    private int offsetOfOrdType() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1TimeInForce());
    }

    /**
     * Time In Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     * @throws IllegalStateException when {@link #hasTimeInForce()} says it is not on the wire
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time In Force
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTimeInForce()} says it is not on the wire
     */
    public char timeInForceRaw() {
        if (!hasTimeInForce()) {
            throw new IllegalStateException("Time In Force is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfTimeInForce()) & 0xFF);
    }

    private int offsetOfTimeInForce() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1MinQty());
    }

    /**
     * Min Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMinQty()} says it is not on the wire
     */
    public long minQty() {
        if (!hasMinQty()) {
            throw new IllegalStateException("Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMinQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfMinQty() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderExecutionReturnBitfield2() && orderExecutionReturnBitfield2OrderExecutionReturnBitfield2Symbol());
    }

    /**
     * Symbol Long
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public TextView symbolLong() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return symbolLongView.wrap(buffer, offset + offsetOfSymbolLong());
    }

    /**
     * Symbol Long
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public long symbolLongRaw() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbolLong());
    }

    private int offsetOfSymbolLong() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderExecutionReturnBitfield2() && orderExecutionReturnBitfield2OrderExecutionReturnBitfield2Capacity());
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public char capacityRaw() {
        if (!hasCapacity()) {
            throw new IllegalStateException("Capacity is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCapacity()) & 0xFF);
    }

    private int offsetOfCapacity() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #contraTrader()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasContraTrader() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderExecutionReturnBitfield2() && orderExecutionReturnBitfield2OrderExecutionReturnBitfield2ContraTrader());
    }

    /**
     * Displays the EFID (ClearingFirm) of the contra side firm on all internally matched executions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasContraTrader()} says it is not on the wire
     */
    public TextView contraTrader() {
        if (!hasContraTrader()) {
            throw new IllegalStateException("Contra Trader is not on the wire");
        }
        return contraTraderView.wrap(buffer, offset + offsetOfContraTrader());
    }

    /**
     * Displays the EFID (ClearingFirm) of the contra side firm on all internally matched executions.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasContraTrader()} says it is not on the wire
     */
    public long contraTraderRaw() {
        if (!hasContraTrader()) {
            throw new IllegalStateException("Contra Trader is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfContraTrader()) & 0xFFFFFFFFL);
    }

    private int offsetOfContraTrader() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3Account());
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasAccount()} says it is not on the wire
     */
    public TextView account() {
        if (!hasAccount()) {
            throw new IllegalStateException("Account is not on the wire");
        }
        return accountView.wrap(buffer, offset + offsetOfAccount());
    }

    private int offsetOfAccount() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3ClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public TextView clearingFirm() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return clearingFirmView.wrap(buffer, offset + offsetOfClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public long clearingFirmRaw() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingFirm()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingFirm() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3ClearingAccount());
    }

    /**
     * Clearing Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingAccount()} says it is not on the wire
     */
    public TextView clearingAccount() {
        if (!hasClearingAccount()) {
            throw new IllegalStateException("Clearing Account is not on the wire");
        }
        return clearingAccountView.wrap(buffer, offset + offsetOfClearingAccount());
    }

    /**
     * Clearing Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingAccount()} says it is not on the wire
     */
    public long clearingAccountRaw() {
        if (!hasClearingAccount()) {
            throw new IllegalStateException("Clearing Account is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingAccount()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingAccount() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3DisplayIndicator());
    }

    /**
     * Display Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #displayIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasDisplayIndicator()} says it is not on the wire
     */
    public DisplayIndicator displayIndicator() {
        return DisplayIndicator.get(displayIndicatorRaw());
    }

    /**
     * Display Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasDisplayIndicator()} says it is not on the wire
     */
    public char displayIndicatorRaw() {
        if (!hasDisplayIndicator()) {
            throw new IllegalStateException("Display Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfDisplayIndicator()) & 0xFF);
    }

    private int offsetOfDisplayIndicator() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3MaxFloor());
    }

    /**
     * Max Floor
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMaxFloor()} says it is not on the wire
     */
    public long maxFloor() {
        if (!hasMaxFloor()) {
            throw new IllegalStateException("Max Floor is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMaxFloor()) & 0xFFFFFFFFL;
    }

    private int offsetOfMaxFloor() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderQtyLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQtyLong() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3OrderQty());
    }

    /**
     * Corresponds to OrderQty (38) in Cboe FIX. Order quantity. System limit is 999,999 contracts.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderQtyLong()} says it is not on the wire
     */
    public long orderQtyLong() {
        if (!hasOrderQtyLong()) {
            throw new IllegalStateException("Order Qty Long is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOrderQtyLong()) & 0xFFFFFFFFL;
    }

    private int offsetOfOrderQtyLong() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3PreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public TextView preventMatch() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return preventMatchView.wrap(buffer, offset + offsetOfPreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public long preventMatchRaw() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfPreventMatch());
    }

    private int offsetOfPreventMatch() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderExecutionReturnBitfield4() && orderExecutionReturnBitfield4OrderExecutionReturnBitfield4MaturityDate());
    }

    /**
     * Maturity Date
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMaturityDate()} says it is not on the wire
     */
    public long maturityDate() {
        if (!hasMaturityDate()) {
            throw new IllegalStateException("Maturity Date is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMaturityDate()) & 0xFFFFFFFFL;
    }

    private int offsetOfMaturityDate() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #strikePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrikePrice() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderExecutionReturnBitfield4() && orderExecutionReturnBitfield4OrderExecutionReturnBitfield4StrikePrice());
    }

    /**
     * Strike Price
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasStrikePrice()} says it is not on the wire
     */
    public long strikePrice() {
        if (!hasStrikePrice()) {
            throw new IllegalStateException("Strike Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfStrikePrice());
    }

    private int offsetOfStrikePrice() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #putOrCall()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPutOrCall() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderExecutionReturnBitfield4() && orderExecutionReturnBitfield4OrderExecutionReturnBitfield4PutOrCall());
    }

    /**
     * Put Or Call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     * @throws IllegalStateException when {@link #hasPutOrCall()} says it is not on the wire
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Put Or Call
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasPutOrCall()} says it is not on the wire
     */
    public char putOrCallRaw() {
        if (!hasPutOrCall()) {
            throw new IllegalStateException("Put Or Call is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfPutOrCall()) & 0xFF);
    }

    private int offsetOfPutOrCall() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderExecutionReturnBitfield4() && orderExecutionReturnBitfield4OrderExecutionReturnBitfield4OpenClose());
    }

    /**
     * Open Close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Open Close
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public char openCloseRaw() {
        if (!hasOpenClose()) {
            throw new IllegalStateException("Open Close is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOpenClose()) & 0xFF);
    }

    private int offsetOfOpenClose() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0);
    }

    /**
     * Gets whether {@link #correctedSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCorrectedSize() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderExecutionReturnBitfield4() && orderExecutionReturnBitfield4OrderExecutionReturnBitfield4CorrectedSize());
    }

    /**
     * Corrected Size
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCorrectedSize()} says it is not on the wire
     */
    public long correctedSize() {
        if (!hasCorrectedSize()) {
            throw new IllegalStateException("Corrected Size is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCorrectedSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfCorrectedSize() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #contraCapacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasContraCapacity() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderExecutionReturnBitfield6() && orderExecutionReturnBitfield6OrderExecutionReturnBitfield6ContraCapacity());
    }

    /**
     * Contra Capacity
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasContraCapacity()} says it is not on the wire
     */
    public char contraCapacity() {
        if (!hasContraCapacity()) {
            throw new IllegalStateException("Contra Capacity is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfContraCapacity()) & 0xFF);
    }

    private int offsetOfContraCapacity() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderExecutionReturnBitfield6() && orderExecutionReturnBitfield6OrderExecutionReturnBitfield6AttributedQuote());
    }

    /**
     * Attributed Quote
     *
     * @return the value, or null when the protocol declares none for {@link #attributedQuoteRaw()}
     * @throws IllegalStateException when {@link #hasAttributedQuote()} says it is not on the wire
     */
    public AttributedQuote attributedQuote() {
        return AttributedQuote.get(attributedQuoteRaw());
    }

    /**
     * Attributed Quote
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAttributedQuote()} says it is not on the wire
     */
    public char attributedQuoteRaw() {
        if (!hasAttributedQuote()) {
            throw new IllegalStateException("Attributed Quote is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAttributedQuote()) & 0xFF);
    }

    private int offsetOfAttributedQuote() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #feeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFeeCode() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8FeeCode());
    }

    /**
     * Fee Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasFeeCode()} says it is not on the wire
     */
    public TextView feeCode() {
        if (!hasFeeCode()) {
            throw new IllegalStateException("Fee Code is not on the wire");
        }
        return feeCodeView.wrap(buffer, offset + offsetOfFeeCode());
    }

    /**
     * Fee Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasFeeCode()} says it is not on the wire
     */
    public long feeCodeRaw() {
        if (!hasFeeCode()) {
            throw new IllegalStateException("Fee Code is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfFeeCode()) & 0xFFFFL);
    }

    private int offsetOfFeeCode() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #echoText()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEchoText() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8EchoText());
    }

    /**
     * Echo Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasEchoText()} says it is not on the wire
     */
    public TextView echoText() {
        if (!hasEchoText()) {
            throw new IllegalStateException("Echo Text is not on the wire");
        }
        return echoTextView.wrap(buffer, offset + offsetOfEchoText());
    }

    private int offsetOfEchoText() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8StopPx());
    }

    /**
     * Stop Px
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasStopPx()} says it is not on the wire
     */
    public long stopPx() {
        if (!hasStopPx()) {
            throw new IllegalStateException("Stop Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfStopPx());
    }

    private int offsetOfStopPx() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RoutingInst());
    }

    /**
     * Routing Inst
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutingInst()} says it is not on the wire
     */
    public TextView routingInst() {
        if (!hasRoutingInst()) {
            throw new IllegalStateException("Routing Inst is not on the wire");
        }
        return routingInstView.wrap(buffer, offset + offsetOfRoutingInst());
    }

    /**
     * Routing Inst
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutingInst()} says it is not on the wire
     */
    public long routingInstRaw() {
        if (!hasRoutingInst()) {
            throw new IllegalStateException("Routing Inst is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfRoutingInst()) & 0xFFFFFFFFL);
    }

    private int offsetOfRoutingInst() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #routStrategy()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutStrategy() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RoutStrategy());
    }

    /**
     * Rout Strategy
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutStrategy()} says it is not on the wire
     */
    public TextView routStrategy() {
        if (!hasRoutStrategy()) {
            throw new IllegalStateException("Rout Strategy is not on the wire");
        }
        return routStrategyView.wrap(buffer, offset + offsetOfRoutStrategy());
    }

    /**
     * Rout Strategy
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutStrategy()} says it is not on the wire
     */
    public long routStrategyRaw() {
        if (!hasRoutStrategy()) {
            throw new IllegalStateException("Rout Strategy is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfRoutStrategy());
    }

    private int offsetOfRoutStrategy() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routeDeliveryMethod()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRouteDeliveryMethod() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RouteDeliveryMethod());
    }

    /**
     * Route Delivery Method
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRouteDeliveryMethod()} says it is not on the wire
     */
    public TextView routeDeliveryMethod() {
        if (!hasRouteDeliveryMethod()) {
            throw new IllegalStateException("Route Delivery Method is not on the wire");
        }
        return routeDeliveryMethodView.wrap(buffer, offset + offsetOfRouteDeliveryMethod());
    }

    /**
     * Route Delivery Method
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRouteDeliveryMethod()} says it is not on the wire
     */
    public long routeDeliveryMethodRaw() {
        if (!hasRouteDeliveryMethod()) {
            throw new IllegalStateException("Route Delivery Method is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfRouteDeliveryMethod());
    }

    private int offsetOfRouteDeliveryMethod() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0);
    }

    /**
     * Gets whether {@link #exDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExDestination() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8ExDestination());
    }

    /**
     * Ex Destination
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationRaw()}
     * @throws IllegalStateException when {@link #hasExDestination()} says it is not on the wire
     */
    public ExDestination exDestination() {
        return ExDestination.get(exDestinationRaw());
    }

    /**
     * Ex Destination
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExDestination()} says it is not on the wire
     */
    public char exDestinationRaw() {
        if (!hasExDestination()) {
            throw new IllegalStateException("Ex Destination is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExDestination()) & 0xFF);
    }

    private int offsetOfExDestination() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0);
    }

    /**
     * Gets whether {@link #marketingFeeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketingFeeCode() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderExecutionReturnBitfield9() && orderExecutionReturnBitfield9OrderExecutionReturnBitfield9MarketingFeeCode());
    }

    /**
     * Marketing Fee Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketingFeeCode()} says it is not on the wire
     */
    public TextView marketingFeeCode() {
        if (!hasMarketingFeeCode()) {
            throw new IllegalStateException("Marketing Fee Code is not on the wire");
        }
        return marketingFeeCodeView.wrap(buffer, offset + offsetOfMarketingFeeCode());
    }

    /**
     * Marketing Fee Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketingFeeCode()} says it is not on the wire
     */
    public long marketingFeeCodeRaw() {
        if (!hasMarketingFeeCode()) {
            throw new IllegalStateException("Marketing Fee Code is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfMarketingFeeCode()) & 0xFFFFL);
    }

    private int offsetOfMarketingFeeCode() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderExecutionReturnBitfield9() && orderExecutionReturnBitfield9OrderExecutionReturnBitfield9TargetPartyId());
    }

    /**
     * Target Party Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasTargetPartyId()} says it is not on the wire
     */
    public TextView targetPartyId() {
        if (!hasTargetPartyId()) {
            throw new IllegalStateException("Target Party Id is not on the wire");
        }
        return targetPartyIdView.wrap(buffer, offset + offsetOfTargetPartyId());
    }

    /**
     * Target Party Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasTargetPartyId()} says it is not on the wire
     */
    public long targetPartyIdRaw() {
        if (!hasTargetPartyId()) {
            throw new IllegalStateException("Target Party Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfTargetPartyId()) & 0xFFFFFFFFL);
    }

    private int offsetOfTargetPartyId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #auctionId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAuctionId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderExecutionReturnBitfield9() && orderExecutionReturnBitfield9OrderExecutionReturnBitfield9AuctionId());
    }

    /**
     * Auction Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     * @throws IllegalStateException when {@link #hasAuctionId()} says it is not on the wire
     */
    public long auctionId() {
        if (!hasAuctionId()) {
            throw new IllegalStateException("Auction Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfAuctionId());
    }

    private int offsetOfAuctionId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderExecutionReturnBitfield9() && orderExecutionReturnBitfield9OrderExecutionReturnBitfield9CmtaNumber());
    }

    /**
     * Cmta Number
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCmtaNumber()} says it is not on the wire
     */
    public long cmtaNumber() {
        if (!hasCmtaNumber()) {
            throw new IllegalStateException("Cmta Number is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCmtaNumber()) & 0xFFFFFFFFL;
    }

    private int offsetOfCmtaNumber() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #crossType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossType() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderExecutionReturnBitfield9() && orderExecutionReturnBitfield9OrderExecutionReturnBitfield9CrossType());
    }

    /**
     * Corresponds to CrossType (549) in Cboe FIX. Type of auction order being submitted. This indicates the type of auction that will be initiated upon order entry. 1 = Automated Improvement Mechanism (AIM) 2 = Qualified Contingent Cross (QCC) 3 = Solicitation Cross (SAM) 4 = Position Compression Cross (PCC) (C1 Only)
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     * @throws IllegalStateException when {@link #hasCrossType()} says it is not on the wire
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Corresponds to CrossType (549) in Cboe FIX. Type of auction order being submitted. This indicates the type of auction that will be initiated upon order entry. 1 = Automated Improvement Mechanism (AIM) 2 = Qualified Contingent Cross (QCC) 3 = Solicitation Cross (SAM) 4 = Position Compression Cross (PCC) (C1 Only)
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCrossType()} says it is not on the wire
     */
    public char crossTypeRaw() {
        if (!hasCrossType()) {
            throw new IllegalStateException("Cross Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCrossType()) & 0xFF);
    }

    private int offsetOfCrossType() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossPrioritization()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossPrioritization() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderExecutionReturnBitfield9() && orderExecutionReturnBitfield9OrderExecutionReturnBitfield9CrossPrioritization());
    }

    /**
     * Corresponds to CrossPrioritization (550) in Cboe FIX. Indicates which side of the cross order will be prioritized for execution. This identifies the Agency side. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #crossPrioritizationRaw()}
     * @throws IllegalStateException when {@link #hasCrossPrioritization()} says it is not on the wire
     */
    public CrossPrioritization crossPrioritization() {
        return CrossPrioritization.get(crossPrioritizationRaw());
    }

    /**
     * Corresponds to CrossPrioritization (550) in Cboe FIX. Indicates which side of the cross order will be prioritized for execution. This identifies the Agency side. 1 = Buy 2 = Sell
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCrossPrioritization()} says it is not on the wire
     */
    public char crossPrioritizationRaw() {
        if (!hasCrossPrioritization()) {
            throw new IllegalStateException("Cross Prioritization is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCrossPrioritization()) & 0xFF);
    }

    private int offsetOfCrossPrioritization() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderExecutionReturnBitfield10() && orderExecutionReturnBitfield10OrderExecutionReturnBitfield10CrossId());
    }

    /**
     * Corresponds to CrossID (548) in Cboe FIX. Day-unique identifier for the cross order chosen by the client. Characters in the ASCII range 33- 126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol and double quotes.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCrossId()} says it is not on the wire
     */
    public TextView crossId() {
        if (!hasCrossId()) {
            throw new IllegalStateException("Cross Id is not on the wire");
        }
        return crossIdView.wrap(buffer, offset + offsetOfCrossId());
    }

    private int offsetOfCrossId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0);
    }

    /**
     * Gets whether {@link #allocQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAllocQty() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderExecutionReturnBitfield10() && orderExecutionReturnBitfield10OrderExecutionReturnBitfield10AllocQty());
    }

    /**
     * Alloc Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasAllocQty()} says it is not on the wire
     */
    public long allocQty() {
        if (!hasAllocQty()) {
            throw new IllegalStateException("Alloc Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfAllocQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfAllocQty() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #giveUpFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasGiveUpFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderExecutionReturnBitfield10() && orderExecutionReturnBitfield10OrderExecutionReturnBitfield10GiveUpFirmId());
    }

    /**
     * Give Up Firm Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasGiveUpFirmId()} says it is not on the wire
     */
    public TextView giveUpFirmId() {
        if (!hasGiveUpFirmId()) {
            throw new IllegalStateException("Give Up Firm Id is not on the wire");
        }
        return giveUpFirmIdView.wrap(buffer, offset + offsetOfGiveUpFirmId());
    }

    /**
     * Give Up Firm Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasGiveUpFirmId()} says it is not on the wire
     */
    public long giveUpFirmIdRaw() {
        if (!hasGiveUpFirmId()) {
            throw new IllegalStateException("Give Up Firm Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfGiveUpFirmId()) & 0xFFFFFFFFL);
    }

    private int offsetOfGiveUpFirmId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderExecutionReturnBitfield10() && orderExecutionReturnBitfield10OrderExecutionReturnBitfield10RoutingFirmId());
    }

    /**
     * Routing Firm Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutingFirmId()} says it is not on the wire
     */
    public TextView routingFirmId() {
        if (!hasRoutingFirmId()) {
            throw new IllegalStateException("Routing Firm Id is not on the wire");
        }
        return routingFirmIdView.wrap(buffer, offset + offsetOfRoutingFirmId());
    }

    /**
     * Routing Firm Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutingFirmId()} says it is not on the wire
     */
    public long routingFirmIdRaw() {
        if (!hasRoutingFirmId()) {
            throw new IllegalStateException("Routing Firm Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfRoutingFirmId()) & 0xFFFFFFFFL);
    }

    private int offsetOfRoutingFirmId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossExclusionIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossExclusionIndicator() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderExecutionReturnBitfield10() && orderExecutionReturnBitfield10OrderExecutionReturnBitfield10CrossExclusionIndicator());
    }

    /**
     * Cross Exclusion Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #crossExclusionIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasCrossExclusionIndicator()} says it is not on the wire
     */
    public CrossExclusionIndicator crossExclusionIndicator() {
        return CrossExclusionIndicator.get(crossExclusionIndicatorRaw());
    }

    /**
     * Cross Exclusion Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCrossExclusionIndicator()} says it is not on the wire
     */
    public char crossExclusionIndicatorRaw() {
        if (!hasCrossExclusionIndicator()) {
            throw new IllegalStateException("Cross Exclusion Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCrossExclusionIndicator()) & 0xFF);
    }

    private int offsetOfCrossExclusionIndicator() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #tradeDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeDate() {
        return (numberOfReturnBitfields() >= 12L) && (hasOrderExecutionReturnBitfield12() && orderExecutionReturnBitfield12OrderExecutionReturnBitfield12TradeDate());
    }

    /**
     * Trade Date
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasTradeDate()} says it is not on the wire
     */
    public long tradeDate() {
        if (!hasTradeDate()) {
            throw new IllegalStateException("Trade Date is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfTradeDate()) & 0xFFFFFFFFL;
    }

    private int offsetOfTradeDate() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingOptionalData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingOptionalData() {
        return (numberOfReturnBitfields() >= 12L) && (hasOrderExecutionReturnBitfield12() && orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ClearingOptionalData());
    }

    /**
     * Clearing Optional Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingOptionalData()} says it is not on the wire
     */
    public TextView clearingOptionalData() {
        if (!hasClearingOptionalData()) {
            throw new IllegalStateException("Clearing Optional Data is not on the wire");
        }
        return clearingOptionalDataView.wrap(buffer, offset + offsetOfClearingOptionalData());
    }

    private int offsetOfClearingOptionalData() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #cumQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCumQty() {
        return (numberOfReturnBitfields() >= 13L) && (hasOrderExecutionReturnBitfield13() && orderExecutionReturnBitfield13OrderExecutionReturnBitfield13CumQty());
    }

    /**
     * Cum Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCumQty()} says it is not on the wire
     */
    public long cumQty() {
        if (!hasCumQty()) {
            throw new IllegalStateException("Cum Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCumQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfCumQty() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0);
    }

    /**
     * Gets whether {@link #dayOrderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDayOrderQty() {
        return (numberOfReturnBitfields() >= 13L) && (hasOrderExecutionReturnBitfield13() && orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DayOrderQty());
    }

    /**
     * Day Order Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasDayOrderQty()} says it is not on the wire
     */
    public long dayOrderQty() {
        if (!hasDayOrderQty()) {
            throw new IllegalStateException("Day Order Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfDayOrderQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfDayOrderQty() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #dayCumQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDayCumQty() {
        return (numberOfReturnBitfields() >= 13L) && (hasOrderExecutionReturnBitfield13() && orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DayCumQty());
    }

    /**
     * Day Cum Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasDayCumQty()} says it is not on the wire
     */
    public long dayCumQty() {
        if (!hasDayCumQty()) {
            throw new IllegalStateException("Day Cum Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfDayCumQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfDayCumQty() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #avgPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAvgPx() {
        return (numberOfReturnBitfields() >= 13L) && (hasOrderExecutionReturnBitfield13() && orderExecutionReturnBitfield13OrderExecutionReturnBitfield13AvgPx());
    }

    /**
     * Avg Px
     *
     * @return the raw integer, the value times ten to the power of AVG_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasAvgPx()} says it is not on the wire
     */
    public long avgPx() {
        if (!hasAvgPx()) {
            throw new IllegalStateException("Avg Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfAvgPx());
    }

    private int offsetOfAvgPx() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #dayAvgPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDayAvgPx() {
        return (numberOfReturnBitfields() >= 13L) && (hasOrderExecutionReturnBitfield13() && orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DayAvgPx());
    }

    /**
     * Day Avg Px
     *
     * @return the raw integer, the value times ten to the power of DAY_AVG_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasDayAvgPx()} says it is not on the wire
     */
    public long dayAvgPx() {
        if (!hasDayAvgPx()) {
            throw new IllegalStateException("Day Avg Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfDayAvgPx());
    }

    private int offsetOfDayAvgPx() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #multilegReportingType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMultilegReportingType() {
        return (numberOfReturnBitfields() >= 13L) && (hasOrderExecutionReturnBitfield13() && orderExecutionReturnBitfield13OrderExecutionReturnBitfield13MultilegReportingType());
    }

    /**
     * Corresponds to MultilegReportingType (442) in Cboe FIX. Indicates the type of Order Execution message. 1=Single-leg instrument 2=Individual leg of multi-leg instrument
     *
     * @return the value, or null when the protocol declares none for {@link #multilegReportingTypeRaw()}
     * @throws IllegalStateException when {@link #hasMultilegReportingType()} says it is not on the wire
     */
    public MultilegReportingType multilegReportingType() {
        return MultilegReportingType.get(multilegReportingTypeRaw());
    }

    /**
     * Corresponds to MultilegReportingType (442) in Cboe FIX. Indicates the type of Order Execution message. 1=Single-leg instrument 2=Individual leg of multi-leg instrument
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMultilegReportingType()} says it is not on the wire
     */
    public char multilegReportingTypeRaw() {
        if (!hasMultilegReportingType()) {
            throw new IllegalStateException("Multileg Reporting Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfMultilegReportingType()) & 0xFF);
    }

    private int offsetOfMultilegReportingType() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #secondaryExecId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryExecId() {
        return (numberOfReturnBitfields() >= 14L) && (hasOrderExecutionReturnBitfield14() && orderExecutionReturnBitfield14OrderExecutionReturnBitfield14SecondaryExecId());
    }

    /**
     * Secondary Exec Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     * @throws IllegalStateException when {@link #hasSecondaryExecId()} says it is not on the wire
     */
    public long secondaryExecId() {
        if (!hasSecondaryExecId()) {
            throw new IllegalStateException("Secondary Exec Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfSecondaryExecId());
    }

    private int offsetOfSecondaryExecId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #equityPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityPartyId() {
        return (numberOfReturnBitfields() >= 15L) && (hasOrderExecutionReturnBitfield15() && orderExecutionReturnBitfield15OrderExecutionReturnBitfield15EquityPartyId());
    }

    /**
     * Equity Party Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasEquityPartyId()} says it is not on the wire
     */
    public TextView equityPartyId() {
        if (!hasEquityPartyId()) {
            throw new IllegalStateException("Equity Party Id is not on the wire");
        }
        return equityPartyIdView.wrap(buffer, offset + offsetOfEquityPartyId());
    }

    /**
     * Equity Party Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasEquityPartyId()} says it is not on the wire
     */
    public long equityPartyIdRaw() {
        if (!hasEquityPartyId()) {
            throw new IllegalStateException("Equity Party Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfEquityPartyId()) & 0xFFFFFFFFL);
    }

    private int offsetOfEquityPartyId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #clientIdAttr()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientIdAttr() {
        return (numberOfReturnBitfields() >= 15L) && (hasOrderExecutionReturnBitfield15() && orderExecutionReturnBitfield15OrderExecutionReturnBitfield15ClientIdAttr());
    }

    /**
     * Client Id Attr
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClientIdAttr()} says it is not on the wire
     */
    public TextView clientIdAttr() {
        if (!hasClientIdAttr()) {
            throw new IllegalStateException("Client Id Attr is not on the wire");
        }
        return clientIdAttrView.wrap(buffer, offset + offsetOfClientIdAttr());
    }

    /**
     * Client Id Attr
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClientIdAttr()} says it is not on the wire
     */
    public long clientIdAttrRaw() {
        if (!hasClientIdAttr()) {
            throw new IllegalStateException("Client Id Attr is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClientIdAttr()) & 0xFFFFFFFFL);
    }

    private int offsetOfClientIdAttr() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderExecutionReturnBitfield16() && orderExecutionReturnBitfield16OrderExecutionReturnBitfield16FrequentTraderId());
    }

    /**
     * Frequent Trader Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasFrequentTraderId()} says it is not on the wire
     */
    public TextView frequentTraderId() {
        if (!hasFrequentTraderId()) {
            throw new IllegalStateException("Frequent Trader Id is not on the wire");
        }
        return frequentTraderIdView.wrap(buffer, offset + offsetOfFrequentTraderId());
    }

    /**
     * Frequent Trader Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasFrequentTraderId()} says it is not on the wire
     */
    public long frequentTraderIdRaw() {
        if (!hasFrequentTraderId()) {
            throw new IllegalStateException("Frequent Trader Id is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfFrequentTraderId());
    }

    private int offsetOfFrequentTraderId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0);
    }

    /**
     * Gets whether {@link #comboOrder()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComboOrder() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderExecutionReturnBitfield16() && orderExecutionReturnBitfield16OrderExecutionReturnBitfield16ComboOrder());
    }

    /**
     * Combo Order
     *
     * @return the value, or null when the protocol declares none for {@link #comboOrderRaw()}
     * @throws IllegalStateException when {@link #hasComboOrder()} says it is not on the wire
     */
    public ComboOrder comboOrder() {
        return ComboOrder.get(comboOrderRaw());
    }

    /**
     * Combo Order
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasComboOrder()} says it is not on the wire
     */
    public char comboOrderRaw() {
        if (!hasComboOrder()) {
            throw new IllegalStateException("Combo Order is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfComboOrder()) & 0xFF);
    }

    private int offsetOfComboOrder() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    /**
     * Gets whether {@link #compression()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCompression() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderExecutionReturnBitfield16() && orderExecutionReturnBitfield16OrderExecutionReturnBitfield16Compression());
    }

    /**
     * Compression
     *
     * @return the value, or null when the protocol declares none for {@link #compressionRaw()}
     * @throws IllegalStateException when {@link #hasCompression()} says it is not on the wire
     */
    public Compression compression() {
        return Compression.get(compressionRaw());
    }

    /**
     * Compression
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCompression()} says it is not on the wire
     */
    public char compressionRaw() {
        if (!hasCompression()) {
            throw new IllegalStateException("Compression is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCompression()) & 0xFF);
    }

    private int offsetOfCompression() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorDestination() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderExecutionReturnBitfield16() && orderExecutionReturnBitfield16OrderExecutionReturnBitfield16FloorDestination());
    }

    /**
     * Floor Destination
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasFloorDestination()} says it is not on the wire
     */
    public TextView floorDestination() {
        if (!hasFloorDestination()) {
            throw new IllegalStateException("Floor Destination is not on the wire");
        }
        return floorDestinationView.wrap(buffer, offset + offsetOfFloorDestination());
    }

    /**
     * Floor Destination
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasFloorDestination()} says it is not on the wire
     */
    public long floorDestinationRaw() {
        if (!hasFloorDestination()) {
            throw new IllegalStateException("Floor Destination is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfFloorDestination()) & 0xFFFFFFFFL);
    }

    private int offsetOfFloorDestination() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorRoutingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorRoutingInst() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderExecutionReturnBitfield16() && orderExecutionReturnBitfield16OrderExecutionReturnBitfield16FloorRoutingInst());
    }

    /**
     * Floor Routing Inst
     *
     * @return the value, or null when the protocol declares none for {@link #floorRoutingInstRaw()}
     * @throws IllegalStateException when {@link #hasFloorRoutingInst()} says it is not on the wire
     */
    public FloorRoutingInst floorRoutingInst() {
        return FloorRoutingInst.get(floorRoutingInstRaw());
    }

    /**
     * Floor Routing Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasFloorRoutingInst()} says it is not on the wire
     */
    public char floorRoutingInstRaw() {
        if (!hasFloorRoutingInst()) {
            throw new IllegalStateException("Floor Routing Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfFloorRoutingInst()) & 0xFF);
    }

    private int offsetOfFloorRoutingInst() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0);
    }

    /**
     * Gets whether {@link #multiClassSprd()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMultiClassSprd() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderExecutionReturnBitfield16() && orderExecutionReturnBitfield16OrderExecutionReturnBitfield16MultiClassSprd());
    }

    /**
     * Multi Class Sprd
     *
     * @return the value, or null when the protocol declares none for {@link #multiClassSprdRaw()}
     * @throws IllegalStateException when {@link #hasMultiClassSprd()} says it is not on the wire
     */
    public MultiClassSprd multiClassSprd() {
        return MultiClassSprd.get(multiClassSprdRaw());
    }

    /**
     * Multi Class Sprd
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMultiClassSprd()} says it is not on the wire
     */
    public char multiClassSprdRaw() {
        if (!hasMultiClassSprd()) {
            throw new IllegalStateException("Multi Class Sprd is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfMultiClassSprd()) & 0xFF);
    }

    private int offsetOfMultiClassSprd() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderOrigin()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigin() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderExecutionReturnBitfield16() && orderExecutionReturnBitfield16OrderExecutionReturnBitfield16OrderOrigin());
    }

    /**
     * Order Origin
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasOrderOrigin()} says it is not on the wire
     */
    public TextView orderOrigin() {
        if (!hasOrderOrigin()) {
            throw new IllegalStateException("Order Origin is not on the wire");
        }
        return orderOriginView.wrap(buffer, offset + offsetOfOrderOrigin());
    }

    /**
     * Order Origin
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasOrderOrigin()} says it is not on the wire
     */
    public long orderOriginRaw() {
        if (!hasOrderOrigin()) {
            throw new IllegalStateException("Order Origin is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfOrderOrigin());
    }

    private int offsetOfOrderOrigin() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceType() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderExecutionReturnBitfield17() && orderExecutionReturnBitfield17OrderExecutionReturnBitfield17PriceType());
    }

    /**
     * Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     * @throws IllegalStateException when {@link #hasPriceType()} says it is not on the wire
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Price Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasPriceType()} says it is not on the wire
     */
    public char priceTypeRaw() {
        if (!hasPriceType()) {
            throw new IllegalStateException("Price Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfPriceType()) & 0xFF);
    }

    private int offsetOfPriceType() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0);
    }

    /**
     * Gets whether {@link #strategyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrategyId() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderExecutionReturnBitfield17() && orderExecutionReturnBitfield17OrderExecutionReturnBitfield17StrategyId());
    }

    /**
     * Strategy Id
     *
     * @return the value, or null when the protocol declares none for {@link #strategyIdRaw()}
     * @throws IllegalStateException when {@link #hasStrategyId()} says it is not on the wire
     */
    public StrategyId strategyId() {
        return StrategyId.get(strategyIdRaw());
    }

    /**
     * Strategy Id
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasStrategyId()} says it is not on the wire
     */
    public char strategyIdRaw() {
        if (!hasStrategyId()) {
            throw new IllegalStateException("Strategy Id is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfStrategyId()) & 0xFF);
    }

    private int offsetOfStrategyId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeThroughAlertType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeThroughAlertType() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderExecutionReturnBitfield17() && orderExecutionReturnBitfield17OrderExecutionReturnBitfield17TradeThroughAlertType());
    }

    /**
     * Trade Through Alert Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThroughAlertTypeRaw()}
     * @throws IllegalStateException when {@link #hasTradeThroughAlertType()} says it is not on the wire
     */
    public TradeThroughAlertType tradeThroughAlertType() {
        return TradeThroughAlertType.get(tradeThroughAlertTypeRaw());
    }

    /**
     * Trade Through Alert Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTradeThroughAlertType()} says it is not on the wire
     */
    public char tradeThroughAlertTypeRaw() {
        if (!hasTradeThroughAlertType()) {
            throw new IllegalStateException("Trade Through Alert Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfTradeThroughAlertType()) & 0xFF);
    }

    private int offsetOfTradeThroughAlertType() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0);
    }

    /**
     * Gets whether {@link #senderLocationId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSenderLocationId() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderExecutionReturnBitfield17() && orderExecutionReturnBitfield17OrderExecutionReturnBitfield17SenderLocationId());
    }

    /**
     * Sender Location Id
     *
     * @return the value, or null when the protocol declares none for {@link #senderLocationIdRaw()}
     * @throws IllegalStateException when {@link #hasSenderLocationId()} says it is not on the wire
     */
    public SenderLocationId senderLocationId() {
        return SenderLocationId.get(senderLocationIdRaw());
    }

    /**
     * Sender Location Id
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSenderLocationId()} says it is not on the wire
     */
    public char senderLocationIdRaw() {
        if (!hasSenderLocationId()) {
            throw new IllegalStateException("Sender Location Id is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSenderLocationId()) & 0xFF);
    }

    private int offsetOfSenderLocationId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasTradeThroughAlertType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execLegCfiCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecLegCfiCode() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderExecutionReturnBitfield17() && orderExecutionReturnBitfield17OrderExecutionReturnBitfield17ExecLegCfiCode());
    }

    /**
     * Exec Leg Cfi Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasExecLegCfiCode()} says it is not on the wire
     */
    public TextView execLegCfiCode() {
        if (!hasExecLegCfiCode()) {
            throw new IllegalStateException("Exec Leg Cfi Code is not on the wire");
        }
        return execLegCfiCodeView.wrap(buffer, offset + offsetOfExecLegCfiCode());
    }

    /**
     * Exec Leg Cfi Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasExecLegCfiCode()} says it is not on the wire
     */
    public long execLegCfiCodeRaw() {
        if (!hasExecLegCfiCode()) {
            throw new IllegalStateException("Exec Leg Cfi Code is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfExecLegCfiCode());
    }

    private int offsetOfExecLegCfiCode() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasTradeThroughAlertType() ? 1 : 0) + (hasSenderLocationId() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossInitiator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossInitiator() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderExecutionReturnBitfield18() && orderExecutionReturnBitfield18OrderExecutionReturnBitfield18CrossInitiator());
    }

    /**
     * Cross Initiator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCrossInitiator()} says it is not on the wire
     */
    public TextView crossInitiator() {
        if (!hasCrossInitiator()) {
            throw new IllegalStateException("Cross Initiator is not on the wire");
        }
        return crossInitiatorView.wrap(buffer, offset + offsetOfCrossInitiator());
    }

    /**
     * Cross Initiator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCrossInitiator()} says it is not on the wire
     */
    public long crossInitiatorRaw() {
        if (!hasCrossInitiator()) {
            throw new IllegalStateException("Cross Initiator is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfCrossInitiator()) & 0xFFFFFFFFL);
    }

    private int offsetOfCrossInitiator() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasTradeThroughAlertType() ? 1 : 0) + (hasSenderLocationId() ? 1 : 0) + (hasExecLegCfiCode() ? 6 : 0);
    }

    /**
     * Gets whether {@link #held()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasHeld() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderExecutionReturnBitfield18() && orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Held());
    }

    /**
     * Held
     *
     * @return the value, or null when the protocol declares none for {@link #heldRaw()}
     * @throws IllegalStateException when {@link #hasHeld()} says it is not on the wire
     */
    public Held held() {
        return Held.get(heldRaw());
    }

    /**
     * Held
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasHeld()} says it is not on the wire
     */
    public char heldRaw() {
        if (!hasHeld()) {
            throw new IllegalStateException("Held is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfHeld()) & 0xFF);
    }

    private int offsetOfHeld() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasTradeThroughAlertType() ? 1 : 0) + (hasSenderLocationId() ? 1 : 0) + (hasExecLegCfiCode() ? 6 : 0) + (hasCrossInitiator() ? 4 : 0);
    }

    /**
     * Gets whether {@link #floorTradeTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorTradeTime() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderExecutionReturnBitfield19() && orderExecutionReturnBitfield19OrderExecutionReturnBitfield19FloorTradeTime());
    }

    /**
     * Trade time
     *
     * @return nanoseconds since the Unix epoch
     * @throws IllegalStateException when {@link #hasFloorTradeTime()} says it is not on the wire
     */
    public long floorTradeTime() {
        if (!hasFloorTradeTime()) {
            throw new IllegalStateException("Floor Trade Time is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfFloorTradeTime());
    }

    private int offsetOfFloorTradeTime() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasTradeThroughAlertType() ? 1 : 0) + (hasSenderLocationId() ? 1 : 0) + (hasExecLegCfiCode() ? 6 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasHeld() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOnBehalfOfId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOnBehalfOfId() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderExecutionReturnBitfield19() && orderExecutionReturnBitfield19OrderExecutionReturnBitfield19CrossOnBehalfOfId());
    }

    /**
     * Cross On Behalf Of Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCrossOnBehalfOfId()} says it is not on the wire
     */
    public TextView crossOnBehalfOfId() {
        if (!hasCrossOnBehalfOfId()) {
            throw new IllegalStateException("Cross On Behalf Of Id is not on the wire");
        }
        return crossOnBehalfOfIdView.wrap(buffer, offset + offsetOfCrossOnBehalfOfId());
    }

    /**
     * Cross On Behalf Of Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCrossOnBehalfOfId()} says it is not on the wire
     */
    public long crossOnBehalfOfIdRaw() {
        if (!hasCrossOnBehalfOfId()) {
            throw new IllegalStateException("Cross On Behalf Of Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfCrossOnBehalfOfId()) & 0xFFFFFFFFL);
    }

    private int offsetOfCrossOnBehalfOfId() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasTradeThroughAlertType() ? 1 : 0) + (hasSenderLocationId() ? 1 : 0) + (hasExecLegCfiCode() ? 6 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasHeld() ? 1 : 0) + (hasFloorTradeTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #stopPxType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPxType() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderExecutionReturnBitfield19() && orderExecutionReturnBitfield19OrderExecutionReturnBitfield19StopPxType());
    }

    /**
     * Stop Px Type
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasStopPxType()} says it is not on the wire
     */
    public char stopPxType() {
        if (!hasStopPxType()) {
            throw new IllegalStateException("Stop Px Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfStopPxType()) & 0xFF);
    }

    private int offsetOfStopPxType() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasContraTrader() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasTradeThroughAlertType() ? 1 : 0) + (hasSenderLocationId() ? 1 : 0) + (hasExecLegCfiCode() ? 6 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasHeld() ? 1 : 0) + (hasFloorTradeTime() ? 8 : 0) + (hasCrossOnBehalfOfId() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", lastShares=").append(lastShares());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", leavesQty=").append(leavesQty());
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        SubLiquidityIndicator subLiquidityIndicator = subLiquidityIndicator();
        if (subLiquidityIndicator == null) {
            builder.append(", subLiquidityIndicator=").append(subLiquidityIndicatorRaw());
        }
        else {
            builder.append(", subLiquidityIndicator=").append(subLiquidityIndicator.name());
        }
        builder.append(", contraBroker=").append(contraBroker());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasOrderExecutionReturnBitfield1()) {
            builder.append(", orderExecutionReturnBitfield1=").append(orderExecutionReturnBitfield1());
        }
        if (hasOrderExecutionReturnBitfield2()) {
            builder.append(", orderExecutionReturnBitfield2=").append(orderExecutionReturnBitfield2());
        }
        if (hasOrderExecutionReturnBitfield3()) {
            builder.append(", orderExecutionReturnBitfield3=").append(orderExecutionReturnBitfield3());
        }
        if (hasOrderExecutionReturnBitfield4()) {
            builder.append(", orderExecutionReturnBitfield4=").append(orderExecutionReturnBitfield4());
        }
        if (hasOrderExecutionReturnBitfield5()) {
            builder.append(", orderExecutionReturnBitfield5=").append(orderExecutionReturnBitfield5());
        }
        if (hasOrderExecutionReturnBitfield6()) {
            builder.append(", orderExecutionReturnBitfield6=").append(orderExecutionReturnBitfield6());
        }
        if (hasOrderExecutionReturnBitfield7()) {
            builder.append(", orderExecutionReturnBitfield7=").append(orderExecutionReturnBitfield7());
        }
        if (hasOrderExecutionReturnBitfield8()) {
            builder.append(", orderExecutionReturnBitfield8=").append(orderExecutionReturnBitfield8());
        }
        if (hasOrderExecutionReturnBitfield9()) {
            builder.append(", orderExecutionReturnBitfield9=").append(orderExecutionReturnBitfield9());
        }
        if (hasOrderExecutionReturnBitfield10()) {
            builder.append(", orderExecutionReturnBitfield10=").append(orderExecutionReturnBitfield10());
        }
        if (hasOrderExecutionReturnBitfield11()) {
            builder.append(", orderExecutionReturnBitfield11=").append(orderExecutionReturnBitfield11());
        }
        if (hasOrderExecutionReturnBitfield12()) {
            builder.append(", orderExecutionReturnBitfield12=").append(orderExecutionReturnBitfield12());
        }
        if (hasOrderExecutionReturnBitfield13()) {
            builder.append(", orderExecutionReturnBitfield13=").append(orderExecutionReturnBitfield13());
        }
        if (hasOrderExecutionReturnBitfield14()) {
            builder.append(", orderExecutionReturnBitfield14=").append(orderExecutionReturnBitfield14());
        }
        if (hasOrderExecutionReturnBitfield15()) {
            builder.append(", orderExecutionReturnBitfield15=").append(orderExecutionReturnBitfield15());
        }
        if (hasOrderExecutionReturnBitfield16()) {
            builder.append(", orderExecutionReturnBitfield16=").append(orderExecutionReturnBitfield16());
        }
        if (hasOrderExecutionReturnBitfield17()) {
            builder.append(", orderExecutionReturnBitfield17=").append(orderExecutionReturnBitfield17());
        }
        if (hasOrderExecutionReturnBitfield18()) {
            builder.append(", orderExecutionReturnBitfield18=").append(orderExecutionReturnBitfield18());
        }
        if (hasOrderExecutionReturnBitfield19()) {
            builder.append(", orderExecutionReturnBitfield19=").append(orderExecutionReturnBitfield19());
        }
        if (hasOrderExecutionReturnBitfield20()) {
            builder.append(", orderExecutionReturnBitfield20=").append(orderExecutionReturnBitfield20());
        }
        if (hasOrderExecutionReturnBitfield21()) {
            builder.append(", orderExecutionReturnBitfield21=").append(orderExecutionReturnBitfield21());
        }
        if (hasSide()) {
            Side side = side();
            if (side == null) {
                builder.append(", side=").append(sideRaw());
            }
            else {
                builder.append(", side=").append(side.name());
            }
        }
        if (hasPriceLong()) {
            builder.append(", priceLong=").append(priceLong());
        }
        if (hasExecInst()) {
            ExecInst execInst = execInst();
            if (execInst == null) {
                builder.append(", execInst=").append(execInstRaw());
            }
            else {
                builder.append(", execInst=").append(execInst.name());
            }
        }
        if (hasOrdType()) {
            OrdType ordType = ordType();
            if (ordType == null) {
                builder.append(", ordType=").append(ordTypeRaw());
            }
            else {
                builder.append(", ordType=").append(ordType.name());
            }
        }
        if (hasTimeInForce()) {
            TimeInForce timeInForce = timeInForce();
            if (timeInForce == null) {
                builder.append(", timeInForce=").append(timeInForceRaw());
            }
            else {
                builder.append(", timeInForce=").append(timeInForce.name());
            }
        }
        if (hasMinQty()) {
            builder.append(", minQty=").append(minQty());
        }
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
        }
        if (hasCapacity()) {
            Capacity capacity = capacity();
            if (capacity == null) {
                builder.append(", capacity=").append(capacityRaw());
            }
            else {
                builder.append(", capacity=").append(capacity.name());
            }
        }
        if (hasContraTrader()) {
            builder.append(", contraTrader=").append(contraTrader());
        }
        if (hasAccount()) {
            builder.append(", account=").append(account());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        if (hasClearingAccount()) {
            builder.append(", clearingAccount=").append(clearingAccount());
        }
        if (hasDisplayIndicator()) {
            DisplayIndicator displayIndicator = displayIndicator();
            if (displayIndicator == null) {
                builder.append(", displayIndicator=").append(displayIndicatorRaw());
            }
            else {
                builder.append(", displayIndicator=").append(displayIndicator.name());
            }
        }
        if (hasMaxFloor()) {
            builder.append(", maxFloor=").append(maxFloor());
        }
        if (hasOrderQtyLong()) {
            builder.append(", orderQtyLong=").append(orderQtyLong());
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
        }
        if (hasMaturityDate()) {
            builder.append(", maturityDate=").append(maturityDate());
        }
        if (hasStrikePrice()) {
            builder.append(", strikePrice=").append(strikePrice());
        }
        if (hasPutOrCall()) {
            PutOrCall putOrCall = putOrCall();
            if (putOrCall == null) {
                builder.append(", putOrCall=").append(putOrCallRaw());
            }
            else {
                builder.append(", putOrCall=").append(putOrCall.name());
            }
        }
        if (hasOpenClose()) {
            OpenClose openClose = openClose();
            if (openClose == null) {
                builder.append(", openClose=").append(openCloseRaw());
            }
            else {
                builder.append(", openClose=").append(openClose.name());
            }
        }
        if (hasCorrectedSize()) {
            builder.append(", correctedSize=").append(correctedSize());
        }
        if (hasContraCapacity()) {
            builder.append(", contraCapacity=").append(contraCapacity());
        }
        if (hasAttributedQuote()) {
            AttributedQuote attributedQuote = attributedQuote();
            if (attributedQuote == null) {
                builder.append(", attributedQuote=").append(attributedQuoteRaw());
            }
            else {
                builder.append(", attributedQuote=").append(attributedQuote.name());
            }
        }
        if (hasFeeCode()) {
            builder.append(", feeCode=").append(feeCode());
        }
        if (hasEchoText()) {
            builder.append(", echoText=").append(echoText());
        }
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasRoutingInst()) {
            builder.append(", routingInst=").append(routingInst());
        }
        if (hasRoutStrategy()) {
            builder.append(", routStrategy=").append(routStrategy());
        }
        if (hasRouteDeliveryMethod()) {
            builder.append(", routeDeliveryMethod=").append(routeDeliveryMethod());
        }
        if (hasExDestination()) {
            ExDestination exDestination = exDestination();
            if (exDestination == null) {
                builder.append(", exDestination=").append(exDestinationRaw());
            }
            else {
                builder.append(", exDestination=").append(exDestination.name());
            }
        }
        if (hasMarketingFeeCode()) {
            builder.append(", marketingFeeCode=").append(marketingFeeCode());
        }
        if (hasTargetPartyId()) {
            builder.append(", targetPartyId=").append(targetPartyId());
        }
        if (hasAuctionId()) {
            builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        }
        if (hasCmtaNumber()) {
            builder.append(", cmtaNumber=").append(cmtaNumber());
        }
        if (hasCrossType()) {
            CrossType crossType = crossType();
            if (crossType == null) {
                builder.append(", crossType=").append(crossTypeRaw());
            }
            else {
                builder.append(", crossType=").append(crossType.name());
            }
        }
        if (hasCrossPrioritization()) {
            CrossPrioritization crossPrioritization = crossPrioritization();
            if (crossPrioritization == null) {
                builder.append(", crossPrioritization=").append(crossPrioritizationRaw());
            }
            else {
                builder.append(", crossPrioritization=").append(crossPrioritization.name());
            }
        }
        if (hasCrossId()) {
            builder.append(", crossId=").append(crossId());
        }
        if (hasAllocQty()) {
            builder.append(", allocQty=").append(allocQty());
        }
        if (hasGiveUpFirmId()) {
            builder.append(", giveUpFirmId=").append(giveUpFirmId());
        }
        if (hasRoutingFirmId()) {
            builder.append(", routingFirmId=").append(routingFirmId());
        }
        if (hasCrossExclusionIndicator()) {
            CrossExclusionIndicator crossExclusionIndicator = crossExclusionIndicator();
            if (crossExclusionIndicator == null) {
                builder.append(", crossExclusionIndicator=").append(crossExclusionIndicatorRaw());
            }
            else {
                builder.append(", crossExclusionIndicator=").append(crossExclusionIndicator.name());
            }
        }
        if (hasTradeDate()) {
            builder.append(", tradeDate=").append(tradeDate());
        }
        if (hasClearingOptionalData()) {
            builder.append(", clearingOptionalData=").append(clearingOptionalData());
        }
        if (hasCumQty()) {
            builder.append(", cumQty=").append(cumQty());
        }
        if (hasDayOrderQty()) {
            builder.append(", dayOrderQty=").append(dayOrderQty());
        }
        if (hasDayCumQty()) {
            builder.append(", dayCumQty=").append(dayCumQty());
        }
        if (hasAvgPx()) {
            builder.append(", avgPx=").append(avgPx());
        }
        if (hasDayAvgPx()) {
            builder.append(", dayAvgPx=").append(dayAvgPx());
        }
        if (hasMultilegReportingType()) {
            MultilegReportingType multilegReportingType = multilegReportingType();
            if (multilegReportingType == null) {
                builder.append(", multilegReportingType=").append(multilegReportingTypeRaw());
            }
            else {
                builder.append(", multilegReportingType=").append(multilegReportingType.name());
            }
        }
        if (hasSecondaryExecId()) {
            builder.append(", secondaryExecId=").append(Long.toUnsignedString(secondaryExecId()));
        }
        if (hasEquityPartyId()) {
            builder.append(", equityPartyId=").append(equityPartyId());
        }
        if (hasClientIdAttr()) {
            builder.append(", clientIdAttr=").append(clientIdAttr());
        }
        if (hasFrequentTraderId()) {
            builder.append(", frequentTraderId=").append(frequentTraderId());
        }
        if (hasComboOrder()) {
            ComboOrder comboOrder = comboOrder();
            if (comboOrder == null) {
                builder.append(", comboOrder=").append(comboOrderRaw());
            }
            else {
                builder.append(", comboOrder=").append(comboOrder.name());
            }
        }
        if (hasCompression()) {
            Compression compression = compression();
            if (compression == null) {
                builder.append(", compression=").append(compressionRaw());
            }
            else {
                builder.append(", compression=").append(compression.name());
            }
        }
        if (hasFloorDestination()) {
            builder.append(", floorDestination=").append(floorDestination());
        }
        if (hasFloorRoutingInst()) {
            FloorRoutingInst floorRoutingInst = floorRoutingInst();
            if (floorRoutingInst == null) {
                builder.append(", floorRoutingInst=").append(floorRoutingInstRaw());
            }
            else {
                builder.append(", floorRoutingInst=").append(floorRoutingInst.name());
            }
        }
        if (hasMultiClassSprd()) {
            MultiClassSprd multiClassSprd = multiClassSprd();
            if (multiClassSprd == null) {
                builder.append(", multiClassSprd=").append(multiClassSprdRaw());
            }
            else {
                builder.append(", multiClassSprd=").append(multiClassSprd.name());
            }
        }
        if (hasOrderOrigin()) {
            builder.append(", orderOrigin=").append(orderOrigin());
        }
        if (hasPriceType()) {
            PriceType priceType = priceType();
            if (priceType == null) {
                builder.append(", priceType=").append(priceTypeRaw());
            }
            else {
                builder.append(", priceType=").append(priceType.name());
            }
        }
        if (hasStrategyId()) {
            StrategyId strategyId = strategyId();
            if (strategyId == null) {
                builder.append(", strategyId=").append(strategyIdRaw());
            }
            else {
                builder.append(", strategyId=").append(strategyId.name());
            }
        }
        if (hasTradeThroughAlertType()) {
            TradeThroughAlertType tradeThroughAlertType = tradeThroughAlertType();
            if (tradeThroughAlertType == null) {
                builder.append(", tradeThroughAlertType=").append(tradeThroughAlertTypeRaw());
            }
            else {
                builder.append(", tradeThroughAlertType=").append(tradeThroughAlertType.name());
            }
        }
        if (hasSenderLocationId()) {
            SenderLocationId senderLocationId = senderLocationId();
            if (senderLocationId == null) {
                builder.append(", senderLocationId=").append(senderLocationIdRaw());
            }
            else {
                builder.append(", senderLocationId=").append(senderLocationId.name());
            }
        }
        if (hasExecLegCfiCode()) {
            builder.append(", execLegCfiCode=").append(execLegCfiCode());
        }
        if (hasCrossInitiator()) {
            builder.append(", crossInitiator=").append(crossInitiator());
        }
        if (hasHeld()) {
            Held held = held();
            if (held == null) {
                builder.append(", held=").append(heldRaw());
            }
            else {
                builder.append(", held=").append(held.name());
            }
        }
        if (hasFloorTradeTime()) {
            builder.append(", floorTradeTime=").append(floorTradeTime());
        }
        if (hasCrossOnBehalfOfId()) {
            builder.append(", crossOnBehalfOfId=").append(crossOnBehalfOfId());
        }
        if (hasStopPxType()) {
            builder.append(", stopPxType=").append(stopPxType());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
