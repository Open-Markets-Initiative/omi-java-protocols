package omi.flyweights.eurex.t7.eti.fbe.v10_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.RiskLimitPlatform;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.TextView;

/**
 * Represents the InquirePreTradeRiskLimitsRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InquirePreTradeRiskLimitsRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Inquire Pre Trade Risk Limits Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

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
     * Where {@link #partyExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_UNIT_OFFSET = 23;

    /**
     * Where {@link #riskLimitGroup()} starts, from the message's start.
     */
    public static final int RISK_LIMIT_GROUP_OFFSET = 28;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView partyExecutingUnitView = new TextView(5, (byte) ' ', false, true);

    private final TextView riskLimitGroupView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InquirePreTradeRiskLimitsRequest() {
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
     * Party Executing Unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingUnit() {
        return partyExecutingUnitView.wrap(buffer, offset + PARTY_EXECUTING_UNIT_OFFSET);
    }

    /**
     * Party Executing Unit
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingUnitRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_EXECUTING_UNIT_OFFSET);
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
        builder.append(", partyExecutingUnit=").append(partyExecutingUnit());
        builder.append(", riskLimitGroup=").append(riskLimitGroup());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
