package omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.ConsolidatedBestQuotePriceField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.ConsolidatedQuoteQuantityField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.LastUpdateTimestampField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.SideIndicatorField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.SymbolLongField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Field;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Message;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.PrintOptions;

/**
 * Represents the ExpandedBestQuoteUpdateMessage message from the MulticastOneEquities protocol.
 *
 * <p>The Expanded Best Quote Update message is used to update one side of the Cboe consolidated quote information for a symbol. Used when the symbol exceeds eight characters.</p>
 */
public final class ExpandedBestQuoteUpdateMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Expanded Best Quote Update Message";

    /**
     * Timestamp of the last matching engine message that updated the quote information for this symbol in the Cboe One server's cache. Encoded as the number of nanoseconds since midnight.
     */
    private final LastUpdateTimestampField lastUpdateTimestamp = new LastUpdateTimestampField();

    /**
     * Symbol right padded with spaces.
     */
    private final SymbolLongField symbolLong = new SymbolLongField();

    /**
     * Side of the quote update
     */
    private final SideIndicatorField sideIndicator = new SideIndicatorField();

    /**
     * Titanium Equities best price.
     */
    private final ConsolidatedBestQuotePriceField consolidatedBestQuotePrice = new ConsolidatedBestQuotePriceField();

    /**
     * Titanium Equities number of shares available for this symbol.
     */
    private final ConsolidatedQuoteQuantityField consolidatedQuoteQuantity = new ConsolidatedQuoteQuantityField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(lastUpdateTimestamp, symbolLong, sideIndicator, consolidatedBestQuotePrice, consolidatedQuoteQuantity);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Timestamp of the last matching engine message that updated the quote information for this symbol in the Cboe One server's cache. Encoded as the number of nanoseconds since midnight.
     *
     * @return the LastUpdateTimestamp field
     */
    public LastUpdateTimestampField lastUpdateTimestamp() {
        return lastUpdateTimestamp;
    }

    /**
     * Symbol right padded with spaces.
     *
     * @return the SymbolLong field
     */
    public SymbolLongField symbolLong() {
        return symbolLong;
    }

    /**
     * Side of the quote update
     *
     * @return the SideIndicator field
     */
    public SideIndicatorField sideIndicator() {
        return sideIndicator;
    }

    /**
     * Titanium Equities best price.
     *
     * @return the ConsolidatedBestQuotePrice field
     */
    public ConsolidatedBestQuotePriceField consolidatedBestQuotePrice() {
        return consolidatedBestQuotePrice;
    }

    /**
     * Titanium Equities number of shares available for this symbol.
     *
     * @return the ConsolidatedQuoteQuantity field
     */
    public ConsolidatedQuoteQuantityField consolidatedQuoteQuantity() {
        return consolidatedQuoteQuantity;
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
        if (!lastUpdateTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += LastUpdateTimestampField.BYTE_LENGTH;
        if (!symbolLong.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolLongField.BYTE_LENGTH;
        if (!sideIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += SideIndicatorField.BYTE_LENGTH;
        if (!consolidatedBestQuotePrice.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedBestQuotePriceField.BYTE_LENGTH;
        return consolidatedQuoteQuantity.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = lastUpdateTimestamp.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = sideIndicator.encode(data, cursor);
        cursor = consolidatedBestQuotePrice.encode(data, cursor);
        cursor = consolidatedQuoteQuantity.encode(data, cursor);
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
            case "LastUpdateTimestamp" -> Optional.of(lastUpdateTimestamp);
            case "SymbolLong" -> Optional.of(symbolLong);
            case "SideIndicator" -> Optional.of(sideIndicator);
            case "ConsolidatedBestQuotePrice" -> Optional.of(consolidatedBestQuotePrice);
            case "ConsolidatedQuoteQuantity" -> Optional.of(consolidatedQuoteQuantity);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExpandedBestQuoteUpdateMessage message)) {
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
        if (!(other instanceof ExpandedBestQuoteUpdateMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
