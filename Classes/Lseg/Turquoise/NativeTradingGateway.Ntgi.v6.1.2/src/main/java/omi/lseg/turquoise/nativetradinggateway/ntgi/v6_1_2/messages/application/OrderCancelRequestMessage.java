package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.ClientOrderIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.CommonSymbolField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.OrderIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.OriginalClientOrderIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SideField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.TargetBookField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Field;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.PrintOptions;

/**
 * Represents the OrderCancelRequestMessage message from the NativeTradingGateway protocol.
 *
 * <p>Allows the Participant to cancel a live order.</p>
 */
public final class OrderCancelRequestMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'F';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Cancel Request Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 62, 10 };

    /**
     * Participant specified identifier of the rejected message if it is available.
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * Participant Order ID of the order being amended.
     */
    private final OriginalClientOrderIdField originalClientOrderId = new OriginalClientOrderIdField();

    /**
     * Unique identifier of the order assigned by the matching system.
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * MTF Common Symbol of the instrument.
     */
    private final CommonSymbolField commonSymbol = new CommonSymbolField();

    /**
     * Side of the order.
     */
    private final SideField side = new SideField();

    /**
     * Indicates the target book for the order.
     */
    private final TargetBookField targetBook = new TargetBookField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientOrderId, originalClientOrderId, orderId, commonSymbol, side, targetBook);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Participant specified identifier of the rejected message if it is available.
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * Participant Order ID of the order being amended.
     *
     * @return the OriginalClientOrderId field
     */
    public OriginalClientOrderIdField originalClientOrderId() {
        return originalClientOrderId;
    }

    /**
     * Unique identifier of the order assigned by the matching system.
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * @return the CommonSymbol field
     */
    public CommonSymbolField commonSymbol() {
        return commonSymbol;
    }

    /**
     * Side of the order.
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Indicates the target book for the order.
     *
     * @return the TargetBook field
     */
    public TargetBookField targetBook() {
        return targetBook;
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
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!originalClientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalClientOrderIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!commonSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += CommonSymbolField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!targetBook.parse(data, cursor)) {
            return false;
        }
        cursor += TargetBookField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clientOrderId.encode(data, cursor);
        cursor = originalClientOrderId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = commonSymbol.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = targetBook.encode(data, cursor);
        if (buffer != null && buffer.length >= 72) {
            System.arraycopy(buffer, 62, data, cursor, 10); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 10, (byte) 0); // padding
        }
        cursor += 10;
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
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "OriginalClientOrderId" -> Optional.of(originalClientOrderId);
            case "OrderId" -> Optional.of(orderId);
            case "CommonSymbol" -> Optional.of(commonSymbol);
            case "Side" -> Optional.of(side);
            case "TargetBook" -> Optional.of(targetBook);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderCancelRequestMessage message)) {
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
        if (!(other instanceof OrderCancelRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
