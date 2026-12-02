package omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.messages.application;

import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.enums.Side;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.types.Message;

/**
 * Represents the ComplexCrossingRfqMessage message from the ComplexFeed protocol.
 *
 * <p>
 * The Complex Crossing RFQ (Request for Quote) message is sent out in the event of a COA auction on a complex order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexCrossingRfqMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Crossing Rfq Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceNs()} starts, from the message's start.
     */
    public static final int SOURCE_NS_OFFSET = 4;

    /**
     * Where {@link #complexIndex()} starts, from the message's start.
     */
    public static final int COMPLEX_INDEX_OFFSET = 8;

    /**
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 18;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexCrossingRfqMessage() {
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
     * The time when this msg was generated in the order book, in seconds since Jan 1, 1970 00:00:00 UTC.
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The nanosecond offset from the SourceTime.
     *
     * @return the value
     */
    public long sourceNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of the symbol in the Complex Index msg
     *
     * @return the value
     */
    public long complexIndex() {
        return Codec.getIntLE(buffer, offset + COMPLEX_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sequence number of messages for the complex symbol.
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of the RFQ
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the RFQ
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Total quantity
     *
     * @return the value
     */
    public int volume() {
        return Codec.getShortLE(buffer, offset + VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * The net amount of money made by the Seller* (the price of the Sell legs minus the price of the Buy legs).
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceNs=").append(sourceNs());
        builder.append(", complexIndex=").append(complexIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", volume=").append(volume());
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
