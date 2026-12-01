package omi.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.ice.icefutures.mdf.impact.v1_1_51.fields.FragmentLengthField;
import omi.ice.icefutures.mdf.impact.v1_1_51.fields.FragmentOffsetField;
import omi.ice.icefutures.mdf.impact.v1_1_51.fields.TotalLengthField;
import omi.ice.icefutures.mdf.impact.v1_1_51.types.Field;
import omi.ice.icefutures.mdf.impact.v1_1_51.types.Message;
import omi.ice.icefutures.mdf.impact.v1_1_51.types.PrintOptions;
import omi.ice.icefutures.mdf.impact.v1_1_51.types.SizedField;

/**
 * Represents the FragmentWrapperMessage message from the Mdf protocol.
 *
 * <p>When multicast messages become too large to fit within a single packet, their serialized content will be split into byte fragments and sent within this Fragment Wrapper Message</p>
 */
public final class FragmentWrapperMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'Z';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 6;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Fragment Wrapper Message";

    /**
     * The total length of the fragmented message.
     */
    private final TotalLengthField totalLength = new TotalLengthField();

    /**
     * The index of the byte where this fragment starts within the total length of the fragmented message.
     */
    private final FragmentOffsetField fragmentOffset = new FragmentOffsetField();

    /**
     * The number of bytes in this fragment
     */
    private final FragmentLengthField fragmentLength = new FragmentLengthField();

    /**
     * The serialized bytes of the fragmented message
     */
    private final SizedField fragmentBytes = new SizedField("FragmentBytes", false);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(totalLength, fragmentOffset, fragmentLength, fragmentBytes);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The total length of the fragmented message.
     *
     * @return the TotalLength field
     */
    public TotalLengthField totalLength() {
        return totalLength;
    }

    /**
     * The index of the byte where this fragment starts within the total length of the fragmented message.
     *
     * @return the FragmentOffset field
     */
    public FragmentOffsetField fragmentOffset() {
        return fragmentOffset;
    }

    /**
     * The number of bytes in this fragment
     *
     * @return the FragmentLength field
     */
    public FragmentLengthField fragmentLength() {
        return fragmentLength;
    }

    /**
     * The serialized bytes of the fragmented message
     *
     * @return the FragmentBytes field
     */
    public SizedField fragmentBytes() {
        return fragmentBytes;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + fragmentBytes.byteLength();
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
        if (!totalLength.parse(data, cursor)) {
            return false;
        }
        cursor += TotalLengthField.BYTE_LENGTH;
        if (!fragmentOffset.parse(data, cursor)) {
            return false;
        }
        cursor += FragmentOffsetField.BYTE_LENGTH;
        if (!fragmentLength.parse(data, cursor)) {
            return false;
        }
        cursor += FragmentLengthField.BYTE_LENGTH;
        if (!fragmentBytes.parse(data, cursor, fragmentLength.value(), end)) {
            return false;
        }
        cursor += fragmentBytes.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (fragmentBytes.byteLength() > 32767) {
            throw new IllegalStateException("fragmentBytes holds " + fragmentBytes.byteLength() + " bytes, more than its length field can state");
        }
        fragmentLength.value((short) (fragmentBytes.byteLength()));
        int cursor = offset;
        cursor = totalLength.encode(data, cursor);
        cursor = fragmentOffset.encode(data, cursor);
        cursor = fragmentLength.encode(data, cursor);
        cursor = fragmentBytes.encode(data, cursor);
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
            if (field != fragmentLength && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != fragmentLength && !field.isValid()) {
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
            case "TotalLength" -> Optional.of(totalLength);
            case "FragmentOffset" -> Optional.of(fragmentOffset);
            case "FragmentLength" -> Optional.of(fragmentLength);
            case "FragmentBytes" -> Optional.of(fragmentBytes);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FragmentWrapperMessage message)) {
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
        if (!(other instanceof FragmentWrapperMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
