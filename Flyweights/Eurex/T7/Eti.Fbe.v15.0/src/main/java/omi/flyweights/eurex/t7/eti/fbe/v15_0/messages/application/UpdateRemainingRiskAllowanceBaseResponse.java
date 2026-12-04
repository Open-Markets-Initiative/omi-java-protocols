package omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.groups.RraUpdateBasePartyAckGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.groups.RraUpdateBasePartyAckGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Message;

/**
 * Represents the UpdateRemainingRiskAllowanceBaseResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UpdateRemainingRiskAllowanceBaseResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Update Remaining Risk Allowance Base Response";

    /**
     * The least length of the message in bytes, with no Rra Update Base Party Ack Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 58;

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
     * Where {@link #noPartyRiskLimits()} starts, from the message's start.
     */
    public static final int NO_PARTY_RISK_LIMITS_OFFSET = 50;

    /**
     * Where {@link #rraUpdateBasePartyAckGrpComp()} starts, from the message's start.
     */
    public static final int RRA_UPDATE_BASE_PARTY_ACK_GRP_COMP_OFFSET = 58;

    private final RraUpdateBasePartyAckGrpCompList rraUpdateBasePartyAckGrpCompList = new RraUpdateBasePartyAckGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UpdateRemainingRiskAllowanceBaseResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Rra Update Base Party Ack Grp Comp entries as {@link #noPartyRiskLimits()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = RRA_UPDATE_BASE_PARTY_ACK_GRP_COMP_OFFSET + (long) noPartyRiskLimits() * RraUpdateBasePartyAckGrpCompEntry.BYTE_LENGTH;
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
     * No Party Risk Limits
     *
     * @return the value
     */
    public int noPartyRiskLimits() {
        return Codec.getShortLE(buffer, offset + NO_PARTY_RISK_LIMITS_OFFSET) & 0xFFFF;
    }

    /**
     * Rra Update Base Party Ack Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noPartyRiskLimits()} counts
     */
    public RraUpdateBasePartyAckGrpCompList rraUpdateBasePartyAckGrpComp() {
        return rraUpdateBasePartyAckGrpCompList.wrap(buffer, offset + RRA_UPDATE_BASE_PARTY_ACK_GRP_COMP_OFFSET, noPartyRiskLimits());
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
        builder.append(", noPartyRiskLimits=").append(noPartyRiskLimits());
        builder.append(", rraUpdateBasePartyAckGrpComp=[");
        RraUpdateBasePartyAckGrpCompList entries = rraUpdateBasePartyAckGrpComp();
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
