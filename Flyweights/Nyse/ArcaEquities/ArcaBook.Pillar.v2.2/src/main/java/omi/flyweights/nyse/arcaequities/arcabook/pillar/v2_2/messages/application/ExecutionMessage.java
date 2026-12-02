package omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.messages.application;

import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.enums.ExecutionReasonCode;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.enums.OrderIdgtcIndicator;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.types.Codec;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.types.Flyweight;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.types.Message;

/**
 * Represents the ExecutionMessage message from the ArcaBook protocol.
 *
 * <p>
 * ArcaBook Execution Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 0;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 4;

    /**
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 20;

    /**
     * Where {@link #orderIdgtcIndicator()} starts, from the message's start.
     */
    public static final int ORDER_IDGTC_INDICATOR_OFFSET = 24;

    /**
     * Where {@link #executionReasonCode()} starts, from the message's start.
     */
    public static final int EXECUTION_REASON_CODE_OFFSET = 25;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionMessage() {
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
     * This field represents the nanosecond offset from the time reference second in UTC time (EPOCH)
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field identifies the numerical representation of the symbol.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the symbol sequence number
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Order ID identifies a unique order.
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the price point. Use the Price scale from the symbol-mapping index.
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the order quantity in shares.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies if Trade Order ID is a GTC order
     *
     * @return the value, or null when the protocol declares none for {@link #orderIdgtcIndicatorRaw()}
     */
    public OrderIdgtcIndicator orderIdgtcIndicator() {
        return OrderIdgtcIndicator.get(orderIdgtcIndicatorRaw());
    }

    /**
     * This field specifies if Trade Order ID is a GTC order
     *
     * @return the value as it was sent
     */
    public short orderIdgtcIndicatorRaw() {
        return (short) (buffer.getByte(offset + ORDER_IDGTC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Execution Reason
     *
     * @return the value, or null when the protocol declares none for {@link #executionReasonCodeRaw()}
     */
    public ExecutionReasonCode executionReasonCode() {
        return ExecutionReasonCode.get(executionReasonCodeRaw());
    }

    /**
     * Execution Reason
     *
     * @return the value as it was sent
     */
    public short executionReasonCodeRaw() {
        return (short) (buffer.getByte(offset + EXECUTION_REASON_CODE_OFFSET) & 0xFF);
    }

    /**
     * The TradeID identifies a unique transaction in the matching engine and allows clients to correlate execution reports to the last sale.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", orderId=").append(orderId());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        OrderIdgtcIndicator orderIdgtcIndicator = orderIdgtcIndicator();
        if (orderIdgtcIndicator == null) {
            builder.append(", orderIdgtcIndicator=").append(orderIdgtcIndicatorRaw());
        }
        else {
            builder.append(", orderIdgtcIndicator=").append(orderIdgtcIndicator.name());
        }
        ExecutionReasonCode executionReasonCode = executionReasonCode();
        if (executionReasonCode == null) {
            builder.append(", executionReasonCode=").append(executionReasonCodeRaw());
        }
        else {
            builder.append(", executionReasonCode=").append(executionReasonCode.name());
        }
        builder.append(", tradeId=").append(tradeId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
