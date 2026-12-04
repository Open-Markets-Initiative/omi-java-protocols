package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.BrokerField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.ConsolidatedTradeVolumeField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.ContraBrokerField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.OriginatingMarketCenterIdentifierField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.StockSymbolField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.TimeStampField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.TradeNumberField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.TradePriceField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.fields.TradeSizeField;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.structs.SaleConditionModifier;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Field;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;
import omi.nasdaq.nasdaqcanada.basic.itch.v1_6.types.PrintOptions;

/**
 * Represents the TradeReportMessage message from the Basic protocol.
 *
 * <p>Relays all transactions available from or reported by the three Nasdaq Canada Trading Books for the current business day.</p>
 */
public final class TradeReportMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'T';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Report Message";

    /**
     * Denotes the time stamp of the Nasdaq Canada trading book that generated the quote message.
     */
    private final TimeStampField timeStamp = new TimeStampField();

    /**
     * Denotes the Nasdaq Canada trading book that generated the trade message.
     */
    private final OriginatingMarketCenterIdentifierField originatingMarketCenterIdentifier = new OriginatingMarketCenterIdentifierField();

    /**
     * Denotes the Nasdaq Canada stock identifier for which the QBBO quotation message is being generated.
     */
    private final StockSymbolField stockSymbol = new StockSymbolField();

    /**
     * Indicates the source's internal number associated with the given trade transaction.
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * The price associated with the trade transaction being reported.
     */
    private final TradePriceField tradePrice = new TradePriceField();

    /**
     * Indicates the reported number of shares on the trade transaction.
     */
    private final TradeSizeField tradeSize = new TradeSizeField();

    /**
     * The three digit numeric Broker Number of the buyer, or 001 for anonymous.
     */
    private final BrokerField broker = new BrokerField();

    /**
     * The three digit numeric Broker Number of the seller, or 001 for anonymous.
     */
    private final ContraBrokerField contraBroker = new ContraBrokerField();

    /**
     * Reflects the volume for the Stock Symbol as reported by each exchange at the time that the trade message was generated.
     */
    private final ConsolidatedTradeVolumeField consolidatedTradeVolume = new ConsolidatedTradeVolumeField();

    /**
     * Sale condition modifier consists of four levels
     */
    private final SaleConditionModifier saleConditionModifier = new SaleConditionModifier();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(timeStamp), List.<Field>of(originatingMarketCenterIdentifier), List.<Field>of(stockSymbol), List.<Field>of(tradeNumber), List.<Field>of(tradePrice), List.<Field>of(tradeSize), List.<Field>of(broker), List.<Field>of(contraBroker), saleConditionModifier.fields(), List.<Field>of(consolidatedTradeVolume)).flatMap(List::stream).toList();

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
     * Denotes the Nasdaq Canada trading book that generated the trade message.
     *
     * @return the OriginatingMarketCenterIdentifier field
     */
    public OriginatingMarketCenterIdentifierField originatingMarketCenterIdentifier() {
        return originatingMarketCenterIdentifier;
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
     * Indicates the source's internal number associated with the given trade transaction.
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * The price associated with the trade transaction being reported.
     *
     * @return the TradePrice field
     */
    public TradePriceField tradePrice() {
        return tradePrice;
    }

    /**
     * Indicates the reported number of shares on the trade transaction.
     *
     * @return the TradeSize field
     */
    public TradeSizeField tradeSize() {
        return tradeSize;
    }

    /**
     * The three digit numeric Broker Number of the buyer, or 001 for anonymous.
     *
     * @return the Broker field
     */
    public BrokerField broker() {
        return broker;
    }

    /**
     * The three digit numeric Broker Number of the seller, or 001 for anonymous.
     *
     * @return the ContraBroker field
     */
    public ContraBrokerField contraBroker() {
        return contraBroker;
    }

    /**
     * Reflects the volume for the Stock Symbol as reported by each exchange at the time that the trade message was generated.
     *
     * @return the ConsolidatedTradeVolume field
     */
    public ConsolidatedTradeVolumeField consolidatedTradeVolume() {
        return consolidatedTradeVolume;
    }

    /**
     * Sale condition modifier consists of four levels
     *
     * @return the SaleConditionModifier record
     */
    public SaleConditionModifier saleConditionModifier() {
        return saleConditionModifier;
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
        if (!originatingMarketCenterIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += OriginatingMarketCenterIdentifierField.BYTE_LENGTH;
        if (!stockSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += StockSymbolField.BYTE_LENGTH;
        if (!tradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeNumberField.BYTE_LENGTH;
        if (!tradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradePriceField.BYTE_LENGTH;
        if (!tradeSize.parse(data, cursor)) {
            return false;
        }
        cursor += TradeSizeField.BYTE_LENGTH;
        if (!broker.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerField.BYTE_LENGTH;
        if (!contraBroker.parse(data, cursor)) {
            return false;
        }
        cursor += ContraBrokerField.BYTE_LENGTH;
        if (!saleConditionModifier.parseFrom(data, cursor, end - 8)) {
            return false;
        }
        cursor += saleConditionModifier.byteLength();
        return consolidatedTradeVolume.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timeStamp.encode(data, cursor);
        cursor = originatingMarketCenterIdentifier.encode(data, cursor);
        cursor = stockSymbol.encode(data, cursor);
        cursor = tradeNumber.encode(data, cursor);
        cursor = tradePrice.encode(data, cursor);
        cursor = tradeSize.encode(data, cursor);
        cursor = broker.encode(data, cursor);
        cursor = contraBroker.encode(data, cursor);
        cursor = saleConditionModifier.encode(data, cursor);
        cursor = consolidatedTradeVolume.encode(data, cursor);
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
        saleConditionModifier.clear();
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
            case "OriginatingMarketCenterIdentifier" -> Optional.of(originatingMarketCenterIdentifier);
            case "StockSymbol" -> Optional.of(stockSymbol);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "TradePrice" -> Optional.of(tradePrice);
            case "TradeSize" -> Optional.of(tradeSize);
            case "Broker" -> Optional.of(broker);
            case "ContraBroker" -> Optional.of(contraBroker);
            case "ConsolidatedTradeVolume" -> Optional.of(consolidatedTradeVolume);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeReportMessage message)) {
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
        if (!(other instanceof TradeReportMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
