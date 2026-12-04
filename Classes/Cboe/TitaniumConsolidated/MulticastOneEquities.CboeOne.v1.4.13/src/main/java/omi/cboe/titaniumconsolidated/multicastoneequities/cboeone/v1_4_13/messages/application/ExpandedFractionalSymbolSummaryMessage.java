package omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.CboeCumulativeExecutedVolumeField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.ConsolidatedBestAskPriceField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.ConsolidatedBestAskQuantityField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.ConsolidatedBestBidPriceField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.ConsolidatedBestBidQuantityField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.LastUpdateTimestampField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.NationalCumulativeVolumeField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.ReservedField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.fields.SymbolLongField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Field;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Message;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.PrintOptions;

/**
 * Represents the ExpandedFractionalSymbolSummaryMessage message from the MulticastOneEquities protocol.
 *
 * <p>The Expanded Fractional Symbol Summary message delivers the Cboe consolidated best bid/offer and total executed volume across all applicable Cboe One Canada books. Used when the symbol exceeds eight characters.</p>
 */
public final class ExpandedFractionalSymbolSummaryMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Expanded Fractional Symbol Summary Message";

    /**
     * Timestamp of the last matching engine message that updated the quote information for this symbol in the Cboe One server's cache. Encoded as the number of nanoseconds since midnight.
     */
    private final LastUpdateTimestampField lastUpdateTimestamp = new LastUpdateTimestampField();

    /**
     * Symbol right padded with spaces.
     */
    private final SymbolLongField symbolLong = new SymbolLongField();

    /**
     * Cumulative number of shares traded today across all applicable Cboe books.
     */
    private final CboeCumulativeExecutedVolumeField cboeCumulativeExecutedVolume = new CboeCumulativeExecutedVolumeField();

    /**
     * Titanium Equities best bid price.
     */
    private final ConsolidatedBestBidPriceField consolidatedBestBidPrice = new ConsolidatedBestBidPriceField();

    /**
     * Titanium Equities number of buy-side shares available for this symbol.
     */
    private final ConsolidatedBestBidQuantityField consolidatedBestBidQuantity = new ConsolidatedBestBidQuantityField();

    /**
     * Titanium Equities best ask price.
     */
    private final ConsolidatedBestAskPriceField consolidatedBestAskPrice = new ConsolidatedBestAskPriceField();

    /**
     * Titanium Equities number of sell-side shares available for this symbol.
     */
    private final ConsolidatedBestAskQuantityField consolidatedBestAskQuantity = new ConsolidatedBestAskQuantityField();

    /**
     * In the US, cumulative number of shares traded today as reported to the CTA and UTP SIPs.
     */
    private final NationalCumulativeVolumeField nationalCumulativeVolume = new NationalCumulativeVolumeField();

    /**
     * Reserved.
     */
    private final ReservedField reserved = new ReservedField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(lastUpdateTimestamp, symbolLong, cboeCumulativeExecutedVolume, consolidatedBestBidPrice, consolidatedBestBidQuantity, consolidatedBestAskPrice, consolidatedBestAskQuantity, nationalCumulativeVolume, reserved);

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
     * Cumulative number of shares traded today across all applicable Cboe books.
     *
     * @return the CboeCumulativeExecutedVolume field
     */
    public CboeCumulativeExecutedVolumeField cboeCumulativeExecutedVolume() {
        return cboeCumulativeExecutedVolume;
    }

    /**
     * Titanium Equities best bid price.
     *
     * @return the ConsolidatedBestBidPrice field
     */
    public ConsolidatedBestBidPriceField consolidatedBestBidPrice() {
        return consolidatedBestBidPrice;
    }

    /**
     * Titanium Equities number of buy-side shares available for this symbol.
     *
     * @return the ConsolidatedBestBidQuantity field
     */
    public ConsolidatedBestBidQuantityField consolidatedBestBidQuantity() {
        return consolidatedBestBidQuantity;
    }

    /**
     * Titanium Equities best ask price.
     *
     * @return the ConsolidatedBestAskPrice field
     */
    public ConsolidatedBestAskPriceField consolidatedBestAskPrice() {
        return consolidatedBestAskPrice;
    }

    /**
     * Titanium Equities number of sell-side shares available for this symbol.
     *
     * @return the ConsolidatedBestAskQuantity field
     */
    public ConsolidatedBestAskQuantityField consolidatedBestAskQuantity() {
        return consolidatedBestAskQuantity;
    }

    /**
     * In the US, cumulative number of shares traded today as reported to the CTA and UTP SIPs.
     *
     * @return the NationalCumulativeVolume field
     */
    public NationalCumulativeVolumeField nationalCumulativeVolume() {
        return nationalCumulativeVolume;
    }

    /**
     * Reserved.
     *
     * @return the Reserved field
     */
    public ReservedField reserved() {
        return reserved;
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
        if (!cboeCumulativeExecutedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += CboeCumulativeExecutedVolumeField.BYTE_LENGTH;
        if (!consolidatedBestBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedBestBidPriceField.BYTE_LENGTH;
        if (!consolidatedBestBidQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedBestBidQuantityField.BYTE_LENGTH;
        if (!consolidatedBestAskPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedBestAskPriceField.BYTE_LENGTH;
        if (!consolidatedBestAskQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedBestAskQuantityField.BYTE_LENGTH;
        if (!nationalCumulativeVolume.parse(data, cursor)) {
            return false;
        }
        cursor += NationalCumulativeVolumeField.BYTE_LENGTH;
        return reserved.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = lastUpdateTimestamp.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = cboeCumulativeExecutedVolume.encode(data, cursor);
        cursor = consolidatedBestBidPrice.encode(data, cursor);
        cursor = consolidatedBestBidQuantity.encode(data, cursor);
        cursor = consolidatedBestAskPrice.encode(data, cursor);
        cursor = consolidatedBestAskQuantity.encode(data, cursor);
        cursor = nationalCumulativeVolume.encode(data, cursor);
        cursor = reserved.encode(data, cursor);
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
            case "CboeCumulativeExecutedVolume" -> Optional.of(cboeCumulativeExecutedVolume);
            case "ConsolidatedBestBidPrice" -> Optional.of(consolidatedBestBidPrice);
            case "ConsolidatedBestBidQuantity" -> Optional.of(consolidatedBestBidQuantity);
            case "ConsolidatedBestAskPrice" -> Optional.of(consolidatedBestAskPrice);
            case "ConsolidatedBestAskQuantity" -> Optional.of(consolidatedBestAskQuantity);
            case "NationalCumulativeVolume" -> Optional.of(nationalCumulativeVolume);
            case "Reserved" -> Optional.of(reserved);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExpandedFractionalSymbolSummaryMessage message)) {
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
        if (!(other instanceof ExpandedFractionalSymbolSummaryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
