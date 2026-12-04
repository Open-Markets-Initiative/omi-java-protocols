package omi.flyweights.eurex.t7.eti.fbe.v12_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v12_1.groups.SmartPartyDetailGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.groups.SmartPartyDetailGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.types.Message;

/**
 * Represents the SrqsInquireSmartRespondentResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SrqsInquireSmartRespondentResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Srqs Inquire Smart Respondent Response";

    /**
     * The least length of the message in bytes, with no Smart Party Detail Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 34;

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
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 26;

    /**
     * Where {@link #noPartyDetails()} starts, from the message's start.
     */
    public static final int NO_PARTY_DETAILS_OFFSET = 30;

    /**
     * Where {@link #smartPartyDetailGrpComp()} starts, from the message's start.
     */
    public static final int SMART_PARTY_DETAIL_GRP_COMP_OFFSET = 34;

    private final SmartPartyDetailGrpCompList smartPartyDetailGrpCompList = new SmartPartyDetailGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SrqsInquireSmartRespondentResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Smart Party Detail Grp Comp entries as {@link #noPartyDetails()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SMART_PARTY_DETAIL_GRP_COMP_OFFSET + (long) noPartyDetails() * SmartPartyDetailGrpCompEntry.BYTE_LENGTH;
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * No Party Details
     *
     * @return the value
     */
    public int noPartyDetails() {
        return Codec.getShortLE(buffer, offset + NO_PARTY_DETAILS_OFFSET) & 0xFFFF;
    }

    /**
     * Smart Party Detail Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noPartyDetails()} counts
     */
    public SmartPartyDetailGrpCompList smartPartyDetailGrpComp() {
        return smartPartyDetailGrpCompList.wrap(buffer, offset + SMART_PARTY_DETAIL_GRP_COMP_OFFSET, noPartyDetails());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", noPartyDetails=").append(noPartyDetails());
        builder.append(", smartPartyDetailGrpComp=[");
        SmartPartyDetailGrpCompList entries = smartPartyDetailGrpComp();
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
