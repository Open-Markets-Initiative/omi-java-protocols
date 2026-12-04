package omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.FeeStructureIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.MassQuoteIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.MassQuoteRejectionReasonField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.MassQuoteStatusField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.structs.Responses;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Field;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.PrintOptions;

/**
 * Represents the MassQuoteResponse message from the OrderEntry protocol.
 *
 * <p>The response to a MassQuote message</p>
 */
public final class MassQuoteResponse implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 703;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mass Quote Response";

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     */
    private final MassQuoteIdField massQuoteId = new MassQuoteIdField();

    /**
     * Status of the given mass quote order
     */
    private final MassQuoteStatusField massQuoteStatus = new MassQuoteStatusField();

    /**
     * Reason for rejecting the given mass quote order
     */
    private final MassQuoteRejectionReasonField massQuoteRejectionReason = new MassQuoteRejectionReasonField();

    /**
     * Optional identifier of a fee scheme for billing purposes. Optional: Never required, if unused 0
     */
    private final FeeStructureIdField feeStructureId = new FeeStructureIdField();

    /**
     * QuoteOrderResponses
     */
    private final Responses responses = new Responses();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(massQuoteId, massQuoteStatus, massQuoteRejectionReason, feeStructureId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the MassQuoteId field
     */
    public MassQuoteIdField massQuoteId() {
        return massQuoteId;
    }

    /**
     * Status of the given mass quote order
     *
     * @return the MassQuoteStatus field
     */
    public MassQuoteStatusField massQuoteStatus() {
        return massQuoteStatus;
    }

    /**
     * Reason for rejecting the given mass quote order
     *
     * @return the MassQuoteRejectionReason field
     */
    public MassQuoteRejectionReasonField massQuoteRejectionReason() {
        return massQuoteRejectionReason;
    }

    /**
     * Optional identifier of a fee scheme for billing purposes. Optional: Never required, if unused 0
     *
     * @return the FeeStructureId field
     */
    public FeeStructureIdField feeStructureId() {
        return feeStructureId;
    }

    /**
     * QuoteOrderResponses
     *
     * @return the Responses record
     */
    public Responses responses() {
        return responses;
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
        if (!massQuoteId.parse(data, cursor)) {
            return false;
        }
        cursor += MassQuoteIdField.BYTE_LENGTH;
        if (!responses.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += responses.byteLength();
        if (!massQuoteStatus.parse(data, cursor)) {
            return false;
        }
        cursor += MassQuoteStatusField.BYTE_LENGTH;
        if (!massQuoteRejectionReason.parse(data, cursor)) {
            return false;
        }
        cursor += MassQuoteRejectionReasonField.BYTE_LENGTH;
        return feeStructureId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = massQuoteId.encode(data, cursor);
        cursor = responses.encode(data, cursor);
        cursor = massQuoteStatus.encode(data, cursor);
        cursor = massQuoteRejectionReason.encode(data, cursor);
        cursor = feeStructureId.encode(data, cursor);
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
        responses.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return responses.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!responses.isValid()) {
            return false;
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
        if (!massQuoteId.isDecoded()) {
            return Optional.of(massQuoteId);
        }
        if (!responses.isDecoded()) {
            return responses.failedAt();
        }
        if (!massQuoteStatus.isDecoded()) {
            return Optional.of(massQuoteStatus);
        }
        if (!massQuoteRejectionReason.isDecoded()) {
            return Optional.of(massQuoteRejectionReason);
        }
        if (!feeStructureId.isDecoded()) {
            return Optional.of(feeStructureId);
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
            case "MassQuoteId" -> Optional.of(massQuoteId);
            case "MassQuoteStatus" -> Optional.of(massQuoteStatus);
            case "MassQuoteRejectionReason" -> Optional.of(massQuoteRejectionReason);
            case "FeeStructureId" -> Optional.of(feeStructureId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MassQuoteResponse message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(responses.diffFields(message.responses));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            responses.toFormattedString(builder, options);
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
        responses.toFormattedString(builder, nested);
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
        if (!(other instanceof MassQuoteResponse message)) {
            return false;
        }
        return fields.equals(message.fields) && responses.equals(message.responses);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, responses);
    }
}
