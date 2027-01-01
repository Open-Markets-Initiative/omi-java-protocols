package omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.messages.application;

import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums.Ccp;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums.Side;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums.WaiverType;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.Codec;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.Flyweight;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.TextView;

/**
 * Represents the OrderExecutionEuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Sent when an order is partially or fully executed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutionEuEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execution Eu Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 101;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 10;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 18;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 26;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 34;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 38;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 42;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 62;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 70;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 74;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 82;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 86;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 87;

    /**
     * Where {@link #subLiquidityIndicator()} starts, from the message's start.
     */
    public static final int SUB_LIQUIDITY_INDICATOR_OFFSET = 88;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 89;

    /**
     * Where {@link #lastMkt()} starts, from the message's start.
     */
    public static final int LAST_MKT_OFFSET = 93;

    /**
     * Where {@link #feeCode()} starts, from the message's start.
     */
    public static final int FEE_CODE_OFFSET = 97;

    /**
     * Where {@link #ccp()} starts, from the message's start.
     */
    public static final int CCP_OFFSET = 99;

    /**
     * Where {@link #waiverType()} starts, from the message's start.
     */
    public static final int WAIVER_TYPE_OFFSET = 100;

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView contraBrokerView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView lastMktView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionEuEquitiesV() {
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
     * Total number of messages received by the order handler which have not yet been acknowledged by the matching engine
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The time the event occurred in the Cboe matching engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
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
     * Alternative OrderID present on Cboe market data feeds, or OrderID of the contra side of a prevented match
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
    }

    /**
     * Execution ID, unique across all matching units on a given day
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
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
     * Supplemental identifier, recorded and made available in execution reports
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Supplemental identifier, recorded and made available in execution reports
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
     * Day-unique ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Uniform symbology identifier for the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Uniform symbology identifier for the instrument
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
     * Executed share quantity
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of this fill
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Quantity still open for further execution; if zero, the order is complete
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * Whether the trade added or removed liquidity, or was routed to another market
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Whether the trade added or removed liquidity, or was routed to another market
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Additional information about an execution or an order acknowledgement; the meaning depends on the message and on BaseLiquidityIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #subLiquidityIndicatorRaw()}
     */
    public SubLiquidityIndicator subLiquidityIndicator() {
        return SubLiquidityIndicator.get(subLiquidityIndicatorRaw());
    }

    /**
     * Additional information about an execution or an order acknowledgement; the meaning depends on the message and on BaseLiquidityIndicator
     *
     * @return the value as it was sent
     */
    public char subLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + SUB_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Market of execution, by its ISO Market Identification Code (MIC)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraBroker() {
        return contraBrokerView.wrap(buffer, offset + CONTRA_BROKER_OFFSET);
    }

    /**
     * Market of execution, by its ISO Market Identification Code (MIC)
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
     * Segment MIC of this fill
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lastMkt() {
        return lastMktView.wrap(buffer, offset + LAST_MKT_OFFSET);
    }

    /**
     * Segment MIC of this fill
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long lastMktRaw() {
        return (Codec.getIntBE(buffer, offset + LAST_MKT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Fee associated with an execution
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feeCode() {
        return feeCodeView.wrap(buffer, offset + FEE_CODE_OFFSET);
    }

    /**
     * Fee associated with an execution
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long feeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + FEE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * The CCP handling the trade
     *
     * @return the value, or null when the protocol declares none for {@link #ccpRaw()}
     */
    public Ccp ccp() {
        return Ccp.get(ccpRaw());
    }

    /**
     * The CCP handling the trade
     *
     * @return the value as it was sent
     */
    public char ccpRaw() {
        return (char) (buffer.getByte(offset + CCP_OFFSET) & 0xFF);
    }

    /**
     * The pre-trade transparency waiver the execution was made under
     *
     * @return the value, or null when the protocol declares none for {@link #waiverTypeRaw()}
     */
    public WaiverType waiverType() {
        return WaiverType.get(waiverTypeRaw());
    }

    /**
     * The pre-trade transparency waiver the execution was made under
     *
     * @return the value as it was sent
     */
    public char waiverTypeRaw() {
        return (char) (buffer.getByte(offset + WAIVER_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", symbol=").append(symbol());
        builder.append(", lastShares=").append(lastShares());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", leavesQty=").append(leavesQty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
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
        builder.append(", lastMkt=").append(lastMkt());
        builder.append(", feeCode=").append(feeCode());
        Ccp ccp = ccp();
        if (ccp == null) {
            builder.append(", ccp=").append(ccpRaw());
        }
        else {
            builder.append(", ccp=").append(ccp.name());
        }
        WaiverType waiverType = waiverType();
        if (waiverType == null) {
            builder.append(", waiverType=").append(waiverTypeRaw());
        }
        else {
            builder.append(", waiverType=").append(waiverType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
