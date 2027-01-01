package omi.flyweights.nextrade.nextrade.stock5level.nxtascii.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.stock5level.nxtascii.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.stock5level.nxtascii.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.stock5level.nxtascii.v2_12.types.Message;
import omi.flyweights.nextrade.nextrade.stock5level.nxtascii.v2_12.types.TextView;

/**
 * Represents the MarketOperationTsPlusQuote5LevelMessage message from the Stock5Level protocol.
 *
 * <p>
 * Market Operation TS with Best Order on NXT trading items - MM/LP Quotes Excluded The data is provided per an issue if a Market Operation Trading session event occurs and Best Order changes. * 5 Level.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketOperationTsPlusQuote5LevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Operation Ts Plus Quote 5 Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 375;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 8;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 10;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 12;

    /**
     * Where {@link #aDesignatedNumberForAnIssueFromKrx()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET = 24;

    /**
     * Where {@link #processingTimeOfTradingSystem()} starts, from the message's start.
     */
    public static final int PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET = 30;

    /**
     * Where {@link #boardEventId()} starts, from the message's start.
     */
    public static final int BOARD_EVENT_ID_OFFSET = 42;

    /**
     * Where {@link #startTimeOfABoardEvent()} starts, from the message's start.
     */
    public static final int START_TIME_OF_A_BOARD_EVENT_OFFSET = 45;

    /**
     * Where {@link #boardEventGroupCode()} starts, from the message's start.
     */
    public static final int BOARD_EVENT_GROUP_CODE_OFFSET = 54;

    /**
     * Where {@link #tradingHaltReasonCode()} starts, from the message's start.
     */
    public static final int TRADING_HALT_REASON_CODE_OFFSET = 59;

    /**
     * Where {@link #askLevel1Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_PRICE_OFFSET = 62;

    /**
     * Where {@link #bidLevel1Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_PRICE_OFFSET = 73;

    /**
     * Where {@link #askLevel1Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_VOLUME_OFFSET = 84;

    /**
     * Where {@link #bidLevel1Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_VOLUME_OFFSET = 96;

    /**
     * Where {@link #askLevel2Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_PRICE_OFFSET = 108;

    /**
     * Where {@link #bidLevel2Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_PRICE_OFFSET = 119;

    /**
     * Where {@link #askLevel2Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_VOLUME_OFFSET = 130;

    /**
     * Where {@link #bidLevel2Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_VOLUME_OFFSET = 142;

    /**
     * Where {@link #askLevel3Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_PRICE_OFFSET = 154;

    /**
     * Where {@link #bidLevel3Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_PRICE_OFFSET = 165;

    /**
     * Where {@link #askLevel3Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_VOLUME_OFFSET = 176;

    /**
     * Where {@link #bidLevel3Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_VOLUME_OFFSET = 188;

    /**
     * Where {@link #askLevel4Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_PRICE_OFFSET = 200;

    /**
     * Where {@link #bidLevel4Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_PRICE_OFFSET = 211;

    /**
     * Where {@link #askLevel4Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_VOLUME_OFFSET = 222;

    /**
     * Where {@link #bidLevel4Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_VOLUME_OFFSET = 234;

    /**
     * Where {@link #askLevel5Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_PRICE_OFFSET = 246;

    /**
     * Where {@link #bidLevel5Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_PRICE_OFFSET = 257;

    /**
     * Where {@link #askLevel5Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_VOLUME_OFFSET = 268;

    /**
     * Where {@link #bidLevel5Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_VOLUME_OFFSET = 280;

    /**
     * Where {@link #totalAskVolumeLevel()} starts, from the message's start.
     */
    public static final int TOTAL_ASK_VOLUME_LEVEL_OFFSET = 292;

    /**
     * Where {@link #totalBidVolumeLevel()} starts, from the message's start.
     */
    public static final int TOTAL_BID_VOLUME_LEVEL_OFFSET = 304;

    /**
     * Where {@link #estimatedTradingPrice()} starts, from the message's start.
     */
    public static final int ESTIMATED_TRADING_PRICE_OFFSET = 316;

    /**
     * Where {@link #estimatedTradingVolume()} starts, from the message's start.
     */
    public static final int ESTIMATED_TRADING_VOLUME_OFFSET = 327;

    /**
     * Where {@link #midPrice()} starts, from the message's start.
     */
    public static final int MID_PRICE_OFFSET = 339;

    /**
     * Where {@link #totalMidPriceAskVolumeTotalAskVolumeOnMidPrice()} starts, from the message's start.
     */
    public static final int TOTAL_MID_PRICE_ASK_VOLUME_TOTAL_ASK_VOLUME_ON_MID_PRICE_OFFSET = 350;

    /**
     * Where {@link #totalMidPriceBidVolumeTotalBidVolumeOnMidPrice()} starts, from the message's start.
     */
    public static final int TOTAL_MID_PRICE_BID_VOLUME_TOTAL_BID_VOLUME_ON_MID_PRICE_OFFSET = 362;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 374;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView boardEventIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView startTimeOfABoardEventView = new TextView(9, (byte) ' ', false, true);

    private final TextView tradingHaltReasonCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketOperationTsPlusQuote5LevelMessage() {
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
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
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
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssueFromKrx() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET, 6);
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
     * An ID indicates an event that occurs on a Board in a designated time.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardEventId() {
        return boardEventIdView.wrap(buffer, offset + BOARD_EVENT_ID_OFFSET);
    }

    /**
     * An ID indicates an event that occurs on a Board in a designated time.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardEventIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BOARD_EVENT_ID_OFFSET);
    }

    /**
     * The time when a Board Event occurs.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView startTimeOfABoardEvent() {
        return startTimeOfABoardEventView.wrap(buffer, offset + START_TIME_OF_A_BOARD_EVENT_OFFSET);
    }

    /**
     * Board Event Group Code (Bitwise operation) ▦▦ Code ▦▦ 1: A regular Issue (not an issue on the last trading day) 2: An issue on the Last trading day 4: A regular issue (not a unit trading issue) 8: Uni.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long boardEventGroupCode() {
        return Codec.getDigits(buffer, offset + BOARD_EVENT_GROUP_CODE_OFFSET, 5);
    }

    /**
     * Trading Halt Reason Code X01: Market Administrative from NXT X99: Request from KRX 1XX~301: KOSPI 6XX: KOSDAQ.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingHaltReasonCode() {
        return tradingHaltReasonCodeView.wrap(buffer, offset + TRADING_HALT_REASON_CODE_OFFSET);
    }

    /**
     * Trading Halt Reason Code X01: Market Administrative from NXT X99: Request from KRX 1XX~301: KOSPI 6XX: KOSDAQ.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingHaltReasonCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_HALT_REASON_CODE_OFFSET);
    }

    /**
     * The best ask.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel1Price() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_1_PRICE_OFFSET, 11);
    }

    /**
     * The best bid.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel1Price() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_1_PRICE_OFFSET, 11);
    }

    /**
     * The best ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel1Volume() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_1_VOLUME_OFFSET, 12);
    }

    /**
     * The best bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel1Volume() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_1_VOLUME_OFFSET, 12);
    }

    /**
     * The second highest ask price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel2Price() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_2_PRICE_OFFSET, 11);
    }

    /**
     * The second lowest bid price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel2Price() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_2_PRICE_OFFSET, 11);
    }

    /**
     * The second highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel2Volume() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_2_VOLUME_OFFSET, 12);
    }

    /**
     * The second lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel2Volume() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_2_VOLUME_OFFSET, 12);
    }

    /**
     * The third highest ask price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel3Price() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_3_PRICE_OFFSET, 11);
    }

    /**
     * The third lowest bid price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel3Price() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_3_PRICE_OFFSET, 11);
    }

    /**
     * The third highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel3Volume() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_3_VOLUME_OFFSET, 12);
    }

    /**
     * The third lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel3Volume() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_3_VOLUME_OFFSET, 12);
    }

    /**
     * The fourth highest ask price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel4Price() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_4_PRICE_OFFSET, 11);
    }

    /**
     * The fourth lowest bid price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel4Price() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_4_PRICE_OFFSET, 11);
    }

    /**
     * The fourth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel4Volume() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_4_VOLUME_OFFSET, 12);
    }

    /**
     * The fourth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel4Volume() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_4_VOLUME_OFFSET, 12);
    }

    /**
     * The fifth highest ask price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel5Price() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_5_PRICE_OFFSET, 11);
    }

    /**
     * The fifth lowest bid price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel5Price() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_5_PRICE_OFFSET, 11);
    }

    /**
     * The fifth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel5Volume() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_5_VOLUME_OFFSET, 12);
    }

    /**
     * The fifth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel5Volume() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_5_VOLUME_OFFSET, 12);
    }

    /**
     * Total ask volume(Level 10).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalAskVolumeLevel() {
        return Codec.getDigits(buffer, offset + TOTAL_ASK_VOLUME_LEVEL_OFFSET, 12);
    }

    /**
     * Total bid volume(Level 10).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalBidVolumeLevel() {
        return Codec.getDigits(buffer, offset + TOTAL_BID_VOLUME_LEVEL_OFFSET, 12);
    }

    /**
     * An estimated trading price before the single price trade session.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long estimatedTradingPrice() {
        return Codec.getDigits(buffer, offset + ESTIMATED_TRADING_PRICE_OFFSET, 11);
    }

    /**
     * An estimated trading volume before the single price trade session.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long estimatedTradingVolume() {
        return Codec.getDigits(buffer, offset + ESTIMATED_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Average price of NXT BBO with midpoint quote effectiveness(truncation of decimal places).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long midPrice() {
        return Codec.getDigits(buffer, offset + MID_PRICE_OFFSET, 11);
    }

    /**
     * Total quantity of ask midpoint quotes.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalMidPriceAskVolumeTotalAskVolumeOnMidPrice() {
        return Codec.getDigits(buffer, offset + TOTAL_MID_PRICE_ASK_VOLUME_TOTAL_ASK_VOLUME_ON_MID_PRICE_OFFSET, 12);
    }

    /**
     * Total quantity of bid midpoint quotes.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalMidPriceBidVolumeTotalBidVolumeOnMidPrice() {
        return Codec.getDigits(buffer, offset + TOTAL_MID_PRICE_BID_VOLUME_TOTAL_BID_VOLUME_ON_MID_PRICE_OFFSET, 12);
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the character
     */
    public char endKeyword() {
        return (char) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", boardId=").append(boardId());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssueFromKrx=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET, 6);
        builder.append(", processingTimeOfTradingSystem=");
        Codec.appendText(builder, buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12);
        builder.append(", boardEventId=").append(boardEventId());
        builder.append(", startTimeOfABoardEvent=").append(startTimeOfABoardEvent());
        builder.append(", boardEventGroupCode=");
        Codec.appendText(builder, buffer, offset + BOARD_EVENT_GROUP_CODE_OFFSET, 5);
        builder.append(", tradingHaltReasonCode=").append(tradingHaltReasonCode());
        builder.append(", askLevel1Price=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_1_PRICE_OFFSET, 11);
        builder.append(", bidLevel1Price=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_1_PRICE_OFFSET, 11);
        builder.append(", askLevel1Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_1_VOLUME_OFFSET, 12);
        builder.append(", bidLevel1Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_1_VOLUME_OFFSET, 12);
        builder.append(", askLevel2Price=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_2_PRICE_OFFSET, 11);
        builder.append(", bidLevel2Price=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_2_PRICE_OFFSET, 11);
        builder.append(", askLevel2Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_2_VOLUME_OFFSET, 12);
        builder.append(", bidLevel2Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_2_VOLUME_OFFSET, 12);
        builder.append(", askLevel3Price=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_3_PRICE_OFFSET, 11);
        builder.append(", bidLevel3Price=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_3_PRICE_OFFSET, 11);
        builder.append(", askLevel3Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_3_VOLUME_OFFSET, 12);
        builder.append(", bidLevel3Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_3_VOLUME_OFFSET, 12);
        builder.append(", askLevel4Price=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_4_PRICE_OFFSET, 11);
        builder.append(", bidLevel4Price=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_4_PRICE_OFFSET, 11);
        builder.append(", askLevel4Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_4_VOLUME_OFFSET, 12);
        builder.append(", bidLevel4Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_4_VOLUME_OFFSET, 12);
        builder.append(", askLevel5Price=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_5_PRICE_OFFSET, 11);
        builder.append(", bidLevel5Price=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_5_PRICE_OFFSET, 11);
        builder.append(", askLevel5Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_5_VOLUME_OFFSET, 12);
        builder.append(", bidLevel5Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_5_VOLUME_OFFSET, 12);
        builder.append(", totalAskVolumeLevel=");
        Codec.appendText(builder, buffer, offset + TOTAL_ASK_VOLUME_LEVEL_OFFSET, 12);
        builder.append(", totalBidVolumeLevel=");
        Codec.appendText(builder, buffer, offset + TOTAL_BID_VOLUME_LEVEL_OFFSET, 12);
        builder.append(", estimatedTradingPrice=");
        Codec.appendText(builder, buffer, offset + ESTIMATED_TRADING_PRICE_OFFSET, 11);
        builder.append(", estimatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + ESTIMATED_TRADING_VOLUME_OFFSET, 12);
        builder.append(", midPrice=");
        Codec.appendText(builder, buffer, offset + MID_PRICE_OFFSET, 11);
        builder.append(", totalMidPriceAskVolumeTotalAskVolumeOnMidPrice=");
        Codec.appendText(builder, buffer, offset + TOTAL_MID_PRICE_ASK_VOLUME_TOTAL_ASK_VOLUME_ON_MID_PRICE_OFFSET, 12);
        builder.append(", totalMidPriceBidVolumeTotalBidVolumeOnMidPrice=");
        Codec.appendText(builder, buffer, offset + TOTAL_MID_PRICE_BID_VOLUME_TOTAL_BID_VOLUME_ON_MID_PRICE_OFFSET, 12);
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
