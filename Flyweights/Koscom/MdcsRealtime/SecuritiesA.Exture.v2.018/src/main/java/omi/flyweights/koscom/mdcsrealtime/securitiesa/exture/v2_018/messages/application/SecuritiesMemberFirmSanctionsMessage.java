package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.TextView;

/**
 * Represents the SecuritiesMemberFirmSanctionsMessage message from the SecuritiesA protocol.
 *
 * <p>
 * Securities Member Firm Imposing/Lifting of Sanctions.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesMemberFirmSanctionsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Member Firm Sanctions Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 12;

    /**
     * Where {@link #disclosingDataTypeCode()} starts, from the message's start.
     */
    public static final int DISCLOSING_DATA_TYPE_CODE_OFFSET = 18;

    /**
     * Where {@link #disclosureTime()} starts, from the message's start.
     */
    public static final int DISCLOSURE_TIME_OFFSET = 21;

    /**
     * Where {@link #memberNumber()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_OFFSET = 30;

    /**
     * Where {@link #memberFirmTrustPrincipalTypeCode()} starts, from the message's start.
     */
    public static final int MEMBER_FIRM_TRUST_PRINCIPAL_TYPE_CODE_OFFSET = 35;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 40;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView disclosingDataTypeCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView disclosureTimeView = new TextView(9, (byte) ' ', false, true);

    private final TextView memberNumberView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesMemberFirmSanctionsMessage() {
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
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * A data type code indicating a Batch data change and imposing/lifting sanctions to/from member firm.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView disclosingDataTypeCode() {
        return disclosingDataTypeCodeView.wrap(buffer, offset + DISCLOSING_DATA_TYPE_CODE_OFFSET);
    }

    /**
     * A data type code indicating a Batch data change and imposing/lifting sanctions to/from member firm.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long disclosingDataTypeCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + DISCLOSING_DATA_TYPE_CODE_OFFSET);
    }

    /**
     * The time to disclose market operation information and market measures for trade such as corrections for the previous day's notice, and today's notice.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView disclosureTime() {
        return disclosureTimeView.wrap(buffer, offset + DISCLOSURE_TIME_OFFSET);
    }

    /**
     * A designated number for each member firm.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber() {
        return memberNumberView.wrap(buffer, offset + MEMBER_NUMBER_OFFSET);
    }

    /**
     * A designated number for each member firm.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumberRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_OFFSET);
    }

    /**
     * Allowance or sanctions for member's trading. Bitwise operation. 1: Ask Trust 2: Ask Principal 4: Bid Trust 8: Bid Principal.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long memberFirmTrustPrincipalTypeCode() {
        return Codec.getDigits(buffer, offset + MEMBER_FIRM_TRUST_PRINCIPAL_TYPE_CODE_OFFSET, 5);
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
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", disclosingDataTypeCode=").append(disclosingDataTypeCode());
        builder.append(", disclosureTime=").append(disclosureTime());
        builder.append(", memberNumber=").append(memberNumber());
        builder.append(", memberFirmTrustPrincipalTypeCode=");
        Codec.appendText(builder, buffer, offset + MEMBER_FIRM_TRUST_PRINCIPAL_TYPE_CODE_OFFSET, 5);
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
