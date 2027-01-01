package omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.fields.DarkOnExpiryField;
import omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.fields.PriceImprovementField;
import omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.fields.RoutingDestinationField;
import omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.fields.RoutingModifierField;
import omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.Field;
import omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.GroupEntry;
import omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.PrintOptions;

/**
 * The RoutingInst record a message holds.
 *
 * <p>Routing instruction, read by character position</p>
 */
public final class RoutingInst implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "RoutingInst";

    /**
     * 1st character: the target destination
     */
    private final RoutingDestinationField routingDestination = new RoutingDestinationField();

    /**
     * 2nd character: the book or sweep
     */
    private final RoutingModifierField routingModifier = new RoutingModifierField();

    /**
     * 3rd character: price improvement for Cboe Periodic Auction Book (BP, BL and BM) limit orders only
     */
    private final PriceImprovementField priceImprovement = new PriceImprovementField();

    /**
     * 4th character: dark-on-expiry for Periodic Auction Book and Dark Periodic Sweep orders
     */
    private final DarkOnExpiryField darkOnExpiry = new DarkOnExpiryField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(routingDestination, routingModifier, priceImprovement, darkOnExpiry);

    private byte[] buffer;

    private boolean decoded;

    /**
     * 1st character: the target destination
     *
     * @return the RoutingDestination field
     */
    public RoutingDestinationField routingDestination() {
        return routingDestination;
    }

    /**
     * 2nd character: the book or sweep
     *
     * @return the RoutingModifier field
     */
    public RoutingModifierField routingModifier() {
        return routingModifier;
    }

    /**
     * 3rd character: price improvement for Cboe Periodic Auction Book (BP, BL and BM) limit orders only
     *
     * @return the PriceImprovement field
     */
    public PriceImprovementField priceImprovement() {
        return priceImprovement;
    }

    /**
     * 4th character: dark-on-expiry for Periodic Auction Book and Dark Periodic Sweep orders
     *
     * @return the DarkOnExpiry field
     */
    public DarkOnExpiryField darkOnExpiry() {
        return darkOnExpiry;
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!routingDestination.parse(data, cursor)) {
            return false;
        }
        cursor += RoutingDestinationField.BYTE_LENGTH;
        if (!routingModifier.parse(data, cursor)) {
            return false;
        }
        cursor += RoutingModifierField.BYTE_LENGTH;
        if (!priceImprovement.parse(data, cursor)) {
            return false;
        }
        cursor += PriceImprovementField.BYTE_LENGTH;
        return darkOnExpiry.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = routingDestination.encode(data, cursor);
        cursor = routingModifier.encode(data, cursor);
        cursor = priceImprovement.encode(data, cursor);
        cursor = darkOnExpiry.encode(data, cursor);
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
            case "RoutingDestination" -> Optional.of(routingDestination);
            case "RoutingModifier" -> Optional.of(routingModifier);
            case "PriceImprovement" -> Optional.of(priceImprovement);
            case "DarkOnExpiry" -> Optional.of(darkOnExpiry);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof RoutingInst message)) {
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
        if (!(other instanceof RoutingInst message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
