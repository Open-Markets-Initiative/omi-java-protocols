package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.TextView;

/**
 * Represents the SecuritiesKnockOutUnderlyingMessage message from the SecuritiesA protocol.
 *
 * <p>
 * High/Low Price of Underlying Asset for Knock-out ELW.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesKnockOutUnderlyingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Knock Out Underlying Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 90;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 12;

    /**
     * Where {@link #transmissionDate()} starts, from the message's start.
     */
    public static final int TRANSMISSION_DATE_OFFSET = 20;

    /**
     * Where {@link #tradingDateOfUnderlyingAsset()} starts, from the message's start.
     */
    public static final int TRADING_DATE_OF_UNDERLYING_ASSET_OFFSET = 28;

    /**
     * Where {@link #theDateKnockOutOccurred()} starts, from the message's start.
     */
    public static final int THE_DATE_KNOCK_OUT_OCCURRED_OFFSET = 36;

    /**
     * Where {@link #ampmTypeCode()} starts, from the message's start.
     */
    public static final int AMPM_TYPE_CODE_OFFSET = 44;

    /**
     * Where {@link #underlyingIsinCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISIN_CODE_OFFSET = 45;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 57;

    /**
     * Where {@link #underlyingTodaysHigh()} starts, from the message's start.
     */
    public static final int UNDERLYING_TODAYS_HIGH_OFFSET = 63;

    /**
     * The decimal places of {@link #underlyingTodaysHigh()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_TODAYS_HIGH_DECIMALS = 3;

    /**
     * Where {@link #underlyingTodaysLow()} starts, from the message's start.
     */
    public static final int UNDERLYING_TODAYS_LOW_OFFSET = 74;

    /**
     * The decimal places of {@link #underlyingTodaysLow()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_TODAYS_LOW_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 89;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingDateOfUnderlyingAssetView = new TextView(8, (byte) ' ', false, true);

    private final TextView theDateKnockOutOccurredView = new TextView(8, (byte) ' ', false, true);

    private final TextView underlyingIsinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesKnockOutUnderlyingMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * Transmission Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long transmissionDate() {
        return Codec.getClock(buffer, offset + TRANSMISSION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Trading Date of Underlying Asset.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingDateOfUnderlyingAsset() {
        return tradingDateOfUnderlyingAssetView.wrap(buffer, offset + TRADING_DATE_OF_UNDERLYING_ASSET_OFFSET);
    }

    /**
     * Trading Date of Underlying Asset.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingDateOfUnderlyingAssetRaw() {
        return Codec.getLongBE(buffer, offset + TRADING_DATE_OF_UNDERLYING_ASSET_OFFSET);
    }

    /**
     * The Date Knock-out occurred.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView theDateKnockOutOccurred() {
        return theDateKnockOutOccurredView.wrap(buffer, offset + THE_DATE_KNOCK_OUT_OCCURRED_OFFSET);
    }

    /**
     * The Date Knock-out occurred.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long theDateKnockOutOccurredRaw() {
        return Codec.getLongBE(buffer, offset + THE_DATE_KNOCK_OUT_OCCURRED_OFFSET);
    }

    /**
     * A: A.M. P: P.M.
     *
     * @return the character
     */
    public char ampmTypeCode() {
        return (char) (buffer.getByte(offset + AMPM_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIsinCode() {
        return underlyingIsinCodeView.wrap(buffer, offset + UNDERLYING_ISIN_CODE_OFFSET);
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * The highest price at which an issue traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_TODAYS_HIGH_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long underlyingTodaysHigh() {
        return Codec.getTextDecimal(buffer, offset + UNDERLYING_TODAYS_HIGH_OFFSET, 11, 3, true);
    }

    /**
     * The lowest price or index at which an issue traded during the course of a day, week, month or year.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_TODAYS_LOW_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long underlyingTodaysLow() {
        return Codec.getTextDecimal(buffer, offset + UNDERLYING_TODAYS_LOW_OFFSET, 11, 3, true);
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
        builder.append("isinCode=").append(isinCode());
        builder.append(", messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", transmissionDate=");
        Codec.appendText(builder, buffer, offset + TRANSMISSION_DATE_OFFSET, 8);
        builder.append(", tradingDateOfUnderlyingAsset=").append(tradingDateOfUnderlyingAsset());
        builder.append(", theDateKnockOutOccurred=").append(theDateKnockOutOccurred());
        builder.append(", ampmTypeCode=").append(ampmTypeCode());
        builder.append(", underlyingIsinCode=").append(underlyingIsinCode());
        builder.append(", indexId=").append(indexId());
        builder.append(", underlyingTodaysHigh=");
        Codec.appendText(builder, buffer, offset + UNDERLYING_TODAYS_HIGH_OFFSET, 11);
        builder.append(", underlyingTodaysLow=");
        Codec.appendText(builder, buffer, offset + UNDERLYING_TODAYS_LOW_OFFSET, 11);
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
