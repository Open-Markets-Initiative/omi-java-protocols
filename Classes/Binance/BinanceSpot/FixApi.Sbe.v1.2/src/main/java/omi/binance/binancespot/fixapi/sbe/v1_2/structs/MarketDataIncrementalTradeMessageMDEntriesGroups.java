package omi.binance.binancespot.fixapi.sbe.v1_2.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.binance.binancespot.fixapi.sbe.v1_2.groups.MarketDataIncrementalTradeMessageMDEntriesGroupEntry;
import omi.binance.binancespot.fixapi.sbe.v1_2.groups.MarketDataIncrementalTradeMessageMDEntriesGroupList;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.GroupSize32Encoding;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Field;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.GroupEntry;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.PrintOptions;

/**
 * The MarketDataIncrementalTradeMessageMDEntriesGroups record a message holds.
 *
 * <p>MDEntries Block</p>
 */
public final class MarketDataIncrementalTradeMessageMDEntriesGroups implements GroupEntry {

    /**
     * This entry's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 6;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MarketDataIncrementalTradeMessageMDEntriesGroups";

    /**
     * MDEntries
     */
    private final MarketDataIncrementalTradeMessageMDEntriesGroupList marketDataIncrementalTradeMessageMDEntriesGroup = new MarketDataIncrementalTradeMessageMDEntriesGroupList();

    /**
     * groupSize32Encoding
     */
    private final GroupSize32Encoding groupSize32Encoding = new GroupSize32Encoding();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(groupSize32Encoding.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * MDEntries
     *
     * <p>Encode writes this list's size to the NumInGroupUint field.</p>
     *
     * @return the MarketDataIncrementalTradeMessageMDEntriesGroup entries
     */
    public MarketDataIncrementalTradeMessageMDEntriesGroupList marketDataIncrementalTradeMessageMDEntriesGroup() {
        return marketDataIncrementalTradeMessageMDEntriesGroup;
    }

    /**
     * groupSize32Encoding
     *
     * @return the GroupSize32Encoding record
     */
    public GroupSize32Encoding groupSize32Encoding() {
        return groupSize32Encoding;
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + marketDataIncrementalTradeMessageMDEntriesGroup.byteLength();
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
        if (!groupSize32Encoding.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += groupSize32Encoding.byteLength();
        if (!marketDataIncrementalTradeMessageMDEntriesGroup.parse(data, cursor, end, groupSize32Encoding.numInGroupUint().value(), groupSize32Encoding.blockLengthUint().value())) {
            return false;
        }
        cursor += marketDataIncrementalTradeMessageMDEntriesGroup.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        groupSize32Encoding.numInGroupUint().value(marketDataIncrementalTradeMessageMDEntriesGroup.size());
        groupSize32Encoding.blockLengthUint().value(marketDataIncrementalTradeMessageMDEntriesGroup.block());
        int cursor = offset;
        cursor = groupSize32Encoding.encode(data, cursor);
        cursor = marketDataIncrementalTradeMessageMDEntriesGroup.encode(data, cursor);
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
        groupSize32Encoding.clear();
        marketDataIncrementalTradeMessageMDEntriesGroup.clear();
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
            if (field != groupSize32Encoding.numInGroupUint() && field != groupSize32Encoding.blockLengthUint() && !field.isRecognized()) {
                return false;
            }
        }
        return marketDataIncrementalTradeMessageMDEntriesGroup.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != groupSize32Encoding.numInGroupUint() && field != groupSize32Encoding.blockLengthUint() && !field.isValid()) {
                return false;
            }
        }
        if (!marketDataIncrementalTradeMessageMDEntriesGroup.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
        if (!groupSize32Encoding.isDecoded()) {
            return groupSize32Encoding.failedAt();
        }
        if (!marketDataIncrementalTradeMessageMDEntriesGroup.isDecoded()) {
            return Optional.of(marketDataIncrementalTradeMessageMDEntriesGroup.failedEntry().flatMap(MarketDataIncrementalTradeMessageMDEntriesGroupEntry::failedAt).orElse(groupSize32Encoding.numInGroupUint()));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return Optional.empty();
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MarketDataIncrementalTradeMessageMDEntriesGroups message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(marketDataIncrementalTradeMessageMDEntriesGroup.diffFields(message.marketDataIncrementalTradeMessageMDEntriesGroup));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            marketDataIncrementalTradeMessageMDEntriesGroup.toFormattedString(builder, options);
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
        marketDataIncrementalTradeMessageMDEntriesGroup.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketDataIncrementalTradeMessageMDEntriesGroups message)) {
            return false;
        }
        return fields.equals(message.fields) && marketDataIncrementalTradeMessageMDEntriesGroup.equals(message.marketDataIncrementalTradeMessageMDEntriesGroup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, marketDataIncrementalTradeMessageMDEntriesGroup);
    }
}
