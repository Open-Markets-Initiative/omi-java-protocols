package omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.PartyDetailStatus;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.RiskLimitGroupStatus;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.enums.RiskLimitPlatform;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.RiskLimitAmountGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.groups.RiskLimitAmountGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.TextView;

/**
 * Represents the PreTradeRiskLimitsDefinitionRequest message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PreTradeRiskLimitsDefinitionRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Pre Trade Risk Limits Definition Request";

    /**
     * The least length of the message in bytes, with no Risk Limit Amount Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 34;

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
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 18;

    /**
     * Where {@link #riskLimitPlatform()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_PLATFORM_OFFSET = 22;

    /**
     * Where {@link #noRiskLimitAmount()} starts, from the message's start.
     */
    public static final int NO_RISK_LIMIT_AMOUNT_OFFSET = 23;

    /**
     * Where {@link #partyDetailStatus()} starts, from the message's start.
     */
    public static final int PARTY_DETAIL_STATUS_OFFSET = 24;

    /**
     * Where {@link #riskLimitGroupStatus()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_GROUP_STATUS_OFFSET = 25;

    /**
     * Where {@link #riskLimitGroup()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_GROUP_OFFSET = 26;

    /**
     * Where {@link #partyDetailExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_DETAIL_EXECUTING_UNIT_OFFSET = 29;

    /**
     * Where {@link #riskLimitAmountGrpComp()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_AMOUNT_GRP_COMP_OFFSET = 34;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView riskLimitGroupView = new TextView(3, (byte) ' ', false, true);

    private final TextView partyDetailExecutingUnitView = new TextView(5, (byte) ' ', false, true);

    private final RiskLimitAmountGrpCompList riskLimitAmountGrpCompList = new RiskLimitAmountGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PreTradeRiskLimitsDefinitionRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Risk Limit Amount Grp Comp entries as {@link #noRiskLimitAmount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = RISK_LIMIT_AMOUNT_GRP_COMP_OFFSET + (long) noRiskLimitAmount() * RiskLimitAmountGrpCompEntry.BYTE_LENGTH;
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Risk Limit Platform
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitPlatformRaw()}
     */
    public RiskLimitPlatform riskLimitPlatform() {
        return RiskLimitPlatform.get(riskLimitPlatformRaw());
    }

    /**
     * Risk Limit Platform
     *
     * @return the value as it was sent
     */
    public short riskLimitPlatformRaw() {
        return (short) (buffer.getByte(offset + RISK_LIMIT_PLATFORM_OFFSET) & 0xFF);
    }

    /**
     * No Risk Limit Amount
     *
     * @return the value
     */
    public short noRiskLimitAmount() {
        return (short) (buffer.getByte(offset + NO_RISK_LIMIT_AMOUNT_OFFSET) & 0xFF);
    }

    /**
     * Party Detail Status
     *
     * @return the value, or null when the protocol declares none for {@link #partyDetailStatusRaw()}
     */
    public PartyDetailStatus partyDetailStatus() {
        return PartyDetailStatus.get(partyDetailStatusRaw());
    }

    /**
     * Party Detail Status
     *
     * @return the value as it was sent
     */
    public short partyDetailStatusRaw() {
        return (short) (buffer.getByte(offset + PARTY_DETAIL_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Risk Limit Group Status
     *
     * @return the value, or null when the protocol declares none for {@link #riskLimitGroupStatusRaw()}
     */
    public RiskLimitGroupStatus riskLimitGroupStatus() {
        return RiskLimitGroupStatus.get(riskLimitGroupStatusRaw());
    }

    /**
     * Risk Limit Group Status
     *
     * @return the value as it was sent
     */
    public short riskLimitGroupStatusRaw() {
        return (short) (buffer.getByte(offset + RISK_LIMIT_GROUP_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Risk Limit Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskLimitGroup() {
        return riskLimitGroupView.wrap(buffer, offset + RISK_LIMIT_GROUP_OFFSET);
    }

    /**
     * Risk Limit Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long riskLimitGroupRaw() {
        return Codec.getUnsigned3BE(buffer, offset + RISK_LIMIT_GROUP_OFFSET);
    }

    /**
     * Party Detail Executing Unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyDetailExecutingUnit() {
        return partyDetailExecutingUnitView.wrap(buffer, offset + PARTY_DETAIL_EXECUTING_UNIT_OFFSET);
    }

    /**
     * Party Detail Executing Unit
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyDetailExecutingUnitRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_DETAIL_EXECUTING_UNIT_OFFSET);
    }

    /**
     * Risk Limit Amount Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noRiskLimitAmount()} counts
     */
    public RiskLimitAmountGrpCompList riskLimitAmountGrpComp() {
        return riskLimitAmountGrpCompList.wrap(buffer, offset + RISK_LIMIT_AMOUNT_GRP_COMP_OFFSET, (int) noRiskLimitAmount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        RiskLimitPlatform riskLimitPlatform = riskLimitPlatform();
        if (riskLimitPlatform == null) {
            builder.append(", riskLimitPlatform=").append(riskLimitPlatformRaw());
        }
        else {
            builder.append(", riskLimitPlatform=").append(riskLimitPlatform.name());
        }
        builder.append(", noRiskLimitAmount=").append(noRiskLimitAmount());
        PartyDetailStatus partyDetailStatus = partyDetailStatus();
        if (partyDetailStatus == null) {
            builder.append(", partyDetailStatus=").append(partyDetailStatusRaw());
        }
        else {
            builder.append(", partyDetailStatus=").append(partyDetailStatus.name());
        }
        RiskLimitGroupStatus riskLimitGroupStatus = riskLimitGroupStatus();
        if (riskLimitGroupStatus == null) {
            builder.append(", riskLimitGroupStatus=").append(riskLimitGroupStatusRaw());
        }
        else {
            builder.append(", riskLimitGroupStatus=").append(riskLimitGroupStatus.name());
        }
        builder.append(", riskLimitGroup=").append(riskLimitGroup());
        builder.append(", partyDetailExecutingUnit=").append(partyDetailExecutingUnit());
        builder.append(", riskLimitAmountGrpComp=[");
        RiskLimitAmountGrpCompList entries = riskLimitAmountGrpComp();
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
