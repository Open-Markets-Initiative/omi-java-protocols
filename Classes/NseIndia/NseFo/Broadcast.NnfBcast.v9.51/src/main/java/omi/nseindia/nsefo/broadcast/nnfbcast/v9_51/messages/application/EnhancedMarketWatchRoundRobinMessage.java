package omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.NoOfRecordsField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.groups.StEnhncdMarketWatchBcastEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.groups.StEnhncdMarketWatchBcastList;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Field;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Message;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.PrintOptions;

/**
 * Represents the EnhancedMarketWatchRoundRobinMessage message from the Broadcast protocol.
 *
 * <p>Broadcasts the market watch for five contracts in rotation</p>
 */
public final class EnhancedMarketWatchRoundRobinMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 452;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Enhanced Market Watch Round Robin Message";

    /**
     * The number of entries that StEnhncdMarketWatchBcast carries on the wire.
     */
    public static final int ST_ENHNCD_MARKET_WATCH_BCAST_COUNT = 5;

    /**
     * Number of contract records
     */
    private final NoOfRecordsField noOfRecords = new NoOfRecordsField();

    /**
     * ST_ENHNCD_MARKET_WATCH_BCAST
     */
    private final StEnhncdMarketWatchBcastList stEnhncdMarketWatchBcast = new StEnhncdMarketWatchBcastList(ST_ENHNCD_MARKET_WATCH_BCAST_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(noOfRecords);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Number of contract records
     *
     * @return the NoOfRecords field
     */
    public NoOfRecordsField noOfRecords() {
        return noOfRecords;
    }

    /**
     * ST_ENHNCD_MARKET_WATCH_BCAST
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the StEnhncdMarketWatchBcast entries
     */
    public StEnhncdMarketWatchBcastList stEnhncdMarketWatchBcast() {
        return stEnhncdMarketWatchBcast;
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
        if (!noOfRecords.parse(data, cursor)) {
            return false;
        }
        cursor += NoOfRecordsField.BYTE_LENGTH;
        if (!stEnhncdMarketWatchBcast.parse(data, cursor, end, ST_ENHNCD_MARKET_WATCH_BCAST_COUNT)) {
            return false;
        }
        cursor += stEnhncdMarketWatchBcast.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = noOfRecords.encode(data, cursor);
        cursor = stEnhncdMarketWatchBcast.encode(data, cursor);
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
        stEnhncdMarketWatchBcast.clear();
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
        return stEnhncdMarketWatchBcast.isRecognized();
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
        if (!stEnhncdMarketWatchBcast.isValid()) {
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
        if (!noOfRecords.isDecoded()) {
            return Optional.of(noOfRecords);
        }
        if (!stEnhncdMarketWatchBcast.isDecoded()) {
            return stEnhncdMarketWatchBcast.failedEntry().flatMap(StEnhncdMarketWatchBcastEntry::failedAt);
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return "NoOfRecords".equals(name) ? Optional.of(noOfRecords) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EnhancedMarketWatchRoundRobinMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(stEnhncdMarketWatchBcast.diffFields(message.stEnhncdMarketWatchBcast));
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
            stEnhncdMarketWatchBcast.toFormattedString(builder, options);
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
        stEnhncdMarketWatchBcast.toFormattedString(builder, nested);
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
        if (!(other instanceof EnhancedMarketWatchRoundRobinMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && stEnhncdMarketWatchBcast.equals(message.stEnhncdMarketWatchBcast);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, stEnhncdMarketWatchBcast);
    }
}
