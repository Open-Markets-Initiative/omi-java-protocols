package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.TextView;

/**
 * Represents the SecuritiesMmLpInformationMessage message from the SecuritiesA protocol.
 *
 * <p>
 * MM/LP Information. Market maker and liquidity provider assignments per issue.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesMmLpInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Mm Lp Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 192;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #marketParticipantNumber()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_NUMBER_OFFSET = 20;

    /**
     * Where {@link #lpStartDate()} starts, from the message's start.
     */
    public static final int LP_START_DATE_OFFSET = 25;

    /**
     * Where {@link #lpEndDate()} starts, from the message's start.
     */
    public static final int LP_END_DATE_OFFSET = 33;

    /**
     * Where {@link #minimumOrderVolume()} starts, from the message's start.
     */
    public static final int MINIMUM_ORDER_VOLUME_OFFSET = 41;

    /**
     * Where {@link #maximumVolumeOfMultipleOrder()} starts, from the message's start.
     */
    public static final int MAXIMUM_VOLUME_OF_MULTIPLE_ORDER_OFFSET = 52;

    /**
     * Where {@link #bidAskSpreadUnitCode()} starts, from the message's start.
     */
    public static final int BID_ASK_SPREAD_UNIT_CODE_OFFSET = 63;

    /**
     * Where {@link #upperLimitOfBidAskSpread()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_OF_BID_ASK_SPREAD_OFFSET = 64;

    /**
     * The decimal places of {@link #upperLimitOfBidAskSpread()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UPPER_LIMIT_OF_BID_ASK_SPREAD_DECIMALS = 8;

    /**
     * Where {@link #spreadMultipleForMarketHolidays()} starts, from the message's start.
     */
    public static final int SPREAD_MULTIPLE_FOR_MARKET_HOLIDAYS_OFFSET = 86;

    /**
     * Where {@link #anObligatoryTimeIntervalToPlaceAnOrder()} starts, from the message's start.
     */
    public static final int AN_OBLIGATORY_TIME_INTERVAL_TO_PLACE_AN_ORDER_OFFSET = 97;

    /**
     * Where {@link #minimumAskPrice()} starts, from the message's start.
     */
    public static final int MINIMUM_ASK_PRICE_OFFSET = 103;

    /**
     * The decimal places of {@link #minimumAskPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MINIMUM_ASK_PRICE_DECIMALS = 3;

    /**
     * Where {@link #maximumBidPrice()} starts, from the message's start.
     */
    public static final int MAXIMUM_BID_PRICE_OFFSET = 125;

    /**
     * The decimal places of {@link #maximumBidPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MAXIMUM_BID_PRICE_DECIMALS = 3;

    /**
     * Where {@link #minimumOrderPrice()} starts, from the message's start.
     */
    public static final int MINIMUM_ORDER_PRICE_OFFSET = 147;

    /**
     * The decimal places of {@link #minimumOrderPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MINIMUM_ORDER_PRICE_DECIMALS = 3;

    /**
     * Where {@link #maximumOrderPrice()} starts, from the message's start.
     */
    public static final int MAXIMUM_ORDER_PRICE_OFFSET = 169;

    /**
     * The decimal places of {@link #maximumOrderPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MAXIMUM_ORDER_PRICE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 191;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView marketParticipantNumberView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesMmLpInformationMessage() {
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
     * A number given to each market participants. If a participant is a member of more than two exchanges, different numbers to be given by exchanges.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantNumber() {
        return marketParticipantNumberView.wrap(buffer, offset + MARKET_PARTICIPANT_NUMBER_OFFSET);
    }

    /**
     * A number given to each market participants. If a participant is a member of more than two exchanges, different numbers to be given by exchanges.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantNumberRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MARKET_PARTICIPANT_NUMBER_OFFSET);
    }

    /**
     * Start date of Liquidity Provide.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long lpStartDate() {
        return Codec.getClock(buffer, offset + LP_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * End date of Liquidity Provide.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long lpEndDate() {
        return Codec.getClock(buffer, offset + LP_END_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Minimum number of trading unit for LP/MM placing an order Eg) If the value is 10 and trading_x000D_ unit is 10 shares, LP/MM Quote should be_x000D_ more than 100 shares (Contract).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long minimumOrderVolume() {
        return Codec.getDigits(buffer, offset + MINIMUM_ORDER_VOLUME_OFFSET, 11);
    }

    /**
     * Maximum number of trading unit for LP/MM placing an order.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long maximumVolumeOfMultipleOrder() {
        return Codec.getDigits(buffer, offset + MAXIMUM_VOLUME_OF_MULTIPLE_ORDER_OFFSET, 11);
    }

    /**
     * R: Price Ratio Y: Yield Ratio T: Tick.
     *
     * @return the character
     */
    public char bidAskSpreadUnitCode() {
        return (char) (buffer.getByte(offset + BID_ASK_SPREAD_UNIT_CODE_OFFSET) & 0xFF);
    }

    /**
     * Upper limit of bid-ask spread. A trade can be made within a fixed upper limit of bid-ask spread.
     *
     * @return the raw integer, the value times ten to the power of UPPER_LIMIT_OF_BID_ASK_SPREAD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long upperLimitOfBidAskSpread() {
        return Codec.getTextDecimal(buffer, offset + UPPER_LIMIT_OF_BID_ASK_SPREAD_OFFSET, 22, 8, true);
    }

    /**
     * In case the underlying assets for Derivatives, ELW, ETF are indices or issues of foreign market, when the present value of tracking assets is unable to be judged because of the holiday, pre-hours sess.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long spreadMultipleForMarketHolidays() {
        return Codec.getDigits(buffer, offset + SPREAD_MULTIPLE_FOR_MARKET_HOLIDAYS_OFFSET, 11);
    }

    /**
     * A time interval that a market maker should obey between placing an bid/ask order. Unit: Sec.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long anObligatoryTimeIntervalToPlaceAnOrder() {
        return Codec.getDigits(buffer, offset + AN_OBLIGATORY_TIME_INTERVAL_TO_PLACE_AN_ORDER_OFFSET, 6);
    }

    /**
     * LP_Minimum ask price.
     *
     * @return the raw integer, the value times ten to the power of MINIMUM_ASK_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long minimumAskPrice() {
        return Codec.getTextDecimal(buffer, offset + MINIMUM_ASK_PRICE_OFFSET, 22, 3, true);
    }

    /**
     * LP_Maximum bid price.
     *
     * @return the raw integer, the value times ten to the power of MAXIMUM_BID_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long maximumBidPrice() {
        return Codec.getTextDecimal(buffer, offset + MAXIMUM_BID_PRICE_OFFSET, 22, 3, true);
    }

    /**
     * A minimum order price for Block/Basket Trading. (Block: 100 million KRW, Basket: more than 1 billion KRW).
     *
     * @return the raw integer, the value times ten to the power of MINIMUM_ORDER_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long minimumOrderPrice() {
        return Codec.getTextDecimal(buffer, offset + MINIMUM_ORDER_PRICE_OFFSET, 22, 3, true);
    }

    /**
     * Maximum Order Price.
     *
     * @return the raw integer, the value times ten to the power of MAXIMUM_ORDER_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long maximumOrderPrice() {
        return Codec.getTextDecimal(buffer, offset + MAXIMUM_ORDER_PRICE_OFFSET, 22, 3, true);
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
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", isinCode=").append(isinCode());
        builder.append(", marketParticipantNumber=").append(marketParticipantNumber());
        builder.append(", lpStartDate=");
        Codec.appendText(builder, buffer, offset + LP_START_DATE_OFFSET, 8);
        builder.append(", lpEndDate=");
        Codec.appendText(builder, buffer, offset + LP_END_DATE_OFFSET, 8);
        builder.append(", minimumOrderVolume=");
        Codec.appendText(builder, buffer, offset + MINIMUM_ORDER_VOLUME_OFFSET, 11);
        builder.append(", maximumVolumeOfMultipleOrder=");
        Codec.appendText(builder, buffer, offset + MAXIMUM_VOLUME_OF_MULTIPLE_ORDER_OFFSET, 11);
        builder.append(", bidAskSpreadUnitCode=").append(bidAskSpreadUnitCode());
        builder.append(", upperLimitOfBidAskSpread=");
        Codec.appendText(builder, buffer, offset + UPPER_LIMIT_OF_BID_ASK_SPREAD_OFFSET, 22);
        builder.append(", spreadMultipleForMarketHolidays=");
        Codec.appendText(builder, buffer, offset + SPREAD_MULTIPLE_FOR_MARKET_HOLIDAYS_OFFSET, 11);
        builder.append(", anObligatoryTimeIntervalToPlaceAnOrder=");
        Codec.appendText(builder, buffer, offset + AN_OBLIGATORY_TIME_INTERVAL_TO_PLACE_AN_ORDER_OFFSET, 6);
        builder.append(", minimumAskPrice=");
        Codec.appendText(builder, buffer, offset + MINIMUM_ASK_PRICE_OFFSET, 22);
        builder.append(", maximumBidPrice=");
        Codec.appendText(builder, buffer, offset + MAXIMUM_BID_PRICE_OFFSET, 22);
        builder.append(", minimumOrderPrice=");
        Codec.appendText(builder, buffer, offset + MINIMUM_ORDER_PRICE_OFFSET, 22);
        builder.append(", maximumOrderPrice=");
        Codec.appendText(builder, buffer, offset + MAXIMUM_ORDER_PRICE_OFFSET, 22);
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
