package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the EtpOperatorInformationMessage message from the Koscom protocol.
 *
 * <p>
 * ETP/BDC operator information. Office consignment company, operator code, and abbreviated names in Korean and English.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EtpOperatorInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Etp Operator Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 125;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #seqNumber()} starts, from the message's start.
     */
    public static final int SEQ_NUMBER_OFFSET = 12;

    /**
     * Where {@link #officeConsignmentCompanysRegistrationNumber()} starts, from the message's start.
     */
    public static final int OFFICE_CONSIGNMENT_COMPANYS_REGISTRATION_NUMBER_OFFSET = 20;

    /**
     * Where {@link #operatorCode()} starts, from the message's start.
     */
    public static final int OPERATOR_CODE_OFFSET = 23;

    /**
     * Where {@link #operatorAbbreviatedNameKorean()} starts, from the message's start.
     */
    public static final int OPERATOR_ABBREVIATED_NAME_KOREAN_OFFSET = 29;

    /**
     * Where {@link #operatorAbbreviatedNameEnglish()} starts, from the message's start.
     */
    public static final int OPERATOR_ABBREVIATED_NAME_ENGLISH_OFFSET = 79;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 124;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView officeConsignmentCompanysRegistrationNumberView = new TextView(3, (byte) ' ', false, true);

    private final TextView operatorCodeView = new TextView(6, (byte) ' ', false, true);

    private final TextView operatorAbbreviatedNameKoreanView = new TextView(50, (byte) ' ', false, true);

    private final TextView operatorAbbreviatedNameEnglishView = new TextView(40, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EtpOperatorInformationMessage() {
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
     * 049: Korea Fund Partners ← Mirae Asset Fund Services 905: Shinhan Fund Partners ← Shinhanaitas 906: WOORI FUND SERVICES 2023.04.10 new 907: HANA FUND SERVICES 2024.09.09 new 909: KB FUND PARTNERS 2024.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView officeConsignmentCompanysRegistrationNumber() {
        return officeConsignmentCompanysRegistrationNumberView.wrap(buffer, offset + OFFICE_CONSIGNMENT_COMPANYS_REGISTRATION_NUMBER_OFFSET);
    }

    /**
     * 049: Korea Fund Partners ← Mirae Asset Fund Services 905: Shinhan Fund Partners ← Shinhanaitas 906: WOORI FUND SERVICES 2023.04.10 new 907: HANA FUND SERVICES 2024.09.09 new 909: KB FUND PARTNERS 2024.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long officeConsignmentCompanysRegistrationNumberRaw() {
        return Codec.getUnsigned3BE(buffer, offset + OFFICE_CONSIGNMENT_COMPANYS_REGISTRATION_NUMBER_OFFSET);
    }

    /**
     * Operator Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView operatorCode() {
        return operatorCodeView.wrap(buffer, offset + OPERATOR_CODE_OFFSET);
    }

    /**
     * Operator Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long operatorCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + OPERATOR_CODE_OFFSET);
    }

    /**
     * Operator Abbreviated Name (Korean).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView operatorAbbreviatedNameKorean() {
        return operatorAbbreviatedNameKoreanView.wrap(buffer, offset + OPERATOR_ABBREVIATED_NAME_KOREAN_OFFSET);
    }

    /**
     * Operator Abbreviated Name (English).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView operatorAbbreviatedNameEnglish() {
        return operatorAbbreviatedNameEnglishView.wrap(buffer, offset + OPERATOR_ABBREVIATED_NAME_ENGLISH_OFFSET);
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
        builder.append(", officeConsignmentCompanysRegistrationNumber=").append(officeConsignmentCompanysRegistrationNumber());
        builder.append(", operatorCode=").append(operatorCode());
        builder.append(", operatorAbbreviatedNameKorean=").append(operatorAbbreviatedNameKorean());
        builder.append(", operatorAbbreviatedNameEnglish=").append(operatorAbbreviatedNameEnglish());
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
