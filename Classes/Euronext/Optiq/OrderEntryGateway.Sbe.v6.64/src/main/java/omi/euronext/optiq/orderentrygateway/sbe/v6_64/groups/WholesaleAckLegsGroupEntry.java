package omi.euronext.optiq.orderentrygateway.sbe.v6_64.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v6_64.fields.LegBidOrderIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_64.fields.LegErrorCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_64.fields.LegOfferOrderIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_64.fields.LegSideOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_64.fields.LegSymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_64.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v6_64.types.GroupEntry;
import omi.euronext.optiq.orderentrygateway.sbe.v6_64.types.PrintOptions;

/**
 * One entry of the WholesaleAckLegsGroup repeating group.
 *
 * <p>WholesaleAckLegsRep</p>
 */
public final class WholesaleAckLegsGroupEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * The width of this entry's fixed part, which its block length states on the wire.
     */
    public static final int ROOT_BYTE_LENGTH = 23;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "WholesaleAckLegsGroup";

    /**
     * legSymbolIndex
     */
    private final LegSymbolIndexField legSymbolIndex = new LegSymbolIndexField();

    /**
     * legBidOrderID
     */
    private final LegBidOrderIdField legBidOrderId = new LegBidOrderIdField();

    /**
     * legOfferOrderID
     */
    private final LegOfferOrderIdField legOfferOrderId = new LegOfferOrderIdField();

    /**
     * legSide
     */
    private final LegSideOptionalField legSideOptional = new LegSideOptionalField();

    /**
     * legErrorCode
     */
    private final LegErrorCodeField legErrorCode = new LegErrorCodeField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(legSymbolIndex, legBidOrderId, legOfferOrderId, legSideOptional, legErrorCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * legSymbolIndex
     *
     * @return the LegSymbolIndex field
     */
    public LegSymbolIndexField legSymbolIndex() {
        return legSymbolIndex;
    }

    /**
     * legBidOrderID
     *
     * @return the LegBidOrderId field
     */
    public LegBidOrderIdField legBidOrderId() {
        return legBidOrderId;
    }

    /**
     * legOfferOrderID
     *
     * @return the LegOfferOrderId field
     */
    public LegOfferOrderIdField legOfferOrderId() {
        return legOfferOrderId;
    }

    /**
     * legSide
     *
     * @return the LegSideOptional field
     */
    public LegSideOptionalField legSideOptional() {
        return legSideOptional;
    }

    /**
     * legErrorCode
     *
     * @return the LegErrorCode field
     */
    public LegErrorCodeField legErrorCode() {
        return legErrorCode;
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
        if (wireBlock >= 23) {
            return 23;
        }
        if (wireBlock >= 21) {
            return 21;
        }
        if (wireBlock >= 20) {
            return 20;
        }
        if (wireBlock >= 12) {
            return 12;
        }
        if (wireBlock >= 4) {
            return 4;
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
        if (known >= 4) {
            if (!legSymbolIndex.parse(data, cursor)) {
                return false;
            }
            cursor += LegSymbolIndexField.BYTE_LENGTH;
        }
        if (known >= 12) {
            if (!legBidOrderId.parse(data, cursor)) {
                return false;
            }
            cursor += LegBidOrderIdField.BYTE_LENGTH;
        }
        if (known >= 20) {
            if (!legOfferOrderId.parse(data, cursor)) {
                return false;
            }
            cursor += LegOfferOrderIdField.BYTE_LENGTH;
        }
        if (known >= 21) {
            if (!legSideOptional.parse(data, cursor)) {
                return false;
            }
            cursor += LegSideOptionalField.BYTE_LENGTH;
        }
        if (known >= 23) {
            if (!legErrorCode.parse(data, cursor)) {
                return false;
            }
            cursor += LegErrorCodeField.BYTE_LENGTH;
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
        if (known >= 4) {
            cursor = legSymbolIndex.encode(data, cursor);
        }
        if (known >= 12) {
            cursor = legBidOrderId.encode(data, cursor);
        }
        if (known >= 20) {
            cursor = legOfferOrderId.encode(data, cursor);
        }
        if (known >= 21) {
            cursor = legSideOptional.encode(data, cursor);
        }
        if (known >= 23) {
            cursor = legErrorCode.encode(data, cursor);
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
            case "LegSymbolIndex" -> Optional.of(legSymbolIndex);
            case "LegBidOrderId" -> Optional.of(legBidOrderId);
            case "LegOfferOrderId" -> Optional.of(legOfferOrderId);
            case "LegSideOptional" -> Optional.of(legSideOptional);
            case "LegErrorCode" -> Optional.of(legErrorCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof WholesaleAckLegsGroupEntry message)) {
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
        if (!(other instanceof WholesaleAckLegsGroupEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
