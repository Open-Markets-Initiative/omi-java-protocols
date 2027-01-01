package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the MkfBondIndexMessage message from the Koscom protocol.
 *
 * <p>
 * MKF Bond Index real-time message. Carries total profit / clean price / market price / call and zero re-investment indices, futures basis price, duration, convexity, and YTM for one bond index identifier.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MkfBondIndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mkf Bond Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 109;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 4;

    /**
     * Where {@link #standardDate()} starts, from the message's start.
     */
    public static final int STANDARD_DATE_OFFSET = 10;

    /**
     * Where {@link #standardTime()} starts, from the message's start.
     */
    public static final int STANDARD_TIME_OFFSET = 18;

    /**
     * Where {@link #totalProfitIndex()} starts, from the message's start.
     */
    public static final int TOTAL_PROFIT_INDEX_OFFSET = 24;

    /**
     * The decimal places of {@link #totalProfitIndex()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_PROFIT_INDEX_DECIMALS = 4;

    /**
     * Where {@link #cleanPriceIndex()} starts, from the message's start.
     */
    public static final int CLEAN_PRICE_INDEX_OFFSET = 34;

    /**
     * The decimal places of {@link #cleanPriceIndex()}: its raw integer is the value times ten to this power.
     */
    public static final int CLEAN_PRICE_INDEX_DECIMALS = 4;

    /**
     * Where {@link #marketPriceIndex()} starts, from the message's start.
     */
    public static final int MARKET_PRICE_INDEX_OFFSET = 44;

    /**
     * The decimal places of {@link #marketPriceIndex()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PRICE_INDEX_DECIMALS = 4;

    /**
     * Where {@link #callReInvestmentIndex()} starts, from the message's start.
     */
    public static final int CALL_RE_INVESTMENT_INDEX_OFFSET = 54;

    /**
     * The decimal places of {@link #callReInvestmentIndex()}: its raw integer is the value times ten to this power.
     */
    public static final int CALL_RE_INVESTMENT_INDEX_DECIMALS = 4;

    /**
     * Where {@link #zeroReInvestmentIndex()} starts, from the message's start.
     */
    public static final int ZERO_RE_INVESTMENT_INDEX_OFFSET = 64;

    /**
     * The decimal places of {@link #zeroReInvestmentIndex()}: its raw integer is the value times ten to this power.
     */
    public static final int ZERO_RE_INVESTMENT_INDEX_DECIMALS = 4;

    /**
     * Where {@link #futuresBasisPrice()} starts, from the message's start.
     */
    public static final int FUTURES_BASIS_PRICE_OFFSET = 74;

    /**
     * The decimal places of {@link #futuresBasisPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FUTURES_BASIS_PRICE_DECIMALS = 2;

    /**
     * Where {@link #averageDurationNullable()} starts, from the message's start.
     */
    public static final int AVERAGE_DURATION_NULLABLE_OFFSET = 83;

    /**
     * The decimal places of {@link #averageDurationNullable()}: its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_DURATION_NULLABLE_DECIMALS = 3;

    /**
     * Where {@link #averageConvexity()} starts, from the message's start.
     */
    public static final int AVERAGE_CONVEXITY_OFFSET = 89;

    /**
     * The decimal places of {@link #averageConvexity()}: its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_CONVEXITY_DECIMALS = 3;

    /**
     * Where {@link #averageYtm()} starts, from the message's start.
     */
    public static final int AVERAGE_YTM_OFFSET = 95;

    /**
     * The decimal places of {@link #averageYtm()}: its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_YTM_DECIMALS = 3;

    /**
     * Where {@link #averageForwardYtm()} starts, from the message's start.
     */
    public static final int AVERAGE_FORWARD_YTM_OFFSET = 101;

    /**
     * The decimal places of {@link #averageForwardYtm()}: its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_FORWARD_YTM_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 108;

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MkfBondIndexMessage() {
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
     * MKF Bond Index identifier. Refer to the Code Table sheet.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * MKF Bond Index identifier. Refer to the Code Table sheet.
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
     * Standard date for the index calculation in YYYYMMDD format.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long standardDate() {
        return Codec.getClock(buffer, offset + STANDARD_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Standard time in HHMMSS. Range 09:00:00 to ~15:30. Cycle: 1 min.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long standardTime() {
        return Codec.getClock(buffer, offset + STANDARD_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Total profit index (10 ASCII digits with 4 implied decimal places). Standard 10,000.
     *
     * @return the raw integer, the value times ten to the power of TOTAL_PROFIT_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long totalProfitIndex() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_PROFIT_INDEX_OFFSET, 10, 4, false);
    }

    /**
     * Clean price index (10 ASCII digits with 4 implied decimal places). Standard 10,000.
     *
     * @return the raw integer, the value times ten to the power of CLEAN_PRICE_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long cleanPriceIndex() {
        return Codec.getTextDecimal(buffer, offset + CLEAN_PRICE_INDEX_OFFSET, 10, 4, false);
    }

    /**
     * Market price index (10 ASCII digits with 4 implied decimal places). Standard 10,000.
     *
     * @return the raw integer, the value times ten to the power of MARKET_PRICE_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long marketPriceIndex() {
        return Codec.getTextDecimal(buffer, offset + MARKET_PRICE_INDEX_OFFSET, 10, 4, false);
    }

    /**
     * Call re-investment index (10 ASCII digits with 4 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CALL_RE_INVESTMENT_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long callReInvestmentIndex() {
        return Codec.getTextDecimal(buffer, offset + CALL_RE_INVESTMENT_INDEX_OFFSET, 10, 4, false);
    }

    /**
     * Zero re-investment index (10 ASCII digits with 4 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of ZERO_RE_INVESTMENT_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long zeroReInvestmentIndex() {
        return Codec.getTextDecimal(buffer, offset + ZERO_RE_INVESTMENT_INDEX_OFFSET, 10, 4, false);
    }

    /**
     * Futures basis price (9 ASCII digits with 2 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of FUTURES_BASIS_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long futuresBasisPrice() {
        return Codec.getTextDecimal(buffer, offset + FUTURES_BASIS_PRICE_OFFSET, 9, 2, false);
    }

    /**
     * Average duration (6 ASCII digits with 3 implied decimal places). Not calculated for MKF; set to '0'.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_DURATION_NULLABLE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long averageDurationNullable() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_DURATION_NULLABLE_OFFSET, 6, 3, false);
    }

    /**
     * Average convexity (6 ASCII digits with 3 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_CONVEXITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long averageConvexity() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_CONVEXITY_OFFSET, 6, 3, false);
    }

    /**
     * Average yield to maturity (6 ASCII digits with 3 implied decimal places). Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_YTM_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long averageYtm() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_YTM_OFFSET, 6, 3, false);
    }

    /**
     * Average forward yield to maturity (6 ASCII digits with 3 implied decimal places). Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_FORWARD_YTM_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long averageForwardYtm() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_FORWARD_YTM_OFFSET, 6, 3, false);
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
        builder.append("indexId=").append(indexId());
        builder.append(", standardDate=");
        Codec.appendText(builder, buffer, offset + STANDARD_DATE_OFFSET, 8);
        builder.append(", standardTime=");
        Codec.appendText(builder, buffer, offset + STANDARD_TIME_OFFSET, 6);
        builder.append(", totalProfitIndex=");
        Codec.appendText(builder, buffer, offset + TOTAL_PROFIT_INDEX_OFFSET, 10);
        builder.append(", cleanPriceIndex=");
        Codec.appendText(builder, buffer, offset + CLEAN_PRICE_INDEX_OFFSET, 10);
        builder.append(", marketPriceIndex=");
        Codec.appendText(builder, buffer, offset + MARKET_PRICE_INDEX_OFFSET, 10);
        builder.append(", callReInvestmentIndex=");
        Codec.appendText(builder, buffer, offset + CALL_RE_INVESTMENT_INDEX_OFFSET, 10);
        builder.append(", zeroReInvestmentIndex=");
        Codec.appendText(builder, buffer, offset + ZERO_RE_INVESTMENT_INDEX_OFFSET, 10);
        builder.append(", futuresBasisPrice=");
        Codec.appendText(builder, buffer, offset + FUTURES_BASIS_PRICE_OFFSET, 9);
        builder.append(", averageDurationNullable=");
        Codec.appendText(builder, buffer, offset + AVERAGE_DURATION_NULLABLE_OFFSET, 6);
        builder.append(", averageConvexity=");
        Codec.appendText(builder, buffer, offset + AVERAGE_CONVEXITY_OFFSET, 6);
        builder.append(", averageYtm=");
        Codec.appendText(builder, buffer, offset + AVERAGE_YTM_OFFSET, 6);
        builder.append(", averageForwardYtm=");
        Codec.appendText(builder, buffer, offset + AVERAGE_FORWARD_YTM_OFFSET, 6);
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
