package omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.messages.application;

import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.enums.Capacity;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.enums.RfqStatus;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.enums.Side;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.enums.Type;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.types.Codec;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.types.Flyweight;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.types.Message;

/**
 * Represents the SeriesRfqMessage message from the ComplexFeed protocol.
 *
 * <p>
 * Pass-through message from the matching engine published for both Outright and Complex series in the event of a COA auction or a CUBE auction on complex orders.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesRfqMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Rfq Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 4;

    /**
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 8;

    /**
     * Where {@link #seriesSeqNum()} starts, from the message's start.
     */
    public static final int SERIES_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #type()} starts, from the message's start.
     */
    public static final int TYPE_OFFSET = 17;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 18;

    /**
     * Where {@link #totalQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_QUANTITY_OFFSET = 19;

    /**
     * Where {@link #workingPrice()} starts, from the message's start.
     */
    public static final int WORKING_PRICE_OFFSET = 23;

    /**
     * Where {@link #participant()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OFFSET = 27;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 31;

    /**
     * Where {@link #rfqStatus()} starts, from the message's start.
     */
    public static final int RFQ_STATUS_OFFSET = 39;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesRfqMessage() {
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
     * The nanosecond offset (UTC Time) from the Time Reference message.
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this series within this market.
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The series sequence number.
     *
     * @return the value
     */
    public long seriesSeqNum() {
        return Codec.getIntLE(buffer, offset + SERIES_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of the RFQ.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the RFQ.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order Type of CUBE/COA/BOLD
     *
     * @return the value, or null when the protocol declares none for {@link #typeRaw()}
     */
    public Type type() {
        return Type.get(typeRaw());
    }

    /**
     * Order Type of CUBE/COA/BOLD
     *
     * @return the value as it was sent
     */
    public char typeRaw() {
        return (char) (buffer.getByte(offset + TYPE_OFFSET) & 0xFF);
    }

    /**
     * Customer or Firm capacity specified with the order. Only used for BOLD (Type = B).
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Customer or Firm capacity specified with the order. Only used for BOLD (Type = B).
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Total quantity
     *
     * @return the value
     */
    public long totalQuantity() {
        return Codec.getIntLE(buffer, offset + TOTAL_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * RFQ Price for CUBE/COA
     *
     * @return the value
     */
    public int workingPrice() {
        return Codec.getIntLE(buffer, offset + WORKING_PRICE_OFFSET);
    }

    /**
     * OCC number for the Clearing firm specified with the order. 0 if no OCC number was specified. Only used for BOLD (Type = B).
     *
     * @return the value
     */
    public long participant() {
        return Codec.getIntLE(buffer, offset + PARTICIPANT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Auction ID for CUBE/COA
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongLE(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * Status field for CUBE/COA (Type = C).
     *
     * @return the value, or null when the protocol declares none for {@link #rfqStatusRaw()}
     */
    public RfqStatus rfqStatus() {
        return RfqStatus.get(rfqStatusRaw());
    }

    /**
     * Status field for CUBE/COA (Type = C).
     *
     * @return the value as it was sent
     */
    public char rfqStatusRaw() {
        return (char) (buffer.getByte(offset + RFQ_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", seriesSeqNum=").append(seriesSeqNum());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        Type type = type();
        if (type == null) {
            builder.append(", type=").append(typeRaw());
        }
        else {
            builder.append(", type=").append(type.name());
        }
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        builder.append(", totalQuantity=").append(totalQuantity());
        builder.append(", workingPrice=").append(workingPrice());
        builder.append(", participant=").append(participant());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        RfqStatus rfqStatus = rfqStatus();
        if (rfqStatus == null) {
            builder.append(", rfqStatus=").append(rfqStatusRaw());
        }
        else {
            builder.append(", rfqStatus=").append(rfqStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
