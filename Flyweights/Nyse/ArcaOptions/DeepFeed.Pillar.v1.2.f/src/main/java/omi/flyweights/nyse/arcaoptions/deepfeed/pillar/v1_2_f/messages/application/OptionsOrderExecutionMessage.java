package omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.messages.application;

import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.enums.PrintableFlag;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.enums.TradeCond;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.types.Codec;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.types.Message;

/**
 * Represents the OptionsOrderExecutionMessage message from the DeepFeed protocol.
 *
 * <p>
 * An Options Order Execution message is sent when an order is partially or fully executed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsOrderExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Order Execution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 0;

    /**
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 4;

    /**
     * Where {@link #seriesSeqNum()} starts, from the message's start.
     */
    public static final int SERIES_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 20;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 24;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 28;

    /**
     * Where {@link #printableFlag()} starts, from the message's start.
     */
    public static final int PRINTABLE_FLAG_OFFSET = 32;

    /**
     * Where {@link #tradeCond()} starts, from the message's start.
     */
    public static final int TRADE_COND_OFFSET = 34;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsOrderExecutionMessage() {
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
     * The nanosecond offset from the SourceTime
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this series for all products within this market
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this message in the sequence of messages published for this specific series
     *
     * @return the value
     */
    public long seriesSeqNum() {
        return Codec.getIntLE(buffer, offset + SERIES_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID assigned by the matching engine to this order . Can be used to match this order to the gateway Order Report.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Unique ID assigned by the matching engine to this execution. Used by any subsequent Trade Cancel message to identify this execution. Can be matched to the Deal ID field in the gateway Execution Report.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The order price. Use with the Price Scale from the series index mapping.
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The order quantity in contracts
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PrintableFlag
     *
     * @return the value, or null when the protocol declares none for {@link #printableFlagRaw()}
     */
    public PrintableFlag printableFlag() {
        return PrintableFlag.get(printableFlagRaw());
    }

    /**
     * PrintableFlag
     *
     * @return the value as it was sent
     */
    public short printableFlagRaw() {
        return (short) (buffer.getByte(offset + PRINTABLE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Valid values:
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCondRaw()}
     */
    public TradeCond tradeCond() {
        return TradeCond.get(tradeCondRaw());
    }

    /**
     * Valid values:
     *
     * @return the value as it was sent
     */
    public char tradeCondRaw() {
        return (char) (buffer.getByte(offset + TRADE_COND_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", seriesSeqNum=").append(seriesSeqNum());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", tradeId=").append(tradeId());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        PrintableFlag printableFlag = printableFlag();
        if (printableFlag == null) {
            builder.append(", printableFlag=").append(printableFlagRaw());
        }
        else {
            builder.append(", printableFlag=").append(printableFlag.name());
        }
        TradeCond tradeCond = tradeCond();
        if (tradeCond == null) {
            builder.append(", tradeCond=").append(tradeCondRaw());
        }
        else {
            builder.append(", tradeCond=").append(tradeCond.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
