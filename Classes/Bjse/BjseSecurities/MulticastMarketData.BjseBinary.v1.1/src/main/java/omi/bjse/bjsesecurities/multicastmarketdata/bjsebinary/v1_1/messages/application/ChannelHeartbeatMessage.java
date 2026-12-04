package omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.ApplLastSeqNumField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.ChannelNoField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.EndOfChannelField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.OrigTimeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Field;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Message;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.PrintOptions;

/**
 * Represents the ChannelHeartbeatMessage message from the MulticastMarketData protocol.
 *
 * <p>Sent on a market data channel every 3 seconds, carrying the sequence number of the last tick message on the channel.</p>
 */
public final class ChannelHeartbeatMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Channel Heartbeat Message";

    /**
     * Channel code
     */
    private final ChannelNoField channelNo = new ChannelNoField();

    /**
     * Sequence number of the last market data message
     */
    private final ApplLastSeqNumField applLastSeqNum = new ApplLastSeqNumField();

    /**
     * End of channel flag
     */
    private final EndOfChannelField endOfChannel = new EndOfChannelField();

    /**
     * Time the channel heartbeat was generated
     */
    private final OrigTimeField origTime = new OrigTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(channelNo, applLastSeqNum, endOfChannel, origTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Channel code
     *
     * @return the ChannelNo field
     */
    public ChannelNoField channelNo() {
        return channelNo;
    }

    /**
     * Sequence number of the last market data message
     *
     * @return the ApplLastSeqNum field
     */
    public ApplLastSeqNumField applLastSeqNum() {
        return applLastSeqNum;
    }

    /**
     * End of channel flag
     *
     * @return the EndOfChannel field
     */
    public EndOfChannelField endOfChannel() {
        return endOfChannel;
    }

    /**
     * Time the channel heartbeat was generated
     *
     * @return the OrigTime field
     */
    public OrigTimeField origTime() {
        return origTime;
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
        if (!channelNo.parse(data, cursor)) {
            return false;
        }
        cursor += ChannelNoField.BYTE_LENGTH;
        if (!applLastSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += ApplLastSeqNumField.BYTE_LENGTH;
        if (!endOfChannel.parse(data, cursor)) {
            return false;
        }
        cursor += EndOfChannelField.BYTE_LENGTH;
        return origTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = channelNo.encode(data, cursor);
        cursor = applLastSeqNum.encode(data, cursor);
        cursor = endOfChannel.encode(data, cursor);
        cursor = origTime.encode(data, cursor);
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
            case "ChannelNo" -> Optional.of(channelNo);
            case "ApplLastSeqNum" -> Optional.of(applLastSeqNum);
            case "EndOfChannel" -> Optional.of(endOfChannel);
            case "OrigTime" -> Optional.of(origTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ChannelHeartbeatMessage message)) {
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
        if (!(other instanceof ChannelHeartbeatMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
