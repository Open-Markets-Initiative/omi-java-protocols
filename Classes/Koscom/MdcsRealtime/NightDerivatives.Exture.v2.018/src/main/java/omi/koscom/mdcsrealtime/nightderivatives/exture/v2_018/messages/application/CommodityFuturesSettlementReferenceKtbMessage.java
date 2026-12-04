package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ApplicationDateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ConversionFactorField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.IsinOfBaseIssueForPaymentField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.KtbIsinField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.UnderlyingAssetIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the CommodityFuturesSettlementReferenceKtbMessage message from the NightDerivatives protocol.
 *
 * <p>Commodity Futures Settlement Reference for KTB.</p>
 */
public final class CommodityFuturesSettlementReferenceKtbMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Commodity Futures Settlement Reference Ktb Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * Application Date.
     */
    private final ApplicationDateField applicationDate = new ApplicationDateField();

    /**
     * Underlying Asset ID of Derivatives.
     */
    private final UnderlyingAssetIdField underlyingAssetId = new UnderlyingAssetIdField();

    /**
     * KTB_ISIN.
     */
    private final KtbIsinField ktbIsin = new KtbIsinField();

    /**
     * ISIN of Base Issue for Payment.
     */
    private final IsinOfBaseIssueForPaymentField isinOfBaseIssueForPayment = new IsinOfBaseIssueForPaymentField();

    /**
     * Conversion Factor.
     */
    private final ConversionFactorField conversionFactor = new ConversionFactorField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, applicationDate, underlyingAssetId, ktbIsin, isinOfBaseIssueForPayment, conversionFactor, endKeyword);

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
     * Application Date.
     *
     * @return the ApplicationDate field
     */
    public ApplicationDateField applicationDate() {
        return applicationDate;
    }

    /**
     * Underlying Asset ID of Derivatives.
     *
     * @return the UnderlyingAssetId field
     */
    public UnderlyingAssetIdField underlyingAssetId() {
        return underlyingAssetId;
    }

    /**
     * KTB_ISIN.
     *
     * @return the KtbIsin field
     */
    public KtbIsinField ktbIsin() {
        return ktbIsin;
    }

    /**
     * ISIN of Base Issue for Payment.
     *
     * @return the IsinOfBaseIssueForPayment field
     */
    public IsinOfBaseIssueForPaymentField isinOfBaseIssueForPayment() {
        return isinOfBaseIssueForPayment;
    }

    /**
     * Conversion Factor.
     *
     * @return the ConversionFactor field
     */
    public ConversionFactorField conversionFactor() {
        return conversionFactor;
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!applicationDate.parse(data, cursor)) {
            return false;
        }
        cursor += ApplicationDateField.BYTE_LENGTH;
        if (!underlyingAssetId.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetIdField.BYTE_LENGTH;
        if (!ktbIsin.parse(data, cursor)) {
            return false;
        }
        cursor += KtbIsinField.BYTE_LENGTH;
        if (!isinOfBaseIssueForPayment.parse(data, cursor)) {
            return false;
        }
        cursor += IsinOfBaseIssueForPaymentField.BYTE_LENGTH;
        if (!conversionFactor.parse(data, cursor)) {
            return false;
        }
        cursor += ConversionFactorField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = applicationDate.encode(data, cursor);
        cursor = underlyingAssetId.encode(data, cursor);
        cursor = ktbIsin.encode(data, cursor);
        cursor = isinOfBaseIssueForPayment.encode(data, cursor);
        cursor = conversionFactor.encode(data, cursor);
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
            case "ApplicationDate" -> Optional.of(applicationDate);
            case "UnderlyingAssetId" -> Optional.of(underlyingAssetId);
            case "KtbIsin" -> Optional.of(ktbIsin);
            case "IsinOfBaseIssueForPayment" -> Optional.of(isinOfBaseIssueForPayment);
            case "ConversionFactor" -> Optional.of(conversionFactor);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CommodityFuturesSettlementReferenceKtbMessage message)) {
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
        if (!(other instanceof CommodityFuturesSettlementReferenceKtbMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
