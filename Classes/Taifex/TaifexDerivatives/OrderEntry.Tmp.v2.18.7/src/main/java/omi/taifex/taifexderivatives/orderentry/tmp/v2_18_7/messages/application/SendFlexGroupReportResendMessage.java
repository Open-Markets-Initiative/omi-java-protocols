package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.FileSizeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.IsEofField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.PartIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.WideStatusCodeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.structs.SubHdr;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Field;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.PrintOptions;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.SizedField;

/**
 * Represents the SendFlexGroupReportResendMessage message from the OrderEntry protocol.
 *
 * <p>Send FLEX group report resend message, which carries the group report messages between request_start_seq plus one and end_out_bound_num, split across several messages where they exceed one message.</p>
 */
public final class SendFlexGroupReportResendMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u00F1';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 14;

    /**
     * This message takes the rest of the bytes it is given, so where those bytes end is its own end.
     */
    public static final boolean RUNS_TO_END = true;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Send Flex Group Report Resend Message";

    /**
     * Status code, referring to the Error Message Table.
     */
    private final WideStatusCodeField wideStatusCode = new WideStatusCodeField();

    /**
     * Partition ID, referring to Section 3.6.
     */
    private final PartIdField partId = new PartIdField();

    /**
     * End-of-file symbol.
     */
    private final IsEofField isEof = new IsEofField();

    /**
     * Total length of file sent.
     */
    private final FileSizeField fileSize = new FileSizeField();

    /**
     * Data, containing all messages between request_start_seq plus one and end_out_bound_num.
     */
    private final SizedField dataUint8HdrMsgLength = new SizedField("DataUint8HdrMsgLength", false);

    /**
     * Tmp Expanded Message Header, which assigns different functionalities to a MessageType by defining additional subcategories for it
     */
    private final SubHdr subHdr = new SubHdr();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(subHdr.fields(), List.<Field>of(wideStatusCode), List.<Field>of(partId), List.<Field>of(isEof), List.<Field>of(fileSize), List.<Field>of(dataUint8HdrMsgLength)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Status code, referring to the Error Message Table.
     *
     * @return the WideStatusCode field
     */
    public WideStatusCodeField wideStatusCode() {
        return wideStatusCode;
    }

    /**
     * Partition ID, referring to Section 3.6.
     *
     * @return the PartId field
     */
    public PartIdField partId() {
        return partId;
    }

    /**
     * End-of-file symbol.
     *
     * @return the IsEof field
     */
    public IsEofField isEof() {
        return isEof;
    }

    /**
     * Total length of file sent.
     *
     * @return the FileSize field
     */
    public FileSizeField fileSize() {
        return fileSize;
    }

    /**
     * Data, containing all messages between request_start_seq plus one and end_out_bound_num.
     *
     * @return the DataUint8HdrMsgLength field
     */
    public SizedField dataUint8HdrMsgLength() {
        return dataUint8HdrMsgLength;
    }

    /**
     * Tmp Expanded Message Header, which assigns different functionalities to a MessageType by defining additional subcategories for it
     *
     * @return the SubHdr record
     */
    public SubHdr subHdr() {
        return subHdr;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + dataUint8HdrMsgLength.byteLength();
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
        if (!subHdr.parseFrom(data, cursor, end - 8)) {
            return false;
        }
        cursor += subHdr.byteLength();
        if (!wideStatusCode.parse(data, cursor)) {
            return false;
        }
        cursor += WideStatusCodeField.BYTE_LENGTH;
        if (!partId.parse(data, cursor)) {
            return false;
        }
        cursor += PartIdField.BYTE_LENGTH;
        if (!isEof.parse(data, cursor)) {
            return false;
        }
        cursor += IsEofField.BYTE_LENGTH;
        if (!fileSize.parse(data, cursor)) {
            return false;
        }
        cursor += FileSizeField.BYTE_LENGTH;
        if (!dataUint8HdrMsgLength.parse(data, cursor, (long) (end) - cursor, end)) {
            return false;
        }
        cursor += dataUint8HdrMsgLength.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = subHdr.encode(data, cursor);
        cursor = wideStatusCode.encode(data, cursor);
        cursor = partId.encode(data, cursor);
        cursor = isEof.encode(data, cursor);
        cursor = fileSize.encode(data, cursor);
        cursor = dataUint8HdrMsgLength.encode(data, cursor);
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
        subHdr.clear();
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
            case "WideStatusCode" -> Optional.of(wideStatusCode);
            case "PartId" -> Optional.of(partId);
            case "IsEof" -> Optional.of(isEof);
            case "FileSize" -> Optional.of(fileSize);
            case "DataUint8HdrMsgLength" -> Optional.of(dataUint8HdrMsgLength);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SendFlexGroupReportResendMessage message)) {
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
        if (!(other instanceof SendFlexGroupReportResendMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
