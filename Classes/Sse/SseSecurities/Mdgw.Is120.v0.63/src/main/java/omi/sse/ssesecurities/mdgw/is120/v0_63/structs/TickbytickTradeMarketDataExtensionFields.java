package omi.sse.ssesecurities.mdgw.is120.v0_63.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.BidapplseqnumField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MarginpriceField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.OfferapplseqnumField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TickbytickTradeMarketDataExtensionFieldsTotalvaluetradedField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TrademethodField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Field;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.GroupEntry;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.PrintOptions;

/**
 * The TickbytickTradeMarketDataExtensionFields record a message holds.
 *
 * <p>Tick-by-Tick Trade Market Data Extension Fields</p>
 */
public final class TickbytickTradeMarketDataExtensionFields implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "TickbytickTradeMarketDataExtensionFields";

    /**
     * Buyer order number (QuoteID). Blank when there is no corresponding order.
     */
    private final BidapplseqnumField bidapplseqnum = new BidapplseqnumField();

    /**
     * Seller order number (QuoteID). Blank when there is no corresponding order.
     */
    private final OfferapplseqnumField offerapplseqnum = new OfferapplseqnumField();

    /**
     * Trade value
     */
    private final TickbytickTradeMarketDataExtensionFieldsTotalvaluetradedField tickbytickTradeMarketDataExtensionFieldsTotalvaluetraded = new TickbytickTradeMarketDataExtensionFieldsTotalvaluetradedField();

    /**
     * Trade method
     */
    private final TrademethodField trademethod = new TrademethodField();

    /**
     * Marginal price. Applies only to competitive bidding trades with multiple entities.
     */
    private final MarginpriceField marginprice = new MarginpriceField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(bidapplseqnum, offerapplseqnum, tickbytickTradeMarketDataExtensionFieldsTotalvaluetraded, trademethod, marginprice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Buyer order number (QuoteID). Blank when there is no corresponding order.
     *
     * @return the Bidapplseqnum field
     */
    public BidapplseqnumField bidapplseqnum() {
        return bidapplseqnum;
    }

    /**
     * Seller order number (QuoteID). Blank when there is no corresponding order.
     *
     * @return the Offerapplseqnum field
     */
    public OfferapplseqnumField offerapplseqnum() {
        return offerapplseqnum;
    }

    /**
     * Trade value
     *
     * @return the TickbytickTradeMarketDataExtensionFieldsTotalvaluetraded field
     */
    public TickbytickTradeMarketDataExtensionFieldsTotalvaluetradedField tickbytickTradeMarketDataExtensionFieldsTotalvaluetraded() {
        return tickbytickTradeMarketDataExtensionFieldsTotalvaluetraded;
    }

    /**
     * Trade method
     *
     * @return the Trademethod field
     */
    public TrademethodField trademethod() {
        return trademethod;
    }

    /**
     * Marginal price. Applies only to competitive bidding trades with multiple entities.
     *
     * @return the Marginprice field
     */
    public MarginpriceField marginprice() {
        return marginprice;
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
        if (!bidapplseqnum.parse(data, cursor)) {
            return false;
        }
        cursor += BidapplseqnumField.BYTE_LENGTH;
        if (!offerapplseqnum.parse(data, cursor)) {
            return false;
        }
        cursor += OfferapplseqnumField.BYTE_LENGTH;
        if (!tickbytickTradeMarketDataExtensionFieldsTotalvaluetraded.parse(data, cursor)) {
            return false;
        }
        cursor += TickbytickTradeMarketDataExtensionFieldsTotalvaluetradedField.BYTE_LENGTH;
        if (!trademethod.parse(data, cursor)) {
            return false;
        }
        cursor += TrademethodField.BYTE_LENGTH;
        return marginprice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = bidapplseqnum.encode(data, cursor);
        cursor = offerapplseqnum.encode(data, cursor);
        cursor = tickbytickTradeMarketDataExtensionFieldsTotalvaluetraded.encode(data, cursor);
        cursor = trademethod.encode(data, cursor);
        cursor = marginprice.encode(data, cursor);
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
            case "Bidapplseqnum" -> Optional.of(bidapplseqnum);
            case "Offerapplseqnum" -> Optional.of(offerapplseqnum);
            case "TickbytickTradeMarketDataExtensionFieldsTotalvaluetraded" -> Optional.of(tickbytickTradeMarketDataExtensionFieldsTotalvaluetraded);
            case "Trademethod" -> Optional.of(trademethod);
            case "Marginprice" -> Optional.of(marginprice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof TickbytickTradeMarketDataExtensionFields message)) {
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
        if (!(other instanceof TickbytickTradeMarketDataExtensionFields message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
