package omi.flyweights.eurex.t7.eti.fbe.v10_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v10_1.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v10_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v10_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v10_1.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v10_1.types.TextView;

/**
 * Represents the ReverseTesTradeRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReverseTesTradeRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reverse Tes Trade Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 194;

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
     * Where {@link #packageId()} starts, from the message's start.
     */
    public static final int PACKAGE_ID_OFFSET = 22;

    /**
     * Where {@link #tesExecId()} starts, from the message's start.
     */
    public static final int TES_EXEC_ID_OFFSET = 26;

    /**
     * Where {@link #relatedMarketSegmentId()} starts, from the message's start.
     */
    public static final int RELATED_MARKET_SEGMENT_ID_OFFSET = 30;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 34;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 36;

    /**
     * Where {@link #reversalReasonText()} starts, from the message's start.
     */
    public static final int REVERSAL_REASON_TEXT_OFFSET = 56;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView reversalReasonTextView = new TextView(132, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReverseTesTradeRequest() {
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
     * Package Id
     *
     * @return the value
     */
    public long packageId() {
        return Codec.getIntLE(buffer, offset + PACKAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Tes Exec Id
     *
     * @return the value
     */
    public long tesExecId() {
        return Codec.getIntLE(buffer, offset + TES_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Related Market Segment Id
     *
     * @return the value
     */
    public int relatedMarketSegmentId() {
        return Codec.getIntLE(buffer, offset + RELATED_MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Trd Type
     *
     * @return the value, or null when the protocol declares none for {@link #trdTypeRaw()}
     */
    public TrdType trdType() {
        return TrdType.get(trdTypeRaw());
    }

    /**
     * Trd Type
     *
     * @return the value as it was sent
     */
    public int trdTypeRaw() {
        return Codec.getShortLE(buffer, offset + TRD_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Reversal Reason Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reversalReasonText() {
        return reversalReasonTextView.wrap(buffer, offset + REVERSAL_REASON_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", packageId=").append(packageId());
        builder.append(", tesExecId=").append(tesExecId());
        builder.append(", relatedMarketSegmentId=").append(relatedMarketSegmentId());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", reversalReasonText=").append(reversalReasonText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
