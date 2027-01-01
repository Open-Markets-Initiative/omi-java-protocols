package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.messages.application;

import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums.CtiCode;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums.LastPriceRestatement;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums.TradeStatus;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Codec;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Flyweight;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Message;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.types.TextView;

/**
 * Represents the SimpleExecutionNotification message from the ExpressInterface protocol.
 *
 * <p>
 * used to notify the firms of their Simple order executions, trade corrections and cancellations
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleExecutionNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Execution Notification";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 159;

    /**
     * Where {@link #matchingEngineTime()} starts, from the message's start.
     */
    public static final int MATCHING_ENGINE_TIME_OFFSET = 0;

    /**
     * Where {@link #mpId()} starts, from the message's start.
     */
    public static final int MP_ID_OFFSET = 8;

    /**
     * Where {@link #operatorId()} starts, from the message's start.
     */
    public static final int OPERATOR_ID_OFFSET = 13;

    /**
     * Where {@link #operatorLocation()} starts, from the message's start.
     */
    public static final int OPERATOR_LOCATION_OFFSET = 31;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 37;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 41;

    /**
     * Where {@link #simpleTradeId()} starts, from the message's start.
     */
    public static final int SIMPLE_TRADE_ID_OFFSET = 61;

    /**
     * Where {@link #complexTradeId()} starts, from the message's start.
     */
    public static final int COMPLEX_TRADE_ID_OFFSET = 69;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 77;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 85;

    /**
     * Where {@link #correctionNumber()} starts, from the message's start.
     */
    public static final int CORRECTION_NUMBER_OFFSET = 87;

    /**
     * Where {@link #tradeStatus()} starts, from the message's start.
     */
    public static final int TRADE_STATUS_OFFSET = 88;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 89;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 9;

    /**
     * Where {@link #lastSize()} starts, from the message's start.
     */
    public static final int LAST_SIZE_OFFSET = 97;

    /**
     * Where {@link #executionOrderInstructions()} starts, from the message's start.
     */
    public static final int EXECUTION_ORDER_INSTRUCTIONS_OFFSET = 101;

    /**
     * Where {@link #ctiCode()} starts, from the message's start.
     */
    public static final int CTI_CODE_OFFSET = 103;

    /**
     * Where {@link #textMemo()} starts, from the message's start.
     */
    public static final int TEXT_MEMO_OFFSET = 104;

    /**
     * Where {@link #liquidityIndicator()} starts, from the message's start.
     */
    public static final int LIQUIDITY_INDICATOR_OFFSET = 124;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 127;

    /**
     * Where {@link #lastPriceRestatement()} starts, from the message's start.
     */
    public static final int LAST_PRICE_RESTATEMENT_OFFSET = 135;

    private final TextView mpIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView operatorIdView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView operatorLocationView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textMemoView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView liquidityIndicatorView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleExecutionNotification() {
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
     * Time at which this message was generated by the Matching Engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long matchingEngineTime() {
        return Codec.getLongLE(buffer, offset + MATCHING_ENGINE_TIME_OFFSET);
    }

    /**
     * Five character MPID of the Firm whose order is sent
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpId() {
        return mpIdView.wrap(buffer, offset + MP_ID_OFFSET);
    }

    /**
     * Five character MPID of the Firm whose order is sent
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MP_ID_OFFSET);
    }

    /**
     * This must contain a 2 to 18 character Operator.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView operatorId() {
        return operatorIdView.wrap(buffer, offset + OPERATOR_ID_OFFSET);
    }

    /**
     * The location associated with Operator ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView operatorLocation() {
        return operatorLocationView.wrap(buffer, offset + OPERATOR_LOCATION_OFFSET);
    }

    /**
     * The location associated with Operator ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long operatorLocationRaw() {
        return Codec.getUnsigned6BE(buffer, offset + OPERATOR_LOCATION_OFFSET);
    }

    /**
     * Instrument ID mapped to a given Instrument assigned by MIAX Futures Onyx
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm specified unique order ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Exchange assigned unique Simple Trade ID. See notes below for details.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long simpleTradeId() {
        return Codec.getLongLE(buffer, offset + SIMPLE_TRADE_ID_OFFSET);
    }

    /**
     * Exchange assigned unique Complex Trade ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long complexTradeId() {
        return Codec.getLongLE(buffer, offset + COMPLEX_TRADE_ID_OFFSET);
    }

    /**
     * Exchange assigned unique Execution ID. See notes below for details.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Business Trade Date
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Trade correction number.
     *
     * @return the value
     */
    public short correctionNumber() {
        return (short) (buffer.getByte(offset + CORRECTION_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Possible values:
     *
     * @return the value, or null when the protocol declares none for {@link #tradeStatusRaw()}
     */
    public TradeStatus tradeStatus() {
        return TradeStatus.get(tradeStatusRaw());
    }

    /**
     * Possible values:
     *
     * @return the value as it was sent
     */
    public char tradeStatusRaw() {
        return (char) (buffer.getByte(offset + TRADE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Match price if the order had not been prevented from execution by Self Trade Protection.
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongLE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Number of contracts that would have matched if the order had not been prevented from execution by Self Trade Protection.
     *
     * @return the value
     */
    public long lastSize() {
        return Codec.getIntLE(buffer, offset + LAST_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Instructions
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short executionOrderInstructions() {
        return Codec.getShortLE(buffer, offset + EXECUTION_ORDER_INSTRUCTIONS_OFFSET);
    }

    /**
     * Side
     *
     * @return bit 0 of {@link #executionOrderInstructions()}
     */
    public boolean executionOrderInstructionsSide() {
        return (executionOrderInstructions() & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 1 through 15 of {@link #executionOrderInstructions()}
     */
    public int executionOrderInstructionsUnused() {
        return (int) ((executionOrderInstructions() >>> 1) & 0x7FFFL);
    }

    /**
     * CTI Code values
     *
     * @return the value, or null when the protocol declares none for {@link #ctiCodeRaw()}
     */
    public CtiCode ctiCode() {
        return CtiCode.get(ctiCodeRaw());
    }

    /**
     * CTI Code values
     *
     * @return the value as it was sent
     */
    public char ctiCodeRaw() {
        return (char) (buffer.getByte(offset + CTI_CODE_OFFSET) & 0xFF);
    }

    /**
     * Clearing Text Memo
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView textMemo() {
        return textMemoView.wrap(buffer, offset + TEXT_MEMO_OFFSET);
    }

    /**
     * Please refer to MIAX Onyx Futures Liquidity Indicator Codes document (available on the MIAX website) for the list of codes.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView liquidityIndicator() {
        return liquidityIndicatorView.wrap(buffer, offset + LIQUIDITY_INDICATOR_OFFSET);
    }

    /**
     * Please refer to MIAX Onyx Futures Liquidity Indicator Codes document (available on the MIAX website) for the list of codes.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long liquidityIndicatorRaw() {
        return Codec.getUnsigned3BE(buffer, offset + LIQUIDITY_INDICATOR_OFFSET);
    }

    /**
     * Secondary Order ID used to publish the display portion of the Reserve order on Onyx DOM feed.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
    }

    /**
     * Final Trade Price Restatement for a TAS or BTIC Trade
     *
     * @return the value, or null when the protocol declares none for {@link #lastPriceRestatementRaw()}
     */
    public LastPriceRestatement lastPriceRestatement() {
        return LastPriceRestatement.get(lastPriceRestatementRaw());
    }

    /**
     * Final Trade Price Restatement for a TAS or BTIC Trade
     *
     * @return the value as it was sent
     */
    public char lastPriceRestatementRaw() {
        return (char) (buffer.getByte(offset + LAST_PRICE_RESTATEMENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchingEngineTime=").append(matchingEngineTime());
        builder.append(", mpId=").append(mpId());
        builder.append(", operatorId=").append(operatorId());
        builder.append(", operatorLocation=").append(operatorLocation());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", simpleTradeId=").append(Long.toUnsignedString(simpleTradeId()));
        builder.append(", complexTradeId=").append(Long.toUnsignedString(complexTradeId()));
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", correctionNumber=").append(correctionNumber());
        TradeStatus tradeStatus = tradeStatus();
        if (tradeStatus == null) {
            builder.append(", tradeStatus=").append(tradeStatusRaw());
        }
        else {
            builder.append(", tradeStatus=").append(tradeStatus.name());
        }
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", lastSize=").append(lastSize());
        builder.append(", executionOrderInstructions=").append(executionOrderInstructions());
        CtiCode ctiCode = ctiCode();
        if (ctiCode == null) {
            builder.append(", ctiCode=").append(ctiCodeRaw());
        }
        else {
            builder.append(", ctiCode=").append(ctiCode.name());
        }
        builder.append(", textMemo=").append(textMemo());
        builder.append(", liquidityIndicator=").append(liquidityIndicator());
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        LastPriceRestatement lastPriceRestatement = lastPriceRestatement();
        if (lastPriceRestatement == null) {
            builder.append(", lastPriceRestatement=").append(lastPriceRestatementRaw());
        }
        else {
            builder.append(", lastPriceRestatement=").append(lastPriceRestatement.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
