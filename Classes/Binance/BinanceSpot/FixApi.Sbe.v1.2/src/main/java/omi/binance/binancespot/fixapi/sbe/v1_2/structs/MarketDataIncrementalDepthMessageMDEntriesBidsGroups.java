package omi.binance.binancespot.fixapi.sbe.v1_2.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.binance.binancespot.fixapi.sbe.v1_2.groups.MarketDataIncrementalDepthMessageMDEntriesBidsGroupEntry;
import omi.binance.binancespot.fixapi.sbe.v1_2.groups.MarketDataIncrementalDepthMessageMDEntriesBidsGroupList;
import omi.binance.binancespot.fixapi.sbe.v1_2.structs.SmallGroupSize16Encoding;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Field;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.GroupEntry;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.PrintOptions;

/**
 * The MarketDataIncrementalDepthMessageMDEntriesBidsGroups record a message holds.
 *
 * <p>MDEntriesBids Block</p>
 */
public final class MarketDataIncrementalDepthMessageMDEntriesBidsGroups implements GroupEntry {

    /**
     * This entry's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 3;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MarketDataIncrementalDepthMessageMDEntriesBidsGroups";

    /**
     * MDEntriesBids
     */
    private final MarketDataIncrementalDepthMessageMDEntriesBidsGroupList marketDataIncrementalDepthMessageMDEntriesBidsGroup = new MarketDataIncrementalDepthMessageMDEntriesBidsGroupList();

    /**
     * smallGroupSize16Encoding
     */
    private final SmallGroupSize16Encoding smallGroupSize16Encoding = new SmallGroupSize16Encoding();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(smallGroupSize16Encoding.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * MDEntriesBids
     *
     * <p>Encode writes this list's size to the NumInGroupUint field.</p>
     *
     * @return the MarketDataIncrementalDepthMessageMDEntriesBidsGroup entries
     */
    public MarketDataIncrementalDepthMessageMDEntriesBidsGroupList marketDataIncrementalDepthMessageMDEntriesBidsGroup() {
        return marketDataIncrementalDepthMessageMDEntriesBidsGroup;
    }

    /**
     * smallGroupSize16Encoding
     *
     * @return the SmallGroupSize16Encoding record
     */
    public SmallGroupSize16Encoding smallGroupSize16Encoding() {
        return smallGroupSize16Encoding;
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + marketDataIncrementalDepthMessageMDEntriesBidsGroup.byteLength();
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
        if (!smallGroupSize16Encoding.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += smallGroupSize16Encoding.byteLength();
        if (!marketDataIncrementalDepthMessageMDEntriesBidsGroup.parse(data, cursor, end, smallGroupSize16Encoding.numInGroupUint().value(), smallGroupSize16Encoding.blockLengthUint().value())) {
            return false;
        }
        cursor += marketDataIncrementalDepthMessageMDEntriesBidsGroup.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (marketDataIncrementalDepthMessageMDEntriesBidsGroup.size() > 65535) {
            throw new IllegalStateException("marketDataIncrementalDepthMessageMDEntriesBidsGroup holds " + marketDataIncrementalDepthMessageMDEntriesBidsGroup.size() + " entries, more than its count field can state");
        }
        smallGroupSize16Encoding.numInGroupUint().value(marketDataIncrementalDepthMessageMDEntriesBidsGroup.size());
        smallGroupSize16Encoding.blockLengthUint().value((short) marketDataIncrementalDepthMessageMDEntriesBidsGroup.block());
        int cursor = offset;
        cursor = smallGroupSize16Encoding.encode(data, cursor);
        cursor = marketDataIncrementalDepthMessageMDEntriesBidsGroup.encode(data, cursor);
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
        smallGroupSize16Encoding.clear();
        marketDataIncrementalDepthMessageMDEntriesBidsGroup.clear();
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
            if (field != smallGroupSize16Encoding.numInGroupUint() && field != smallGroupSize16Encoding.blockLengthUint() && !field.isRecognized()) {
                return false;
            }
        }
        return marketDataIncrementalDepthMessageMDEntriesBidsGroup.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != smallGroupSize16Encoding.numInGroupUint() && field != smallGroupSize16Encoding.blockLengthUint() && !field.isValid()) {
                return false;
            }
        }
        if (!marketDataIncrementalDepthMessageMDEntriesBidsGroup.isValid()) {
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
        if (!smallGroupSize16Encoding.isDecoded()) {
            return smallGroupSize16Encoding.failedAt();
        }
        if (!marketDataIncrementalDepthMessageMDEntriesBidsGroup.isDecoded()) {
            return Optional.of(marketDataIncrementalDepthMessageMDEntriesBidsGroup.failedEntry().flatMap(MarketDataIncrementalDepthMessageMDEntriesBidsGroupEntry::failedAt).orElse(smallGroupSize16Encoding.numInGroupUint()));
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
        if (!(other instanceof MarketDataIncrementalDepthMessageMDEntriesBidsGroups message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(marketDataIncrementalDepthMessageMDEntriesBidsGroup.diffFields(message.marketDataIncrementalDepthMessageMDEntriesBidsGroup));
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
            marketDataIncrementalDepthMessageMDEntriesBidsGroup.toFormattedString(builder, options);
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
        marketDataIncrementalDepthMessageMDEntriesBidsGroup.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketDataIncrementalDepthMessageMDEntriesBidsGroups message)) {
            return false;
        }
        return fields.equals(message.fields) && marketDataIncrementalDepthMessageMDEntriesBidsGroup.equals(message.marketDataIncrementalDepthMessageMDEntriesBidsGroup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, marketDataIncrementalDepthMessageMDEntriesBidsGroup);
    }
}
