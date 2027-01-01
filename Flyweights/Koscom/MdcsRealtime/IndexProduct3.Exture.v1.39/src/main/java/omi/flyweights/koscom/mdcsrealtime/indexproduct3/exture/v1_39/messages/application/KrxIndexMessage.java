package omi.flyweights.koscom.mdcsrealtime.indexproduct3.exture.v1_39.messages.application;

import omi.flyweights.koscom.mdcsrealtime.indexproduct3.exture.v1_39.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.indexproduct3.exture.v1_39.enums.IndexChangeSignAgainstThePreviousDay;
import omi.flyweights.koscom.mdcsrealtime.indexproduct3.exture.v1_39.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.indexproduct3.exture.v1_39.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.indexproduct3.exture.v1_39.types.Message;
import omi.flyweights.koscom.mdcsrealtime.indexproduct3.exture.v1_39.types.TextView;

/**
 * Represents the KrxIndexMessage message from the IndexProduct3 protocol.
 *
 * <p>
 * Krx Index real-time message. Reports current index value, change against previous day, accumulated trading volume, and accumulated trading value for one index. The Index ID field identifies which index group (KRX Index Group 1/2/3, Sector A/B, Gold Spot, or Equity Derivatives) this record belongs to.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class KrxIndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Krx Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 6;

    /**
     * Where {@link #calculationTime()} starts, from the message's start.
     */
    public static final int CALCULATION_TIME_OFFSET = 18;

    /**
     * Where {@link #index()} starts, from the message's start.
     */
    public static final int INDEX_OFFSET = 24;

    /**
     * The decimal places of {@link #index()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int INDEX_DECIMALS = 2;

    /**
     * Where {@link #indexChangeSignAgainstThePreviousDay()} starts, from the message's start.
     */
    public static final int INDEX_CHANGE_SIGN_AGAINST_THE_PREVIOUS_DAY_OFFSET = 33;

    /**
     * Where {@link #indexChangeAgainstThePreviousDay()} starts, from the message's start.
     */
    public static final int INDEX_CHANGE_AGAINST_THE_PREVIOUS_DAY_OFFSET = 34;

    /**
     * The decimal places of {@link #indexChangeAgainstThePreviousDay()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int INDEX_CHANGE_AGAINST_THE_PREVIOUS_DAY_DECIMALS = 2;

    /**
     * Where {@link #accumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VOLUME_OFFSET = 43;

    /**
     * Where {@link #accumulatedTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_TRADING_VALUE_OFFSET = 55;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 71;

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public KrxIndexMessage() {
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
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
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
     * ISIN code for the index. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Index calculation time. During market hours: HHMMSS (time:min:sec). End of the regular session: JUNJJJ. End of the off-hours session: EXTJJJ.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long calculationTime() {
        return Codec.getClock(buffer, offset + CALCULATION_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Current index value (9 ASCII digits with 2 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long index() {
        return Codec.getTextDecimal(buffer, offset + INDEX_OFFSET, 9, 2, true);
    }

    /**
     * Sign of the index change against the previous day. '+' ascended, ' ' unchanged, '-' declined.
     *
     * @return the value, or null when the protocol declares none for {@link #indexChangeSignAgainstThePreviousDayRaw()}
     */
    public IndexChangeSignAgainstThePreviousDay indexChangeSignAgainstThePreviousDay() {
        return IndexChangeSignAgainstThePreviousDay.get(indexChangeSignAgainstThePreviousDayRaw());
    }

    /**
     * Sign of the index change against the previous day. '+' ascended, ' ' unchanged, '-' declined.
     *
     * @return the value as it was sent
     */
    public char indexChangeSignAgainstThePreviousDayRaw() {
        return (char) (buffer.getByte(offset + INDEX_CHANGE_SIGN_AGAINST_THE_PREVIOUS_DAY_OFFSET) & 0xFF);
    }

    /**
     * Magnitude of the index change against the previous day (9 ASCII digits with 2 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of INDEX_CHANGE_AGAINST_THE_PREVIOUS_DAY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long indexChangeAgainstThePreviousDay() {
        return Codec.getTextDecimal(buffer, offset + INDEX_CHANGE_AGAINST_THE_PREVIOUS_DAY_OFFSET, 9, 2, true);
    }

    /**
     * Accumulated trading volume of the index constituents (12 ASCII digits). Unit: 1,000 shares.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedTradingVolume() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Accumulated trading value of the index constituents (12 ASCII digits). Unit: Million KRW.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedTradingValue() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_TRADING_VALUE_OFFSET, 12);
    }

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("indexId=").append(indexId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", calculationTime=");
        Codec.appendText(builder, buffer, offset + CALCULATION_TIME_OFFSET, 6);
        builder.append(", index=");
        Codec.appendText(builder, buffer, offset + INDEX_OFFSET, 9);
        IndexChangeSignAgainstThePreviousDay indexChangeSignAgainstThePreviousDay = indexChangeSignAgainstThePreviousDay();
        if (indexChangeSignAgainstThePreviousDay == null) {
            builder.append(", indexChangeSignAgainstThePreviousDay=").append(indexChangeSignAgainstThePreviousDayRaw());
        }
        else {
            builder.append(", indexChangeSignAgainstThePreviousDay=").append(indexChangeSignAgainstThePreviousDay.name());
        }
        builder.append(", indexChangeAgainstThePreviousDay=");
        Codec.appendText(builder, buffer, offset + INDEX_CHANGE_AGAINST_THE_PREVIOUS_DAY_OFFSET, 9);
        builder.append(", accumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
        builder.append(", accumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_TRADING_VALUE_OFFSET, 12);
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
