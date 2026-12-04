package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.NasdaqCanadaBestAskPriceField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.NasdaqCanadaBestAskSizeField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.NasdaqCanadaBestBidPriceField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.NasdaqCanadaBestBidSizeField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.NasdaqCx2BestAskSizeField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.NasdaqCx2BestBidSizeField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.NasdaqCxcBestAskSizeField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.NasdaqCxcBestBidSizeField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.StockSymbolField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.TimeStampField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Field;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.types.PrintOptions;

/**
 * Represents the QuotationMessage message from the Basic protocol.
 *
 * <p>Combined Quotation Report of the Nasdaq Canada best bid and offer, with size attributed to the CXC and CX2 trading books.</p>
 */
public final class QuotationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'C';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Quotation Message";

    /**
     * Denotes the time stamp of the Nasdaq Canada trading book that generated the quote message.
     */
    private final TimeStampField timeStamp = new TimeStampField();

    /**
     * Denotes the Nasdaq Canada stock identifier for which the QBBO quotation message is being generated.
     */
    private final StockSymbolField stockSymbol = new StockSymbolField();

    /**
     * Denotes the best bid price across Nasdaq Canada Market Centers.
     */
    private final NasdaqCanadaBestBidPriceField nasdaqCanadaBestBidPrice = new NasdaqCanadaBestBidPriceField();

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq Canada trading book(s) at the best bid price.
     */
    private final NasdaqCanadaBestBidSizeField nasdaqCanadaBestBidSize = new NasdaqCanadaBestBidSizeField();

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CXC trading book at the Nasdaq Canada best bid price.
     */
    private final NasdaqCxcBestBidSizeField nasdaqCxcBestBidSize = new NasdaqCxcBestBidSizeField();

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CX2 trading book at the Nasdaq Canada best bid price.
     */
    private final NasdaqCx2BestBidSizeField nasdaqCx2BestBidSize = new NasdaqCx2BestBidSizeField();

    /**
     * Denotes the best ask price across Nasdaq Canada Market Centers.
     */
    private final NasdaqCanadaBestAskPriceField nasdaqCanadaBestAskPrice = new NasdaqCanadaBestAskPriceField();

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq Canada trading book(s) at the best ask price.
     */
    private final NasdaqCanadaBestAskSizeField nasdaqCanadaBestAskSize = new NasdaqCanadaBestAskSizeField();

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CXC trading book at the Nasdaq Canada best ask price.
     */
    private final NasdaqCxcBestAskSizeField nasdaqCxcBestAskSize = new NasdaqCxcBestAskSizeField();

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CX2 trading book at the Nasdaq Canada best ask price.
     */
    private final NasdaqCx2BestAskSizeField nasdaqCx2BestAskSize = new NasdaqCx2BestAskSizeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timeStamp, stockSymbol, nasdaqCanadaBestBidPrice, nasdaqCanadaBestBidSize, nasdaqCxcBestBidSize, nasdaqCx2BestBidSize, nasdaqCanadaBestAskPrice, nasdaqCanadaBestAskSize, nasdaqCxcBestAskSize, nasdaqCx2BestAskSize);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Denotes the time stamp of the Nasdaq Canada trading book that generated the quote message.
     *
     * @return the TimeStamp field
     */
    public TimeStampField timeStamp() {
        return timeStamp;
    }

    /**
     * Denotes the Nasdaq Canada stock identifier for which the QBBO quotation message is being generated.
     *
     * @return the StockSymbol field
     */
    public StockSymbolField stockSymbol() {
        return stockSymbol;
    }

    /**
     * Denotes the best bid price across Nasdaq Canada Market Centers.
     *
     * @return the NasdaqCanadaBestBidPrice field
     */
    public NasdaqCanadaBestBidPriceField nasdaqCanadaBestBidPrice() {
        return nasdaqCanadaBestBidPrice;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq Canada trading book(s) at the best bid price.
     *
     * @return the NasdaqCanadaBestBidSize field
     */
    public NasdaqCanadaBestBidSizeField nasdaqCanadaBestBidSize() {
        return nasdaqCanadaBestBidSize;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CXC trading book at the Nasdaq Canada best bid price.
     *
     * @return the NasdaqCxcBestBidSize field
     */
    public NasdaqCxcBestBidSizeField nasdaqCxcBestBidSize() {
        return nasdaqCxcBestBidSize;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CX2 trading book at the Nasdaq Canada best bid price.
     *
     * @return the NasdaqCx2BestBidSize field
     */
    public NasdaqCx2BestBidSizeField nasdaqCx2BestBidSize() {
        return nasdaqCx2BestBidSize;
    }

    /**
     * Denotes the best ask price across Nasdaq Canada Market Centers.
     *
     * @return the NasdaqCanadaBestAskPrice field
     */
    public NasdaqCanadaBestAskPriceField nasdaqCanadaBestAskPrice() {
        return nasdaqCanadaBestAskPrice;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq Canada trading book(s) at the best ask price.
     *
     * @return the NasdaqCanadaBestAskSize field
     */
    public NasdaqCanadaBestAskSizeField nasdaqCanadaBestAskSize() {
        return nasdaqCanadaBestAskSize;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CXC trading book at the Nasdaq Canada best ask price.
     *
     * @return the NasdaqCxcBestAskSize field
     */
    public NasdaqCxcBestAskSizeField nasdaqCxcBestAskSize() {
        return nasdaqCxcBestAskSize;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CX2 trading book at the Nasdaq Canada best ask price.
     *
     * @return the NasdaqCx2BestAskSize field
     */
    public NasdaqCx2BestAskSizeField nasdaqCx2BestAskSize() {
        return nasdaqCx2BestAskSize;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!timeStamp.parse(data, cursor)) {
            return false;
        }
        cursor += TimeStampField.BYTE_LENGTH;
        if (!stockSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += StockSymbolField.BYTE_LENGTH;
        if (!nasdaqCanadaBestBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += NasdaqCanadaBestBidPriceField.BYTE_LENGTH;
        if (!nasdaqCanadaBestBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += NasdaqCanadaBestBidSizeField.BYTE_LENGTH;
        if (!nasdaqCxcBestBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += NasdaqCxcBestBidSizeField.BYTE_LENGTH;
        if (!nasdaqCx2BestBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += NasdaqCx2BestBidSizeField.BYTE_LENGTH;
        if (!nasdaqCanadaBestAskPrice.parse(data, cursor)) {
            return false;
        }
        cursor += NasdaqCanadaBestAskPriceField.BYTE_LENGTH;
        if (!nasdaqCanadaBestAskSize.parse(data, cursor)) {
            return false;
        }
        cursor += NasdaqCanadaBestAskSizeField.BYTE_LENGTH;
        if (!nasdaqCxcBestAskSize.parse(data, cursor)) {
            return false;
        }
        cursor += NasdaqCxcBestAskSizeField.BYTE_LENGTH;
        return nasdaqCx2BestAskSize.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timeStamp.encode(data, cursor);
        cursor = stockSymbol.encode(data, cursor);
        cursor = nasdaqCanadaBestBidPrice.encode(data, cursor);
        cursor = nasdaqCanadaBestBidSize.encode(data, cursor);
        cursor = nasdaqCxcBestBidSize.encode(data, cursor);
        cursor = nasdaqCx2BestBidSize.encode(data, cursor);
        cursor = nasdaqCanadaBestAskPrice.encode(data, cursor);
        cursor = nasdaqCanadaBestAskSize.encode(data, cursor);
        cursor = nasdaqCxcBestAskSize.encode(data, cursor);
        cursor = nasdaqCx2BestAskSize.encode(data, cursor);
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
            case "TimeStamp" -> Optional.of(timeStamp);
            case "StockSymbol" -> Optional.of(stockSymbol);
            case "NasdaqCanadaBestBidPrice" -> Optional.of(nasdaqCanadaBestBidPrice);
            case "NasdaqCanadaBestBidSize" -> Optional.of(nasdaqCanadaBestBidSize);
            case "NasdaqCxcBestBidSize" -> Optional.of(nasdaqCxcBestBidSize);
            case "NasdaqCx2BestBidSize" -> Optional.of(nasdaqCx2BestBidSize);
            case "NasdaqCanadaBestAskPrice" -> Optional.of(nasdaqCanadaBestAskPrice);
            case "NasdaqCanadaBestAskSize" -> Optional.of(nasdaqCanadaBestAskSize);
            case "NasdaqCxcBestAskSize" -> Optional.of(nasdaqCxcBestAskSize);
            case "NasdaqCx2BestAskSize" -> Optional.of(nasdaqCx2BestAskSize);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof QuotationMessage message)) {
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
        if (!(other instanceof QuotationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
