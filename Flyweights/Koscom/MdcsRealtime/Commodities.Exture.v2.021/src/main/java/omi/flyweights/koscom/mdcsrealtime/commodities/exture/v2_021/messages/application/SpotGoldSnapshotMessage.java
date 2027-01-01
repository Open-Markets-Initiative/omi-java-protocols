package omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.TradingHalt;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.TextView;

/**
 * Represents the SpotGoldSnapshotMessage message from the Commodities protocol.
 *
 * <p>
 * Spot Gold Market Data Snapshot. Periodic full state snapshot.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpotGoldSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spot Gold Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 849;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 0;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 2;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 4;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 16;

    /**
     * Where {@link #currentPrice()} starts, from the message's start.
     */
    public static final int CURRENT_PRICE_OFFSET = 22;

    /**
     * Where {@link #openingPriceLong()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_LONG_OFFSET = 33;

    /**
     * Where {@link #todaysHigh()} starts, from the message's start.
     */
    public static final int TODAYS_HIGH_OFFSET = 44;

    /**
     * Where {@link #todaysLow()} starts, from the message's start.
     */
    public static final int TODAYS_LOW_OFFSET = 55;

    /**
     * Where {@link #accumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VOLUME_OFFSET = 66;

    /**
     * Where {@link #accumulatedTradingValueLong()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VALUE_LONG_OFFSET = 78;

    /**
     * The decimal places of {@link #accumulatedTradingValueLong()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_TRADING_VALUE_LONG_DECIMALS = 3;

    /**
     * Where {@link #tradingHalt()} starts, from the message's start.
     */
    public static final int TRADING_HALT_OFFSET = 100;

    /**
     * Where {@link #askLevel1Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_PRICE_OFFSET = 101;

    /**
     * Where {@link #bidLevel1Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_PRICE_OFFSET = 112;

    /**
     * Where {@link #askLevel1Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_VOLUME_OFFSET = 123;

    /**
     * Where {@link #bidLevel1Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_VOLUME_OFFSET = 135;

    /**
     * Where {@link #lpAskLevel1Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_1_VOLUME_OFFSET = 147;

    /**
     * Where {@link #lpBidLevel1Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_1_VOLUME_OFFSET = 159;

    /**
     * Where {@link #askLevel2Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_PRICE_OFFSET = 171;

    /**
     * Where {@link #bidLevel2Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_PRICE_OFFSET = 182;

    /**
     * Where {@link #askLevel2Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_VOLUME_OFFSET = 193;

    /**
     * Where {@link #bidLevel2Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_VOLUME_OFFSET = 205;

    /**
     * Where {@link #lpAskLevel2Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_2_VOLUME_OFFSET = 217;

    /**
     * Where {@link #lpBidLevel2Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_2_VOLUME_OFFSET = 229;

    /**
     * Where {@link #askLevel3Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_PRICE_OFFSET = 241;

    /**
     * Where {@link #bidLevel3Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_PRICE_OFFSET = 252;

    /**
     * Where {@link #askLevel3Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_VOLUME_OFFSET = 263;

    /**
     * Where {@link #bidLevel3Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_VOLUME_OFFSET = 275;

    /**
     * Where {@link #lpAskLevel3Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_3_VOLUME_OFFSET = 287;

    /**
     * Where {@link #lpBidLevel3Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_3_VOLUME_OFFSET = 299;

    /**
     * Where {@link #askLevel4Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_PRICE_OFFSET = 311;

    /**
     * Where {@link #bidLevel4Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_PRICE_OFFSET = 322;

    /**
     * Where {@link #askLevel4Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_VOLUME_OFFSET = 333;

    /**
     * Where {@link #bidLevel4Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_VOLUME_OFFSET = 345;

    /**
     * Where {@link #lpAskLevel4Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_4_VOLUME_OFFSET = 357;

    /**
     * Where {@link #lpBidLevel4Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_4_VOLUME_OFFSET = 369;

    /**
     * Where {@link #askLevel5Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_PRICE_OFFSET = 381;

    /**
     * Where {@link #bidLevel5Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_PRICE_OFFSET = 392;

    /**
     * Where {@link #askLevel5Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_VOLUME_OFFSET = 403;

    /**
     * Where {@link #bidLevel5Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_VOLUME_OFFSET = 415;

    /**
     * Where {@link #lpAskLevel5Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_5_VOLUME_OFFSET = 427;

    /**
     * Where {@link #lpBidLevel5Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_5_VOLUME_OFFSET = 439;

    /**
     * Where {@link #askLevel6Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_6_PRICE_OFFSET = 451;

    /**
     * Where {@link #bidLevel6Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_6_PRICE_OFFSET = 462;

    /**
     * Where {@link #askLevel6Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_6_VOLUME_OFFSET = 473;

    /**
     * Where {@link #bidLevel6Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_6_VOLUME_OFFSET = 485;

    /**
     * Where {@link #lpAskLevel6Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_6_VOLUME_OFFSET = 497;

    /**
     * Where {@link #lpBidLevel6Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_6_VOLUME_OFFSET = 509;

    /**
     * Where {@link #askLevel7Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_7_PRICE_OFFSET = 521;

    /**
     * Where {@link #bidLevel7Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_7_PRICE_OFFSET = 532;

    /**
     * Where {@link #askLevel7Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_7_VOLUME_OFFSET = 543;

    /**
     * Where {@link #bidLevel7Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_7_VOLUME_OFFSET = 555;

    /**
     * Where {@link #lpAskLevel7Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_7_VOLUME_OFFSET = 567;

    /**
     * Where {@link #lpBidLevel7Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_7_VOLUME_OFFSET = 579;

    /**
     * Where {@link #askLevel8Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_8_PRICE_OFFSET = 591;

    /**
     * Where {@link #bidLevel8Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_8_PRICE_OFFSET = 602;

    /**
     * Where {@link #askLevel8Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_8_VOLUME_OFFSET = 613;

    /**
     * Where {@link #bidLevel8Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_8_VOLUME_OFFSET = 625;

    /**
     * Where {@link #lpAskLevel8Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_8_VOLUME_OFFSET = 637;

    /**
     * Where {@link #lpBidLevel8Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_8_VOLUME_OFFSET = 649;

    /**
     * Where {@link #askLevel9Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_9_PRICE_OFFSET = 661;

    /**
     * Where {@link #bidLevel9Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_9_PRICE_OFFSET = 672;

    /**
     * Where {@link #askLevel9Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_9_VOLUME_OFFSET = 683;

    /**
     * Where {@link #bidLevel9Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_9_VOLUME_OFFSET = 695;

    /**
     * Where {@link #lpAskLevel9Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_9_VOLUME_OFFSET = 707;

    /**
     * Where {@link #lpBidLevel9Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_9_VOLUME_OFFSET = 719;

    /**
     * Where {@link #askLevel10Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_10_PRICE_OFFSET = 731;

    /**
     * Where {@link #bidLevel10Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_10_PRICE_OFFSET = 742;

    /**
     * Where {@link #askLevel10Volume()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_10_VOLUME_OFFSET = 753;

    /**
     * Where {@link #bidLevel10Volume()} starts, from the message's start.
     */
    public static final int BID_LEVEL_10_VOLUME_OFFSET = 765;

    /**
     * Where {@link #lpAskLevel10Volume()} starts, from the message's start.
     */
    public static final int LP_ASK_LEVEL_10_VOLUME_OFFSET = 777;

    /**
     * Where {@link #lpBidLevel10Volume()} starts, from the message's start.
     */
    public static final int LP_BID_LEVEL_10_VOLUME_OFFSET = 789;

    /**
     * Where {@link #totalAskVolume()} starts, from the message's start.
     */
    public static final int TOTAL_ASK_VOLUME_OFFSET = 801;

    /**
     * Where {@link #totalBidVolume()} starts, from the message's start.
     */
    public static final int TOTAL_BID_VOLUME_OFFSET = 813;

    /**
     * Where {@link #estimatedTradingPrice()} starts, from the message's start.
     */
    public static final int ESTIMATED_TRADING_PRICE_OFFSET = 825;

    /**
     * Where {@link #estimatedTradingVolume()} starts, from the message's start.
     */
    public static final int ESTIMATED_TRADING_VOLUME_OFFSET = 836;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 848;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView currentPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView openingPriceLongView = new TextView(11, (byte) '0', true, false);

    private final TextView todaysHighView = new TextView(11, (byte) '0', true, false);

    private final TextView todaysLowView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel1PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel1PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel2PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel2PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel3PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel3PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel4PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel4PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel5PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel5PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel6PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel6PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel7PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel7PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel8PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel8PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel9PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel9PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView askLevel10PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidLevel10PriceView = new TextView(11, (byte) '0', true, false);

    private final TextView estimatedTradingPriceView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpotGoldSnapshotMessage() {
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
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * The last traded price at the current page.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currentPrice() {
        return currentPriceView.wrap(buffer, offset + CURRENT_PRICE_OFFSET);
    }

    /**
     * The first price that a security traded upon the opening of the regular session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView openingPriceLong() {
        return openingPriceLongView.wrap(buffer, offset + OPENING_PRICE_LONG_OFFSET);
    }

    /**
     * The highest price at which an issue traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView todaysHigh() {
        return todaysHighView.wrap(buffer, offset + TODAYS_HIGH_OFFSET);
    }

    /**
     * The lowest price or index at which an issue traded during the course of a day, week, month or year.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView todaysLow() {
        return todaysLowView.wrap(buffer, offset + TODAYS_LOW_OFFSET);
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
     * @return the raw integer, the value times ten to the power of ACCUMULATED_TRADING_VALUE_LONG_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedTradingValueLong() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_TRADING_VALUE_LONG_OFFSET, 22, 3, true);
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingHaltRaw()}
     */
    public TradingHalt tradingHalt() {
        return TradingHalt.get(tradingHaltRaw());
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the value as it was sent
     */
    public char tradingHaltRaw() {
        return (char) (buffer.getByte(offset + TRADING_HALT_OFFSET) & 0xFF);
    }

    /**
     * The best ask.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel1Price() {
        return askLevel1PriceView.wrap(buffer, offset + ASK_LEVEL_1_PRICE_OFFSET);
    }

    /**
     * The best bid.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel1Price() {
        return bidLevel1PriceView.wrap(buffer, offset + BID_LEVEL_1_PRICE_OFFSET);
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
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel2Price() {
        return askLevel2PriceView.wrap(buffer, offset + ASK_LEVEL_2_PRICE_OFFSET);
    }

    /**
     * The second lowest bid price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel2Price() {
        return bidLevel2PriceView.wrap(buffer, offset + BID_LEVEL_2_PRICE_OFFSET);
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
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel3Price() {
        return askLevel3PriceView.wrap(buffer, offset + ASK_LEVEL_3_PRICE_OFFSET);
    }

    /**
     * The third lowest bid price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel3Price() {
        return bidLevel3PriceView.wrap(buffer, offset + BID_LEVEL_3_PRICE_OFFSET);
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
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel4Price() {
        return askLevel4PriceView.wrap(buffer, offset + ASK_LEVEL_4_PRICE_OFFSET);
    }

    /**
     * The fourth lowest bid price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel4Price() {
        return bidLevel4PriceView.wrap(buffer, offset + BID_LEVEL_4_PRICE_OFFSET);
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
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel5Price() {
        return askLevel5PriceView.wrap(buffer, offset + ASK_LEVEL_5_PRICE_OFFSET);
    }

    /**
     * The fifth lowest bid price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel5Price() {
        return bidLevel5PriceView.wrap(buffer, offset + BID_LEVEL_5_PRICE_OFFSET);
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
     * The sixth highest ask price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel6Price() {
        return askLevel6PriceView.wrap(buffer, offset + ASK_LEVEL_6_PRICE_OFFSET);
    }

    /**
     * The sixth lowest bid price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel6Price() {
        return bidLevel6PriceView.wrap(buffer, offset + BID_LEVEL_6_PRICE_OFFSET);
    }

    /**
     * The sixth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel6Volume() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_6_VOLUME_OFFSET, 12);
    }

    /**
     * The sixth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel6Volume() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_6_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The sixth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpAskLevel6Volume() {
        return Codec.getDigits(buffer, offset + LP_ASK_LEVEL_6_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The sixth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpBidLevel6Volume() {
        return Codec.getDigits(buffer, offset + LP_BID_LEVEL_6_VOLUME_OFFSET, 12);
    }

    /**
     * The seventh highest ask price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel7Price() {
        return askLevel7PriceView.wrap(buffer, offset + ASK_LEVEL_7_PRICE_OFFSET);
    }

    /**
     * The seventh lowest bid price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel7Price() {
        return bidLevel7PriceView.wrap(buffer, offset + BID_LEVEL_7_PRICE_OFFSET);
    }

    /**
     * The seventh highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel7Volume() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_7_VOLUME_OFFSET, 12);
    }

    /**
     * The seventh lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel7Volume() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_7_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The seventh highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpAskLevel7Volume() {
        return Codec.getDigits(buffer, offset + LP_ASK_LEVEL_7_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The seventh lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpBidLevel7Volume() {
        return Codec.getDigits(buffer, offset + LP_BID_LEVEL_7_VOLUME_OFFSET, 12);
    }

    /**
     * The eighth highest ask price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel8Price() {
        return askLevel8PriceView.wrap(buffer, offset + ASK_LEVEL_8_PRICE_OFFSET);
    }

    /**
     * The eighth lowest bid price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel8Price() {
        return bidLevel8PriceView.wrap(buffer, offset + BID_LEVEL_8_PRICE_OFFSET);
    }

    /**
     * The eighth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel8Volume() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_8_VOLUME_OFFSET, 12);
    }

    /**
     * The eighth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel8Volume() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_8_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The eighth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpAskLevel8Volume() {
        return Codec.getDigits(buffer, offset + LP_ASK_LEVEL_8_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The eighth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpBidLevel8Volume() {
        return Codec.getDigits(buffer, offset + LP_BID_LEVEL_8_VOLUME_OFFSET, 12);
    }

    /**
     * The ninth highest ask price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel9Price() {
        return askLevel9PriceView.wrap(buffer, offset + ASK_LEVEL_9_PRICE_OFFSET);
    }

    /**
     * The ninth lowest bid price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel9Price() {
        return bidLevel9PriceView.wrap(buffer, offset + BID_LEVEL_9_PRICE_OFFSET);
    }

    /**
     * The ninth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel9Volume() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_9_VOLUME_OFFSET, 12);
    }

    /**
     * The ninth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel9Volume() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_9_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The ninth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpAskLevel9Volume() {
        return Codec.getDigits(buffer, offset + LP_ASK_LEVEL_9_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The ninth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpBidLevel9Volume() {
        return Codec.getDigits(buffer, offset + LP_BID_LEVEL_9_VOLUME_OFFSET, 12);
    }

    /**
     * The tenth highest ask price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel10Price() {
        return askLevel10PriceView.wrap(buffer, offset + ASK_LEVEL_10_PRICE_OFFSET);
    }

    /**
     * The tenth lowest bid price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel10Price() {
        return bidLevel10PriceView.wrap(buffer, offset + BID_LEVEL_10_PRICE_OFFSET);
    }

    /**
     * The tenth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel10Volume() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_10_VOLUME_OFFSET, 12);
    }

    /**
     * The tenth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel10Volume() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_10_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The tenth highest ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpAskLevel10Volume() {
        return Codec.getDigits(buffer, offset + LP_ASK_LEVEL_10_VOLUME_OFFSET, 12);
    }

    /**
     * LP_The tenth lowest bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lpBidLevel10Volume() {
        return Codec.getDigits(buffer, offset + LP_BID_LEVEL_10_VOLUME_OFFSET, 12);
    }

    /**
     * Total ask volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalAskVolume() {
        return Codec.getDigits(buffer, offset + TOTAL_ASK_VOLUME_OFFSET, 12);
    }

    /**
     * Total bid volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalBidVolume() {
        return Codec.getDigits(buffer, offset + TOTAL_BID_VOLUME_OFFSET, 12);
    }

    /**
     * An estimated trading price before the single price trade session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView estimatedTradingPrice() {
        return estimatedTradingPriceView.wrap(buffer, offset + ESTIMATED_TRADING_PRICE_OFFSET);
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
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("boardId=").append(boardId());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", currentPrice=").append(currentPrice());
        builder.append(", openingPriceLong=").append(openingPriceLong());
        builder.append(", todaysHigh=").append(todaysHigh());
        builder.append(", todaysLow=").append(todaysLow());
        builder.append(", accumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
        builder.append(", accumulatedTradingValueLong=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VALUE_LONG_OFFSET, 22);
        TradingHalt tradingHalt = tradingHalt();
        if (tradingHalt == null) {
            builder.append(", tradingHalt=").append(tradingHaltRaw());
        }
        else {
            builder.append(", tradingHalt=").append(tradingHalt.name());
        }
        builder.append(", askLevel1Price=").append(askLevel1Price());
        builder.append(", bidLevel1Price=").append(bidLevel1Price());
        builder.append(", askLevel1Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_1_VOLUME_OFFSET, 12);
        builder.append(", bidLevel1Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_1_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel1Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_1_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel1Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_1_VOLUME_OFFSET, 12);
        builder.append(", askLevel2Price=").append(askLevel2Price());
        builder.append(", bidLevel2Price=").append(bidLevel2Price());
        builder.append(", askLevel2Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_2_VOLUME_OFFSET, 12);
        builder.append(", bidLevel2Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_2_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel2Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_2_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel2Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_2_VOLUME_OFFSET, 12);
        builder.append(", askLevel3Price=").append(askLevel3Price());
        builder.append(", bidLevel3Price=").append(bidLevel3Price());
        builder.append(", askLevel3Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_3_VOLUME_OFFSET, 12);
        builder.append(", bidLevel3Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_3_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel3Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_3_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel3Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_3_VOLUME_OFFSET, 12);
        builder.append(", askLevel4Price=").append(askLevel4Price());
        builder.append(", bidLevel4Price=").append(bidLevel4Price());
        builder.append(", askLevel4Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_4_VOLUME_OFFSET, 12);
        builder.append(", bidLevel4Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_4_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel4Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_4_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel4Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_4_VOLUME_OFFSET, 12);
        builder.append(", askLevel5Price=").append(askLevel5Price());
        builder.append(", bidLevel5Price=").append(bidLevel5Price());
        builder.append(", askLevel5Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_5_VOLUME_OFFSET, 12);
        builder.append(", bidLevel5Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_5_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel5Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_5_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel5Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_5_VOLUME_OFFSET, 12);
        builder.append(", askLevel6Price=").append(askLevel6Price());
        builder.append(", bidLevel6Price=").append(bidLevel6Price());
        builder.append(", askLevel6Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_6_VOLUME_OFFSET, 12);
        builder.append(", bidLevel6Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_6_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel6Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_6_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel6Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_6_VOLUME_OFFSET, 12);
        builder.append(", askLevel7Price=").append(askLevel7Price());
        builder.append(", bidLevel7Price=").append(bidLevel7Price());
        builder.append(", askLevel7Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_7_VOLUME_OFFSET, 12);
        builder.append(", bidLevel7Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_7_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel7Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_7_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel7Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_7_VOLUME_OFFSET, 12);
        builder.append(", askLevel8Price=").append(askLevel8Price());
        builder.append(", bidLevel8Price=").append(bidLevel8Price());
        builder.append(", askLevel8Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_8_VOLUME_OFFSET, 12);
        builder.append(", bidLevel8Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_8_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel8Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_8_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel8Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_8_VOLUME_OFFSET, 12);
        builder.append(", askLevel9Price=").append(askLevel9Price());
        builder.append(", bidLevel9Price=").append(bidLevel9Price());
        builder.append(", askLevel9Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_9_VOLUME_OFFSET, 12);
        builder.append(", bidLevel9Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_9_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel9Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_9_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel9Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_9_VOLUME_OFFSET, 12);
        builder.append(", askLevel10Price=").append(askLevel10Price());
        builder.append(", bidLevel10Price=").append(bidLevel10Price());
        builder.append(", askLevel10Volume=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_10_VOLUME_OFFSET, 12);
        builder.append(", bidLevel10Volume=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_10_VOLUME_OFFSET, 12);
        builder.append(", lpAskLevel10Volume=");
        Codec.appendText(builder, buffer, offset + LP_ASK_LEVEL_10_VOLUME_OFFSET, 12);
        builder.append(", lpBidLevel10Volume=");
        Codec.appendText(builder, buffer, offset + LP_BID_LEVEL_10_VOLUME_OFFSET, 12);
        builder.append(", totalAskVolume=");
        Codec.appendText(builder, buffer, offset + TOTAL_ASK_VOLUME_OFFSET, 12);
        builder.append(", totalBidVolume=");
        Codec.appendText(builder, buffer, offset + TOTAL_BID_VOLUME_OFFSET, 12);
        builder.append(", estimatedTradingPrice=").append(estimatedTradingPrice());
        builder.append(", estimatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + ESTIMATED_TRADING_VOLUME_OFFSET, 12);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
