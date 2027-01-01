package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.TextView;

/**
 * Represents the BondsOrderFilledMessage message from the BondA protocol.
 *
 * <p>
 * Bonds Order Filled. Trade prints for KTB, Baby Bonds, and General Bonds.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondsOrderFilledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bonds Order Filled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 218;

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
     * Where {@link #tradingPrice()} starts, from the message's start.
     */
    public static final int TRADING_PRICE_OFFSET = 36;

    /**
     * Where {@link #tradingVolume()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_OFFSET = 47;

    /**
     * Where {@link #tradingDate()} starts, from the message's start.
     */
    public static final int TRADING_DATE_OFFSET = 57;

    /**
     * Where {@link #tradingValue()} starts, from the message's start.
     */
    public static final int TRADING_VALUE_OFFSET = 65;

    /**
     * The decimal places of {@link #tradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #bondYield()} starts, from the message's start.
     */
    public static final int BOND_YIELD_OFFSET = 87;

    /**
     * The decimal places of {@link #bondYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BOND_YIELD_DECIMALS = 6;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 100;

    /**
     * Where {@link #todaysHigh()} starts, from the message's start.
     */
    public static final int TODAYS_HIGH_OFFSET = 111;

    /**
     * Where {@link #todaysLow()} starts, from the message's start.
     */
    public static final int TODAYS_LOW_OFFSET = 122;

    /**
     * Where {@link #yieldOpeningPrice()} starts, from the message's start.
     */
    public static final int YIELD_OPENING_PRICE_OFFSET = 133;

    /**
     * The decimal places of {@link #yieldOpeningPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int YIELD_OPENING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #yieldTodaysHigh()} starts, from the message's start.
     */
    public static final int YIELD_TODAYS_HIGH_OFFSET = 146;

    /**
     * The decimal places of {@link #yieldTodaysHigh()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int YIELD_TODAYS_HIGH_DECIMALS = 6;

    /**
     * Where {@link #yieldTodaysLow()} starts, from the message's start.
     */
    public static final int YIELD_TODAYS_LOW_OFFSET = 159;

    /**
     * The decimal places of {@link #yieldTodaysLow()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int YIELD_TODAYS_LOW_DECIMALS = 6;

    /**
     * Where {@link #accumulatedTradingVolumeLong()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VOLUME_LONG_OFFSET = 172;

    /**
     * Where {@link #accumulatedTradingValueLong()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VALUE_LONG_OFFSET = 187;

    /**
     * The decimal places of {@link #accumulatedTradingValueLong()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_TRADING_VALUE_LONG_DECIMALS = 3;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 209;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 217;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView openingPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView todaysHighView = new TextView(11, (byte) '0', true, false);

    private final TextView todaysLowView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondsOrderFilledMessage() {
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
     * The price at which a security is currently selling in the market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingPrice() {
        return tradingPriceView.wrap(buffer, offset + TRADING_PRICE_OFFSET);
    }

    /**
     * Trading volume
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingVolume() {
        return Codec.getDigits(buffer, offset + TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Trading date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long tradingDate() {
        return Codec.getClock(buffer, offset + TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Trading value = Trading Price * Trading Volume
     *
     * @return the raw integer, the value times ten to the power of TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long tradingValue() {
        return Codec.getTextDecimal(buffer, offset + TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Bond Yield
     *
     * @return the raw integer, the value times ten to the power of BOND_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bondYield() {
        return Codec.getTextDecimal(buffer, offset + BOND_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * The first price that a security traded upon the opening of the regular session
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView openingPrice() {
        return openingPriceView.wrap(buffer, offset + OPENING_PRICE_OFFSET);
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
     * A yield of an opening price
     *
     * @return the raw integer, the value times ten to the power of YIELD_OPENING_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long yieldOpeningPrice() {
        return Codec.getTextDecimal(buffer, offset + YIELD_OPENING_PRICE_OFFSET, 13, 6, true);
    }

    /**
     * A yield of Today's high price
     *
     * @return the raw integer, the value times ten to the power of YIELD_TODAYS_HIGH_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long yieldTodaysHigh() {
        return Codec.getTextDecimal(buffer, offset + YIELD_TODAYS_HIGH_OFFSET, 13, 6, true);
    }

    /**
     * A yield of Today's low price
     *
     * @return the raw integer, the value times ten to the power of YIELD_TODAYS_LOW_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long yieldTodaysLow() {
        return Codec.getTextDecimal(buffer, offset + YIELD_TODAYS_LOW_OFFSET, 13, 6, true);
    }

    /**
     * Accumulated Trading Volume
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedTradingVolumeLong() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_TRADING_VOLUME_LONG_OFFSET, 15);
    }

    /**
     * Accumulated trading value Trading value=trading amount*trading price
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_TRADING_VALUE_LONG_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedTradingValueLong() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_TRADING_VALUE_LONG_OFFSET, 22, 3, true);
    }

    /**
     * The date when the buyer makes payment to the seller while the seller delivers the assets to the buyer.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long settlementDate() {
        return Codec.getClock(buffer, offset + SETTLEMENT_DATE_OFFSET, 8, "yyyyoodd");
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
        builder.append(", tradingPrice=").append(tradingPrice());
        builder.append(", tradingVolume=");
        Codec.appendText(builder, buffer, offset + TRADING_VOLUME_OFFSET, 10);
        builder.append(", tradingDate=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_OFFSET, 8);
        builder.append(", tradingValue=");
        Codec.appendText(builder, buffer, offset + TRADING_VALUE_OFFSET, 22);
        builder.append(", bondYield=");
        Codec.appendText(builder, buffer, offset + BOND_YIELD_OFFSET, 13);
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", todaysHigh=").append(todaysHigh());
        builder.append(", todaysLow=").append(todaysLow());
        builder.append(", yieldOpeningPrice=");
        Codec.appendText(builder, buffer, offset + YIELD_OPENING_PRICE_OFFSET, 13);
        builder.append(", yieldTodaysHigh=");
        Codec.appendText(builder, buffer, offset + YIELD_TODAYS_HIGH_OFFSET, 13);
        builder.append(", yieldTodaysLow=");
        Codec.appendText(builder, buffer, offset + YIELD_TODAYS_LOW_OFFSET, 13);
        builder.append(", accumulatedTradingVolumeLong=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VOLUME_LONG_OFFSET, 15);
        builder.append(", accumulatedTradingValueLong=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VALUE_LONG_OFFSET, 22);
        builder.append(", settlementDate=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_DATE_OFFSET, 8);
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
