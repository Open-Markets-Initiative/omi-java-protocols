package omi.flyweights.eurex.t7.eti.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.MmRiskLimitActionType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.TextView;

/**
 * Represents the MmParameterDefinitionRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MmParameterDefinitionRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mm Parameter Definition Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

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
     * Where {@link #exposureDuration()} starts, from the message's start.
     */
    public static final int EXPOSURE_DURATION_OFFSET = 18;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 26;

    /**
     * The decimal places of {@link #cumQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CUM_QTY_DECIMALS = 4;

    /**
     * Where {@link #delta()} starts, from the message's start.
     */
    public static final int DELTA_OFFSET = 34;

    /**
     * The decimal places of {@link #delta()}: its raw integer is the value times ten to this power.
     */
    public static final int DELTA_DECIMALS = 4;

    /**
     * Where {@link #vega()} starts, from the message's start.
     */
    public static final int VEGA_OFFSET = 42;

    /**
     * The decimal places of {@link #vega()}: its raw integer is the value times ten to this power.
     */
    public static final int VEGA_DECIMALS = 4;

    /**
     * Where {@link #mmRiskLimitActionType()} starts, from the message's start.
     */
    public static final int MM_RISK_LIMIT_ACTION_TYPE_OFFSET = 50;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 54;

    /**
     * Where {@link #targetPartyIdSessionId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_SESSION_ID_OFFSET = 58;

    /**
     * Where {@link #pctCount()} starts, from the message's start.
     */
    public static final int PCT_COUNT_OFFSET = 62;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MmParameterDefinitionRequest() {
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
     * Exposure Duration
     *
     * @return the value
     */
    public long exposureDuration() {
        return Codec.getLongLE(buffer, offset + EXPOSURE_DURATION_OFFSET);
    }

    /**
     * Cum Qty
     *
     * @return the raw integer, the value times ten to the power of CUM_QTY_DECIMALS
     */
    public long cumQty() {
        return Codec.getLongLE(buffer, offset + CUM_QTY_OFFSET);
    }

    /**
     * Delta
     *
     * @return the raw integer, the value times ten to the power of DELTA_DECIMALS
     */
    public long delta() {
        return Codec.getLongLE(buffer, offset + DELTA_OFFSET);
    }

    /**
     * Vega
     *
     * @return the raw integer, the value times ten to the power of VEGA_DECIMALS
     */
    public long vega() {
        return Codec.getLongLE(buffer, offset + VEGA_OFFSET);
    }

    /**
     * Mm Risk Limit Action Type
     *
     * @return the value, or null when the protocol declares none for {@link #mmRiskLimitActionTypeRaw()}
     */
    public MmRiskLimitActionType mmRiskLimitActionType() {
        return MmRiskLimitActionType.get(mmRiskLimitActionTypeRaw());
    }

    /**
     * Mm Risk Limit Action Type
     *
     * @return the value as it was sent
     */
    public short mmRiskLimitActionTypeRaw() {
        return (short) (buffer.getByte(offset + MM_RISK_LIMIT_ACTION_TYPE_OFFSET) & 0xFF);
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
     * Target Party Id Session Id
     *
     * @return the value
     */
    public long targetPartyIdSessionId() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Pct Count
     *
     * @return the value
     */
    public int pctCount() {
        return Codec.getIntLE(buffer, offset + PCT_COUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", exposureDuration=").append(exposureDuration());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", delta=").append(delta());
        builder.append(", vega=").append(vega());
        MmRiskLimitActionType mmRiskLimitActionType = mmRiskLimitActionType();
        if (mmRiskLimitActionType == null) {
            builder.append(", mmRiskLimitActionType=").append(mmRiskLimitActionTypeRaw());
        }
        else {
            builder.append(", mmRiskLimitActionType=").append(mmRiskLimitActionType.name());
        }
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", targetPartyIdSessionId=").append(targetPartyIdSessionId());
        builder.append(", pctCount=").append(pctCount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
