package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.TextView;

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
     * Where {@link #indexedInterestRate()} starts, from the message's start.
     */
    public static final int INDEXED_INTEREST_RATE_OFFSET = 33;

    /**
     * Where {@link #interestRate30Day()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_30_DAY_OFFSET = 45;

    /**
     * Where {@link #interestRate90Day()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_90_DAY_OFFSET = 57;

    /**
     * Where {@link #interestRate180Day()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_180_DAY_OFFSET = 69;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 81;

    private final TextView disclosureDateView = new TextView(14, (byte) ' ', false, true);

    private final TextView rfrView = new TextView(9, (byte) ' ', false, true);

    private final TextView indexedInterestRateView = new TextView(12, (byte) ' ', false, true);

    private final TextView interestRate30DayView = new TextView(12, (byte) ' ', false, true);

    private final TextView interestRate90DayView = new TextView(12, (byte) ' ', false, true);

    private final TextView interestRate180DayView = new TextView(12, (byte) ' ', false, true);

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
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView disclosureDate() {
        return disclosureDateView.wrap(buffer, offset + DISCLOSURE_DATE_OFFSET);
    }

    /**
     * 999V999999 Based on the previous business day(RP settlement date) of the disclosure date.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rfr() {
        return rfrView.wrap(buffer, offset + RFR_OFFSET);
    }

    /**
     * Indexed interest rate 9999V99999999.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexedInterestRate() {
        return indexedInterestRateView.wrap(buffer, offset + INDEXED_INTEREST_RATE_OFFSET);
    }

    /**
     * 30 day average interest rate 9999V99999999.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView interestRate30Day() {
        return interestRate30DayView.wrap(buffer, offset + INTEREST_RATE_30_DAY_OFFSET);
    }

    /**
     * 90 day average interest rate 9999V99999999.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView interestRate90Day() {
        return interestRate90DayView.wrap(buffer, offset + INTEREST_RATE_90_DAY_OFFSET);
    }

    /**
     * 180 day average interest rate 9999V99999999.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView interestRate180Day() {
        return interestRate180DayView.wrap(buffer, offset + INTEREST_RATE_180_DAY_OFFSET);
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
        builder.append(", disclosureDate=").append(disclosureDate());
        builder.append(", rfr=").append(rfr());
        builder.append(", indexedInterestRate=").append(indexedInterestRate());
        builder.append(", interestRate30Day=").append(interestRate30Day());
        builder.append(", interestRate90Day=").append(interestRate90Day());
        builder.append(", interestRate180Day=").append(interestRate180Day());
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
