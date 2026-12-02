package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.messages.application;

import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.enums.PrintableFlag;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.enums.TradeCond1;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.enums.TradeCond2;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.enums.TradeCond3;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.enums.TradeCond4;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.types.Codec;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.types.Flyweight;
import omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.types.Message;

/**
 * Represents the OrderExecutionMessage message from the IntegratedFeedRetransmission protocol.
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
     * Where {@link #tradeCond1()} starts, from the message's start.
     */
    public static final int TRADE_COND_1_OFFSET = 34;

    /**
     * Where {@link #tradeCond2()} starts, from the message's start.
     */
    public static final int TRADE_COND_2_OFFSET = 35;

    /**
     * Where {@link #tradeCond3()} starts, from the message's start.
     */
    public static final int TRADE_COND_3_OFFSET = 36;

    /**
     * Where {@link #tradeCond4()} starts, from the message's start.
     */
    public static final int TRADE_COND_4_OFFSET = 37;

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
     * The nanosecond offset from the Time Reference second.
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the symbol in the Symbol Index msg
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The sequence number of this message in the set of all messages for this symbol
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID assigned by the matching engine to this order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Unique ID assigned by the matching engine to this execution.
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
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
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
     * 0 = Not Printed to the SIP. 1 = Printed to the SIP.
     *
     * @return the value, or null when the protocol declares none for {@link #printableFlagRaw()}
     */
    public PrintableFlag printableFlag() {
        return PrintableFlag.get(printableFlagRaw());
    }

    /**
     * 0 = Not Printed to the SIP. 1 = Printed to the SIP.
     *
     * @return the value as it was sent
     */
    public short printableFlagRaw() {
        return (short) (buffer.getByte(offset + PRINTABLE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Settlement related conditions.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond1Raw()}
     */
    public TradeCond1 tradeCond1() {
        return TradeCond1.get(tradeCond1Raw());
    }

    /**
     * Settlement related conditions.
     *
     * @return the value as it was sent
     */
    public char tradeCond1Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_1_OFFSET) & 0xFF);
    }

    /**
     * The reason for Trade Through Exemptions.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond2Raw()}
     */
    public TradeCond2 tradeCond2() {
        return TradeCond2.get(tradeCond2Raw());
    }

    /**
     * The reason for Trade Through Exemptions.
     *
     * @return the value as it was sent
     */
    public char tradeCond2Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_2_OFFSET) & 0xFF);
    }

    /**
     * Extended hours/sequencing related conditions.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond3Raw()}
     */
    public TradeCond3 tradeCond3() {
        return TradeCond3.get(tradeCond3Raw());
    }

    /**
     * Extended hours/sequencing related conditions.
     *
     * @return the value as it was sent
     */
    public char tradeCond3Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_3_OFFSET) & 0xFF);
    }

    /**
     * SRO Required Detail.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCond4Raw()}
     */
    public TradeCond4 tradeCond4() {
        return TradeCond4.get(tradeCond4Raw());
    }

    /**
     * SRO Required Detail.
     *
     * @return the value as it was sent
     */
    public char tradeCond4Raw() {
        return (char) (buffer.getByte(offset + TRADE_COND_4_OFFSET) & 0xFF);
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
        TradeCond1 tradeCond1 = tradeCond1();
        if (tradeCond1 == null) {
            builder.append(", tradeCond1=").append(tradeCond1Raw());
        }
        else {
            builder.append(", tradeCond1=").append(tradeCond1.name());
        }
        TradeCond2 tradeCond2 = tradeCond2();
        if (tradeCond2 == null) {
            builder.append(", tradeCond2=").append(tradeCond2Raw());
        }
        else {
            builder.append(", tradeCond2=").append(tradeCond2.name());
        }
        TradeCond3 tradeCond3 = tradeCond3();
        if (tradeCond3 == null) {
            builder.append(", tradeCond3=").append(tradeCond3Raw());
        }
        else {
            builder.append(", tradeCond3=").append(tradeCond3.name());
        }
        TradeCond4 tradeCond4 = tradeCond4();
        if (tradeCond4 == null) {
            builder.append(", tradeCond4=").append(tradeCond4Raw());
        }
        else {
            builder.append(", tradeCond4=").append(tradeCond4.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
