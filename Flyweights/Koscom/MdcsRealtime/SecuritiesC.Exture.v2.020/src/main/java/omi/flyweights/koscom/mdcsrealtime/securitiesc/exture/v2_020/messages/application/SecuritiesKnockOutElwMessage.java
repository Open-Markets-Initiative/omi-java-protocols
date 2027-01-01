package omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_020.types.TextView;

/**
 * Represents the SecuritiesKnockOutElwMessage message from the SecuritiesC protocol.
 *
 * <p>
 * Knock-out ELW reference.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesKnockOutElwMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Knock Out Elw Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 534;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #basePriceToKnockOutElw()} starts, from the message's start.
     */
    public static final int BASE_PRICE_TO_KNOCK_OUT_ELW_OFFSET = 20;

    /**
     * The decimal places of {@link #basePriceToKnockOutElw()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BASE_PRICE_TO_KNOCK_OUT_ELW_DECIMALS = 3;

    /**
     * Where {@link #knockOutElwRights()} starts, from the message's start.
     */
    public static final int KNOCK_OUT_ELW_RIGHTS_OFFSET = 33;

    /**
     * Where {@link #knockOutElwCalculationOfAppraisedPrice()} starts, from the message's start.
     */
    public static final int KNOCK_OUT_ELW_CALCULATION_OF_APPRAISED_PRICE_OFFSET = 233;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 533;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView knockOutElwRightsView = new TextView(200, (byte) ' ', false, true);

    private final TextView knockOutElwCalculationOfAppraisedPriceView = new TextView(300, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesKnockOutElwMessage() {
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
     * Base Price to knock-out ELW.
     *
     * @return the raw integer, the value times ten to the power of BASE_PRICE_TO_KNOCK_OUT_ELW_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long basePriceToKnockOutElw() {
        return Codec.getTextDecimal(buffer, offset + BASE_PRICE_TO_KNOCK_OUT_ELW_OFFSET, 13, 3, true);
    }

    /**
     * Knock-out ELW_Rights.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView knockOutElwRights() {
        return knockOutElwRightsView.wrap(buffer, offset + KNOCK_OUT_ELW_RIGHTS_OFFSET);
    }

    /**
     * A method to calculate an appraised price of an knock-out ELW issue.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView knockOutElwCalculationOfAppraisedPrice() {
        return knockOutElwCalculationOfAppraisedPriceView.wrap(buffer, offset + KNOCK_OUT_ELW_CALCULATION_OF_APPRAISED_PRICE_OFFSET);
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
        builder.append(", basePriceToKnockOutElw=");
        Codec.appendText(builder, buffer, offset + BASE_PRICE_TO_KNOCK_OUT_ELW_OFFSET, 13);
        builder.append(", knockOutElwRights=").append(knockOutElwRights());
        builder.append(", knockOutElwCalculationOfAppraisedPrice=").append(knockOutElwCalculationOfAppraisedPrice());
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
