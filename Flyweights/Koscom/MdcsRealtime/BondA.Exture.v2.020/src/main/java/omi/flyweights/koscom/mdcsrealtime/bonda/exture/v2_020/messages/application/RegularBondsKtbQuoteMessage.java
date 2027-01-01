package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.TextView;

/**
 * Represents the RegularBondsKtbQuoteMessage message from the BondA protocol.
 *
 * <p>
 * Regular Bonds and KTB Quote. Multi-level bid/ask quotes and remaining quantities.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RegularBondsKtbQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Regular Bonds Ktb Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 457;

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
    public static final int BID_LEVEL_1_PRICE_OFFSET = 47;

    /**
     * Where {@link #askLevel1RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_REMAINING_QUANTITY_OFFSET = 58;

    /**
     * Where {@link #bidLevel1RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_REMAINING_QUANTITY_OFFSET = 73;

    /**
     * Where {@link #askLevel1Yield()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_1_YIELD_OFFSET = 88;

    /**
     * The decimal places of {@link #askLevel1Yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_LEVEL_1_YIELD_DECIMALS = 6;

    /**
     * Where {@link #bidLevel1Yield()} starts, from the message's start.
     */
    public static final int BID_LEVEL_1_YIELD_OFFSET = 101;

    /**
     * The decimal places of {@link #bidLevel1Yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_LEVEL_1_YIELD_DECIMALS = 6;

    /**
     * Where {@link #askLevel2Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_PRICE_OFFSET = 114;

    /**
     * Where {@link #bidLevel2Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_PRICE_OFFSET = 125;

    /**
     * Where {@link #askLevel2RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_REMAINING_QUANTITY_OFFSET = 136;

    /**
     * Where {@link #bidLevel2RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_REMAINING_QUANTITY_OFFSET = 151;

    /**
     * Where {@link #askLevel2Yield()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_2_YIELD_OFFSET = 166;

    /**
     * The decimal places of {@link #askLevel2Yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_LEVEL_2_YIELD_DECIMALS = 6;

    /**
     * Where {@link #bidLevel2Yield()} starts, from the message's start.
     */
    public static final int BID_LEVEL_2_YIELD_OFFSET = 179;

    /**
     * The decimal places of {@link #bidLevel2Yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_LEVEL_2_YIELD_DECIMALS = 6;

    /**
     * Where {@link #askLevel3Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_PRICE_OFFSET = 192;

    /**
     * Where {@link #bidLevel3Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_PRICE_OFFSET = 203;

    /**
     * Where {@link #askLevel3RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_REMAINING_QUANTITY_OFFSET = 214;

    /**
     * Where {@link #bidLevel3RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_REMAINING_QUANTITY_OFFSET = 229;

    /**
     * Where {@link #askLevel3Yield()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_3_YIELD_OFFSET = 244;

    /**
     * The decimal places of {@link #askLevel3Yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_LEVEL_3_YIELD_DECIMALS = 6;

    /**
     * Where {@link #bidLevel3Yield()} starts, from the message's start.
     */
    public static final int BID_LEVEL_3_YIELD_OFFSET = 257;

    /**
     * The decimal places of {@link #bidLevel3Yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_LEVEL_3_YIELD_DECIMALS = 6;

    /**
     * Where {@link #askLevel4Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_PRICE_OFFSET = 270;

    /**
     * Where {@link #bidLevel4Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_PRICE_OFFSET = 281;

    /**
     * Where {@link #askLevel4RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_REMAINING_QUANTITY_OFFSET = 292;

    /**
     * Where {@link #bidLevel4RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_REMAINING_QUANTITY_OFFSET = 307;

    /**
     * Where {@link #askLevel4Yield()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_4_YIELD_OFFSET = 322;

    /**
     * The decimal places of {@link #askLevel4Yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_LEVEL_4_YIELD_DECIMALS = 6;

    /**
     * Where {@link #bidLevel4Yield()} starts, from the message's start.
     */
    public static final int BID_LEVEL_4_YIELD_OFFSET = 335;

    /**
     * The decimal places of {@link #bidLevel4Yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_LEVEL_4_YIELD_DECIMALS = 6;

    /**
     * Where {@link #askLevel5Price()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_PRICE_OFFSET = 348;

    /**
     * Where {@link #bidLevel5Price()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_PRICE_OFFSET = 359;

    /**
     * Where {@link #askLevel5RemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_REMAINING_QUANTITY_OFFSET = 370;

    /**
     * Where {@link #bidLevel5RemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_REMAINING_QUANTITY_OFFSET = 385;

    /**
     * Where {@link #askLevel5Yield()} starts, from the message's start.
     */
    public static final int ASK_LEVEL_5_YIELD_OFFSET = 400;

    /**
     * The decimal places of {@link #askLevel5Yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ASK_LEVEL_5_YIELD_DECIMALS = 6;

    /**
     * Where {@link #bidLevel5Yield()} starts, from the message's start.
     */
    public static final int BID_LEVEL_5_YIELD_OFFSET = 413;

    /**
     * The decimal places of {@link #bidLevel5Yield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_LEVEL_5_YIELD_DECIMALS = 6;

    /**
     * Where {@link #askTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int ASK_TOTAL_REMAINING_QUANTITY_OFFSET = 426;

    /**
     * Where {@link #bidTotalRemainingQuantity()} starts, from the message's start.
     */
    public static final int BID_TOTAL_REMAINING_QUANTITY_OFFSET = 441;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 456;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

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

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RegularBondsKtbQuoteMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardId() {
        return boardIdView.wrap(buffer, offset + BOARD_ID_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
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
     * ISIN Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * HHMMSSuuuuuu
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long processingTimeOfTradingSystem() {
        return Codec.getClock(buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12, "hhiissffffff");
    }

    /**
     * The best ask
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel1Price() {
        return askLevel1PriceView.wrap(buffer, offset + ASK_LEVEL_1_PRICE_OFFSET);
    }

    /**
     * The best bid
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel1Price() {
        return bidLevel1PriceView.wrap(buffer, offset + BID_LEVEL_1_PRICE_OFFSET);
    }

    /**
     * The lowest ask remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel1RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * The highest bid remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel1RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask Level 1 Yield
     *
     * @return the raw integer, the value times ten to the power of ASK_LEVEL_1_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askLevel1Yield() {
        return Codec.getTextDecimal(buffer, offset + ASK_LEVEL_1_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * Bid Level 1 Yield
     *
     * @return the raw integer, the value times ten to the power of BID_LEVEL_1_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidLevel1Yield() {
        return Codec.getTextDecimal(buffer, offset + BID_LEVEL_1_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * The second highest ask price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel2Price() {
        return askLevel2PriceView.wrap(buffer, offset + ASK_LEVEL_2_PRICE_OFFSET);
    }

    /**
     * The second lowest bid price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel2Price() {
        return bidLevel2PriceView.wrap(buffer, offset + BID_LEVEL_2_PRICE_OFFSET);
    }

    /**
     * The second highest ask remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel2RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * The second lowest bid remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel2RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask Level 2 Yield
     *
     * @return the raw integer, the value times ten to the power of ASK_LEVEL_2_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askLevel2Yield() {
        return Codec.getTextDecimal(buffer, offset + ASK_LEVEL_2_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * Bid Level 2 Yield
     *
     * @return the raw integer, the value times ten to the power of BID_LEVEL_2_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidLevel2Yield() {
        return Codec.getTextDecimal(buffer, offset + BID_LEVEL_2_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * The third highest ask price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel3Price() {
        return askLevel3PriceView.wrap(buffer, offset + ASK_LEVEL_3_PRICE_OFFSET);
    }

    /**
     * The third lowest bid price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel3Price() {
        return bidLevel3PriceView.wrap(buffer, offset + BID_LEVEL_3_PRICE_OFFSET);
    }

    /**
     * The third highest ask remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel3RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * The third lowest bid remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel3RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask Level 3 Yield
     *
     * @return the raw integer, the value times ten to the power of ASK_LEVEL_3_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askLevel3Yield() {
        return Codec.getTextDecimal(buffer, offset + ASK_LEVEL_3_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * Bid Level 3 Yield
     *
     * @return the raw integer, the value times ten to the power of BID_LEVEL_3_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidLevel3Yield() {
        return Codec.getTextDecimal(buffer, offset + BID_LEVEL_3_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * The fourth highest ask price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel4Price() {
        return askLevel4PriceView.wrap(buffer, offset + ASK_LEVEL_4_PRICE_OFFSET);
    }

    /**
     * The fourth lowest bid price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel4Price() {
        return bidLevel4PriceView.wrap(buffer, offset + BID_LEVEL_4_PRICE_OFFSET);
    }

    /**
     * The fourth highest ask remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel4RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * The fourth lowest bid remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel4RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask Level 4 Yield
     *
     * @return the raw integer, the value times ten to the power of ASK_LEVEL_4_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askLevel4Yield() {
        return Codec.getTextDecimal(buffer, offset + ASK_LEVEL_4_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * Bid Level 4 Yield
     *
     * @return the raw integer, the value times ten to the power of BID_LEVEL_4_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidLevel4Yield() {
        return Codec.getTextDecimal(buffer, offset + BID_LEVEL_4_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * The fifth highest ask price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askLevel5Price() {
        return askLevel5PriceView.wrap(buffer, offset + ASK_LEVEL_5_PRICE_OFFSET);
    }

    /**
     * The fifth lowest bid price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidLevel5Price() {
        return bidLevel5PriceView.wrap(buffer, offset + BID_LEVEL_5_PRICE_OFFSET);
    }

    /**
     * The fifth highest ask remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askLevel5RemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * The fifth lowest bid remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidLevel5RemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Ask Level 5 Yield
     *
     * @return the raw integer, the value times ten to the power of ASK_LEVEL_5_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long askLevel5Yield() {
        return Codec.getTextDecimal(buffer, offset + ASK_LEVEL_5_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * Bid Level 5 Yield
     *
     * @return the raw integer, the value times ten to the power of BID_LEVEL_5_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidLevel5Yield() {
        return Codec.getTextDecimal(buffer, offset + BID_LEVEL_5_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * Ask total remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + ASK_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * Bid total remaining quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTotalRemainingQuantity() {
        return Codec.getDigits(buffer, offset + BID_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", boardId=").append(boardId());
        builder.append(", sessionId=").append(sessionId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", processingTimeOfTradingSystem=");
        Codec.appendText(builder, buffer, offset + PROCESSING_TIME_OF_TRADING_SYSTEM_OFFSET, 12);
        builder.append(", askLevel1Price=").append(askLevel1Price());
        builder.append(", bidLevel1Price=").append(bidLevel1Price());
        builder.append(", askLevel1RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel1RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_1_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel1Yield=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_1_YIELD_OFFSET, 13);
        builder.append(", bidLevel1Yield=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_1_YIELD_OFFSET, 13);
        builder.append(", askLevel2Price=").append(askLevel2Price());
        builder.append(", bidLevel2Price=").append(bidLevel2Price());
        builder.append(", askLevel2RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel2RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_2_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel2Yield=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_2_YIELD_OFFSET, 13);
        builder.append(", bidLevel2Yield=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_2_YIELD_OFFSET, 13);
        builder.append(", askLevel3Price=").append(askLevel3Price());
        builder.append(", bidLevel3Price=").append(bidLevel3Price());
        builder.append(", askLevel3RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel3RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_3_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel3Yield=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_3_YIELD_OFFSET, 13);
        builder.append(", bidLevel3Yield=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_3_YIELD_OFFSET, 13);
        builder.append(", askLevel4Price=").append(askLevel4Price());
        builder.append(", bidLevel4Price=").append(bidLevel4Price());
        builder.append(", askLevel4RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel4RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_4_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel4Yield=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_4_YIELD_OFFSET, 13);
        builder.append(", bidLevel4Yield=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_4_YIELD_OFFSET, 13);
        builder.append(", askLevel5Price=").append(askLevel5Price());
        builder.append(", bidLevel5Price=").append(bidLevel5Price());
        builder.append(", askLevel5RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidLevel5RemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_5_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", askLevel5Yield=");
        Codec.appendText(builder, buffer, offset + ASK_LEVEL_5_YIELD_OFFSET, 13);
        builder.append(", bidLevel5Yield=");
        Codec.appendText(builder, buffer, offset + BID_LEVEL_5_YIELD_OFFSET, 13);
        builder.append(", askTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + ASK_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
        builder.append(", bidTotalRemainingQuantity=");
        Codec.appendText(builder, buffer, offset + BID_TOTAL_REMAINING_QUANTITY_OFFSET, 15);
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
