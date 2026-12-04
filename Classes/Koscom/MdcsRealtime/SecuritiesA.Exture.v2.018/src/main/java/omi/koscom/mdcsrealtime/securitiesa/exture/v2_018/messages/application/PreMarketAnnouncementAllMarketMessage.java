package omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.AbbreviatedIssueNameField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.IsinOnACurrentPageField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.NumberOfInstumentsOnAPageField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementContentField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementCurrentPageNumberField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementIncludingIsinField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementLanguageTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementMarketCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementProcessCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementPublishingDateField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementReasonCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementSequenceNumberField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementTitleField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PublicAnnouncementTotalPageNumberField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.TransmissionDateField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.PrintOptions;

/**
 * Represents the PreMarketAnnouncementAllMarketMessage message from the SecuritiesA protocol.
 *
 * <p>Pre-market public announcement for all markets (universal variant). 19-field / 1366-byte announcement record with title (264B) and content (1000B) fields.</p>
 */
public final class PreMarketAnnouncementAllMarketMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1361;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Pre Market Announcement All Market Message";

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A sequece number for yearly published public announcement.
     */
    private final PublicAnnouncementSequenceNumberField publicAnnouncementSequenceNumber = new PublicAnnouncementSequenceNumberField();

    /**
     * Public Announcement_Total Page Number.
     */
    private final PublicAnnouncementTotalPageNumberField publicAnnouncementTotalPageNumber = new PublicAnnouncementTotalPageNumberField();

    /**
     * Public Announcement_Current Page Number.
     */
    private final PublicAnnouncementCurrentPageNumberField publicAnnouncementCurrentPageNumber = new PublicAnnouncementCurrentPageNumberField();

    /**
     * Public Announcement_Publishing Date.
     */
    private final PublicAnnouncementPublishingDateField publicAnnouncementPublishingDate = new PublicAnnouncementPublishingDateField();

    /**
     * Transmission Date.
     */
    private final TransmissionDateField transmissionDate = new TransmissionDateField();

    /**
     * 1: KOSPI 2: KOSDAQ 3: Derivatives 4: Bonds 6: KONEX 7: Commodities 8: Others (non-listed company, ABS·asset backed securities) 9: Common E: Emission G: Gold Spot.
     */
    private final PublicAnnouncementMarketCodeField publicAnnouncementMarketCode = new PublicAnnouncementMarketCodeField();

    /**
     * Abbreviated issue Name.
     */
    private final AbbreviatedIssueNameField abbreviatedIssueName = new AbbreviatedIssueNameField();

    /**
     * Public Announcement_Process Code 1: Normal 2: Revision 3: Deleted.
     */
    private final PublicAnnouncementProcessCodeField publicAnnouncementProcessCode = new PublicAnnouncementProcessCodeField();

    /**
     * Public Announcement_Reason Code (Refer to the Code table) 01008: KOSPI/KOSDAQ/Bonds 12001: Futures Options market (futures market).
     */
    private final PublicAnnouncementReasonCodeField publicAnnouncementReasonCode = new PublicAnnouncementReasonCodeField();

    /**
     * 1: Korean 2: English.
     */
    private final PublicAnnouncementLanguageTypeCodeField publicAnnouncementLanguageTypeCode = new PublicAnnouncementLanguageTypeCodeField();

    /**
     * Public Announcement Title (Text).
     */
    private final PublicAnnouncementTitleField publicAnnouncementTitle = new PublicAnnouncementTitleField();

    /**
     * Content of Public Announcement (HTML).
     */
    private final PublicAnnouncementContentField publicAnnouncementContent = new PublicAnnouncementContentField();

    /**
     * Y/N to whether ISIN is included in public announcement.
     */
    private final PublicAnnouncementIncludingIsinField publicAnnouncementIncludingIsin = new PublicAnnouncementIncludingIsinField();

    /**
     * Y/N to whether a current page is filled with only ISINs.
     */
    private final IsinOnACurrentPageField isinOnACurrentPage = new IsinOnACurrentPageField();

    /**
     * Number of ISINs written on a page (A maximum of 83 ISINs can appear in 1000 Bytes : 83*12=966 Bytes).
     */
    private final NumberOfInstumentsOnAPageField numberOfInstumentsOnAPage = new NumberOfInstumentsOnAPageField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, publicAnnouncementSequenceNumber, publicAnnouncementTotalPageNumber, publicAnnouncementCurrentPageNumber, publicAnnouncementPublishingDate, transmissionDate, publicAnnouncementMarketCode, abbreviatedIssueName, publicAnnouncementProcessCode, publicAnnouncementReasonCode, publicAnnouncementLanguageTypeCode, publicAnnouncementTitle, publicAnnouncementContent, publicAnnouncementIncludingIsin, isinOnACurrentPage, numberOfInstumentsOnAPage, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A sequece number for yearly published public announcement.
     *
     * @return the PublicAnnouncementSequenceNumber field
     */
    public PublicAnnouncementSequenceNumberField publicAnnouncementSequenceNumber() {
        return publicAnnouncementSequenceNumber;
    }

    /**
     * Public Announcement_Total Page Number.
     *
     * @return the PublicAnnouncementTotalPageNumber field
     */
    public PublicAnnouncementTotalPageNumberField publicAnnouncementTotalPageNumber() {
        return publicAnnouncementTotalPageNumber;
    }

    /**
     * Public Announcement_Current Page Number.
     *
     * @return the PublicAnnouncementCurrentPageNumber field
     */
    public PublicAnnouncementCurrentPageNumberField publicAnnouncementCurrentPageNumber() {
        return publicAnnouncementCurrentPageNumber;
    }

    /**
     * Public Announcement_Publishing Date.
     *
     * @return the PublicAnnouncementPublishingDate field
     */
    public PublicAnnouncementPublishingDateField publicAnnouncementPublishingDate() {
        return publicAnnouncementPublishingDate;
    }

    /**
     * Transmission Date.
     *
     * @return the TransmissionDate field
     */
    public TransmissionDateField transmissionDate() {
        return transmissionDate;
    }

    /**
     * 1: KOSPI 2: KOSDAQ 3: Derivatives 4: Bonds 6: KONEX 7: Commodities 8: Others (non-listed company, ABS·asset backed securities) 9: Common E: Emission G: Gold Spot.
     *
     * @return the PublicAnnouncementMarketCode field
     */
    public PublicAnnouncementMarketCodeField publicAnnouncementMarketCode() {
        return publicAnnouncementMarketCode;
    }

    /**
     * Abbreviated issue Name.
     *
     * @return the AbbreviatedIssueName field
     */
    public AbbreviatedIssueNameField abbreviatedIssueName() {
        return abbreviatedIssueName;
    }

    /**
     * Public Announcement_Process Code 1: Normal 2: Revision 3: Deleted.
     *
     * @return the PublicAnnouncementProcessCode field
     */
    public PublicAnnouncementProcessCodeField publicAnnouncementProcessCode() {
        return publicAnnouncementProcessCode;
    }

    /**
     * Public Announcement_Reason Code (Refer to the Code table) 01008: KOSPI/KOSDAQ/Bonds 12001: Futures Options market (futures market).
     *
     * @return the PublicAnnouncementReasonCode field
     */
    public PublicAnnouncementReasonCodeField publicAnnouncementReasonCode() {
        return publicAnnouncementReasonCode;
    }

    /**
     * 1: Korean 2: English.
     *
     * @return the PublicAnnouncementLanguageTypeCode field
     */
    public PublicAnnouncementLanguageTypeCodeField publicAnnouncementLanguageTypeCode() {
        return publicAnnouncementLanguageTypeCode;
    }

    /**
     * Public Announcement Title (Text).
     *
     * @return the PublicAnnouncementTitle field
     */
    public PublicAnnouncementTitleField publicAnnouncementTitle() {
        return publicAnnouncementTitle;
    }

    /**
     * Content of Public Announcement (HTML).
     *
     * @return the PublicAnnouncementContent field
     */
    public PublicAnnouncementContentField publicAnnouncementContent() {
        return publicAnnouncementContent;
    }

    /**
     * Y/N to whether ISIN is included in public announcement.
     *
     * @return the PublicAnnouncementIncludingIsin field
     */
    public PublicAnnouncementIncludingIsinField publicAnnouncementIncludingIsin() {
        return publicAnnouncementIncludingIsin;
    }

    /**
     * Y/N to whether a current page is filled with only ISINs.
     *
     * @return the IsinOnACurrentPage field
     */
    public IsinOnACurrentPageField isinOnACurrentPage() {
        return isinOnACurrentPage;
    }

    /**
     * Number of ISINs written on a page (A maximum of 83 ISINs can appear in 1000 Bytes : 83*12=966 Bytes).
     *
     * @return the NumberOfInstumentsOnAPage field
     */
    public NumberOfInstumentsOnAPageField numberOfInstumentsOnAPage() {
        return numberOfInstumentsOnAPage;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!publicAnnouncementSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementSequenceNumberField.BYTE_LENGTH;
        if (!publicAnnouncementTotalPageNumber.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementTotalPageNumberField.BYTE_LENGTH;
        if (!publicAnnouncementCurrentPageNumber.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementCurrentPageNumberField.BYTE_LENGTH;
        if (!publicAnnouncementPublishingDate.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementPublishingDateField.BYTE_LENGTH;
        if (!transmissionDate.parse(data, cursor)) {
            return false;
        }
        cursor += TransmissionDateField.BYTE_LENGTH;
        if (!publicAnnouncementMarketCode.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementMarketCodeField.BYTE_LENGTH;
        if (!abbreviatedIssueName.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameField.BYTE_LENGTH;
        if (!publicAnnouncementProcessCode.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementProcessCodeField.BYTE_LENGTH;
        if (!publicAnnouncementReasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementReasonCodeField.BYTE_LENGTH;
        if (!publicAnnouncementLanguageTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementLanguageTypeCodeField.BYTE_LENGTH;
        if (!publicAnnouncementTitle.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementTitleField.BYTE_LENGTH;
        if (!publicAnnouncementContent.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementContentField.BYTE_LENGTH;
        if (!publicAnnouncementIncludingIsin.parse(data, cursor)) {
            return false;
        }
        cursor += PublicAnnouncementIncludingIsinField.BYTE_LENGTH;
        if (!isinOnACurrentPage.parse(data, cursor)) {
            return false;
        }
        cursor += IsinOnACurrentPageField.BYTE_LENGTH;
        if (!numberOfInstumentsOnAPage.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfInstumentsOnAPageField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = publicAnnouncementSequenceNumber.encode(data, cursor);
        cursor = publicAnnouncementTotalPageNumber.encode(data, cursor);
        cursor = publicAnnouncementCurrentPageNumber.encode(data, cursor);
        cursor = publicAnnouncementPublishingDate.encode(data, cursor);
        cursor = transmissionDate.encode(data, cursor);
        cursor = publicAnnouncementMarketCode.encode(data, cursor);
        cursor = abbreviatedIssueName.encode(data, cursor);
        cursor = publicAnnouncementProcessCode.encode(data, cursor);
        cursor = publicAnnouncementReasonCode.encode(data, cursor);
        cursor = publicAnnouncementLanguageTypeCode.encode(data, cursor);
        cursor = publicAnnouncementTitle.encode(data, cursor);
        cursor = publicAnnouncementContent.encode(data, cursor);
        cursor = publicAnnouncementIncludingIsin.encode(data, cursor);
        cursor = isinOnACurrentPage.encode(data, cursor);
        cursor = numberOfInstumentsOnAPage.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "IsinCode" -> Optional.of(isinCode);
            case "PublicAnnouncementSequenceNumber" -> Optional.of(publicAnnouncementSequenceNumber);
            case "PublicAnnouncementTotalPageNumber" -> Optional.of(publicAnnouncementTotalPageNumber);
            case "PublicAnnouncementCurrentPageNumber" -> Optional.of(publicAnnouncementCurrentPageNumber);
            case "PublicAnnouncementPublishingDate" -> Optional.of(publicAnnouncementPublishingDate);
            case "TransmissionDate" -> Optional.of(transmissionDate);
            case "PublicAnnouncementMarketCode" -> Optional.of(publicAnnouncementMarketCode);
            case "AbbreviatedIssueName" -> Optional.of(abbreviatedIssueName);
            case "PublicAnnouncementProcessCode" -> Optional.of(publicAnnouncementProcessCode);
            case "PublicAnnouncementReasonCode" -> Optional.of(publicAnnouncementReasonCode);
            case "PublicAnnouncementLanguageTypeCode" -> Optional.of(publicAnnouncementLanguageTypeCode);
            case "PublicAnnouncementTitle" -> Optional.of(publicAnnouncementTitle);
            case "PublicAnnouncementContent" -> Optional.of(publicAnnouncementContent);
            case "PublicAnnouncementIncludingIsin" -> Optional.of(publicAnnouncementIncludingIsin);
            case "IsinOnACurrentPage" -> Optional.of(isinOnACurrentPage);
            case "NumberOfInstumentsOnAPage" -> Optional.of(numberOfInstumentsOnAPage);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof PreMarketAnnouncementAllMarketMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreMarketAnnouncementAllMarketMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
