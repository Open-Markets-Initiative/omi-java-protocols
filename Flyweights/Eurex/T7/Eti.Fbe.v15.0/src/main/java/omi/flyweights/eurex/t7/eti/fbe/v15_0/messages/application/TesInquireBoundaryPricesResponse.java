package omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Message;

/**
 * Represents the TesInquireBoundaryPricesResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TesInquireBoundaryPricesResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tes Inquire Boundary Prices Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #minBoundaryPrice()} starts, from the message's start.
     */
    public static final int MIN_BOUNDARY_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #minBoundaryPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_BOUNDARY_PRICE_DECIMALS = 8;

    /**
     * Where {@link #maxBoundaryPrice()} starts, from the message's start.
     */
    public static final int MAX_BOUNDARY_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #maxBoundaryPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_BOUNDARY_PRICE_DECIMALS = 8;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 42;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TesInquireBoundaryPricesResponse() {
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
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Min Boundary Price
     *
     * @return the raw integer, the value times ten to the power of MIN_BOUNDARY_PRICE_DECIMALS
     */
    public long minBoundaryPrice() {
        return Codec.getLongLE(buffer, offset + MIN_BOUNDARY_PRICE_OFFSET);
    }

    /**
     * Max Boundary Price
     *
     * @return the raw integer, the value times ten to the power of MAX_BOUNDARY_PRICE_DECIMALS
     */
    public long maxBoundaryPrice() {
        return Codec.getLongLE(buffer, offset + MAX_BOUNDARY_PRICE_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", minBoundaryPrice=").append(minBoundaryPrice());
        builder.append(", maxBoundaryPrice=").append(maxBoundaryPrice());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
