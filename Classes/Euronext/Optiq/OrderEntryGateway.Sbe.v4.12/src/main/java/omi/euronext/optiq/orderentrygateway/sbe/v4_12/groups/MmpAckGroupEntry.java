package omi.euronext.optiq.orderentrygateway.sbe.v4_12.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v4_12.fields.BreachActionField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_12.fields.BreachStatusField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_12.fields.CurrentMmpPositionField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_12.fields.ProtectionThresholdField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_12.fields.ProtectionTypeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_12.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v4_12.types.GroupEntry;
import omi.euronext.optiq.orderentrygateway.sbe.v4_12.types.PrintOptions;

/**
 * One entry of the MmpAckGroup repeating group.
 *
 * <p>MMPSection2</p>
 */
public final class MmpAckGroupEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * The width of this entry's fixed part, which its block length states on the wire.
     */
    public static final int ROOT_BYTE_LENGTH = 19;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MmpAckGroup";

    /**
     * protectionType
     */
    private final ProtectionTypeOptionalField protectionTypeOptional = new ProtectionTypeOptionalField();

    /**
     * protectionThreshold
     */
    private final ProtectionThresholdField protectionThreshold = new ProtectionThresholdField();

    /**
     * breachAction
     */
    private final BreachActionField breachAction = new BreachActionField();

    /**
     * currentMMPPosition
     */
    private final CurrentMmpPositionField currentMmpPosition = new CurrentMmpPositionField();

    /**
     * breachStatus
     */
    private final BreachStatusField breachStatus = new BreachStatusField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(protectionTypeOptional, protectionThreshold, breachAction, currentMmpPosition, breachStatus);

    private byte[] buffer;

    private boolean decoded;

    /**
     * protectionType
     *
     * @return the ProtectionTypeOptional field
     */
    public ProtectionTypeOptionalField protectionTypeOptional() {
        return protectionTypeOptional;
    }

    /**
     * protectionThreshold
     *
     * @return the ProtectionThreshold field
     */
    public ProtectionThresholdField protectionThreshold() {
        return protectionThreshold;
    }

    /**
     * breachAction
     *
     * @return the BreachAction field
     */
    public BreachActionField breachAction() {
        return breachAction;
    }

    /**
     * currentMMPPosition
     *
     * @return the CurrentMmpPosition field
     */
    public CurrentMmpPositionField currentMmpPosition() {
        return currentMmpPosition;
    }

    /**
     * breachStatus
     *
     * @return the BreachStatus field
     */
    public BreachStatusField breachStatus() {
        return breachStatus;
    }

    private int wireBlock = ROOT_BYTE_LENGTH;

    private byte[] blockTrailer = new byte[0];

    /**
     * Sets the width the wire gives this entry's fixed part, as the list holding it states.
     *
     * @param wireBlock the width in bytes
     */
    public void wireBlock(int wireBlock) {
        this.wireBlock = wireBlock;
    }

    /**
     * Returns the bytes of this entry's known fields that lie wholly inside its block.
     *
     * @return the width in bytes; a field past it is absent
     */
    public int knownBytes() {
        if (wireBlock >= 19) {
            return 19;
        }
        if (wireBlock >= 18) {
            return 18;
        }
        if (wireBlock >= 10) {
            return 10;
        }
        if (wireBlock >= 9) {
            return 9;
        }
        if (wireBlock >= 1) {
            return 1;
        }
        return 0;
    }

    /**
     * Returns what this entry's block held past the fields this class knows.
     *
     * @return a copy of those bytes, empty when the block held no more
     */
    public byte[] blockTrailer() {
        return blockTrailer.clone();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        return parseBlock(data, offset, end, ROOT_BYTE_LENGTH);
    }

    /**
     * Decodes this entry given the width the wire states for its fixed part.
     *
     * @param data   the buffer to decode from
     * @param offset the index of this entry's first byte
     * @param end    the index just past the last byte this entry may read
     * @param block  the width of the fixed part
     * @return true when every field inside the block, and what follows it, decoded
     */
    public boolean parseBlock(byte[] data, int offset, int end, int block) {
        clear();
        this.wireBlock = block;
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock) {
            return false;
        }

        int cursor = offset;
        int known = knownBytes();
        if (known >= 1) {
            if (!protectionTypeOptional.parse(data, cursor)) {
                return false;
            }
            cursor += ProtectionTypeOptionalField.BYTE_LENGTH;
        }
        if (known >= 9) {
            if (!protectionThreshold.parse(data, cursor)) {
                return false;
            }
            cursor += ProtectionThresholdField.BYTE_LENGTH;
        }
        if (known >= 10) {
            if (!breachAction.parse(data, cursor)) {
                return false;
            }
            cursor += BreachActionField.BYTE_LENGTH;
        }
        if (known >= 18) {
            if (!currentMmpPosition.parse(data, cursor)) {
                return false;
            }
            cursor += CurrentMmpPositionField.BYTE_LENGTH;
        }
        if (known >= 19) {
            if (!breachStatus.parse(data, cursor)) {
                return false;
            }
            cursor += BreachStatusField.BYTE_LENGTH;
        }
        if (wireBlock > known) {
            this.blockTrailer = Arrays.copyOfRange(data, offset + known, offset + wireBlock);
        }
        cursor = offset + wireBlock;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        int known = knownBytes();
        if (known >= 1) {
            cursor = protectionTypeOptional.encode(data, cursor);
        }
        if (known >= 9) {
            cursor = protectionThreshold.encode(data, cursor);
        }
        if (known >= 10) {
            cursor = breachAction.encode(data, cursor);
        }
        if (known >= 18) {
            cursor = currentMmpPosition.encode(data, cursor);
        }
        if (known >= 19) {
            cursor = breachStatus.encode(data, cursor);
        }
        int kept = Math.min(blockTrailer.length, wireBlock - known);
        System.arraycopy(blockTrailer, 0, data, offset + known, kept);
        Arrays.fill(data, offset + known + kept, offset + wireBlock, (byte) 0);
        cursor = offset + wireBlock;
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
        this.blockTrailer = new byte[0];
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
            if ((!decoded || field.hasValue()) && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if ((!decoded || field.hasValue()) && !field.isValid()) {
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
            case "ProtectionTypeOptional" -> Optional.of(protectionTypeOptional);
            case "ProtectionThreshold" -> Optional.of(protectionThreshold);
            case "BreachAction" -> Optional.of(breachAction);
            case "CurrentMmpPosition" -> Optional.of(currentMmpPosition);
            case "BreachStatus" -> Optional.of(breachStatus);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MmpAckGroupEntry message)) {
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
        if (!(other instanceof MmpAckGroupEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
