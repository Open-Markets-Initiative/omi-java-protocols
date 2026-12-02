package omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_3_a.messages.application;

import omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_3_a.enums.PrintableFlag;
import omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_3_a.types.Codec;
import omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_3_a.types.Flyweight;
import omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_3_a.types.Message;

/**
 * Represents the OrderExecutionMessage message from the IntegratedFeed protocol.
 *
 * <p>
 * An Order Execution message is sent when an order is partially or fully executed.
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
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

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
     * Where {@link #numParitySplits()} starts, from the message's start.
     */
    public static final int NUM_PARITY_SPLITS_OFFSET = 33;

    /**
     * Where {@link #dbExecId()} starts, from the message's start.
     */
    public static final int DB_EXEC_ID_OFFSET = 34;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionMessage() {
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
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reserved for future use. Ignore any content. This usage will become standard across all products in future releases.
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID assigned by the matching engine to this order . Can be used to match this message to the gateway Order Report.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Unique ID assigned by the matching engine to this execution. Used by any subsequent Trade Cancel message to identify this execution.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The order price. Use with the Price Scale from the symbol-mapping index.
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The order quantity in shares
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Printable flag values
     *
     * @return the value, or null when the protocol declares none for {@link #printableFlagRaw()}
     */
    public PrintableFlag printableFlag() {
        return PrintableFlag.get(printableFlagRaw());
    }

    /**
     * Printable flag values
     *
     * @return the value as it was sent
     */
    public short printableFlagRaw() {
        return (short) (buffer.getByte(offset + PRINTABLE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Resulting number of splits at this price level Defaulted to 0. Future use by NYSE only.
     *
     * @return the value
     */
    public short numParitySplits() {
        return (short) (buffer.getByte(offset + NUM_PARITY_SPLITS_OFFSET) & 0xFF);
    }

    /**
     * For Pillar-powered markets, unused, defaulted to 0. For NYSE Tape A symbols, DB ExecID is assigned by the matching engine to all orders that participated in this trade event.
     *
     * @return the value
     */
    public long dbExecId() {
        return Codec.getIntLE(buffer, offset + DB_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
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
        builder.append(", numParitySplits=").append(numParitySplits());
        builder.append(", dbExecId=").append(dbExecId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
