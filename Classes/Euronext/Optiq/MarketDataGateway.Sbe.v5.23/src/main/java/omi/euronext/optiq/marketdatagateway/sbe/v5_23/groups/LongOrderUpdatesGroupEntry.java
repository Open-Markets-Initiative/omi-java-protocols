package omi.euronext.optiq.marketdatagateway.sbe.v5_23.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.AccountTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.ActionTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.FirmIdField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.OrderPriorityField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.OrderPxField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.OrderQuantityField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.OrderSideField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.OrderTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.PegOffsetField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.PreviousPriorityField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.fields.SymbolIndexField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.types.Field;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.types.GroupEntry;
import omi.euronext.optiq.marketdatagateway.sbe.v5_23.types.PrintOptions;

/**
 * One entry of the LongOrderUpdatesGroup repeating group.
 *
 * <p>Orders</p>
 */
public final class LongOrderUpdatesGroupEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 49;

    /**
     * The width of this entry's fixed part, which its block length states on the wire.
     */
    public static final int ROOT_BYTE_LENGTH = 49;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "LongOrderUpdatesGroup";

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * actionType
     */
    private final ActionTypeField actionType = new ActionTypeField();

    /**
     * orderPriority
     */
    private final OrderPriorityField orderPriority = new OrderPriorityField();

    /**
     * previousPriority
     */
    private final PreviousPriorityField previousPriority = new PreviousPriorityField();

    /**
     * orderType
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * orderPx
     */
    private final OrderPxField orderPx = new OrderPxField();

    /**
     * orderSide
     */
    private final OrderSideField orderSide = new OrderSideField();

    /**
     * orderQuantity
     */
    private final OrderQuantityField orderQuantity = new OrderQuantityField();

    /**
     * pegOffset
     */
    private final PegOffsetField pegOffset = new PegOffsetField();

    /**
     * firmID
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * accountType
     */
    private final AccountTypeField accountType = new AccountTypeField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, actionType, orderPriority, previousPriority, orderType, orderPx, orderSide, orderQuantity, pegOffset, firmId, accountType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * actionType
     *
     * @return the ActionType field
     */
    public ActionTypeField actionType() {
        return actionType;
    }

    /**
     * orderPriority
     *
     * @return the OrderPriority field
     */
    public OrderPriorityField orderPriority() {
        return orderPriority;
    }

    /**
     * previousPriority
     *
     * @return the PreviousPriority field
     */
    public PreviousPriorityField previousPriority() {
        return previousPriority;
    }

    /**
     * orderType
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * orderPx
     *
     * @return the OrderPx field
     */
    public OrderPxField orderPx() {
        return orderPx;
    }

    /**
     * orderSide
     *
     * @return the OrderSide field
     */
    public OrderSideField orderSide() {
        return orderSide;
    }

    /**
     * orderQuantity
     *
     * @return the OrderQuantity field
     */
    public OrderQuantityField orderQuantity() {
        return orderQuantity;
    }

    /**
     * pegOffset
     *
     * @return the PegOffset field
     */
    public PegOffsetField pegOffset() {
        return pegOffset;
    }

    /**
     * firmID
     *
     * @return the FirmId field
     */
    public FirmIdField firmId() {
        return firmId;
    }

    /**
     * accountType
     *
     * @return the AccountType field
     */
    public AccountTypeField accountType() {
        return accountType;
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
        if (wireBlock >= 49) {
            return 49;
        }
        if (wireBlock >= 48) {
            return 48;
        }
        if (wireBlock >= 40) {
            return 40;
        }
        if (wireBlock >= 39) {
            return 39;
        }
        if (wireBlock >= 31) {
            return 31;
        }
        if (wireBlock >= 30) {
            return 30;
        }
        if (wireBlock >= 22) {
            return 22;
        }
        if (wireBlock >= 21) {
            return 21;
        }
        if (wireBlock >= 13) {
            return 13;
        }
        if (wireBlock >= 5) {
            return 5;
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
            if (!symbolIndex.parse(data, cursor)) {
                return false;
            }
            cursor += SymbolIndexField.BYTE_LENGTH;
        }
        if (known >= 5) {
            if (!actionType.parse(data, cursor)) {
                return false;
            }
            cursor += ActionTypeField.BYTE_LENGTH;
        }
        if (known >= 13) {
            if (!orderPriority.parse(data, cursor)) {
                return false;
            }
            cursor += OrderPriorityField.BYTE_LENGTH;
        }
        if (known >= 21) {
            if (!previousPriority.parse(data, cursor)) {
                return false;
            }
            cursor += PreviousPriorityField.BYTE_LENGTH;
        }
        if (known >= 22) {
            if (!orderType.parse(data, cursor)) {
                return false;
            }
            cursor += OrderTypeField.BYTE_LENGTH;
        }
        if (known >= 30) {
            if (!orderPx.parse(data, cursor)) {
                return false;
            }
            cursor += OrderPxField.BYTE_LENGTH;
        }
        if (known >= 31) {
            if (!orderSide.parse(data, cursor)) {
                return false;
            }
            cursor += OrderSideField.BYTE_LENGTH;
        }
        if (known >= 39) {
            if (!orderQuantity.parse(data, cursor)) {
                return false;
            }
            cursor += OrderQuantityField.BYTE_LENGTH;
        }
        if (known >= 40) {
            if (!pegOffset.parse(data, cursor)) {
                return false;
            }
            cursor += PegOffsetField.BYTE_LENGTH;
        }
        if (known >= 48) {
            if (!firmId.parse(data, cursor)) {
                return false;
            }
            cursor += FirmIdField.BYTE_LENGTH;
        }
        if (known >= 49) {
            if (!accountType.parse(data, cursor)) {
                return false;
            }
            cursor += AccountTypeField.BYTE_LENGTH;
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
            cursor = symbolIndex.encode(data, cursor);
        }
        if (known >= 5) {
            cursor = actionType.encode(data, cursor);
        }
        if (known >= 13) {
            cursor = orderPriority.encode(data, cursor);
        }
        if (known >= 21) {
            cursor = previousPriority.encode(data, cursor);
        }
        if (known >= 22) {
            cursor = orderType.encode(data, cursor);
        }
        if (known >= 30) {
            cursor = orderPx.encode(data, cursor);
        }
        if (known >= 31) {
            cursor = orderSide.encode(data, cursor);
        }
        if (known >= 39) {
            cursor = orderQuantity.encode(data, cursor);
        }
        if (known >= 40) {
            cursor = pegOffset.encode(data, cursor);
        }
        if (known >= 48) {
            cursor = firmId.encode(data, cursor);
        }
        if (known >= 49) {
            cursor = accountType.encode(data, cursor);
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "ActionType" -> Optional.of(actionType);
            case "OrderPriority" -> Optional.of(orderPriority);
            case "PreviousPriority" -> Optional.of(previousPriority);
            case "OrderType" -> Optional.of(orderType);
            case "OrderPx" -> Optional.of(orderPx);
            case "OrderSide" -> Optional.of(orderSide);
            case "OrderQuantity" -> Optional.of(orderQuantity);
            case "PegOffset" -> Optional.of(pegOffset);
            case "FirmId" -> Optional.of(firmId);
            case "AccountType" -> Optional.of(accountType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof LongOrderUpdatesGroupEntry message)) {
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
        if (!(other instanceof LongOrderUpdatesGroupEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
