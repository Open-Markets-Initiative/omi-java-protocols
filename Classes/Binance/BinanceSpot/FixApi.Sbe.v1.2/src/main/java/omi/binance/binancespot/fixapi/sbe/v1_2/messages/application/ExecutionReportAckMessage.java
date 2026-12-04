package omi.binance.binancespot.fixapi.sbe.v1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.ErrorCodeOptionalField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.ExecTypeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.ListIdField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.OrdRejReasonField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.OrdStatusField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.OrderIdField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.TransactTimeOptionalField;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.ClOrdId;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.ErrorText;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.Symbol;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Field;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Message;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.PrintOptions;

/**
 * Represents the ExecutionReportAckMessage message from the FixApi protocol.
 *
 * <p>ExecutionReportAckMessage</p>
 */
public final class ExecutionReportAckMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 35;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Ack Message";

    /**
     * OrderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * ListID
     */
    private final ListIdField listId = new ListIdField();

    /**
     * TransactTime
     */
    private final TransactTimeOptionalField transactTimeOptional = new TransactTimeOptionalField();

    /**
     * ExecType
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * OrdStatus
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * OrdRejReason
     */
    private final OrdRejReasonField ordRejReason = new OrdRejReasonField();

    /**
     * ErrorCode
     */
    private final ErrorCodeOptionalField errorCodeOptional = new ErrorCodeOptionalField();

    /**
     * ClOrdID data struct
     */
    private final ClOrdId clOrdId = new ClOrdId();

    /**
     * Symbol data struct
     */
    private final Symbol symbol = new Symbol();

    /**
     * ErrorText data struct
     */
    private final ErrorText errorText = new ErrorText();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(orderId), List.<Field>of(listId), List.<Field>of(transactTimeOptional), List.<Field>of(execType), List.<Field>of(ordStatus), List.<Field>of(ordRejReason), List.<Field>of(errorCodeOptional), clOrdId.fields(), symbol.fields(), errorText.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * OrderID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * ListID
     *
     * @return the ListId field
     */
    public ListIdField listId() {
        return listId;
    }

    /**
     * TransactTime
     *
     * @return the TransactTimeOptional field
     */
    public TransactTimeOptionalField transactTimeOptional() {
        return transactTimeOptional;
    }

    /**
     * ExecType
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
    }

    /**
     * OrdStatus
     *
     * @return the OrdStatus field
     */
    public OrdStatusField ordStatus() {
        return ordStatus;
    }

    /**
     * OrdRejReason
     *
     * @return the OrdRejReason field
     */
    public OrdRejReasonField ordRejReason() {
        return ordRejReason;
    }

    /**
     * ErrorCode
     *
     * @return the ErrorCodeOptional field
     */
    public ErrorCodeOptionalField errorCodeOptional() {
        return errorCodeOptional;
    }

    /**
     * ClOrdID data struct
     *
     * @return the ClOrdId record
     */
    public ClOrdId clOrdId() {
        return clOrdId;
    }

    /**
     * Symbol data struct
     *
     * @return the Symbol record
     */
    public Symbol symbol() {
        return symbol;
    }

    /**
     * ErrorText data struct
     *
     * @return the ErrorText record
     */
    public ErrorText errorText() {
        return errorText;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + clOrdId.byteLength() - ClOrdId.MINIMUM_BYTE_LENGTH + symbol.byteLength() - Symbol.MINIMUM_BYTE_LENGTH + errorText.byteLength() - ErrorText.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!listId.parse(data, cursor)) {
            return false;
        }
        cursor += ListIdField.BYTE_LENGTH;
        if (!transactTimeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeOptionalField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!ordStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatusField.BYTE_LENGTH;
        if (!ordRejReason.parse(data, cursor)) {
            return false;
        }
        cursor += OrdRejReasonField.BYTE_LENGTH;
        if (!errorCodeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += ErrorCodeOptionalField.BYTE_LENGTH;
        if (!clOrdId.parseFrom(data, cursor, end - 3)) {
            return false;
        }
        cursor += clOrdId.byteLength();
        if (end - cursor < 3) {
            return false;
        }
        if (!symbol.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += symbol.byteLength();
        if (end - cursor < 2) {
            return false;
        }
        if (!errorText.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += errorText.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = orderId.encode(data, cursor);
        cursor = listId.encode(data, cursor);
        cursor = transactTimeOptional.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = ordRejReason.encode(data, cursor);
        cursor = errorCodeOptional.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = errorText.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        clOrdId.clear();
        symbol.clear();
        errorText.clear();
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
            if (field != clOrdId.clOrdIdLength() && field != symbol.symbolLength() && field != errorText.errorTextLength() && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != clOrdId.clOrdIdLength() && field != symbol.symbolLength() && field != errorText.errorTextLength() && !field.isValid()) {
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
            case "OrderId" -> Optional.of(orderId);
            case "ListId" -> Optional.of(listId);
            case "TransactTimeOptional" -> Optional.of(transactTimeOptional);
            case "ExecType" -> Optional.of(execType);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "OrdRejReason" -> Optional.of(ordRejReason);
            case "ErrorCodeOptional" -> Optional.of(errorCodeOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionReportAckMessage message)) {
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
        if (!(other instanceof ExecutionReportAckMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
