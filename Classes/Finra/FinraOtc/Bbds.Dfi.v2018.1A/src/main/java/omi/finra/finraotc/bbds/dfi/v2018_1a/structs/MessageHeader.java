package omi.finra.finraotc.bbds.dfi.v2018_1a.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.MarketCenterOriginatorIdField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.MessageSequenceNumberField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.RetransmissionRequesterField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.SessionIdentifierField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.structs.Datetime;
import omi.finra.finraotc.bbds.dfi.v2018_1a.types.Field;
import omi.finra.finraotc.bbds.dfi.v2018_1a.types.GroupEntry;
import omi.finra.finraotc.bbds.dfi.v2018_1a.types.PrintOptions;

/**
 * The MessageHeader record a message holds.
 *
 * <p>Message Header</p>
 */
public final class MessageHeader implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MessageHeader";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 19, 1 };

    /**
     * This field indicates the market session of the message
     */
    private final SessionIdentifierField sessionIdentifier = new SessionIdentifierField();

    /**
     * This field indicates if the message is an original transmission or retransmission
     */
    private final RetransmissionRequesterField retransmissionRequester = new RetransmissionRequesterField();

    /**
     * Message Sequence Number, at the beginning of each operational cycle, this number will be set to 00000000 of each data channel
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * This field indicates the market center or system that originated the message that follows
     */
    private final MarketCenterOriginatorIdField marketCenterOriginatorId = new MarketCenterOriginatorIdField();

    /**
     * Datetime
     */
    private final Datetime datetime = new Datetime();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(sessionIdentifier), List.<Field>of(retransmissionRequester), List.<Field>of(messageSequenceNumber), List.<Field>of(marketCenterOriginatorId), datetime.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * This field indicates the market session of the message
     *
     * @return the SessionIdentifier field
     */
    public SessionIdentifierField sessionIdentifier() {
        return sessionIdentifier;
    }

    /**
     * This field indicates if the message is an original transmission or retransmission
     *
     * @return the RetransmissionRequester field
     */
    public RetransmissionRequesterField retransmissionRequester() {
        return retransmissionRequester;
    }

    /**
     * Message Sequence Number, at the beginning of each operational cycle, this number will be set to 00000000 of each data channel
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * This field indicates the market center or system that originated the message that follows
     *
     * @return the MarketCenterOriginatorId field
     */
    public MarketCenterOriginatorIdField marketCenterOriginatorId() {
        return marketCenterOriginatorId;
    }

    /**
     * Datetime
     *
     * @return the Datetime record
     */
    public Datetime datetime() {
        return datetime;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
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
        if (!sessionIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += SessionIdentifierField.BYTE_LENGTH;
        if (!retransmissionRequester.parse(data, cursor)) {
            return false;
        }
        cursor += RetransmissionRequesterField.BYTE_LENGTH;
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!marketCenterOriginatorId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCenterOriginatorIdField.BYTE_LENGTH;
        if (!datetime.parseFrom(data, cursor, end - 1)) {
            return false;
        }
        cursor += datetime.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sessionIdentifier.encode(data, cursor);
        cursor = retransmissionRequester.encode(data, cursor);
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = marketCenterOriginatorId.encode(data, cursor);
        cursor = datetime.encode(data, cursor);
        if (buffer != null && buffer.length >= 20) {
            System.arraycopy(buffer, 19, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
        datetime.clear();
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
            case "SessionIdentifier" -> Optional.of(sessionIdentifier);
            case "RetransmissionRequester" -> Optional.of(retransmissionRequester);
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "MarketCenterOriginatorId" -> Optional.of(marketCenterOriginatorId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MessageHeader message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof MessageHeader message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
