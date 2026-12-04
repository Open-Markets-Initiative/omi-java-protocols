package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.AskPriceField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.AskSizeField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.BidPriceField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.BidSizeField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.InstrumentIdField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.QuoteIdField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.ReentryIndicatorField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.StockLegShortSaleField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Field;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.GroupEntry;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.PrintOptions;

/**
 * One entry of the ComplexQuotes repeating group.
 *
 * <p>Quotes of a Complex Quote Block</p>
 */
public final class ComplexQuotesEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "ComplexQuotes";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 30, 4 };

    /**
     * Firm defined quote identifier reported on clearing executions. Overrides the message identifier on clearing executions. Binary data type.
     */
    private final QuoteIdField quoteId = new QuoteIdField();

    /**
     * Simple Instrument ID
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Bid price
     */
    private final BidPriceField bidPrice = new BidPriceField();

    /**
     * Bid size
     */
    private final BidSizeField bidSize = new BidSizeField();

    /**
     * Ask price
     */
    private final AskPriceField askPrice = new AskPriceField();

    /**
     * Ask size
     */
    private final AskSizeField askSize = new AskSizeField();

    /**
     * N=Normal, R=Re-entry
     */
    private final ReentryIndicatorField reentryIndicator = new ReentryIndicatorField();

    /**
     * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a quote for a stock combo StockLegShortSale may be set to H or E. In all other cases value N should be used
     */
    private final StockLegShortSaleField stockLegShortSale = new StockLegShortSaleField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(quoteId, instrumentId, bidPrice, bidSize, askPrice, askSize, reentryIndicator, stockLegShortSale);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Firm defined quote identifier reported on clearing executions. Overrides the message identifier on clearing executions. Binary data type.
     *
     * @return the QuoteId field
     */
    public QuoteIdField quoteId() {
        return quoteId;
    }

    /**
     * Simple Instrument ID
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Bid price
     *
     * @return the BidPrice field
     */
    public BidPriceField bidPrice() {
        return bidPrice;
    }

    /**
     * Bid size
     *
     * @return the BidSize field
     */
    public BidSizeField bidSize() {
        return bidSize;
    }

    /**
     * Ask price
     *
     * @return the AskPrice field
     */
    public AskPriceField askPrice() {
        return askPrice;
    }

    /**
     * Ask size
     *
     * @return the AskSize field
     */
    public AskSizeField askSize() {
        return askSize;
    }

    /**
     * N=Normal, R=Re-entry
     *
     * @return the ReentryIndicator field
     */
    public ReentryIndicatorField reentryIndicator() {
        return reentryIndicator;
    }

    /**
     * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a quote for a stock combo StockLegShortSale may be set to H or E. In all other cases value N should be used
     *
     * @return the StockLegShortSale field
     */
    public StockLegShortSaleField stockLegShortSale() {
        return stockLegShortSale;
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
        return PADDING.clone();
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
        if (!quoteId.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteIdField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!bidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceField.BYTE_LENGTH;
        if (!bidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeField.BYTE_LENGTH;
        if (!askPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceField.BYTE_LENGTH;
        if (!askSize.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeField.BYTE_LENGTH;
        if (!reentryIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ReentryIndicatorField.BYTE_LENGTH;
        if (!stockLegShortSale.parse(data, cursor)) {
            return false;
        }
        cursor += StockLegShortSaleField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = quoteId.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = bidPrice.encode(data, cursor);
        cursor = bidSize.encode(data, cursor);
        cursor = askPrice.encode(data, cursor);
        cursor = askSize.encode(data, cursor);
        cursor = reentryIndicator.encode(data, cursor);
        cursor = stockLegShortSale.encode(data, cursor);
        if (buffer != null && buffer.length >= 34) {
            System.arraycopy(buffer, 30, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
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
            case "QuoteId" -> Optional.of(quoteId);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "BidPrice" -> Optional.of(bidPrice);
            case "BidSize" -> Optional.of(bidSize);
            case "AskPrice" -> Optional.of(askPrice);
            case "AskSize" -> Optional.of(askSize);
            case "ReentryIndicator" -> Optional.of(reentryIndicator);
            case "StockLegShortSale" -> Optional.of(stockLegShortSale);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof ComplexQuotesEntry message)) {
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
        if (!(other instanceof ComplexQuotesEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
