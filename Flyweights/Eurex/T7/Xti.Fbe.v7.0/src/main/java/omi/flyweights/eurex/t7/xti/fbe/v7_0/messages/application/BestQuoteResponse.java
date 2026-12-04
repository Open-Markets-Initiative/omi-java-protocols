package omi.flyweights.eurex.t7.xti.fbe.v7_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v7_0.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v7_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v7_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v7_0.types.Message;

/**
 * Represents the BestQuoteResponse message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestQuoteResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Quote Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 98;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #trdRegTsTimeIn()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_IN_OFFSET = 10;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 18;

    /**
     * Where {@link #responseIn()} starts, from the message's start.
     */
    public static final int RESPONSE_IN_OFFSET = 26;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 34;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 42;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 46;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 50;

    /**
     * Where {@link #quoteResponseId()} starts, from the message's start.
     */
    public static final int QUOTE_RESPONSE_ID_OFFSET = 58;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 66;

    /**
     * Where {@link #bidCxlSize()} starts, from the message's start.
     */
    public static final int BID_CXL_SIZE_OFFSET = 74;

    /**
     * The decimal places of {@link #bidCxlSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_CXL_SIZE_DECIMALS = 4;

    /**
     * Where {@link #offerCxlSize()} starts, from the message's start.
     */
    public static final int OFFER_CXL_SIZE_OFFSET = 82;

    /**
     * The decimal places of {@link #offerCxlSize()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_CXL_SIZE_DECIMALS = 4;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 90;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestQuoteResponse() {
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
     * Trd Reg Ts Time In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeIn() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_IN_OFFSET);
    }

    /**
     * Trd Reg Ts Time Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeOut() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_OUT_OFFSET);
    }

    /**
     * Response In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long responseIn() {
        return Codec.getLongLE(buffer, offset + RESPONSE_IN_OFFSET);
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
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Quote Response Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long quoteResponseId() {
        return Codec.getLongLE(buffer, offset + QUOTE_RESPONSE_ID_OFFSET);
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Bid Cxl Size
     *
     * @return the raw integer, the value times ten to the power of BID_CXL_SIZE_DECIMALS
     */
    public long bidCxlSize() {
        return Codec.getLongLE(buffer, offset + BID_CXL_SIZE_OFFSET);
    }

    /**
     * Offer Cxl Size
     *
     * @return the raw integer, the value times ten to the power of OFFER_CXL_SIZE_DECIMALS
     */
    public long offerCxlSize() {
        return Codec.getLongLE(buffer, offset + OFFER_CXL_SIZE_OFFSET);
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
        builder.append(", trdRegTsTimeIn=").append(trdRegTsTimeIn());
        builder.append(", trdRegTsTimeOut=").append(trdRegTsTimeOut());
        builder.append(", responseIn=").append(responseIn());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", quoteResponseId=").append(quoteResponseId());
        builder.append(", securityId=").append(securityId());
        builder.append(", bidCxlSize=").append(bidCxlSize());
        builder.append(", offerCxlSize=").append(offerCxlSize());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
