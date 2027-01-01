package omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.EnlightRfqAvgRespRateRanking;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.EnlightRfqAvgRespTimeRanking;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.EurexVolumeRanking;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.TradeToQuoteRatioRanking;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.TextView;

/**
 * Represents the SrqsInquireSmartRespondentRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SrqsInquireSmartRespondentRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Srqs Inquire Smart Respondent Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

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
     * Where {@link #eurexVolumeRanking()} starts, from the message's start.
     */
    public static final int EUREX_VOLUME_RANKING_OFFSET = 22;

    /**
     * Where {@link #enlightRfqAvgRespTimeRanking()} starts, from the message's start.
     */
    public static final int ENLIGHT_RFQ_AVG_RESP_TIME_RANKING_OFFSET = 23;

    /**
     * Where {@link #enlightRfqAvgRespRateRanking()} starts, from the message's start.
     */
    public static final int ENLIGHT_RFQ_AVG_RESP_RATE_RANKING_OFFSET = 24;

    /**
     * Where {@link #tradeToQuoteRatioRanking()} starts, from the message's start.
     */
    public static final int TRADE_TO_QUOTE_RATIO_RANKING_OFFSET = 25;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SrqsInquireSmartRespondentRequest() {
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
     * Eurex Volume Ranking
     *
     * @return the value, or null when the protocol declares none for {@link #eurexVolumeRankingRaw()}
     */
    public EurexVolumeRanking eurexVolumeRanking() {
        return EurexVolumeRanking.get(eurexVolumeRankingRaw());
    }

    /**
     * Eurex Volume Ranking
     *
     * @return the value as it was sent
     */
    public short eurexVolumeRankingRaw() {
        return (short) (buffer.getByte(offset + EUREX_VOLUME_RANKING_OFFSET) & 0xFF);
    }

    /**
     * Enlight Rfq Avg Resp Time Ranking
     *
     * @return the value, or null when the protocol declares none for {@link #enlightRfqAvgRespTimeRankingRaw()}
     */
    public EnlightRfqAvgRespTimeRanking enlightRfqAvgRespTimeRanking() {
        return EnlightRfqAvgRespTimeRanking.get(enlightRfqAvgRespTimeRankingRaw());
    }

    /**
     * Enlight Rfq Avg Resp Time Ranking
     *
     * @return the value as it was sent
     */
    public short enlightRfqAvgRespTimeRankingRaw() {
        return (short) (buffer.getByte(offset + ENLIGHT_RFQ_AVG_RESP_TIME_RANKING_OFFSET) & 0xFF);
    }

    /**
     * Enlight Rfq Avg Resp Rate Ranking
     *
     * @return the value, or null when the protocol declares none for {@link #enlightRfqAvgRespRateRankingRaw()}
     */
    public EnlightRfqAvgRespRateRanking enlightRfqAvgRespRateRanking() {
        return EnlightRfqAvgRespRateRanking.get(enlightRfqAvgRespRateRankingRaw());
    }

    /**
     * Enlight Rfq Avg Resp Rate Ranking
     *
     * @return the value as it was sent
     */
    public short enlightRfqAvgRespRateRankingRaw() {
        return (short) (buffer.getByte(offset + ENLIGHT_RFQ_AVG_RESP_RATE_RANKING_OFFSET) & 0xFF);
    }

    /**
     * Trade To Quote Ratio Ranking
     *
     * @return the value, or null when the protocol declares none for {@link #tradeToQuoteRatioRankingRaw()}
     */
    public TradeToQuoteRatioRanking tradeToQuoteRatioRanking() {
        return TradeToQuoteRatioRanking.get(tradeToQuoteRatioRankingRaw());
    }

    /**
     * Trade To Quote Ratio Ranking
     *
     * @return the value as it was sent
     */
    public short tradeToQuoteRatioRankingRaw() {
        return (short) (buffer.getByte(offset + TRADE_TO_QUOTE_RATIO_RANKING_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        EurexVolumeRanking eurexVolumeRanking = eurexVolumeRanking();
        if (eurexVolumeRanking == null) {
            builder.append(", eurexVolumeRanking=").append(eurexVolumeRankingRaw());
        }
        else {
            builder.append(", eurexVolumeRanking=").append(eurexVolumeRanking.name());
        }
        EnlightRfqAvgRespTimeRanking enlightRfqAvgRespTimeRanking = enlightRfqAvgRespTimeRanking();
        if (enlightRfqAvgRespTimeRanking == null) {
            builder.append(", enlightRfqAvgRespTimeRanking=").append(enlightRfqAvgRespTimeRankingRaw());
        }
        else {
            builder.append(", enlightRfqAvgRespTimeRanking=").append(enlightRfqAvgRespTimeRanking.name());
        }
        EnlightRfqAvgRespRateRanking enlightRfqAvgRespRateRanking = enlightRfqAvgRespRateRanking();
        if (enlightRfqAvgRespRateRanking == null) {
            builder.append(", enlightRfqAvgRespRateRanking=").append(enlightRfqAvgRespRateRankingRaw());
        }
        else {
            builder.append(", enlightRfqAvgRespRateRanking=").append(enlightRfqAvgRespRateRanking.name());
        }
        TradeToQuoteRatioRanking tradeToQuoteRatioRanking = tradeToQuoteRatioRanking();
        if (tradeToQuoteRatioRanking == null) {
            builder.append(", tradeToQuoteRatioRanking=").append(tradeToQuoteRatioRankingRaw());
        }
        else {
            builder.append(", tradeToQuoteRatioRanking=").append(tradeToQuoteRatioRanking.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
