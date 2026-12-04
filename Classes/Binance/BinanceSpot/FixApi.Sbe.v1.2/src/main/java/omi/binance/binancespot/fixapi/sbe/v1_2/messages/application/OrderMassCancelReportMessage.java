package omi.binance.binancespot.fixapi.sbe.v1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.ErrorCodeOptionalField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.MassCancelRejectReasonField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.MassCancelRequestTypeField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.MassCancelResponseField;
import omi.binance.binancespot.fixapi.sbe.v1_2.fields.TotalAffectedOrdersField;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.ClOrdId;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.ErrorText;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.Symbol;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Field;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Message;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.PrintOptions;

/**
 * Represents the OrderMassCancelReportMessage message from the FixApi protocol.
 *
 * <p>OrderMassCancelReportMessage</p>
 */
public final class OrderMassCancelReportMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 19;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Mass Cancel Report Message";

    /**
     * MassCancelRequestType
     */
    private final MassCancelRequestTypeField massCancelRequestType = new MassCancelRequestTypeField();

    /**
     * MassCancelResponse
     */
    private final MassCancelResponseField massCancelResponse = new MassCancelResponseField();

    /**
     * MassCancelRejectReason
     */
    private final MassCancelRejectReasonField massCancelRejectReason = new MassCancelRejectReasonField();

    /**
     * TotalAffectedOrders
     */
    private final TotalAffectedOrdersField totalAffectedOrders = new TotalAffectedOrdersField();

    /**
     * ErrorCode
     */
    private final ErrorCodeOptionalField errorCodeOptional = new ErrorCodeOptionalField();

    /**
     * Symbol data struct
     */
    private final Symbol symbol = new Symbol();

    /**
     * ClOrdID data struct
     */
    private final ClOrdId clOrdId = new ClOrdId();

    /**
     * ErrorText data struct
     */
    private final ErrorText errorText = new ErrorText();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(massCancelRequestType), List.<Field>of(massCancelResponse), List.<Field>of(massCancelRejectReason), List.<Field>of(totalAffectedOrders), List.<Field>of(errorCodeOptional), symbol.fields(), clOrdId.fields(), errorText.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * MassCancelRequestType
     *
     * @return the MassCancelRequestType field
     */
    public MassCancelRequestTypeField massCancelRequestType() {
        return massCancelRequestType;
    }

    /**
     * MassCancelResponse
     *
     * @return the MassCancelResponse field
     */
    public MassCancelResponseField massCancelResponse() {
        return massCancelResponse;
    }

    /**
     * MassCancelRejectReason
     *
     * @return the MassCancelRejectReason field
     */
    public MassCancelRejectReasonField massCancelRejectReason() {
        return massCancelRejectReason;
    }

    /**
     * TotalAffectedOrders
     *
     * @return the TotalAffectedOrders field
     */
    public TotalAffectedOrdersField totalAffectedOrders() {
        return totalAffectedOrders;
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
     * Symbol data struct
     *
     * @return the Symbol record
     */
    public Symbol symbol() {
        return symbol;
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
        return MINIMUM_BYTE_LENGTH + symbol.byteLength() - Symbol.MINIMUM_BYTE_LENGTH + clOrdId.byteLength() - ClOrdId.MINIMUM_BYTE_LENGTH + errorText.byteLength() - ErrorText.MINIMUM_BYTE_LENGTH;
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
        if (!massCancelRequestType.parse(data, cursor)) {
            return false;
        }
        cursor += MassCancelRequestTypeField.BYTE_LENGTH;
        if (!massCancelResponse.parse(data, cursor)) {
            return false;
        }
        cursor += MassCancelResponseField.BYTE_LENGTH;
        if (!massCancelRejectReason.parse(data, cursor)) {
            return false;
        }
        cursor += MassCancelRejectReasonField.BYTE_LENGTH;
        if (!totalAffectedOrders.parse(data, cursor)) {
            return false;
        }
        cursor += TotalAffectedOrdersField.BYTE_LENGTH;
        if (!errorCodeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += ErrorCodeOptionalField.BYTE_LENGTH;
        if (!symbol.parseFrom(data, cursor, end - 3)) {
            return false;
        }
        cursor += symbol.byteLength();
        if (end - cursor < 3) {
            return false;
        }
        if (!clOrdId.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += clOrdId.byteLength();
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
        cursor = massCancelRequestType.encode(data, cursor);
        cursor = massCancelResponse.encode(data, cursor);
        cursor = massCancelRejectReason.encode(data, cursor);
        cursor = totalAffectedOrders.encode(data, cursor);
        cursor = errorCodeOptional.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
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
        symbol.clear();
        clOrdId.clear();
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
            if (field != symbol.symbolLength() && field != clOrdId.clOrdIdLength() && field != errorText.errorTextLength() && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != symbol.symbolLength() && field != clOrdId.clOrdIdLength() && field != errorText.errorTextLength() && !field.isValid()) {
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
            case "MassCancelRequestType" -> Optional.of(massCancelRequestType);
            case "MassCancelResponse" -> Optional.of(massCancelResponse);
            case "MassCancelRejectReason" -> Optional.of(massCancelRejectReason);
            case "TotalAffectedOrders" -> Optional.of(totalAffectedOrders);
            case "ErrorCodeOptional" -> Optional.of(errorCodeOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderMassCancelReportMessage message)) {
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
        if (!(other instanceof OrderMassCancelReportMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
