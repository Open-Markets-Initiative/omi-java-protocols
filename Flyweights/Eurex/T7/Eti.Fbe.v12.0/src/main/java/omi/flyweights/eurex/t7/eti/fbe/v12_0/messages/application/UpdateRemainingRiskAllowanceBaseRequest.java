package omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.RraUpdateBasePartyGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.RraUpdateBasePartyGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.TextView;

/**
 * Represents the UpdateRemainingRiskAllowanceBaseRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UpdateRemainingRiskAllowanceBaseRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Update Remaining Risk Allowance Base Request";

    /**
     * The least length of the message in bytes, with no Rra Update Base Party Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 18;

    /**
     * Where {@link #noPartyRiskLimits()} starts, from the message's start.
     */
    public static final int NO_PARTY_RISK_LIMITS_OFFSET = 20;

    /**
     * Where {@link #rraUpdateBasePartyGrpComp()} starts, from the message's start.
     */
    public static final int RRA_UPDATE_BASE_PARTY_GRP_COMP_OFFSET = 26;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final RraUpdateBasePartyGrpCompList rraUpdateBasePartyGrpCompList = new RraUpdateBasePartyGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UpdateRemainingRiskAllowanceBaseRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Rra Update Base Party Grp Comp entries as {@link #noPartyRiskLimits()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = RRA_UPDATE_BASE_PARTY_GRP_COMP_OFFSET + (long) noPartyRiskLimits() * RraUpdateBasePartyGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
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
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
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
     * Rra Update Base Party Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noPartyRiskLimits()} counts
     */
    public RraUpdateBasePartyGrpCompList rraUpdateBasePartyGrpComp() {
        return rraUpdateBasePartyGrpCompList.wrap(buffer, offset + RRA_UPDATE_BASE_PARTY_GRP_COMP_OFFSET, noPartyRiskLimits());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", partitionId=").append(partitionId());
        builder.append(", noPartyRiskLimits=").append(noPartyRiskLimits());
        builder.append(", rraUpdateBasePartyGrpComp=[");
        RraUpdateBasePartyGrpCompList entries = rraUpdateBasePartyGrpComp();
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
