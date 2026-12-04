package omi.flyweights.eurex.t7.eti.fbe.v2_5.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v2_5.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v2_5.groups.MmParameterGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v2_5.groups.MmParameterGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v2_5.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v2_5.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v2_5.types.Message;

/**
 * Represents the InquireMmParameterResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InquireMmParameterResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Inquire Mm Parameter Response";

    /**
     * The least length of the message in bytes, with no Mm Parameter Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 74;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #requestOut()} starts, from the message's start.
     */
    public static final int REQUEST_OUT_OFFSET = 10;

    /**
     * Where {@link #trdRegTsTimeIn()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_IN_OFFSET = 18;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 26;

    /**
     * Where {@link #responseIn()} starts, from the message's start.
     */
    public static final int RESPONSE_IN_OFFSET = 34;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 42;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 50;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 54;

    /**
     * Where {@link #mmParameterReportId()} starts, from the message's start.
     */
    public static final int MM_PARAMETER_REPORT_ID_OFFSET = 58;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 66;

    /**
     * Where {@link #noMmParameters()} starts, from the message's start.
     */
    public static final int NO_MM_PARAMETERS_OFFSET = 70;

    /**
     * Where {@link #mmParameterGrpComp()} starts, from the message's start.
     */
    public static final int MM_PARAMETER_GRP_COMP_OFFSET = 74;

    private final MmParameterGrpCompList mmParameterGrpCompList = new MmParameterGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InquireMmParameterResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Mm Parameter Grp Comp entries as {@link #noMmParameters()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = MM_PARAMETER_GRP_COMP_OFFSET + (long) noMmParameters() * MmParameterGrpCompEntry.BYTE_LENGTH;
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
     * Request Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestOut() {
        return Codec.getLongLE(buffer, offset + REQUEST_OUT_OFFSET);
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
     * Mm Parameter Report Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mmParameterReportId() {
        return Codec.getLongLE(buffer, offset + MM_PARAMETER_REPORT_ID_OFFSET);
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
     * No Mm Parameters
     *
     * @return the value
     */
    public short noMmParameters() {
        return (short) (buffer.getByte(offset + NO_MM_PARAMETERS_OFFSET) & 0xFF);
    }

    /**
     * Mm Parameter Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noMmParameters()} counts
     */
    public MmParameterGrpCompList mmParameterGrpComp() {
        return mmParameterGrpCompList.wrap(buffer, offset + MM_PARAMETER_GRP_COMP_OFFSET, (int) noMmParameters());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", requestOut=").append(requestOut());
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
        builder.append(", mmParameterReportId=").append(mmParameterReportId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", noMmParameters=").append(noMmParameters());
        builder.append(", mmParameterGrpComp=[");
        MmParameterGrpCompList entries = mmParameterGrpComp();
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
