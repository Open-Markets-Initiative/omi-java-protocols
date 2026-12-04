package omi.binance.binancespot.fixapi.sbe.v1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.ErrorCodeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.OrderIdField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.OrderQtyField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.QtyExponentField;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.ClOrdId;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.ErrorText;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.OrigClOrdId;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.Symbol;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Field;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Message;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.PrintOptions;

/**
 * Represents the OrderAmendRejectMessage message from the FixApi protocol.
 *
 * <p>OrderAmendRejectMessage</p>
 */
public final class OrderAmendRejectMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Amend Reject Message";

    /**
     * OrderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * QtyExponent
     */
    private final QtyExponentField qtyExponent = new QtyExponentField();

    /**
     * OrderQty
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * ErrorCode
     */
    private final ErrorCodeField errorCode = new ErrorCodeField();

    /**
     * ClOrdID data struct
     */
    private final ClOrdId clOrdId = new ClOrdId();

    /**
     * OrigClOrdID data struct
     */
    private final OrigClOrdId origClOrdId = new OrigClOrdId();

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
    private final List<Field> fields = Stream.of(List.<Field>of(orderId), List.<Field>of(qtyExponent), List.<Field>of(orderQty), List.<Field>of(errorCode), clOrdId.fields(), origClOrdId.fields(), symbol.fields(), errorText.fields()).flatMap(List::stream).toList();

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
     * QtyExponent
     *
     * @return the QtyExponent field
     */
    public QtyExponentField qtyExponent() {
        return qtyExponent;
    }

    /**
     * OrderQty
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * ErrorCode
     *
     * @return the ErrorCode field
     */
    public ErrorCodeField errorCode() {
        return errorCode;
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
     * OrigClOrdID data struct
     *
     * @return the OrigClOrdId record
     */
    public OrigClOrdId origClOrdId() {
        return origClOrdId;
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
        return MINIMUM_BYTE_LENGTH + clOrdId.byteLength() - ClOrdId.MINIMUM_BYTE_LENGTH + origClOrdId.byteLength() - OrigClOrdId.MINIMUM_BYTE_LENGTH + symbol.byteLength() - Symbol.MINIMUM_BYTE_LENGTH + errorText.byteLength() - ErrorText.MINIMUM_BYTE_LENGTH;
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
        if (!qtyExponent.parse(data, cursor)) {
            return false;
        }
        cursor += QtyExponentField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!errorCode.parse(data, cursor)) {
            return false;
        }
        cursor += ErrorCodeField.BYTE_LENGTH;
        if (!clOrdId.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += clOrdId.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!origClOrdId.parseFrom(data, cursor, end - 3)) {
            return false;
        }
        cursor += origClOrdId.byteLength();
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
        cursor = qtyExponent.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = errorCode.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = origClOrdId.encode(data, cursor);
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
        origClOrdId.clear();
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
            if (field != clOrdId.clOrdIdLength() && field != origClOrdId.origClOrdIdLength() && field != symbol.symbolLength() && field != errorText.errorTextLength() && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != clOrdId.clOrdIdLength() && field != origClOrdId.origClOrdIdLength() && field != symbol.symbolLength() && field != errorText.errorTextLength() && !field.isValid()) {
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
            case "QtyExponent" -> Optional.of(qtyExponent);
            case "OrderQty" -> Optional.of(orderQty);
            case "ErrorCode" -> Optional.of(errorCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderAmendRejectMessage message)) {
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
        if (!(other instanceof OrderAmendRejectMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
