package omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.CboeCumulativeExecutedVolumeField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.FractionalTradeFlagsField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.LastPriceField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.LastQuantityField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.MarketCenterExecutionIdField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.MarketCenterField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.NationalCumulativeVolumeField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.SymbolField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.TransactionTimeField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.types.Field;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.types.Message;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.types.PrintOptions;

/**
 * Represents the FractionalTradeMessage message from the MulticastOneEquities protocol.
 *
 * <p>Fractional Trade messages are sent when an order is executed in whole or in part on a Cboe exchange.</p>
 */
public final class FractionalTradeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Fractional Trade Message";

    /**
     * The time the trade occurred on the specified Market Center. Encoded as the number of nanoseconds since midnight (effective 11/02/26, since epoch).
     */
    private final TransactionTimeField transactionTime = new TransactionTimeField();

    /**
     * Symbol right padded with spaces.
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * * = All Cboe Markets for this feed Y=BYX Z=BZX A=EDGA X=EDGX
     */
    private final MarketCenterField marketCenter = new MarketCenterField();

    /**
     * Market center specific execution identifier of this Execution. Execution ID is also referenced in the Trade Break message.
     */
    private final MarketCenterExecutionIdField marketCenterExecutionId = new MarketCenterExecutionIdField();

    /**
     * Last trade price.
     */
    private final LastPriceField lastPrice = new LastPriceField();

    /**
     * Last trade quantity.
     */
    private final LastQuantityField lastQuantity = new LastQuantityField();

    /**
     * Cumulative number of shares traded today across all applicable Cboe books.
     */
    private final CboeCumulativeExecutedVolumeField cboeCumulativeExecutedVolume = new CboeCumulativeExecutedVolumeField();

    /**
     * Cumulative number of shares traded today as reported to the CTA and UTP SIPs.
     */
    private final NationalCumulativeVolumeField nationalCumulativeVolume = new NationalCumulativeVolumeField();

    /**
     * Fractional Trade Flags
     */
    private final FractionalTradeFlagsField fractionalTradeFlags = new FractionalTradeFlagsField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactionTime, symbol, marketCenter, marketCenterExecutionId, lastPrice, lastQuantity, cboeCumulativeExecutedVolume, nationalCumulativeVolume, fractionalTradeFlags);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The time the trade occurred on the specified Market Center. Encoded as the number of nanoseconds since midnight (effective 11/02/26, since epoch).
     *
     * @return the TransactionTime field
     */
    public TransactionTimeField transactionTime() {
        return transactionTime;
    }

    /**
     * Symbol right padded with spaces.
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * * = All Cboe Markets for this feed Y=BYX Z=BZX A=EDGA X=EDGX
     *
     * @return the MarketCenter field
     */
    public MarketCenterField marketCenter() {
        return marketCenter;
    }

    /**
     * Market center specific execution identifier of this Execution. Execution ID is also referenced in the Trade Break message.
     *
     * @return the MarketCenterExecutionId field
     */
    public MarketCenterExecutionIdField marketCenterExecutionId() {
        return marketCenterExecutionId;
    }

    /**
     * Last trade price.
     *
     * @return the LastPrice field
     */
    public LastPriceField lastPrice() {
        return lastPrice;
    }

    /**
     * Last trade quantity.
     *
     * @return the LastQuantity field
     */
    public LastQuantityField lastQuantity() {
        return lastQuantity;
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
     * Cumulative number of shares traded today as reported to the CTA and UTP SIPs.
     *
     * @return the NationalCumulativeVolume field
     */
    public NationalCumulativeVolumeField nationalCumulativeVolume() {
        return nationalCumulativeVolume;
    }

    /**
     * Fractional Trade Flags
     *
     * @return the FractionalTradeFlags field
     */
    public FractionalTradeFlagsField fractionalTradeFlags() {
        return fractionalTradeFlags;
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
        return Optional.ofNullable(transactionTime.value());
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
        if (!transactionTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionTimeField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!marketCenter.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCenterField.BYTE_LENGTH;
        if (!marketCenterExecutionId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCenterExecutionIdField.BYTE_LENGTH;
        if (!lastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceField.BYTE_LENGTH;
        if (!lastQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += LastQuantityField.BYTE_LENGTH;
        if (!cboeCumulativeExecutedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += CboeCumulativeExecutedVolumeField.BYTE_LENGTH;
        if (!nationalCumulativeVolume.parse(data, cursor)) {
            return false;
        }
        cursor += NationalCumulativeVolumeField.BYTE_LENGTH;
        return fractionalTradeFlags.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = transactionTime.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = marketCenter.encode(data, cursor);
        cursor = marketCenterExecutionId.encode(data, cursor);
        cursor = lastPrice.encode(data, cursor);
        cursor = lastQuantity.encode(data, cursor);
        cursor = cboeCumulativeExecutedVolume.encode(data, cursor);
        cursor = nationalCumulativeVolume.encode(data, cursor);
        cursor = fractionalTradeFlags.encode(data, cursor);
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
            case "TransactionTime" -> Optional.of(transactionTime);
            case "Symbol" -> Optional.of(symbol);
            case "MarketCenter" -> Optional.of(marketCenter);
            case "MarketCenterExecutionId" -> Optional.of(marketCenterExecutionId);
            case "LastPrice" -> Optional.of(lastPrice);
            case "LastQuantity" -> Optional.of(lastQuantity);
            case "CboeCumulativeExecutedVolume" -> Optional.of(cboeCumulativeExecutedVolume);
            case "NationalCumulativeVolume" -> Optional.of(nationalCumulativeVolume);
            case "FractionalTradeFlags" -> Optional.of(fractionalTradeFlags);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FractionalTradeMessage message)) {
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
        if (!(other instanceof FractionalTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
