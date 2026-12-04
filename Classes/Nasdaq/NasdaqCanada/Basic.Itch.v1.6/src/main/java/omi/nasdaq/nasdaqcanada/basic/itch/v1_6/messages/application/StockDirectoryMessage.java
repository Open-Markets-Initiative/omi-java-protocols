package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.BoardLotSizeField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.CurrencyField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.ListingMarketField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.StockDisplayNameField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.StockSymbolField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.TimeStampField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Field;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.types.PrintOptions;

/**
 * Represents the StockDirectoryMessage message from the Basic protocol.
 *
 * <p>Disseminated at the start of each trading day for all active symbols in the Nasdaq Execution system.</p>
 */
public final class StockDirectoryMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'R';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Stock Directory Message";

    /**
     * Denotes the time stamp of the Nasdaq Canada trading book that generated the quote message.
     */
    private final TimeStampField timeStamp = new TimeStampField();

    /**
     * Denotes the Nasdaq Canada stock identifier for which the QBBO quotation message is being generated.
     */
    private final StockSymbolField stockSymbol = new StockSymbolField();

    /**
     * 1*40 Printable ASCII; no default
     */
    private final StockDisplayNameField stockDisplayName = new StockDisplayNameField();

    /**
     * Indicates the primary listing market for the stock.
     */
    private final ListingMarketField listingMarket = new ListingMarketField();

    /**
     * Denotes the Board Lot Size of the Symbol
     */
    private final BoardLotSizeField boardLotSize = new BoardLotSizeField();

    /**
     * Denotes the Currency of the Symbol
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timeStamp, stockSymbol, stockDisplayName, listingMarket, boardLotSize, currency);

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
     * 1*40 Printable ASCII; no default
     *
     * @return the StockDisplayName field
     */
    public StockDisplayNameField stockDisplayName() {
        return stockDisplayName;
    }

    /**
     * Indicates the primary listing market for the stock.
     *
     * @return the ListingMarket field
     */
    public ListingMarketField listingMarket() {
        return listingMarket;
    }

    /**
     * Denotes the Board Lot Size of the Symbol
     *
     * @return the BoardLotSize field
     */
    public BoardLotSizeField boardLotSize() {
        return boardLotSize;
    }

    /**
     * Denotes the Currency of the Symbol
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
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
        if (!stockDisplayName.parse(data, cursor)) {
            return false;
        }
        cursor += StockDisplayNameField.BYTE_LENGTH;
        if (!listingMarket.parse(data, cursor)) {
            return false;
        }
        cursor += ListingMarketField.BYTE_LENGTH;
        if (!boardLotSize.parse(data, cursor)) {
            return false;
        }
        cursor += BoardLotSizeField.BYTE_LENGTH;
        return currency.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timeStamp.encode(data, cursor);
        cursor = stockSymbol.encode(data, cursor);
        cursor = stockDisplayName.encode(data, cursor);
        cursor = listingMarket.encode(data, cursor);
        cursor = boardLotSize.encode(data, cursor);
        cursor = currency.encode(data, cursor);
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
            case "StockDisplayName" -> Optional.of(stockDisplayName);
            case "ListingMarket" -> Optional.of(listingMarket);
            case "BoardLotSize" -> Optional.of(boardLotSize);
            case "Currency" -> Optional.of(currency);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof StockDirectoryMessage message)) {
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
        if (!(other instanceof StockDirectoryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
