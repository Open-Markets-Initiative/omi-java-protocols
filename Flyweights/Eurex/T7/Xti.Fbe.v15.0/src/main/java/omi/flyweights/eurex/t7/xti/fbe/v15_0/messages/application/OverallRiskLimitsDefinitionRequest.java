package omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.RiskLimitTypesGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.RiskLimitTypesGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.TextView;

/**
 * Represents the OverallRiskLimitsDefinitionRequest message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OverallRiskLimitsDefinitionRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Overall Risk Limits Definition Request";

    /**
     * The least length of the message in bytes, with no Risk Limit Types Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 42;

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
     * Where {@link #partyIdSponsoredAccessUnit()} starts, from the message's start.
     */
    public static final int PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET = 18;

    /**
     * Where {@link #throttleTimeInterval()} starts, from the message's start.
     */
    public static final int THROTTLE_TIME_INTERVAL_OFFSET = 26;

    /**
     * Where {@link #noRiskLimitTypes()} starts, from the message's start.
     */
    public static final int NO_RISK_LIMIT_TYPES_OFFSET = 34;

    /**
     * Where {@link #riskLimitTypesGrpComp()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_TYPES_GRP_COMP_OFFSET = 42;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final RiskLimitTypesGrpCompList riskLimitTypesGrpCompList = new RiskLimitTypesGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OverallRiskLimitsDefinitionRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Risk Limit Types Grp Comp entries as {@link #noRiskLimitTypes()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = RISK_LIMIT_TYPES_GRP_COMP_OFFSET + (long) noRiskLimitTypes() * RiskLimitTypesGrpCompEntry.BYTE_LENGTH;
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
     * Party Id Sponsored Access Unit
     *
     * @return the value
     */
    public long partyIdSponsoredAccessUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Throttle Time Interval
     *
     * @return the value
     */
    public long throttleTimeInterval() {
        return Codec.getLongLE(buffer, offset + THROTTLE_TIME_INTERVAL_OFFSET);
    }

    /**
     * No Risk Limit Types
     *
     * @return the value
     */
    public short noRiskLimitTypes() {
        return (short) (buffer.getByte(offset + NO_RISK_LIMIT_TYPES_OFFSET) & 0xFF);
    }

    /**
     * Risk Limit Types Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noRiskLimitTypes()} counts
     */
    public RiskLimitTypesGrpCompList riskLimitTypesGrpComp() {
        return riskLimitTypesGrpCompList.wrap(buffer, offset + RISK_LIMIT_TYPES_GRP_COMP_OFFSET, (int) noRiskLimitTypes());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", partyIdSponsoredAccessUnit=").append(partyIdSponsoredAccessUnit());
        builder.append(", throttleTimeInterval=").append(throttleTimeInterval());
        builder.append(", noRiskLimitTypes=").append(noRiskLimitTypes());
        builder.append(", riskLimitTypesGrpComp=[");
        RiskLimitTypesGrpCompList entries = riskLimitTypesGrpComp();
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
