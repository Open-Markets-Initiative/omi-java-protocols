package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.AskOrderCountsField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.AskPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.AskVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BidOrderCountsField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BidPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BidVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.GroupEntry;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.PrintOptions;

/**
 * One entry of the FiveLevels repeating group.
 *
 * <p>One of the book's best 5 levels: price, volume and order count of each side (empty level: volume 0)</p>
 */
public final class FiveLevelsEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "FiveLevels";

    /**
     * The best ask.
     */
    private final AskPriceField askPrice = new AskPriceField();

    /**
     * The best bid.
     */
    private final BidPriceField bidPrice = new BidPriceField();

    /**
     * The best ask volume.
     */
    private final AskVolumeField askVolume = new AskVolumeField();

    /**
     * The best bid volume.
     */
    private final BidVolumeField bidVolume = new BidVolumeField();

    /**
     * Ask Level 1_Order Counts.
     */
    private final AskOrderCountsField askOrderCounts = new AskOrderCountsField();

    /**
     * Bid Level 1_Order Counts.
     */
    private final BidOrderCountsField bidOrderCounts = new BidOrderCountsField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(askPrice, bidPrice, askVolume, bidVolume, askOrderCounts, bidOrderCounts);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The best ask.
     *
     * @return the AskPrice field
     */
    public AskPriceField askPrice() {
        return askPrice;
    }

    /**
     * The best bid.
     *
     * @return the BidPrice field
     */
    public BidPriceField bidPrice() {
        return bidPrice;
    }

    /**
     * The best ask volume.
     *
     * @return the AskVolume field
     */
    public AskVolumeField askVolume() {
        return askVolume;
    }

    /**
     * The best bid volume.
     *
     * @return the BidVolume field
     */
    public BidVolumeField bidVolume() {
        return bidVolume;
    }

    /**
     * Ask Level 1_Order Counts.
     *
     * @return the AskOrderCounts field
     */
    public AskOrderCountsField askOrderCounts() {
        return askOrderCounts;
    }

    /**
     * Bid Level 1_Order Counts.
     *
     * @return the BidOrderCounts field
     */
    public BidOrderCountsField bidOrderCounts() {
        return bidOrderCounts;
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
        if (!askPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceField.BYTE_LENGTH;
        if (!bidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceField.BYTE_LENGTH;
        if (!askVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AskVolumeField.BYTE_LENGTH;
        if (!bidVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BidVolumeField.BYTE_LENGTH;
        if (!askOrderCounts.parse(data, cursor)) {
            return false;
        }
        cursor += AskOrderCountsField.BYTE_LENGTH;
        return bidOrderCounts.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = askPrice.encode(data, cursor);
        cursor = bidPrice.encode(data, cursor);
        cursor = askVolume.encode(data, cursor);
        cursor = bidVolume.encode(data, cursor);
        cursor = askOrderCounts.encode(data, cursor);
        cursor = bidOrderCounts.encode(data, cursor);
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
            case "AskPrice" -> Optional.of(askPrice);
            case "BidPrice" -> Optional.of(bidPrice);
            case "AskVolume" -> Optional.of(askVolume);
            case "BidVolume" -> Optional.of(bidVolume);
            case "AskOrderCounts" -> Optional.of(askOrderCounts);
            case "BidOrderCounts" -> Optional.of(bidOrderCounts);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof FiveLevelsEntry message)) {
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
        if (!(other instanceof FiveLevelsEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
