package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.TextView;

/**
 * Represents the KtbShortTermYieldMessage message from the BondA protocol.
 *
 * <p>
 * KTB Short-term Yield reference.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class KtbShortTermYieldMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ktb Short Term Yield Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #transmissionDate()} starts, from the message's start.
     */
    public static final int TRANSMISSION_DATE_OFFSET = 0;

    /**
     * Where {@link #calculationTimeLong()} starts, from the message's start.
     */
    public static final int CALCULATION_TIME_LONG_OFFSET = 8;

    /**
     * Where {@link #shortTermInterestRatesTypeCode()} starts, from the message's start.
     */
    public static final int SHORT_TERM_INTEREST_RATES_TYPE_CODE_OFFSET = 17;

    /**
     * Where {@link #shortTermYield()} starts, from the message's start.
     */
    public static final int SHORT_TERM_YIELD_OFFSET = 18;

    /**
     * The decimal places of {@link #shortTermYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SHORT_TERM_YIELD_DECIMALS = 6;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 31;

    private final TextView calculationTimeLongView = new TextView(9, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public KtbShortTermYieldMessage() {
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
     * Transmission Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long transmissionDate() {
        return Codec.getClock(buffer, offset + TRANSMISSION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Calculation Time.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView calculationTimeLong() {
        return calculationTimeLongView.wrap(buffer, offset + CALCULATION_TIME_LONG_OFFSET);
    }

    /**
     * Short-term Interest Rates Type Code.
     *
     * @return the character
     */
    public char shortTermInterestRatesTypeCode() {
        return (char) (buffer.getByte(offset + SHORT_TERM_INTEREST_RATES_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Short-term Yield.
     *
     * @return the raw integer, the value times ten to the power of SHORT_TERM_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long shortTermYield() {
        return Codec.getTextDecimal(buffer, offset + SHORT_TERM_YIELD_OFFSET, 13, 6, true);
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
        builder.append("transmissionDate=");
        Codec.appendText(builder, buffer, offset + TRANSMISSION_DATE_OFFSET, 8);
        builder.append(", calculationTimeLong=").append(calculationTimeLong());
        builder.append(", shortTermInterestRatesTypeCode=").append(shortTermInterestRatesTypeCode());
        builder.append(", shortTermYield=");
        Codec.appendText(builder, buffer, offset + SHORT_TERM_YIELD_OFFSET, 13);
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
