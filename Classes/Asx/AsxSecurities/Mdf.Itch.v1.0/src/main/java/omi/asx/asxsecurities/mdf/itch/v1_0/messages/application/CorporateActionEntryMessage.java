package omi.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ActionField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CorporateActionCodeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CorporateActionIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CorporateActionStatusField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CorporateActionTypeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.EndDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OrderBookIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.RecordDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.StartDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TimestampNanosecondsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Field;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.PrintOptions;

/**
 * Represents the CorporateActionEntryMessage message from the Mdf protocol.
 *
 * <p>Displays the entries of assigned Corporate Action Codes to Order Books.</p>
 */
public final class CorporateActionEntryMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'C';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Corporate Action Entry Message";

    /**
     * Nanoseconds portion of the timestamp.
     */
    private final TimestampNanosecondsField timestampNanoseconds = new TimestampNanosecondsField();

    /**
     * Identifier of a Corporate Action. (Currently set to 0)
     */
    private final CorporateActionIdField corporateActionId = new CorporateActionIdField();

    /**
     * Denotes the primary identifier of an order book.
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * The name of the CA Code (Appendix 1).
     */
    private final CorporateActionCodeField corporateActionCode = new CorporateActionCodeField();

    /**
     * The type of the CA Code.
     */
    private final CorporateActionTypeField corporateActionType = new CorporateActionTypeField();

    /**
     * The first date the CA is active. (Currently set to 0)
     */
    private final StartDateField startDate = new StartDateField();

    /**
     * The last date the CA is active. (Currently set to 0)
     */
    private final EndDateField endDate = new EndDateField();

    /**
     * The record date for the CA. Informational field only. (Currently set to 0)
     */
    private final RecordDateField recordDate = new RecordDateField();

    /**
     * Corporate action status
     */
    private final CorporateActionStatusField corporateActionStatus = new CorporateActionStatusField();

    /**
     * Currently set to 0. This field will be used in future releases
     */
    private final ActionField action = new ActionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampNanoseconds, corporateActionId, orderBookId, corporateActionCode, corporateActionType, startDate, endDate, recordDate, corporateActionStatus, action);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds portion of the timestamp.
     *
     * @return the TimestampNanoseconds field
     */
    public TimestampNanosecondsField timestampNanoseconds() {
        return timestampNanoseconds;
    }

    /**
     * Identifier of a Corporate Action. (Currently set to 0)
     *
     * @return the CorporateActionId field
     */
    public CorporateActionIdField corporateActionId() {
        return corporateActionId;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the OrderBookId field
     */
    public OrderBookIdField orderBookId() {
        return orderBookId;
    }

    /**
     * The name of the CA Code (Appendix 1).
     *
     * @return the CorporateActionCode field
     */
    public CorporateActionCodeField corporateActionCode() {
        return corporateActionCode;
    }

    /**
     * The type of the CA Code.
     *
     * @return the CorporateActionType field
     */
    public CorporateActionTypeField corporateActionType() {
        return corporateActionType;
    }

    /**
     * The first date the CA is active. (Currently set to 0)
     *
     * @return the StartDate field
     */
    public StartDateField startDate() {
        return startDate;
    }

    /**
     * The last date the CA is active. (Currently set to 0)
     *
     * @return the EndDate field
     */
    public EndDateField endDate() {
        return endDate;
    }

    /**
     * The record date for the CA. Informational field only. (Currently set to 0)
     *
     * @return the RecordDate field
     */
    public RecordDateField recordDate() {
        return recordDate;
    }

    /**
     * Corporate action status
     *
     * @return the CorporateActionStatus field
     */
    public CorporateActionStatusField corporateActionStatus() {
        return corporateActionStatus;
    }

    /**
     * Currently set to 0. This field will be used in future releases
     *
     * @return the Action field
     */
    public ActionField action() {
        return action;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!timestampNanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampNanosecondsField.BYTE_LENGTH;
        if (!corporateActionId.parse(data, cursor)) {
            return false;
        }
        cursor += CorporateActionIdField.BYTE_LENGTH;
        if (!orderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookIdField.BYTE_LENGTH;
        if (!corporateActionCode.parse(data, cursor)) {
            return false;
        }
        cursor += CorporateActionCodeField.BYTE_LENGTH;
        if (!corporateActionType.parse(data, cursor)) {
            return false;
        }
        cursor += CorporateActionTypeField.BYTE_LENGTH;
        if (!startDate.parse(data, cursor)) {
            return false;
        }
        cursor += StartDateField.BYTE_LENGTH;
        if (!endDate.parse(data, cursor)) {
            return false;
        }
        cursor += EndDateField.BYTE_LENGTH;
        if (!recordDate.parse(data, cursor)) {
            return false;
        }
        cursor += RecordDateField.BYTE_LENGTH;
        if (!corporateActionStatus.parse(data, cursor)) {
            return false;
        }
        cursor += CorporateActionStatusField.BYTE_LENGTH;
        return action.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampNanoseconds.encode(data, cursor);
        cursor = corporateActionId.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = corporateActionCode.encode(data, cursor);
        cursor = corporateActionType.encode(data, cursor);
        cursor = startDate.encode(data, cursor);
        cursor = endDate.encode(data, cursor);
        cursor = recordDate.encode(data, cursor);
        cursor = corporateActionStatus.encode(data, cursor);
        cursor = action.encode(data, cursor);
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
            case "TimestampNanoseconds" -> Optional.of(timestampNanoseconds);
            case "CorporateActionId" -> Optional.of(corporateActionId);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "CorporateActionCode" -> Optional.of(corporateActionCode);
            case "CorporateActionType" -> Optional.of(corporateActionType);
            case "StartDate" -> Optional.of(startDate);
            case "EndDate" -> Optional.of(endDate);
            case "RecordDate" -> Optional.of(recordDate);
            case "CorporateActionStatus" -> Optional.of(corporateActionStatus);
            case "Action" -> Optional.of(action);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CorporateActionEntryMessage message)) {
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
        if (!(other instanceof CorporateActionEntryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
