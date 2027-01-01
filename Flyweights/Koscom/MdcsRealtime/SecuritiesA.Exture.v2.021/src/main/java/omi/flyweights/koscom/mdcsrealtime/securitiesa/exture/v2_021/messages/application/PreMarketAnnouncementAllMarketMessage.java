package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums.IsinOnACurrentPage;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums.PublicAnnouncementIncludingIsin;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums.PublicAnnouncementLanguageTypeCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums.PublicAnnouncementMarketCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums.PublicAnnouncementProcessCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.types.TextView;

/**
 * Represents the PreMarketAnnouncementAllMarketMessage message from the SecuritiesA protocol.
 *
 * <p>
 * Pre-market public announcement for all markets (universal variant). 19-field / 1366-byte announcement record with title (264B) and content (1000B) fields.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PreMarketAnnouncementAllMarketMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Pre Market Announcement All Market Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1361;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #publicAnnouncementSequenceNumber()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_SEQUENCE_NUMBER_OFFSET = 12;

    /**
     * Where {@link #publicAnnouncementTotalPageNumber()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_TOTAL_PAGE_NUMBER_OFFSET = 18;

    /**
     * Where {@link #publicAnnouncementCurrentPageNumber()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_CURRENT_PAGE_NUMBER_OFFSET = 23;

    /**
     * Where {@link #publicAnnouncementPublishingDate()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_PUBLISHING_DATE_OFFSET = 28;

    /**
     * Where {@link #transmissionDate()} starts, from the message's start.
     */
    public static final int TRANSMISSION_DATE_OFFSET = 36;

    /**
     * Where {@link #publicAnnouncementMarketCode()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_MARKET_CODE_OFFSET = 44;

    /**
     * Where {@link #abbreviatedIssueName()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_OFFSET = 45;

    /**
     * Where {@link #publicAnnouncementProcessCode()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_PROCESS_CODE_OFFSET = 85;

    /**
     * Where {@link #publicAnnouncementReasonCode()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_REASON_CODE_OFFSET = 86;

    /**
     * Where {@link #publicAnnouncementLanguageTypeCode()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_LANGUAGE_TYPE_CODE_OFFSET = 91;

    /**
     * Where {@link #publicAnnouncementTitle()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_TITLE_OFFSET = 92;

    /**
     * Where {@link #publicAnnouncementContent()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_CONTENT_OFFSET = 356;

    /**
     * Where {@link #publicAnnouncementIncludingIsin()} starts, from the message's start.
     */
    public static final int PUBLIC_ANNOUNCEMENT_INCLUDING_ISIN_OFFSET = 1356;

    /**
     * Where {@link #isinOnACurrentPage()} starts, from the message's start.
     */
    public static final int ISIN_ON_A_CURRENT_PAGE_OFFSET = 1357;

    /**
     * Where {@link #numberOfInstumentsOnAPage()} starts, from the message's start.
     */
    public static final int NUMBER_OF_INSTUMENTS_ON_A_PAGE_OFFSET = 1358;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 1360;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView publicAnnouncementReasonCodeView = new TextView(5, (byte) ' ', false, true);

    private final TextView publicAnnouncementTitleView = new TextView(264, (byte) ' ', false, true);

    private final TextView publicAnnouncementContentView = new TextView(1000, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PreMarketAnnouncementAllMarketMessage() {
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
     * A sequece number for yearly published public announcement.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long publicAnnouncementSequenceNumber() {
        return Codec.getDigits(buffer, offset + PUBLIC_ANNOUNCEMENT_SEQUENCE_NUMBER_OFFSET, 6);
    }

    /**
     * Public Announcement_Total Page Number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long publicAnnouncementTotalPageNumber() {
        return Codec.getDigits(buffer, offset + PUBLIC_ANNOUNCEMENT_TOTAL_PAGE_NUMBER_OFFSET, 5);
    }

    /**
     * Public Announcement_Current Page Number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long publicAnnouncementCurrentPageNumber() {
        return Codec.getDigits(buffer, offset + PUBLIC_ANNOUNCEMENT_CURRENT_PAGE_NUMBER_OFFSET, 5);
    }

    /**
     * Public Announcement_Publishing Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long publicAnnouncementPublishingDate() {
        return Codec.getClock(buffer, offset + PUBLIC_ANNOUNCEMENT_PUBLISHING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Transmission Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long transmissionDate() {
        return Codec.getClock(buffer, offset + TRANSMISSION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 1: KOSPI 2: KOSDAQ 3: Derivatives 4: Bonds 6: KONEX 7: Commodities 8: Others (non-listed company, ABS·asset backed securities) 9: Common E: Emission G: Gold Spot.
     *
     * @return the value, or null when the protocol declares none for {@link #publicAnnouncementMarketCodeRaw()}
     */
    public PublicAnnouncementMarketCode publicAnnouncementMarketCode() {
        return PublicAnnouncementMarketCode.get(publicAnnouncementMarketCodeRaw());
    }

    /**
     * 1: KOSPI 2: KOSDAQ 3: Derivatives 4: Bonds 6: KONEX 7: Commodities 8: Others (non-listed company, ABS·asset backed securities) 9: Common E: Emission G: Gold Spot.
     *
     * @return the value as it was sent
     */
    public char publicAnnouncementMarketCodeRaw() {
        return (char) (buffer.getByte(offset + PUBLIC_ANNOUNCEMENT_MARKET_CODE_OFFSET) & 0xFF);
    }

    /**
     * Abbreviated issue Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueName() {
        return abbreviatedIssueNameView.wrap(buffer, offset + ABBREVIATED_ISSUE_NAME_OFFSET);
    }

    /**
     * Public Announcement_Process Code 1: Normal 2: Revision 3: Deleted.
     *
     * @return the value, or null when the protocol declares none for {@link #publicAnnouncementProcessCodeRaw()}
     */
    public PublicAnnouncementProcessCode publicAnnouncementProcessCode() {
        return PublicAnnouncementProcessCode.get(publicAnnouncementProcessCodeRaw());
    }

    /**
     * Public Announcement_Process Code 1: Normal 2: Revision 3: Deleted.
     *
     * @return the value as it was sent
     */
    public char publicAnnouncementProcessCodeRaw() {
        return (char) (buffer.getByte(offset + PUBLIC_ANNOUNCEMENT_PROCESS_CODE_OFFSET) & 0xFF);
    }

    /**
     * Public Announcement_Reason Code (Refer to the Code table) 01008: KOSPI/KOSDAQ/Bonds 12001: Futures Options market (futures market).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView publicAnnouncementReasonCode() {
        return publicAnnouncementReasonCodeView.wrap(buffer, offset + PUBLIC_ANNOUNCEMENT_REASON_CODE_OFFSET);
    }

    /**
     * Public Announcement_Reason Code (Refer to the Code table) 01008: KOSPI/KOSDAQ/Bonds 12001: Futures Options market (futures market).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long publicAnnouncementReasonCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PUBLIC_ANNOUNCEMENT_REASON_CODE_OFFSET);
    }

    /**
     * 1: Korean 2: English.
     *
     * @return the value, or null when the protocol declares none for {@link #publicAnnouncementLanguageTypeCodeRaw()}
     */
    public PublicAnnouncementLanguageTypeCode publicAnnouncementLanguageTypeCode() {
        return PublicAnnouncementLanguageTypeCode.get(publicAnnouncementLanguageTypeCodeRaw());
    }

    /**
     * 1: Korean 2: English.
     *
     * @return the value as it was sent
     */
    public char publicAnnouncementLanguageTypeCodeRaw() {
        return (char) (buffer.getByte(offset + PUBLIC_ANNOUNCEMENT_LANGUAGE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Public Announcement Title (Text).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView publicAnnouncementTitle() {
        return publicAnnouncementTitleView.wrap(buffer, offset + PUBLIC_ANNOUNCEMENT_TITLE_OFFSET);
    }

    /**
     * Content of Public Announcement (HTML).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView publicAnnouncementContent() {
        return publicAnnouncementContentView.wrap(buffer, offset + PUBLIC_ANNOUNCEMENT_CONTENT_OFFSET);
    }

    /**
     * Y/N to whether ISIN is included in public announcement.
     *
     * @return the value, or null when the protocol declares none for {@link #publicAnnouncementIncludingIsinRaw()}
     */
    public PublicAnnouncementIncludingIsin publicAnnouncementIncludingIsin() {
        return PublicAnnouncementIncludingIsin.get(publicAnnouncementIncludingIsinRaw());
    }

    /**
     * Y/N to whether ISIN is included in public announcement.
     *
     * @return the value as it was sent
     */
    public char publicAnnouncementIncludingIsinRaw() {
        return (char) (buffer.getByte(offset + PUBLIC_ANNOUNCEMENT_INCLUDING_ISIN_OFFSET) & 0xFF);
    }

    /**
     * Y/N to whether a current page is filled with only ISINs.
     *
     * @return the value, or null when the protocol declares none for {@link #isinOnACurrentPageRaw()}
     */
    public IsinOnACurrentPage isinOnACurrentPage() {
        return IsinOnACurrentPage.get(isinOnACurrentPageRaw());
    }

    /**
     * Y/N to whether a current page is filled with only ISINs.
     *
     * @return the value as it was sent
     */
    public char isinOnACurrentPageRaw() {
        return (char) (buffer.getByte(offset + ISIN_ON_A_CURRENT_PAGE_OFFSET) & 0xFF);
    }

    /**
     * Number of ISINs written on a page (A maximum of 83 ISINs can appear in 1000 Bytes : 83*12=966 Bytes).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfInstumentsOnAPage() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_INSTUMENTS_ON_A_PAGE_OFFSET, 2);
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
        builder.append(", publicAnnouncementSequenceNumber=");
        Codec.appendText(builder, buffer, offset + PUBLIC_ANNOUNCEMENT_SEQUENCE_NUMBER_OFFSET, 6);
        builder.append(", publicAnnouncementTotalPageNumber=");
        Codec.appendText(builder, buffer, offset + PUBLIC_ANNOUNCEMENT_TOTAL_PAGE_NUMBER_OFFSET, 5);
        builder.append(", publicAnnouncementCurrentPageNumber=");
        Codec.appendText(builder, buffer, offset + PUBLIC_ANNOUNCEMENT_CURRENT_PAGE_NUMBER_OFFSET, 5);
        builder.append(", publicAnnouncementPublishingDate=");
        Codec.appendText(builder, buffer, offset + PUBLIC_ANNOUNCEMENT_PUBLISHING_DATE_OFFSET, 8);
        builder.append(", transmissionDate=");
        Codec.appendText(builder, buffer, offset + TRANSMISSION_DATE_OFFSET, 8);
        PublicAnnouncementMarketCode publicAnnouncementMarketCode = publicAnnouncementMarketCode();
        if (publicAnnouncementMarketCode == null) {
            builder.append(", publicAnnouncementMarketCode=").append(publicAnnouncementMarketCodeRaw());
        }
        else {
            builder.append(", publicAnnouncementMarketCode=").append(publicAnnouncementMarketCode.name());
        }
        builder.append(", abbreviatedIssueName=").append(abbreviatedIssueName());
        PublicAnnouncementProcessCode publicAnnouncementProcessCode = publicAnnouncementProcessCode();
        if (publicAnnouncementProcessCode == null) {
            builder.append(", publicAnnouncementProcessCode=").append(publicAnnouncementProcessCodeRaw());
        }
        else {
            builder.append(", publicAnnouncementProcessCode=").append(publicAnnouncementProcessCode.name());
        }
        builder.append(", publicAnnouncementReasonCode=").append(publicAnnouncementReasonCode());
        PublicAnnouncementLanguageTypeCode publicAnnouncementLanguageTypeCode = publicAnnouncementLanguageTypeCode();
        if (publicAnnouncementLanguageTypeCode == null) {
            builder.append(", publicAnnouncementLanguageTypeCode=").append(publicAnnouncementLanguageTypeCodeRaw());
        }
        else {
            builder.append(", publicAnnouncementLanguageTypeCode=").append(publicAnnouncementLanguageTypeCode.name());
        }
        builder.append(", publicAnnouncementTitle=").append(publicAnnouncementTitle());
        builder.append(", publicAnnouncementContent=").append(publicAnnouncementContent());
        PublicAnnouncementIncludingIsin publicAnnouncementIncludingIsin = publicAnnouncementIncludingIsin();
        if (publicAnnouncementIncludingIsin == null) {
            builder.append(", publicAnnouncementIncludingIsin=").append(publicAnnouncementIncludingIsinRaw());
        }
        else {
            builder.append(", publicAnnouncementIncludingIsin=").append(publicAnnouncementIncludingIsin.name());
        }
        IsinOnACurrentPage isinOnACurrentPage = isinOnACurrentPage();
        if (isinOnACurrentPage == null) {
            builder.append(", isinOnACurrentPage=").append(isinOnACurrentPageRaw());
        }
        else {
            builder.append(", isinOnACurrentPage=").append(isinOnACurrentPage.name());
        }
        builder.append(", numberOfInstumentsOnAPage=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_INSTUMENTS_ON_A_PAGE_OFFSET, 2);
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
