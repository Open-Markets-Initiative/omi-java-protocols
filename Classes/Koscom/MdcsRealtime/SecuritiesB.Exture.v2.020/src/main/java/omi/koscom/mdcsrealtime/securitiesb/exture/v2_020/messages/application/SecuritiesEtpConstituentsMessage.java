package omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.IndexAssetClassificationId1Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.IndexAssetClassificationId2Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.IndexCalculationInstitutionTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.IndexIdField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.IndexLeverageInverseTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.IndexMarketClassificationIdField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.IndexNameField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.IndexNameInEnField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.IndexSequenceNumberField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_020.types.PrintOptions;

/**
 * Represents the SecuritiesEtpConstituentsMessage message from the SecuritiesB protocol.
 *
 * <p>ETP Constituents reference (IFMSBTD0013) — Securities C STK variant.</p>
 */
public final class SecuritiesEtpConstituentsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 204;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Etp Constituents Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 199, 4 };

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * Index Calculation Institution_Type Code.
     */
    private final IndexCalculationInstitutionTypeCodeField indexCalculationInstitutionTypeCode = new IndexCalculationInstitutionTypeCodeField();

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     */
    private final IndexMarketClassificationIdField indexMarketClassificationId = new IndexMarketClassificationIdField();

    /**
     * Index Sequence Number.
     */
    private final IndexSequenceNumberField indexSequenceNumber = new IndexSequenceNumberField();

    /**
     * ## Code Value ## P1: General(1) P2: 2X Leverage(2) P3: 3X Leverage(3) PA: 0.5X Leverage(0.5) PB: 1.5X Leverage(1.5) PC: 2.5X Leverage(2.5) PD: 1.3X Leverage(1.3) N1: 1X Inverse(-1) N2: 2X Inverse(-2) .
     */
    private final IndexLeverageInverseTypeCodeField indexLeverageInverseTypeCode = new IndexLeverageInverseTypeCodeField();

    /**
     * Index Name.
     */
    private final IndexNameField indexName = new IndexNameField();

    /**
     * Index Name in EN.
     */
    private final IndexNameInEnField indexNameInEn = new IndexNameInEnField();

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     */
    private final IndexAssetClassificationId1Field indexAssetClassificationId1 = new IndexAssetClassificationId1Field();

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     */
    private final IndexAssetClassificationId2Field indexAssetClassificationId2 = new IndexAssetClassificationId2Field();

    /**
     * Index ID comprising of 6 digits.
     */
    private final IndexIdField indexId = new IndexIdField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, indexCalculationInstitutionTypeCode, indexMarketClassificationId, indexSequenceNumber, indexLeverageInverseTypeCode, indexName, indexNameInEn, indexAssetClassificationId1, indexAssetClassificationId2, indexId, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * Index Calculation Institution_Type Code.
     *
     * @return the IndexCalculationInstitutionTypeCode field
     */
    public IndexCalculationInstitutionTypeCodeField indexCalculationInstitutionTypeCode() {
        return indexCalculationInstitutionTypeCode;
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * @return the IndexMarketClassificationId field
     */
    public IndexMarketClassificationIdField indexMarketClassificationId() {
        return indexMarketClassificationId;
    }

    /**
     * Index Sequence Number.
     *
     * @return the IndexSequenceNumber field
     */
    public IndexSequenceNumberField indexSequenceNumber() {
        return indexSequenceNumber;
    }

    /**
     * ## Code Value ## P1: General(1) P2: 2X Leverage(2) P3: 3X Leverage(3) PA: 0.5X Leverage(0.5) PB: 1.5X Leverage(1.5) PC: 2.5X Leverage(2.5) PD: 1.3X Leverage(1.3) N1: 1X Inverse(-1) N2: 2X Inverse(-2) .
     *
     * @return the IndexLeverageInverseTypeCode field
     */
    public IndexLeverageInverseTypeCodeField indexLeverageInverseTypeCode() {
        return indexLeverageInverseTypeCode;
    }

    /**
     * Index Name.
     *
     * @return the IndexName field
     */
    public IndexNameField indexName() {
        return indexName;
    }

    /**
     * Index Name in EN.
     *
     * @return the IndexNameInEn field
     */
    public IndexNameInEnField indexNameInEn() {
        return indexNameInEn;
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * @return the IndexAssetClassificationId1 field
     */
    public IndexAssetClassificationId1Field indexAssetClassificationId1() {
        return indexAssetClassificationId1;
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * @return the IndexAssetClassificationId2 field
     */
    public IndexAssetClassificationId2Field indexAssetClassificationId2() {
        return indexAssetClassificationId2;
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * @return the IndexId field
     */
    public IndexIdField indexId() {
        return indexId;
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
        return PADDING.clone();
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!indexCalculationInstitutionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += IndexCalculationInstitutionTypeCodeField.BYTE_LENGTH;
        if (!indexMarketClassificationId.parse(data, cursor)) {
            return false;
        }
        cursor += IndexMarketClassificationIdField.BYTE_LENGTH;
        if (!indexSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += IndexSequenceNumberField.BYTE_LENGTH;
        if (!indexLeverageInverseTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += IndexLeverageInverseTypeCodeField.BYTE_LENGTH;
        if (!indexName.parse(data, cursor)) {
            return false;
        }
        cursor += IndexNameField.BYTE_LENGTH;
        if (!indexNameInEn.parse(data, cursor)) {
            return false;
        }
        cursor += IndexNameInEnField.BYTE_LENGTH;
        if (!indexAssetClassificationId1.parse(data, cursor)) {
            return false;
        }
        cursor += IndexAssetClassificationId1Field.BYTE_LENGTH;
        if (!indexAssetClassificationId2.parse(data, cursor)) {
            return false;
        }
        cursor += IndexAssetClassificationId2Field.BYTE_LENGTH;
        if (!indexId.parse(data, cursor)) {
            return false;
        }
        cursor += IndexIdField.BYTE_LENGTH;
        cursor += 4; // padding
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = indexCalculationInstitutionTypeCode.encode(data, cursor);
        cursor = indexMarketClassificationId.encode(data, cursor);
        cursor = indexSequenceNumber.encode(data, cursor);
        cursor = indexLeverageInverseTypeCode.encode(data, cursor);
        cursor = indexName.encode(data, cursor);
        cursor = indexNameInEn.encode(data, cursor);
        cursor = indexAssetClassificationId1.encode(data, cursor);
        cursor = indexAssetClassificationId2.encode(data, cursor);
        cursor = indexId.encode(data, cursor);
        if (buffer != null && buffer.length >= 203) {
            System.arraycopy(buffer, 199, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "IndexCalculationInstitutionTypeCode" -> Optional.of(indexCalculationInstitutionTypeCode);
            case "IndexMarketClassificationId" -> Optional.of(indexMarketClassificationId);
            case "IndexSequenceNumber" -> Optional.of(indexSequenceNumber);
            case "IndexLeverageInverseTypeCode" -> Optional.of(indexLeverageInverseTypeCode);
            case "IndexName" -> Optional.of(indexName);
            case "IndexNameInEn" -> Optional.of(indexNameInEn);
            case "IndexAssetClassificationId1" -> Optional.of(indexAssetClassificationId1);
            case "IndexAssetClassificationId2" -> Optional.of(indexAssetClassificationId2);
            case "IndexId" -> Optional.of(indexId);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesEtpConstituentsMessage message)) {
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
        if (!(other instanceof SecuritiesEtpConstituentsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
