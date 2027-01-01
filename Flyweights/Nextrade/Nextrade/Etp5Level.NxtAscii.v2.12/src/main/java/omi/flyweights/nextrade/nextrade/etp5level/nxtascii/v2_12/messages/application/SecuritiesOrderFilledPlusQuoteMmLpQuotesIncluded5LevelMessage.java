package omi.flyweights.nextrade.nextrade.etp5level.nxtascii.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.etp5level.nxtascii.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.etp5level.nxtascii.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.etp5level.nxtascii.v2_12.types.Message;
import omi.flyweights.nextrade.nextrade.etp5level.nxtascii.v2_12.types.TextView;

/**
 * Represents the SecuritiesOrderFilledPlusQuoteMmLpQuotesIncluded5LevelMessage message from the Etp5Level protocol.
 *
 * <p>
 * Order Filled data with Best Order on NXT trading items - MM/LP Quotes Included * 5 Level Best Order on Ask/Bid.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesOrderFilledPlusQuoteMmLpQuotesIncluded5LevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Order Filled Plus Quote Mm Lp Quotes Included 5 Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 568;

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
     * Where {@link #priceChangeAgainstPreviousDay()} starts, from the message's start.
     */
    public static final int PRICE_CHANGE_AGAINST_PREVIOUS_DAY_OFFSET = 42;

    /**
     * Where {@link #aPriceChangeAgainstThePreviousDay()} starts, from the message's start.
     */
    public static final int A_PRICE_CHANGE_AGAINST_THE_PREVIOUS_DAY_OFFSET = 43;

    /**
     * Where {@link #tradingPrice()} starts, from the message's start.
     */
    public static final int TRADING_PRICE_OFFSET = 54;

    /**
     * Where {@link #tradingVolume()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_OFFSET = 65;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 75;

    /**
     * Where {@link #todaysHigh()} starts, from the message's start.
     */
    public static final int TODAYS_HIGH_OFFSET = 86;

    /**
     * Where {@link #todaysLow()} starts, from the message's start.
     */
    public static final int TODAYS_LOW_OFFSET = 97;

    /**
     * Where {@link #accumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VOLUME_OFFSET = 108;

    /**
     * Where {@link #accumulatedTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VALUE_OFFSET = 120;

    /**
     * The decimal places of {@link #accumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #finalAskBidTypeCode()} starts, from the message's start.
     */
    public static final int FINAL_ASK_BID_TYPE_CODE_OFFSET = 142;

    /**
     * Where {@link #lpHoldingQuantity()} starts, from the message's start.
     */
    public static final int LP_HOLDING_QUANTITY_OFFSET = 143;

    /**
     * Where {@link #askLevel1Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_PRICE_OFFSET = 158;

    /**
     * Where {@link #bidLevel1Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_PRICE_OFFSET = 169;

    /**
     * Where {@link #askLevel1Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_VOLUME_OFFSET = 180;

    /**
     * Where {@link #bidLevel1Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_VOLUME_OFFSET = 192;

    /**
     * Where {@link #lpAskLevel1Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_1_VOLUME_OFFSET = 204;

    /**
     * Where {@link #lpBidLevel1Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_1_VOLUME_OFFSET = 216;

    /**
     * Where {@link #askLevel2Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_PRICE_OFFSET = 228;

    /**
     * Where {@link #bidLevel2Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_PRICE_OFFSET = 239;

    /**
     * Where {@link #askLevel2Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_VOLUME_OFFSET = 250;

    /**
     * Where {@link #bidLevel2Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_VOLUME_OFFSET = 262;

    /**
     * Where {@link #lpAskLevel2Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_2_VOLUME_OFFSET = 274;

    /**
     * Where {@link #lpBidLevel2Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_2_VOLUME_OFFSET = 286;

    /**
     * Where {@link #askLevel3Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_PRICE_OFFSET = 298;

    /**
     * Where {@link #bidLevel3Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_PRICE_OFFSET = 309;

    /**
     * Where {@link #askLevel3Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_VOLUME_OFFSET = 320;

    /**
     * Where {@link #bidLevel3Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_VOLUME_OFFSET = 332;

    /**
     * Where {@link #lpAskLevel3Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_3_VOLUME_OFFSET = 344;

    /**
     * Where {@link #lpBidLevel3Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_3_VOLUME_OFFSET = 356;

    /**
     * Where {@link #askLevel4Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_PRICE_OFFSET = 368;

    /**
     * Where {@link #bidLevel4Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_PRICE_OFFSET = 379;

    /**
     * Where {@link #askLevel4Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_VOLUME_OFFSET = 390;

    /**
     * Where {@link #bidLevel4Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_VOLUME_OFFSET = 402;

    /**
     * Where {@link #lpAskLevel4Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_4_VOLUME_OFFSET = 414;

    /**
     * Where {@link #lpBidLevel4Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_4_VOLUME_OFFSET = 426;

    /**
     * Where {@link #askLevel5Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_PRICE_OFFSET = 438;

    /**
     * Where {@link #bidLevel5Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_PRICE_OFFSET = 449;

    /**
     * Where {@link #askLevel5Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_VOLUME_OFFSET = 460;

    /**
     * Where {@link #bidLevel5Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_VOLUME_OFFSET = 472;

    /**
     * Where {@link #lpAskLevel5Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_5_VOLUME_OFFSET = 484;

    /**
     * Where {@link #lpBidLevel5Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_5_VOLUME_OFFSET = 496;

    /**
     * Where {@link #totalAskVolumeLevel()} starts, from the message's start.
     */
    public static final int TOTAL_ASK_VOLUME_LEVEL_OFFSET = 508;

    /**
     * Where {@link #totalBidVolumeLevel()} starts, from the message's start.
     */
    public static final int TOTAL_BID_VOLUME_LEVEL_OFFSET = 520;

    /**
     * Where {@link #midPrice()} starts, from the message's start.
     */
    public static final int MID_PRICE_OFFSET = 532;

    /**
     * Where {@link #totalMidPriceAskVolumeTotalAskVolumeOnMidPrice()} starts, from the message's start.
     */
    public static final int TOTAL_MID_PRICE_ASK_VOLUME_TOTAL_ASK_VOLUME_ON_MID_PRICE_OFFSET = 543;

    /**
     * Where {@link #totalMidPriceBidVolumeTotalBidVolumeOnMidPrice()} starts, from the message's start.
     */
    public static final int TOTAL_MID_PRICE_BID_VOLUME_TOTAL_BID_VOLUME_ON_MID_PRICE_OFFSET = 555;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 567;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesOrderFilledPlusQuoteMmLpQuotesIncluded5LevelMessage() {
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
     * 0: Initial value 1:high limit 2:ascended 3:unchanged 4:low limit 5:declined.
     *
     * @return the character
     */
    public char priceChangeAgainstPreviousDay() {
        return (char) (buffer.getByte(offset + PRICE_CHANGE_AGAINST_PREVIOUS_DAY_OFFSET) & 0xFF);
    }

    /**
     * A Price change against the previous day.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aPriceChangeAgainstThePreviousDay() {
        return Codec.getDigits(buffer, offset + A_PRICE_CHANGE_AGAINST_THE_PREVIOUS_DAY_OFFSET, 11);
    }

    /**
     * The price at which a security is traded between ask and bid quotes.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingPrice() {
        return Codec.getDigits(buffer, offset + TRADING_PRICE_OFFSET, 11);
    }

    /**
     * Trading volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingVolume() {
        return Codec.getDigits(buffer, offset + TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * The first price that a security traded upon the opening of the regular session.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long openingPrice() {
        return Codec.getDigits(buffer, offset + OPENING_PRICE_OFFSET, 11);
    }

    /**
     * The highest price during the course of a trading day.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long todaysHigh() {
        return Codec.getDigits(buffer, offset + TODAYS_HIGH_OFFSET, 11);
    }

    /**
     * The lowest price during the course of a trading day.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long todaysLow() {
        return Codec.getDigits(buffer, offset + TODAYS_LOW_OFFSET, 11);
    }

    /**
     * Accumulated Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedTradingVolume() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Accumulated trading value Trading value=trading amount*trading price.
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Ask/Bid Type Code space: order filled with single price. 0: N/A 1: ASK 2: BID.
     *
     * @return the character
     */
    public char finalAskBidTypeCode() {
        return (char) (buffer.getByte(offset + FINAL_ASK_BID_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * LP holding quantity per each account.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpHoldingQuantity() {
        return Codec.getDigits(buffer, offset + LP_HOLDING_QUANTITY_OFFSET, 15);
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
     * LP_The best ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpAskLevel1Volume() {
        return Codec.getDigits(buffer, offset + LP_ASK_LEVEL_1_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The best bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpBidLevel1Volume() {
        return Codec.getDigits(buffer, offset + LP_BID_LEVEL_1_VOLUME_OFFSET, 12);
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
     * LP_The second highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpAskLevel2Volume() {
        return Codec.getDigits(buffer, offset + LP_ASK_LEVEL_2_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The second lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpBidLevel2Volume() {
        return Codec.getDigits(buffer, offset + LP_BID_LEVEL_2_VOLUME_OFFSET, 12);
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
     * LP_The third highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpAskLevel3Volume() {
        return Codec.getDigits(buffer, offset + LP_ASK_LEVEL_3_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The third lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpBidLevel3Volume() {
        return Codec.getDigits(buffer, offset + LP_BID_LEVEL_3_VOLUME_OFFSET, 12);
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
     * LP_The fourth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpAskLevel4Volume() {
        return Codec.getDigits(buffer, offset + LP_ASK_LEVEL_4_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The fourth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpBidLevel4Volume() {
        return Codec.getDigits(buffer, offset + LP_BID_LEVEL_4_VOLUME_OFFSET, 12);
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
     * LP_The fifth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpAskLevel5Volume() {
        return Codec.getDigits(buffer, offset + LP_ASK_LEVEL_5_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The fifth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpBidLevel5Volume() {
        return Codec.getDigits(buffer, offset + LP_BID_LEVEL_5_VOLUME_OFFSET, 12);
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
        builder.append(", priceChangeAgainstPreviousDay=").append(priceChangeAgainstPreviousDay());
        builder.append(", aPriceChangeAgainstThePreviousDay=");
        Codec.appendText(builder, buffer, offset + A_PRICE_CHANGE_AGAINST_THE_PREVIOUS_DAY_OFFSET, 11);
        builder.append(", tradingPrice=");
        Codec.appendText(builder, buffer, offset + TRADING_PRICE_OFFSET, 11);
        builder.append(", tradingVolume=");
        Codec.appendText(builder, buffer, offset + TRADING_VOLUME_OFFSET, 10);
        builder.append(", openingPrice=");
        Codec.appendText(builder, buffer, offset + OPENING_PRICE_OFFSET, 11);
        builder.append(", todaysHigh=");
        Codec.appendText(builder, buffer, offset + TODAYS_HIGH_OFFSET, 11);
        builder.append(", todaysLow=");
        Codec.appendText(builder, buffer, offset + TODAYS_LOW_OFFSET, 11);
        builder.append(", accumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
        builder.append(", accumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        builder.append(", finalAskBidTypeCode=").append(finalAskBidTypeCode());
        builder.append(", lpHoldingQuantity=");
        Codec.appendText(builder, buffer, offset + LP_HOLDING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel1Price=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_1_PRICE_OFFSET, 11);
        builder.append(", bidLevel1Price=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_1_PRICE_OFFSET, 11);
        builder.append(", askLevel1Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_1_VOLUME_OFFSET, 12);
        builder.append(", bidLevel1Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_1_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel1Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_1_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel1Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_1_VOLUME_OFFSET, 12);
        builder.append(", askLevel2Price=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_2_PRICE_OFFSET, 11);
        builder.append(", bidLevel2Price=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_2_PRICE_OFFSET, 11);
        builder.append(", askLevel2Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_2_VOLUME_OFFSET, 12);
        builder.append(", bidLevel2Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_2_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel2Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_2_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel2Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_2_VOLUME_OFFSET, 12);
        builder.append(", askLevel3Price=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_3_PRICE_OFFSET, 11);
        builder.append(", bidLevel3Price=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_3_PRICE_OFFSET, 11);
        builder.append(", askLevel3Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_3_VOLUME_OFFSET, 12);
        builder.append(", bidLevel3Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_3_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel3Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_3_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel3Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_3_VOLUME_OFFSET, 12);
        builder.append(", askLevel4Price=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_4_PRICE_OFFSET, 11);
        builder.append(", bidLevel4Price=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_4_PRICE_OFFSET, 11);
        builder.append(", askLevel4Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_4_VOLUME_OFFSET, 12);
        builder.append(", bidLevel4Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_4_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel4Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_4_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel4Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_4_VOLUME_OFFSET, 12);
        builder.append(", askLevel5Price=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_5_PRICE_OFFSET, 11);
        builder.append(", bidLevel5Price=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_5_PRICE_OFFSET, 11);
        builder.append(", askLevel5Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_5_VOLUME_OFFSET, 12);
        builder.append(", bidLevel5Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_5_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel5Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_5_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel5Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_5_VOLUME_OFFSET, 12);
        builder.append(", totalAskVolumeLevel=");
        Codec.appendText(builder, buffer, offset + TOTAL_ASK_VOLUME_LEVEL_OFFSET, 12);
        builder.append(", totalBidVolumeLevel=");
        Codec.appendText(builder, buffer, offset + TOTAL_BID_VOLUME_LEVEL_OFFSET, 12);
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
