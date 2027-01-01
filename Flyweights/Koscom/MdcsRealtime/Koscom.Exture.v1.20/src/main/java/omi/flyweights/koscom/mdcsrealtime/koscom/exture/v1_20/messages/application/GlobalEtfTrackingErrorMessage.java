package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the GlobalEtfTrackingErrorMessage message from the Koscom protocol.
 *
 * <p>
 * Global ETF tracking error and signed disparate ratio.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GlobalEtfTrackingErrorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Global Etf Tracking Error Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #seqNumber()} starts, from the message's start.
     */
    public static final int SEQ_NUMBER_OFFSET = 12;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 20;

    /**
     * Where {@link #trackingError()} starts, from the message's start.
     */
    public static final int TRACKING_ERROR_OFFSET = 28;

    /**
     * The decimal places of {@link #trackingError()}: its raw integer is the value times ten to this power.
     */
    public static final int TRACKING_ERROR_DECIMALS = 2;

    /**
     * Where {@link #disparateRatioSign()} starts, from the message's start.
     */
    public static final int DISPARATE_RATIO_SIGN_OFFSET = 37;

    /**
     * Where {@link #disparateRatio()} starts, from the message's start.
     */
    public static final int DISPARATE_RATIO_OFFSET = 38;

    /**
     * The decimal places of {@link #disparateRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPARATE_RATIO_DECIMALS = 2;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 54;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GlobalEtfTrackingErrorMessage() {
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
     * Standard Code(ISIN) ISIN ← ETN Symbol Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * 1~99999999 Transmission Sequence Number to check number of orders.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long seqNumber() {
        return Codec.getDigits(buffer, offset + SEQ_NUMBER_OFFSET, 8);
    }

    /**
     * YYYMMDD:Last business day.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long date() {
        return Codec.getClock(buffer, offset + DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 9(7)V9(2), Unit:%.
     *
     * @return the raw integer, the value times ten to the power of TRACKING_ERROR_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long trackingError() {
        return Codec.getTextDecimal(buffer, offset + TRACKING_ERROR_OFFSET, 9, 2, false);
    }

    /**
     * SPACE:0, '+':&gt;0, '-':&lt;0.
     *
     * @return the character
     */
    public char disparateRatioSign() {
        return (char) (buffer.getByte(offset + DISPARATE_RATIO_SIGN_OFFSET) & 0xFF);
    }

    /**
     * 9(7)V9(2), Unit:%.
     *
     * @return the raw integer, the value times ten to the power of DISPARATE_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long disparateRatio() {
        return Codec.getTextDecimal(buffer, offset + DISPARATE_RATIO_OFFSET, 9, 2, false);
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
        builder.append("isin=").append(isin());
        builder.append(", seqNumber=");
        Codec.appendText(builder, buffer, offset + SEQ_NUMBER_OFFSET, 8);
        builder.append(", date=");
        Codec.appendText(builder, buffer, offset + DATE_OFFSET, 8);
        builder.append(", trackingError=");
        Codec.appendText(builder, buffer, offset + TRACKING_ERROR_OFFSET, 9);
        builder.append(", disparateRatioSign=").append(disparateRatioSign());
        builder.append(", disparateRatio=");
        Codec.appendText(builder, buffer, offset + DISPARATE_RATIO_OFFSET, 9);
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
