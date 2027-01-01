package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.TextView;

/**
 * Represents the RegularBondsInstallmentRepaymentDateMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Regular Bonds installment repayment date.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RegularBondsInstallmentRepaymentDateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Regular Bonds Installment Repayment Date Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #installmentRepaymentDate()} starts, from the message's start.
     */
    public static final int INSTALLMENT_REPAYMENT_DATE_OFFSET = 20;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 28;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RegularBondsInstallmentRepaymentDateMessage() {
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
     * Redemption at maturity date with level/un-leveled payment.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long installmentRepaymentDate() {
        return Codec.getClock(buffer, offset + INSTALLMENT_REPAYMENT_DATE_OFFSET, 8, "yyyyoodd");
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
        builder.append(", installmentRepaymentDate=");
        Codec.appendText(builder, buffer, offset + INSTALLMENT_REPAYMENT_DATE_OFFSET, 8);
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
