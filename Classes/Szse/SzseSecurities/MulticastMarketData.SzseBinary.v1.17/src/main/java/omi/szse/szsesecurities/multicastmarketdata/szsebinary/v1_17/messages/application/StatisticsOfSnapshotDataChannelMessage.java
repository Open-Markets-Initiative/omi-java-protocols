package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ChannelNoField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.NoMdStreamIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.OrigTimeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.groups.MdStreamIDsEntry;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.groups.MdStreamIDsList;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * Represents the StatisticsOfSnapshotDataChannelMessage message from the MulticastMarketData protocol.
 *
 * <p>Each snapshot channel sends the statistic message of the snapshot channel every 15 seconds.</p>
 */
public final class StatisticsOfSnapshotDataChannelMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 14;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Statistics Of Snapshot Data Channel Message";

    /**
     * Originated time of data
     */
    private final OrigTimeField origTime = new OrigTimeField();

    /**
     * Channel code
     */
    private final ChannelNoField channelNo = new ChannelNoField();

    /**
     * Number of market data types
     */
    private final NoMdStreamIdField noMdStreamId = new NoMdStreamIdField();

    /**
     * One entry per market data type carried on the channel
     */
    private final MdStreamIDsList mdStreamIDs = new MdStreamIDsList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(origTime, channelNo, noMdStreamId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Originated time of data
     *
     * @return the OrigTime field
     */
    public OrigTimeField origTime() {
        return origTime;
    }

    /**
     * Channel code
     *
     * @return the ChannelNo field
     */
    public ChannelNoField channelNo() {
        return channelNo;
    }

    /**
     * Number of market data types
     *
     * @return the NoMdStreamId field
     */
    public NoMdStreamIdField noMdStreamId() {
        return noMdStreamId;
    }

    /**
     * One entry per market data type carried on the channel
     *
     * <p>Encode writes this list's size to the NoMdStreamId field.</p>
     *
     * @return the MdStreamIDs entries
     */
    public MdStreamIDsList mdStreamIDs() {
        return mdStreamIDs;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + mdStreamIDs.byteLength();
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
        if (!origTime.parse(data, cursor)) {
            return false;
        }
        cursor += OrigTimeField.BYTE_LENGTH;
        if (!channelNo.parse(data, cursor)) {
            return false;
        }
        cursor += ChannelNoField.BYTE_LENGTH;
        if (!noMdStreamId.parse(data, cursor)) {
            return false;
        }
        cursor += NoMdStreamIdField.BYTE_LENGTH;
        if (!mdStreamIDs.parse(data, cursor, end, noMdStreamId.value())) {
            return false;
        }
        cursor += mdStreamIDs.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        noMdStreamId.value(mdStreamIDs.size());
        int cursor = offset;
        cursor = origTime.encode(data, cursor);
        cursor = channelNo.encode(data, cursor);
        cursor = noMdStreamId.encode(data, cursor);
        cursor = mdStreamIDs.encode(data, cursor);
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
        mdStreamIDs.clear();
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
            if (field != noMdStreamId && !field.isRecognized()) {
                return false;
            }
        }
        return mdStreamIDs.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != noMdStreamId && !field.isValid()) {
                return false;
            }
        }
        if (!mdStreamIDs.isValid()) {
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
        if (!origTime.isDecoded()) {
            return Optional.of(origTime);
        }
        if (!channelNo.isDecoded()) {
            return Optional.of(channelNo);
        }
        if (!noMdStreamId.isDecoded()) {
            return Optional.of(noMdStreamId);
        }
        if (!mdStreamIDs.isDecoded()) {
            return Optional.of(mdStreamIDs.failedEntry().flatMap(MdStreamIDsEntry::failedAt).orElse(noMdStreamId));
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
            case "OrigTime" -> Optional.of(origTime);
            case "ChannelNo" -> Optional.of(channelNo);
            case "NoMdStreamId" -> Optional.of(noMdStreamId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof StatisticsOfSnapshotDataChannelMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mdStreamIDs.diffFields(message.mdStreamIDs));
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
            mdStreamIDs.toFormattedString(builder, options);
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
        mdStreamIDs.toFormattedString(builder, nested);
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
        if (!(other instanceof StatisticsOfSnapshotDataChannelMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && mdStreamIDs.equals(message.mdStreamIDs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mdStreamIDs);
    }
}
