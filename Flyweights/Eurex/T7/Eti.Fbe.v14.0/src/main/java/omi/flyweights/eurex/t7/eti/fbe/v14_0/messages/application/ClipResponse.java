package omi.flyweights.eurex.t7.eti.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ImpliedCheckPriceIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.CrossRequestAckSideGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.CrossRequestAckSideGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Message;

/**
 * Represents the ClipResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClipResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Clip Response";

    /**
     * The least length of the message in bytes, with no Cross Request Ack Side Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 82;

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
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 50;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 58;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 66;

    /**
     * Where {@link #crossRequestId()} starts, from the message's start.
     */
    public static final int CROSS_REQUEST_ID_OFFSET = 70;

    /**
     * Where {@link #noSides()} starts, from the message's start.
     */
    public static final int NO_SIDES_OFFSET = 74;

    /**
     * Where {@link #impliedCheckPriceIndicator()} starts, from the message's start.
     */
    public static final int IMPLIED_CHECK_PRICE_INDICATOR_OFFSET = 75;

    /**
     * Where {@link #crossRequestAckSideGrpComp()} starts, from the message's start.
     */
    public static final int CROSS_REQUEST_ACK_SIDE_GRP_COMP_OFFSET = 82;

    private final CrossRequestAckSideGrpCompList crossRequestAckSideGrpCompList = new CrossRequestAckSideGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClipResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Cross Request Ack Side Grp Comp entries as {@link #noSides()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = CROSS_REQUEST_ACK_SIDE_GRP_COMP_OFFSET + (long) noSides() * CrossRequestAckSideGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Exec Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Cross Request Id
     *
     * @return the value
     */
    public int crossRequestId() {
        return Codec.getIntLE(buffer, offset + CROSS_REQUEST_ID_OFFSET);
    }

    /**
     * No Sides
     *
     * @return the value
     */
    public short noSides() {
        return (short) (buffer.getByte(offset + NO_SIDES_OFFSET) & 0xFF);
    }

    /**
     * Implied Check Price Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #impliedCheckPriceIndicatorRaw()}
     */
    public ImpliedCheckPriceIndicator impliedCheckPriceIndicator() {
        return ImpliedCheckPriceIndicator.get(impliedCheckPriceIndicatorRaw());
    }

    /**
     * Implied Check Price Indicator
     *
     * @return the value as it was sent
     */
    public short impliedCheckPriceIndicatorRaw() {
        return (short) (buffer.getByte(offset + IMPLIED_CHECK_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Cross Request Ack Side Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noSides()} counts
     */
    public CrossRequestAckSideGrpCompList crossRequestAckSideGrpComp() {
        return crossRequestAckSideGrpCompList.wrap(buffer, offset + CROSS_REQUEST_ACK_SIDE_GRP_COMP_OFFSET, (int) noSides());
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
        builder.append(", execId=").append(execId());
        builder.append(", securityId=").append(securityId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", crossRequestId=").append(crossRequestId());
        builder.append(", noSides=").append(noSides());
        ImpliedCheckPriceIndicator impliedCheckPriceIndicator = impliedCheckPriceIndicator();
        if (impliedCheckPriceIndicator == null) {
            builder.append(", impliedCheckPriceIndicator=").append(impliedCheckPriceIndicatorRaw());
        }
        else {
            builder.append(", impliedCheckPriceIndicator=").append(impliedCheckPriceIndicator.name());
        }
        builder.append(", crossRequestAckSideGrpComp=[");
        CrossRequestAckSideGrpCompList entries = crossRequestAckSideGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
