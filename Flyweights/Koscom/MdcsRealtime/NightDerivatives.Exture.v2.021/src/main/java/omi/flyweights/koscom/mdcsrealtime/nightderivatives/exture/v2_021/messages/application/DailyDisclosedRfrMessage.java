package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;

/**
 * Represents the DailyDisclosedRfrMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Daily disclosed Risk-Free Rate (RFR) reference.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DailyDisclosedRfrMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Daily Disclosed Rfr Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 82;

    /**
     * Where {@link #baseDate()} starts, from the message's start.
     */
    public static final int BASE_DATE_OFFSET = 0;

    /**
     * Where {@link #disclosureType()} starts, from the message's start.
     */
    public static final int DISCLOSURE_TYPE_OFFSET = 8;

    /**
     * Where {@link #disclosureDate()} starts, from the message's start.
     */
    public static final int DISCLOSURE_DATE_OFFSET = 10;

    /**
     * Where {@link #rfr()} starts, from the message's start.
     */
    public static final int RFR_OFFSET = 24;

    /**
     * The decimal places of {@link #rfr()}: its raw integer is the value times ten to this power.
     */
    public static final int RFR_DECIMALS = 6;

    /**
     * Where {@link #indexedInterestRate()} starts, from the message's start.
     */
    public static final int INDEXED_INTEREST_RATE_OFFSET = 33;

    /**
     * The decimal places of {@link #indexedInterestRate()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEXED_INTEREST_RATE_DECIMALS = 8;

    /**
     * Where {@link #interestRate30Day()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_30_DAY_OFFSET = 45;

    /**
     * The decimal places of {@link #interestRate30Day()}: its raw integer is the value times ten to this power.
     */
    public static final int INTEREST_RATE_30_DAY_DECIMALS = 8;

    /**
     * Where {@link #interestRate90Day()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_90_DAY_OFFSET = 57;

    /**
     * The decimal places of {@link #interestRate90Day()}: its raw integer is the value times ten to this power.
     */
    public static final int INTEREST_RATE_90_DAY_DECIMALS = 8;

    /**
     * Where {@link #interestRate180Day()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_180_DAY_OFFSET = 69;

    /**
     * The decimal places of {@link #interestRate180Day()}: its raw integer is the value times ten to this power.
     */
    public static final int INTEREST_RATE_180_DAY_DECIMALS = 8;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 81;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DailyDisclosedRfrMessage() {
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
     * Risk Free Reference rate Base Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long baseDate() {
        return Codec.getClock(buffer, offset + BASE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 1: Periodic disclosure 2 or more: Occasional disclosure.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long disclosureType() {
        return Codec.getDigits(buffer, offset + DISCLOSURE_TYPE_OFFSET, 2);
    }

    /**
     * Disclosure date.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long disclosureDate() {
        return Codec.getClock(buffer, offset + DISCLOSURE_DATE_OFFSET, 14, "yyyyooddhhiiss");
    }

    /**
     * 999V999999 Based on the previous business day(RP settlement date) of the disclosure date.
     *
     * @return the raw integer, the value times ten to the power of RFR_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long rfr() {
        return Codec.getTextDecimal(buffer, offset + RFR_OFFSET, 9, 6, false);
    }

    /**
     * Indexed interest rate 9999V99999999.
     *
     * @return the raw integer, the value times ten to the power of INDEXED_INTEREST_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long indexedInterestRate() {
        return Codec.getTextDecimal(buffer, offset + INDEXED_INTEREST_RATE_OFFSET, 12, 8, false);
    }

    /**
     * 30 day average interest rate 9999V99999999.
     *
     * @return the raw integer, the value times ten to the power of INTEREST_RATE_30_DAY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long interestRate30Day() {
        return Codec.getTextDecimal(buffer, offset + INTEREST_RATE_30_DAY_OFFSET, 12, 8, false);
    }

    /**
     * 90 day average interest rate 9999V99999999.
     *
     * @return the raw integer, the value times ten to the power of INTEREST_RATE_90_DAY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long interestRate90Day() {
        return Codec.getTextDecimal(buffer, offset + INTEREST_RATE_90_DAY_OFFSET, 12, 8, false);
    }

    /**
     * 180 day average interest rate 9999V99999999.
     *
     * @return the raw integer, the value times ten to the power of INTEREST_RATE_180_DAY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long interestRate180Day() {
        return Codec.getTextDecimal(buffer, offset + INTEREST_RATE_180_DAY_OFFSET, 12, 8, false);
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
        builder.append("baseDate=");
        Codec.appendText(builder, buffer, offset + BASE_DATE_OFFSET, 8);
        builder.append(", disclosureType=");
        Codec.appendText(builder, buffer, offset + DISCLOSURE_TYPE_OFFSET, 2);
        builder.append(", disclosureDate=");
        Codec.appendText(builder, buffer, offset + DISCLOSURE_DATE_OFFSET, 14);
        builder.append(", rfr=");
        Codec.appendText(builder, buffer, offset + RFR_OFFSET, 9);
        builder.append(", indexedInterestRate=");
        Codec.appendText(builder, buffer, offset + INDEXED_INTEREST_RATE_OFFSET, 12);
        builder.append(", interestRate30Day=");
        Codec.appendText(builder, buffer, offset + INTEREST_RATE_30_DAY_OFFSET, 12);
        builder.append(", interestRate90Day=");
        Codec.appendText(builder, buffer, offset + INTEREST_RATE_90_DAY_OFFSET, 12);
        builder.append(", interestRate180Day=");
        Codec.appendText(builder, buffer, offset + INTEREST_RATE_180_DAY_OFFSET, 12);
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
