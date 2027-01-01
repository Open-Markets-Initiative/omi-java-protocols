package omi.flyweights.nextrade.nextrade.etp5level.nxtbinary.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.etp5level.nxtbinary.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.etp5level.nxtbinary.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.etp5level.nxtbinary.v2_12.types.Message;
import omi.flyweights.nextrade.nextrade.etp5level.nxtbinary.v2_12.types.TextView;

/**
 * Represents the SecuritiesQuoteMmLpQuotesIncluded5LevelMessage message from the Etp5Level protocol.
 *
 * <p>
 * Securities_Quote (MM/LP Quotes Included, 5 Level) Best Order Data on NXT Trading Items provided - MM/LP Quotes Included * 5 Level Best Order on Ask/Bid.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesQuoteMmLpQuotesIncluded5LevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Quote Mm Lp Quotes Included 5 Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 336;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 4;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 6;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #aDesignatedNumberForAnIssueFromKrx()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET = 20;

    /**
     * Where {@link #processingTimeOfTradingSystem()} starts, from the message's start.
     */
    public static final int PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET = 24;

    /**
     * Where {@link #askLevel1Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_PRICE_OFFSET = 36;

    /**
     * Where {@link #bidLevel1Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_PRICE_OFFSET = 44;

    /**
     * Where {@link #askLevel1Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_VOLUME_OFFSET = 52;

    /**
     * Where {@link #bidLevel1Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_VOLUME_OFFSET = 60;

    /**
     * Where {@link #lpAskLevel1Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_1_VOLUME_OFFSET = 68;

    /**
     * Where {@link #lpBidLevel1Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_1_VOLUME_OFFSET = 76;

    /**
     * Where {@link #askLevel2Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_PRICE_OFFSET = 84;

    /**
     * Where {@link #bidLevel2Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_PRICE_OFFSET = 92;

    /**
     * Where {@link #askLevel2Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_VOLUME_OFFSET = 100;

    /**
     * Where {@link #bidLevel2Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_VOLUME_OFFSET = 108;

    /**
     * Where {@link #lpAskLevel2Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_2_VOLUME_OFFSET = 116;

    /**
     * Where {@link #lpBidLevel2Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_2_VOLUME_OFFSET = 124;

    /**
     * Where {@link #askLevel3Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_PRICE_OFFSET = 132;

    /**
     * Where {@link #bidLevel3Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_PRICE_OFFSET = 140;

    /**
     * Where {@link #askLevel3Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_VOLUME_OFFSET = 148;

    /**
     * Where {@link #bidLevel3Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_VOLUME_OFFSET = 156;

    /**
     * Where {@link #lpAskLevel3Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_3_VOLUME_OFFSET = 164;

    /**
     * Where {@link #lpBidLevel3Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_3_VOLUME_OFFSET = 172;

    /**
     * Where {@link #askLevel4Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_PRICE_OFFSET = 180;

    /**
     * Where {@link #bidLevel4Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_PRICE_OFFSET = 188;

    /**
     * Where {@link #askLevel4Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_VOLUME_OFFSET = 196;

    /**
     * Where {@link #bidLevel4Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_VOLUME_OFFSET = 204;

    /**
     * Where {@link #lpAskLevel4Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_4_VOLUME_OFFSET = 212;

    /**
     * Where {@link #lpBidLevel4Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_4_VOLUME_OFFSET = 220;

    /**
     * Where {@link #askLevel5Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_PRICE_OFFSET = 228;

    /**
     * Where {@link #bidLevel5Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_PRICE_OFFSET = 236;

    /**
     * Where {@link #askLevel5Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_VOLUME_OFFSET = 244;

    /**
     * Where {@link #bidLevel5Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_VOLUME_OFFSET = 252;

    /**
     * Where {@link #lpAskLevel5Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_5_VOLUME_OFFSET = 260;

    /**
     * Where {@link #lpBidLevel5Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_5_VOLUME_OFFSET = 268;

    /**
     * Where {@link #totalAskVolume()} starts, from the message's start.
     */
    public static final int TOTAL_ASK_VOLUME_OFFSET = 276;

    /**
     * Where {@link #totalBidVolume()} starts, from the message's start.
     */
    public static final int TOTAL_BID_VOLUME_OFFSET = 284;

    /**
     * Where {@link #estimatedTradingPrice()} starts, from the message's start.
     */
    public static final int ESTIMATED_TRADING_PRICE_OFFSET = 292;

    /**
     * Where {@link #estimatedTradingVolume()} starts, from the message's start.
     */
    public static final int ESTIMATED_TRADING_VOLUME_OFFSET = 300;

    /**
     * Where {@link #midPrice()} starts, from the message's start.
     */
    public static final int MID_PRICE_OFFSET = 308;

    /**
     * Where {@link #totalMidPriceAskVolumeTotalAskVolumeOnMidPrice()} starts, from the message's start.
     */
    public static final int TOTAL_MID_PRICE_ASK_VOLUME_TOTAL_ASK_VOLUME_ON_MID_PRICE_OFFSET = 316;

    /**
     * Where {@link #totalMidPriceBidVolumeTotalBidVolumeOnMidPrice()} starts, from the message's start.
     */
    public static final int TOTAL_MID_PRICE_BID_VOLUME_TOTAL_BID_VOLUME_ON_MID_PRICE_OFFSET = 324;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 332;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesQuoteMmLpQuotesIncluded5LevelMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the value
     */
    public int messageSequenceNumber() {
        return Codec.getIntLE(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardId() {
        return boardIdView.wrap(buffer, offset + BOARD_ID_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardIdRaw() {
        return (Codec.getShortBE(buffer, offset + BOARD_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionId() {
        return sessionIdView.wrap(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionIdRaw() {
        return (Codec.getShortBE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * A designated number for each issue on a daily basis from KRX.
     *
     * @return the value
     */
    public int aDesignatedNumberForAnIssueFromKrx() {
        return Codec.getIntLE(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET);
    }

    /**
     * HHMMSSuuuuuu.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long processingTimeOfTradingSystem() {
        return Codec.getClock(buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12, "hhiissffffff");
    }

    /**
     * The best ask.
     *
     * @return the value
     */
    public double askLevel1Price() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + ASK_LEVEL_1_PRICE_OFFSET));
    }

    /**
     * The best bid.
     *
     * @return the value
     */
    public double bidLevel1Price() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + BID_LEVEL_1_PRICE_OFFSET));
    }

    /**
     * The best ask volume.
     *
     * @return the value
     */
    public long askLevel1Volume() {
        return Codec.getLongLE(buffer, offset + ASK_LEVEL_1_VOLUME_OFFSET);
    }

    /**
     * The best bid volume.
     *
     * @return the value
     */
    public long bidLevel1Volume() {
        return Codec.getLongLE(buffer, offset + BID_LEVEL_1_VOLUME_OFFSET);
    }

    /**
     * LP_The best ask volume.
     *
     * @return the value
     */
    public long lpAskLevel1Volume() {
        return Codec.getLongLE(buffer, offset + LP_ASK_LEVEL_1_VOLUME_OFFSET);
    }

    /**
     * LP_The best bid volume.
     *
     * @return the value
     */
    public long lpBidLevel1Volume() {
        return Codec.getLongLE(buffer, offset + LP_BID_LEVEL_1_VOLUME_OFFSET);
    }

    /**
     * The second highest ask price.
     *
     * @return the value
     */
    public double askLevel2Price() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + ASK_LEVEL_2_PRICE_OFFSET));
    }

    /**
     * The second lowest bid price.
     *
     * @return the value
     */
    public double bidLevel2Price() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + BID_LEVEL_2_PRICE_OFFSET));
    }

    /**
     * The second highest ask volume.
     *
     * @return the value
     */
    public long askLevel2Volume() {
        return Codec.getLongLE(buffer, offset + ASK_LEVEL_2_VOLUME_OFFSET);
    }

    /**
     * The second lowest bid volume.
     *
     * @return the value
     */
    public long bidLevel2Volume() {
        return Codec.getLongLE(buffer, offset + BID_LEVEL_2_VOLUME_OFFSET);
    }

    /**
     * LP_The second highest ask volume.
     *
     * @return the value
     */
    public long lpAskLevel2Volume() {
        return Codec.getLongLE(buffer, offset + LP_ASK_LEVEL_2_VOLUME_OFFSET);
    }

    /**
     * LP_The second lowest bid volume.
     *
     * @return the value
     */
    public long lpBidLevel2Volume() {
        return Codec.getLongLE(buffer, offset + LP_BID_LEVEL_2_VOLUME_OFFSET);
    }

    /**
     * The third highest ask price.
     *
     * @return the value
     */
    public double askLevel3Price() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + ASK_LEVEL_3_PRICE_OFFSET));
    }

    /**
     * The third lowest bid price.
     *
     * @return the value
     */
    public double bidLevel3Price() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + BID_LEVEL_3_PRICE_OFFSET));
    }

    /**
     * The third highest ask volume.
     *
     * @return the value
     */
    public long askLevel3Volume() {
        return Codec.getLongLE(buffer, offset + ASK_LEVEL_3_VOLUME_OFFSET);
    }

    /**
     * The third lowest bid volume.
     *
     * @return the value
     */
    public long bidLevel3Volume() {
        return Codec.getLongLE(buffer, offset + BID_LEVEL_3_VOLUME_OFFSET);
    }

    /**
     * LP_The third highest ask volume.
     *
     * @return the value
     */
    public long lpAskLevel3Volume() {
        return Codec.getLongLE(buffer, offset + LP_ASK_LEVEL_3_VOLUME_OFFSET);
    }

    /**
     * LP_The third lowest bid volume.
     *
     * @return the value
     */
    public long lpBidLevel3Volume() {
        return Codec.getLongLE(buffer, offset + LP_BID_LEVEL_3_VOLUME_OFFSET);
    }

    /**
     * The fourth highest ask price.
     *
     * @return the value
     */
    public double askLevel4Price() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + ASK_LEVEL_4_PRICE_OFFSET));
    }

    /**
     * The fourth lowest bid price.
     *
     * @return the value
     */
    public double bidLevel4Price() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + BID_LEVEL_4_PRICE_OFFSET));
    }

    /**
     * The fourth highest ask volume.
     *
     * @return the value
     */
    public long askLevel4Volume() {
        return Codec.getLongLE(buffer, offset + ASK_LEVEL_4_VOLUME_OFFSET);
    }

    /**
     * The fourth lowest bid volume.
     *
     * @return the value
     */
    public long bidLevel4Volume() {
        return Codec.getLongLE(buffer, offset + BID_LEVEL_4_VOLUME_OFFSET);
    }

    /**
     * LP_The fourth highest ask volume.
     *
     * @return the value
     */
    public long lpAskLevel4Volume() {
        return Codec.getLongLE(buffer, offset + LP_ASK_LEVEL_4_VOLUME_OFFSET);
    }

    /**
     * LP_The fourth lowest bid volume.
     *
     * @return the value
     */
    public long lpBidLevel4Volume() {
        return Codec.getLongLE(buffer, offset + LP_BID_LEVEL_4_VOLUME_OFFSET);
    }

    /**
     * The fifth highest ask price.
     *
     * @return the value
     */
    public double askLevel5Price() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + ASK_LEVEL_5_PRICE_OFFSET));
    }

    /**
     * The fifth lowest bid price.
     *
     * @return the value
     */
    public double bidLevel5Price() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + BID_LEVEL_5_PRICE_OFFSET));
    }

    /**
     * The fifth highest ask volume.
     *
     * @return the value
     */
    public long askLevel5Volume() {
        return Codec.getLongLE(buffer, offset + ASK_LEVEL_5_VOLUME_OFFSET);
    }

    /**
     * The fifth lowest bid volume.
     *
     * @return the value
     */
    public long bidLevel5Volume() {
        return Codec.getLongLE(buffer, offset + BID_LEVEL_5_VOLUME_OFFSET);
    }

    /**
     * LP_The fifth highest ask volume.
     *
     * @return the value
     */
    public long lpAskLevel5Volume() {
        return Codec.getLongLE(buffer, offset + LP_ASK_LEVEL_5_VOLUME_OFFSET);
    }

    /**
     * LP_The fifth lowest bid volume.
     *
     * @return the value
     */
    public long lpBidLevel5Volume() {
        return Codec.getLongLE(buffer, offset + LP_BID_LEVEL_5_VOLUME_OFFSET);
    }

    /**
     * Total ask volume on Closing Price Trading.
     *
     * @return the value
     */
    public long totalAskVolume() {
        return Codec.getLongLE(buffer, offset + TOTAL_ASK_VOLUME_OFFSET);
    }

    /**
     * Total bid volume on Closing Price Trading.
     *
     * @return the value
     */
    public long totalBidVolume() {
        return Codec.getLongLE(buffer, offset + TOTAL_BID_VOLUME_OFFSET);
    }

    /**
     * An estimated trading price before the single price trade session.
     *
     * @return the value
     */
    public double estimatedTradingPrice() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + ESTIMATED_TRADING_PRICE_OFFSET));
    }

    /**
     * An estimated trading volume before the single price trade session.
     *
     * @return the value
     */
    public long estimatedTradingVolume() {
        return Codec.getLongLE(buffer, offset + ESTIMATED_TRADING_VOLUME_OFFSET);
    }

    /**
     * Average price of NXT BBO with midpoint quote effectiveness(truncation of decimal places).
     *
     * @return the value
     */
    public double midPrice() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + MID_PRICE_OFFSET));
    }

    /**
     * Total quantity of ask midpoint quotes.
     *
     * @return the value
     */
    public long totalMidPriceAskVolumeTotalAskVolumeOnMidPrice() {
        return Codec.getLongLE(buffer, offset + TOTAL_MID_PRICE_ASK_VOLUME_TOTAL_ASK_VOLUME_ON_MID_PRICE_OFFSET);
    }

    /**
     * Total quantity of bid midpoint quotes.
     *
     * @return the value
     */
    public long totalMidPriceBidVolumeTotalBidVolumeOnMidPrice() {
        return Codec.getLongLE(buffer, offset + TOTAL_MID_PRICE_BID_VOLUME_TOTAL_BID_VOLUME_ON_MID_PRICE_OFFSET);
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the value
     */
    public int endKeyword() {
        return Codec.getIntLE(buffer, offset + END_KEYWORD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=").append(messageSequenceNumber());
        builder.append(", boardId=").append(boardId());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssueFromKrx=").append(aDesignatedNumberForAnIssueFromKrx());
        builder.append(", processingTimeOfTradingSystem=");
        Codec.appendText(builder, buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12);
        builder.append(", askLevel1Price=").append(askLevel1Price());
        builder.append(", bidLevel1Price=").append(bidLevel1Price());
        builder.append(", askLevel1Volume=").append(askLevel1Volume());
        builder.append(", bidLevel1Volume=").append(bidLevel1Volume());
        builder.append(", lpAskLevel1Volume=").append(lpAskLevel1Volume());
        builder.append(", lpBidLevel1Volume=").append(lpBidLevel1Volume());
        builder.append(", askLevel2Price=").append(askLevel2Price());
        builder.append(", bidLevel2Price=").append(bidLevel2Price());
        builder.append(", askLevel2Volume=").append(askLevel2Volume());
        builder.append(", bidLevel2Volume=").append(bidLevel2Volume());
        builder.append(", lpAskLevel2Volume=").append(lpAskLevel2Volume());
        builder.append(", lpBidLevel2Volume=").append(lpBidLevel2Volume());
        builder.append(", askLevel3Price=").append(askLevel3Price());
        builder.append(", bidLevel3Price=").append(bidLevel3Price());
        builder.append(", askLevel3Volume=").append(askLevel3Volume());
        builder.append(", bidLevel3Volume=").append(bidLevel3Volume());
        builder.append(", lpAskLevel3Volume=").append(lpAskLevel3Volume());
        builder.append(", lpBidLevel3Volume=").append(lpBidLevel3Volume());
        builder.append(", askLevel4Price=").append(askLevel4Price());
        builder.append(", bidLevel4Price=").append(bidLevel4Price());
        builder.append(", askLevel4Volume=").append(askLevel4Volume());
        builder.append(", bidLevel4Volume=").append(bidLevel4Volume());
        builder.append(", lpAskLevel4Volume=").append(lpAskLevel4Volume());
        builder.append(", lpBidLevel4Volume=").append(lpBidLevel4Volume());
        builder.append(", askLevel5Price=").append(askLevel5Price());
        builder.append(", bidLevel5Price=").append(bidLevel5Price());
        builder.append(", askLevel5Volume=").append(askLevel5Volume());
        builder.append(", bidLevel5Volume=").append(bidLevel5Volume());
        builder.append(", lpAskLevel5Volume=").append(lpAskLevel5Volume());
        builder.append(", lpBidLevel5Volume=").append(lpBidLevel5Volume());
        builder.append(", totalAskVolume=").append(totalAskVolume());
        builder.append(", totalBidVolume=").append(totalBidVolume());
        builder.append(", estimatedTradingPrice=").append(estimatedTradingPrice());
        builder.append(", estimatedTradingVolume=").append(estimatedTradingVolume());
        builder.append(", midPrice=").append(midPrice());
        builder.append(", totalMidPriceAskVolumeTotalAskVolumeOnMidPrice=").append(totalMidPriceAskVolumeTotalAskVolumeOnMidPrice());
        builder.append(", totalMidPriceBidVolumeTotalBidVolumeOnMidPrice=").append(totalMidPriceBidVolumeTotalBidVolumeOnMidPrice());
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
