package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the SyntheticEtfConstituentsMessage message from the Koscom protocol.
 *
 * <p>
 * Synthetic ETF basic index composition constituents.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SyntheticEtfConstituentsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Synthetic Etf Constituents Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 195;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #dataSeqNumber()} starts, from the message's start.
     */
    public static final int DATA_SEQ_NUMBER_OFFSET = 12;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 20;

    /**
     * Where {@link #officeConsignmentCompanysRegistrationNumber()} starts, from the message's start.
     */
    public static final int OFFICE_CONSIGNMENT_COMPANYS_REGISTRATION_NUMBER_OFFSET = 28;

    /**
     * Where {@link #compositionConstituentsNumber()} starts, from the message's start.
     */
    public static final int COMPOSITION_CONSTITUENTS_NUMBER_OFFSET = 31;

    /**
     * Where {@link #compositionConstituentsCode()} starts, from the message's start.
     */
    public static final int COMPOSITION_CONSTITUENTS_CODE_OFFSET = 35;

    /**
     * Where {@link #compositionConstituentsName()} starts, from the message's start.
     */
    public static final int COMPOSITION_CONSTITUENTS_NAME_OFFSET = 47;

    /**
     * Where {@link #compositionRatio()} starts, from the message's start.
     */
    public static final int COMPOSITION_RATIO_OFFSET = 127;

    /**
     * The decimal places of {@link #compositionRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int COMPOSITION_RATIO_DECIMALS = 2;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 194;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView officeConsignmentCompanysRegistrationNumberView = new TextView(3, (byte) ' ', false, true);

    private final TextView compositionConstituentsCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView compositionConstituentsNameView = new TextView(80, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SyntheticEtfConstituentsMessage() {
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
     * Transmission seq. number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long dataSeqNumber() {
        return Codec.getDigits(buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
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
     * Unit: constituents (including cash).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long compositionConstituentsNumber() {
        return Codec.getDigits(buffer, offset + COMPOSITION_CONSTITUENTS_NUMBER_OFFSET, 4);
    }

    /**
     * ISIN Standard Code Overseas constituents '0' or can set by Space.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView compositionConstituentsCode() {
        return compositionConstituentsCodeView.wrap(buffer, offset + COMPOSITION_CONSTITUENTS_CODE_OFFSET);
    }

    /**
     * Name of constitution.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView compositionConstituentsName() {
        return compositionConstituentsNameView.wrap(buffer, offset + COMPOSITION_CONSTITUENTS_NAME_OFFSET);
    }

    /**
     * Composition ratio within Indices 99999V99 Unit:%.
     *
     * @return the raw integer, the value times ten to the power of COMPOSITION_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long compositionRatio() {
        return Codec.getTextDecimal(buffer, offset + COMPOSITION_RATIO_OFFSET, 7, 2, false);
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
        builder.append(", dataSeqNumber=");
        Codec.appendText(builder, buffer, offset + DATA_SEQ_NUMBER_OFFSET, 8);
        builder.append(", date=");
        Codec.appendText(builder, buffer, offset + DATE_OFFSET, 8);
        builder.append(", officeConsignmentCompanysRegistrationNumber=").append(officeConsignmentCompanysRegistrationNumber());
        builder.append(", compositionConstituentsNumber=");
        Codec.appendText(builder, buffer, offset + COMPOSITION_CONSTITUENTS_NUMBER_OFFSET, 4);
        builder.append(", compositionConstituentsCode=").append(compositionConstituentsCode());
        builder.append(", compositionConstituentsName=").append(compositionConstituentsName());
        builder.append(", compositionRatio=");
        Codec.appendText(builder, buffer, offset + COMPOSITION_RATIO_OFFSET, 7);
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
