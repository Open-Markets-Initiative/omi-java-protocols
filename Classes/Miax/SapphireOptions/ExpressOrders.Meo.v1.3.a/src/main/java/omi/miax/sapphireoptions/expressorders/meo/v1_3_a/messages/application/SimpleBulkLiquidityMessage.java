package omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.fields.ClientMessageIdField;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.fields.ClientSendTimeField;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.fields.LiquidityUnitCountField;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.groups.LiquidityUnitsEntry;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.groups.LiquidityUnitsList;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Field;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Message;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.types.PrintOptions;

/**
 * Represents the SimpleBulkLiquidityMessage message from the ExpressOrders protocol.
 *
 * <p>Firms can use this message format to send up to 25 orders, cancels or cancel replaces. The orders are processed in the sequence according to their position in the message</p>
 */
public final class SimpleBulkLiquidityMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 17;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Simple Bulk Liquidity Message";

    /**
     * Unique message ID assigned by the firm
     */
    private final ClientMessageIdField clientMessageId = new ClientMessageIdField();

    /**
     * Firm's send time for the Liquidities. Nanoseconds since Epoch
     */
    private final ClientSendTimeField clientSendTime = new ClientSendTimeField();

    /**
     * Number of Orders, Cancels, Replaces in this bulk message
     */
    private final LiquidityUnitCountField liquidityUnitCount = new LiquidityUnitCountField();

    /**
     * 1 to 25 single-side Order, cancel or replace
     */
    private final LiquidityUnitsList liquidityUnits = new LiquidityUnitsList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientMessageId, clientSendTime, liquidityUnitCount);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique message ID assigned by the firm
     *
     * @return the ClientMessageId field
     */
    public ClientMessageIdField clientMessageId() {
        return clientMessageId;
    }

    /**
     * Firm's send time for the Liquidities. Nanoseconds since Epoch
     *
     * @return the ClientSendTime field
     */
    public ClientSendTimeField clientSendTime() {
        return clientSendTime;
    }

    /**
     * Number of Orders, Cancels, Replaces in this bulk message
     *
     * @return the LiquidityUnitCount field
     */
    public LiquidityUnitCountField liquidityUnitCount() {
        return liquidityUnitCount;
    }

    /**
     * 1 to 25 single-side Order, cancel or replace
     *
     * <p>Encode writes this list's size to the LiquidityUnitCount field.</p>
     *
     * @return the LiquidityUnits entries
     */
    public LiquidityUnitsList liquidityUnits() {
        return liquidityUnits;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + liquidityUnits.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 4;
        cursor += 8;
        cursor += 1;
        runs.add(cursor).add(4);
        cursor += 4;
        cursor = liquidityUnits.padding(runs, cursor);
        return cursor;
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(clientSendTime.value());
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
        if (!clientMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientMessageIdField.BYTE_LENGTH;
        if (!clientSendTime.parse(data, cursor)) {
            return false;
        }
        cursor += ClientSendTimeField.BYTE_LENGTH;
        if (!liquidityUnitCount.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityUnitCountField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!liquidityUnits.parse(data, cursor, end, liquidityUnitCount.value())) {
            return false;
        }
        cursor += liquidityUnits.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (liquidityUnits.size() > 255) {
            throw new IllegalStateException("liquidityUnits holds " + liquidityUnits.size() + " entries, more than its count field can state");
        }
        liquidityUnitCount.value((short) liquidityUnits.size());
        int cursor = offset;
        cursor = clientMessageId.encode(data, cursor);
        cursor = clientSendTime.encode(data, cursor);
        cursor = liquidityUnitCount.encode(data, cursor);
        if (buffer != null && buffer.length >= 17) {
            System.arraycopy(buffer, 13, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = liquidityUnits.encode(data, cursor);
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
        liquidityUnits.clear();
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
            if (field != liquidityUnitCount && !field.isRecognized()) {
                return false;
            }
        }
        return liquidityUnits.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != liquidityUnitCount && !field.isValid()) {
                return false;
            }
        }
        if (!liquidityUnits.isValid()) {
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
        if (!clientMessageId.isDecoded()) {
            return Optional.of(clientMessageId);
        }
        if (!clientSendTime.isDecoded()) {
            return Optional.of(clientSendTime);
        }
        if (!liquidityUnitCount.isDecoded()) {
            return Optional.of(liquidityUnitCount);
        }
        if (!liquidityUnits.isDecoded()) {
            return Optional.of(liquidityUnits.failedEntry().flatMap(LiquidityUnitsEntry::failedAt).orElse(liquidityUnitCount));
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
            case "ClientMessageId" -> Optional.of(clientMessageId);
            case "ClientSendTime" -> Optional.of(clientSendTime);
            case "LiquidityUnitCount" -> Optional.of(liquidityUnitCount);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SimpleBulkLiquidityMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(liquidityUnits.diffFields(message.liquidityUnits));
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
            liquidityUnits.toFormattedString(builder, options);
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
        liquidityUnits.toFormattedString(builder, nested);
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
        if (!(other instanceof SimpleBulkLiquidityMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && liquidityUnits.equals(message.liquidityUnits);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, liquidityUnits);
    }
}
