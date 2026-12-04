package omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.fields.BqMoreFlagField;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.fields.BrokerSideField;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.fields.ItemCountField;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.fields.SecurityCodeField;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.groups.BqItemEntry;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.groups.BqItemList;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.types.Field;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.types.Message;
import omi.hkex.hkexsecurities.combinedretrans.omd.v1_45.types.PrintOptions;

/**
 * Represents the BrokerQueueMessage message from the CombinedRetrans protocol.
 *
 * <p>The Broker Queue message contains the priority list of the (max) top 40 broker IDs for a given side, and is generated whenever any of the entries in the list are modified. Entries are ordered according to distance away from the best price. Spread level entries are marked with Type set to 'S'.</p>
 */
public final class BrokerQueueMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 8;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Broker Queue Message";

    /**
     * Uniquely identifies a security available for trading.
     */
    private final SecurityCodeField securityCode = new SecurityCodeField();

    /**
     * Number of items in the message. 0 to 40.
     */
    private final ItemCountField itemCount = new ItemCountField();

    /**
     * Side of the order (PDF field "Side"; renamed to BQSide to disambiguate from the Bid/Offer Side used in other order-book messages).
     */
    private final BrokerSideField brokerSide = new BrokerSideField();

    /**
     * Flag indicating if there are more broker numbers in the queue.
     */
    private final BqMoreFlagField bqMoreFlag = new BqMoreFlagField();

    /**
     * Broker queue repeating item.
     */
    private final BqItemList bqItem = new BqItemList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(securityCode, itemCount, brokerSide, bqMoreFlag);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Uniquely identifies a security available for trading.
     *
     * @return the SecurityCode field
     */
    public SecurityCodeField securityCode() {
        return securityCode;
    }

    /**
     * Number of items in the message. 0 to 40.
     *
     * @return the ItemCount field
     */
    public ItemCountField itemCount() {
        return itemCount;
    }

    /**
     * Side of the order (PDF field "Side"; renamed to BQSide to disambiguate from the Bid/Offer Side used in other order-book messages).
     *
     * @return the BrokerSide field
     */
    public BrokerSideField brokerSide() {
        return brokerSide;
    }

    /**
     * Flag indicating if there are more broker numbers in the queue.
     *
     * @return the BqMoreFlag field
     */
    public BqMoreFlagField bqMoreFlag() {
        return bqMoreFlag;
    }

    /**
     * Broker queue repeating item.
     *
     * <p>Encode writes this list's size to the ItemCount field.</p>
     *
     * @return the BqItem entries
     */
    public BqItemList bqItem() {
        return bqItem;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + bqItem.byteLength();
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
        cursor += 1;
        cursor += 2;
        cursor += 1;
        cursor = bqItem.padding(runs, cursor);
        return cursor;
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
        if (!securityCode.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityCodeField.BYTE_LENGTH;
        if (!itemCount.parse(data, cursor)) {
            return false;
        }
        cursor += ItemCountField.BYTE_LENGTH;
        if (!brokerSide.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerSideField.BYTE_LENGTH;
        if (!bqMoreFlag.parse(data, cursor)) {
            return false;
        }
        cursor += BqMoreFlagField.BYTE_LENGTH;
        if (!bqItem.parse(data, cursor, end, itemCount.value())) {
            return false;
        }
        cursor += bqItem.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (bqItem.size() > 255) {
            throw new IllegalStateException("bqItem holds " + bqItem.size() + " entries, more than its count field can state");
        }
        itemCount.value((short) bqItem.size());
        int cursor = offset;
        cursor = securityCode.encode(data, cursor);
        cursor = itemCount.encode(data, cursor);
        cursor = brokerSide.encode(data, cursor);
        cursor = bqMoreFlag.encode(data, cursor);
        cursor = bqItem.encode(data, cursor);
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
        bqItem.clear();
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
            if (field != itemCount && !field.isRecognized()) {
                return false;
            }
        }
        return bqItem.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != itemCount && !field.isValid()) {
                return false;
            }
        }
        if (!bqItem.isValid()) {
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
        if (!securityCode.isDecoded()) {
            return Optional.of(securityCode);
        }
        if (!itemCount.isDecoded()) {
            return Optional.of(itemCount);
        }
        if (!brokerSide.isDecoded()) {
            return Optional.of(brokerSide);
        }
        if (!bqMoreFlag.isDecoded()) {
            return Optional.of(bqMoreFlag);
        }
        if (!bqItem.isDecoded()) {
            return Optional.of(bqItem.failedEntry().flatMap(BqItemEntry::failedAt).orElse(itemCount));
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
            case "SecurityCode" -> Optional.of(securityCode);
            case "ItemCount" -> Optional.of(itemCount);
            case "BrokerSide" -> Optional.of(brokerSide);
            case "BqMoreFlag" -> Optional.of(bqMoreFlag);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BrokerQueueMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(bqItem.diffFields(message.bqItem));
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
            bqItem.toFormattedString(builder, options);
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
        bqItem.toFormattedString(builder, nested);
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
        if (!(other instanceof BrokerQueueMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && bqItem.equals(message.bqItem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, bqItem);
    }
}
