package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.EndOutBoundNumField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.PartIdField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.WideStatusCodeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.structs.SubHdr;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Field;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Message;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.PrintOptions;

/**
 * Represents the FinalSequentialNumberNotificationForGroupMessage message from the ClearingMember protocol.
 *
 * <p>Final Sequential Number Notification Message for Group, transmitting the group's last report sequence number to the futures commission merchant.</p>
 */
public final class FinalSequentialNumberNotificationForGroupMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u00E6';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Final Sequential Number Notification For Group Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 13, 8 };

    /**
     * Status code, referring to the Error Message Table.
     */
    private final WideStatusCodeField wideStatusCode = new WideStatusCodeField();

    /**
     * Partition ID, referring to Section 3.6.
     */
    private final PartIdField partId = new PartIdField();

    /**
     * The last end message No, the number of the last valid response message Taifex sent the futures commission merchant.
     */
    private final EndOutBoundNumField endOutBoundNum = new EndOutBoundNumField();

    /**
     * Tmp Expanded Message Header, which assigns different functionalities to a MessageType by defining additional subcategories for it
     */
    private final SubHdr subHdr = new SubHdr();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(subHdr.fields(), List.<Field>of(wideStatusCode), List.<Field>of(partId), List.<Field>of(endOutBoundNum)).flatMap(List::stream).toList();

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
     * The last end message No, the number of the last valid response message Taifex sent the futures commission merchant.
     *
     * @return the EndOutBoundNum field
     */
    public EndOutBoundNumField endOutBoundNum() {
        return endOutBoundNum;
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
        if (!subHdr.parseFrom(data, cursor, end - 15)) {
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
        if (!endOutBoundNum.parse(data, cursor)) {
            return false;
        }
        cursor += EndOutBoundNumField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = subHdr.encode(data, cursor);
        cursor = wideStatusCode.encode(data, cursor);
        cursor = partId.encode(data, cursor);
        cursor = endOutBoundNum.encode(data, cursor);
        if (buffer != null && buffer.length >= 21) {
            System.arraycopy(buffer, 13, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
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
            case "EndOutBoundNum" -> Optional.of(endOutBoundNum);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FinalSequentialNumberNotificationForGroupMessage message)) {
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
        if (!(other instanceof FinalSequentialNumberNotificationForGroupMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
