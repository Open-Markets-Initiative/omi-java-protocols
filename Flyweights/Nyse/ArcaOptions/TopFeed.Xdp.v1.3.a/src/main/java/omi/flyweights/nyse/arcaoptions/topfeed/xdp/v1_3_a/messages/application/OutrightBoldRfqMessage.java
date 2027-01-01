package omi.flyweights.nyse.arcaoptions.topfeed.xdp.v1_3_a.messages.application;

import omi.flyweights.nyse.arcaoptions.topfeed.xdp.v1_3_a.enums.Capacity;
import omi.flyweights.nyse.arcaoptions.topfeed.xdp.v1_3_a.enums.Side;
import omi.flyweights.nyse.arcaoptions.topfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.arcaoptions.topfeed.xdp.v1_3_a.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.topfeed.xdp.v1_3_a.types.Message;
import omi.flyweights.nyse.arcaoptions.topfeed.xdp.v1_3_a.types.TextView;

/**
 * Represents the OutrightBoldRfqMessage message from the TopFeed protocol.
 *
 * <p>
 * The Outright BOLD RFQ (Request for Quote) message notifies clients of a special exposure order (a BOLD order) available for execution on a first-come first-served basis.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OutrightBoldRfqMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Outright Bold Rfq Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceNs()} starts, from the message's start.
     */
    public static final int SOURCE_NS_OFFSET = 4;

    /**
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 8;

    /**
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 17;

    /**
     * Where {@link #contracts()} starts, from the message's start.
     */
    public static final int CONTRACTS_OFFSET = 18;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Where {@link #participant()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OFFSET = 24;

    private final TextView participantView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OutrightBoldRfqMessage() {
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
     * The unique ID of the symbol in the Series Index message
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sequence number of messages for the outright options symbol.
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
     * Customer or Firm capacity specified with the order.
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Customer or Firm capacity specified with the order.
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * The quantity of the order
     *
     * @return the value
     */
    public int contracts() {
        return Codec.getShortLE(buffer, offset + CONTRACTS_OFFSET) & 0xFFFF;
    }

    /**
     * Price of the trade. Use the Price Scale Code from the symbol index mapping message.symbol index mapping message
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * OCC code for the Clearing firm specified with the order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participant() {
        return participantView.wrap(buffer, offset + PARTICIPANT_OFFSET);
    }

    /**
     * OCC code for the Clearing firm specified with the order.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantRaw() {
        return (Codec.getIntBE(buffer, offset + PARTICIPANT_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceNs=").append(sourceNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        builder.append(", contracts=").append(contracts());
        builder.append(", price=").append(price());
        builder.append(", participant=").append(participant());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
