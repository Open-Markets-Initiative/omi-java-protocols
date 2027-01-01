package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the KOtcMarketActionMessage message from the Koscom protocol.
 *
 * <p>
 * K-OTC Market Action. Basis price and upper/lower limit price changes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class KOtcMarketActionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "K Otc Market Action Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 95;

    /**
     * Where {@link #isinNullable()} starts, from the message's start.
     */
    public static final int ISIN_NULLABLE_OFFSET = 0;

    /**
     * Where {@link #dataType()} starts, from the message's start.
     */
    public static final int DATA_TYPE_OFFSET = 12;

    /**
     * Where {@link #changeDate()} starts, from the message's start.
     */
    public static final int CHANGE_DATE_OFFSET = 14;

    /**
     * Where {@link #changeTime()} starts, from the message's start.
     */
    public static final int CHANGE_TIME_OFFSET = 22;

    /**
     * Where {@link #basisPriceBeforeAction()} starts, from the message's start.
     */
    public static final int BASIS_PRICE_BEFORE_ACTION_OFFSET = 30;

    /**
     * Where {@link #upperLimitPriceBeforeAction()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_PRICE_BEFORE_ACTION_OFFSET = 39;

    /**
     * Where {@link #lowerLimitPriceBeforeAction()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_PRICE_BEFORE_ACTION_OFFSET = 48;

    /**
     * Where {@link #basisPriceAfterAction()} starts, from the message's start.
     */
    public static final int BASIS_PRICE_AFTER_ACTION_OFFSET = 57;

    /**
     * Where {@link #upperLimitPriceAfterAction()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_PRICE_AFTER_ACTION_OFFSET = 66;

    /**
     * Where {@link #lowerLimitPriceAfterAction()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_PRICE_AFTER_ACTION_OFFSET = 75;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 94;

    private final TextView isinNullableView = new TextView(12, (byte) ' ', false, true);

    private final TextView dataTypeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public KOtcMarketActionMessage() {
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
     * Standard Code(ISIN) ISIN ← Issue code (in case that data type is not 01, then "0").
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinNullable() {
        return isinNullableView.wrap(buffer, offset + ISIN_NULLABLE_OFFSET);
    }

    /**
     * 01: change of basis price and upper/lower limit price 02: temporary halt, 03: resumption after temporary halt.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView dataType() {
        return dataTypeView.wrap(buffer, offset + DATA_TYPE_OFFSET);
    }

    /**
     * 01: change of basis price and upper/lower limit price 02: temporary halt, 03: resumption after temporary halt.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long dataTypeRaw() {
        return (Codec.getShortBE(buffer, offset + DATA_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * YYYYMMDD(in case that data type is not 01, then "0").
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long changeDate() {
        return Codec.getClock(buffer, offset + CHANGE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * HHMMSSMM(in case that data type is not 01, then "0").
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long changeTime() {
        return Codec.getClock(buffer, offset + CHANGE_TIME_OFFSET, 8, "hhiissff");
    }

    /**
     * Unit: KRW (in case that data type is not 01, then "0").
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long basisPriceBeforeAction() {
        return Codec.getDigits(buffer, offset + BASIS_PRICE_BEFORE_ACTION_OFFSET, 9);
    }

    /**
     * Unit: KRW (in case that data type is not 01, then "0").
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long upperLimitPriceBeforeAction() {
        return Codec.getDigits(buffer, offset + UPPER_LIMIT_PRICE_BEFORE_ACTION_OFFSET, 9);
    }

    /**
     * Unit: KRW (in case that data type is not 01, then "0").
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lowerLimitPriceBeforeAction() {
        return Codec.getDigits(buffer, offset + LOWER_LIMIT_PRICE_BEFORE_ACTION_OFFSET, 9);
    }

    /**
     * Unit: KRW (in case that data type is not 01, then "0").
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long basisPriceAfterAction() {
        return Codec.getDigits(buffer, offset + BASIS_PRICE_AFTER_ACTION_OFFSET, 9);
    }

    /**
     * Unit: KRW (in case that data type is not 01, then "0").
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long upperLimitPriceAfterAction() {
        return Codec.getDigits(buffer, offset + UPPER_LIMIT_PRICE_AFTER_ACTION_OFFSET, 9);
    }

    /**
     * Unit: KRW (in case that data type is not 01, then "0").
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lowerLimitPriceAfterAction() {
        return Codec.getDigits(buffer, offset + LOWER_LIMIT_PRICE_AFTER_ACTION_OFFSET, 9);
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("isinNullable=").append(isinNullable());
        builder.append(", dataType=").append(dataType());
        builder.append(", changeDate=");
        Codec.appendText(builder, buffer, offset + CHANGE_DATE_OFFSET, 8);
        builder.append(", changeTime=");
        Codec.appendText(builder, buffer, offset + CHANGE_TIME_OFFSET, 8);
        builder.append(", basisPriceBeforeAction=");
        Codec.appendText(builder, buffer, offset + BASIS_PRICE_BEFORE_ACTION_OFFSET, 9);
        builder.append(", upperLimitPriceBeforeAction=");
        Codec.appendText(builder, buffer, offset + UPPER_LIMIT_PRICE_BEFORE_ACTION_OFFSET, 9);
        builder.append(", lowerLimitPriceBeforeAction=");
        Codec.appendText(builder, buffer, offset + LOWER_LIMIT_PRICE_BEFORE_ACTION_OFFSET, 9);
        builder.append(", basisPriceAfterAction=");
        Codec.appendText(builder, buffer, offset + BASIS_PRICE_AFTER_ACTION_OFFSET, 9);
        builder.append(", upperLimitPriceAfterAction=");
        Codec.appendText(builder, buffer, offset + UPPER_LIMIT_PRICE_AFTER_ACTION_OFFSET, 9);
        builder.append(", lowerLimitPriceAfterAction=");
        Codec.appendText(builder, buffer, offset + LOWER_LIMIT_PRICE_AFTER_ACTION_OFFSET, 9);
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
