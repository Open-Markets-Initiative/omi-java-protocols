package omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.BuyBrokerNumberField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.LastSalePriceField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.ListingMarketField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.PriceField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.ProductTypeField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.SellBrokerNumberField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.SymbolField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.TradeDateField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.TradeNumberField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.TradeTimeStampField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.TradingSystemTimeStampField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.fields.VolumeField;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.types.Field;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.types.Message;
import omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.types.PrintOptions;

/**
 * Represents the TradeCancelledMessage message from the QuantumFeedLevel1Recovery protocol.
 */
public final class TradeCancelledMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 't';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Cancelled Message";

    /**
     * A Unique Alphanumeric Identifier For A Security
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * The Quantity Of Shares For An Order Or Trade
     */
    private final VolumeField volume = new VolumeField();

    /**
     * The Price In A Valid Currency
     */
    private final PriceField price = new PriceField();

    /**
     * An Exchange Assigned Public Number Uniquely Identifying A Partici Pating Organization Associated With A Buy Order
     */
    private final BuyBrokerNumberField buyBrokerNumber = new BuyBrokerNumberField();

    /**
     * An Exchange Assigned Number Uniquely Identifying A Partici Pating Organization Associated With A Sell Order
     */
    private final SellBrokerNumberField sellBrokerNumber = new SellBrokerNumberField();

    /**
     * The Time At Which The Trade Occurred Manually Set When A Trade Is Added
     */
    private final TradeTimeStampField tradeTimeStamp = new TradeTimeStampField();

    /**
     * Last Sale Price Of A Stock
     */
    private final LastSalePriceField lastSalePrice = new LastSalePriceField();

    /**
     * The Market On Which A Security Is Listed
     */
    private final ListingMarketField listingMarket = new ListingMarketField();

    /**
     * The Product Type For A Symbol
     */
    private final ProductTypeField productType = new ProductTypeField();

    /**
     * A Unique Identifier Per Stock Assigned To Each Trade
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * Effective Date Of The Trade Will Only Be Filled When The Effective Date Is Different From The Current Date
     */
    private final TradeDateField tradeDate = new TradeDateField();

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     */
    private final TradingSystemTimeStampField tradingSystemTimeStamp = new TradingSystemTimeStampField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, volume, price, buyBrokerNumber, sellBrokerNumber, tradeTimeStamp, lastSalePrice, listingMarket, productType, tradeNumber, tradeDate, tradingSystemTimeStamp);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A Unique Alphanumeric Identifier For A Security
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * The Quantity Of Shares For An Order Or Trade
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * The Price In A Valid Currency
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * An Exchange Assigned Public Number Uniquely Identifying A Partici Pating Organization Associated With A Buy Order
     *
     * @return the BuyBrokerNumber field
     */
    public BuyBrokerNumberField buyBrokerNumber() {
        return buyBrokerNumber;
    }

    /**
     * An Exchange Assigned Number Uniquely Identifying A Partici Pating Organization Associated With A Sell Order
     *
     * @return the SellBrokerNumber field
     */
    public SellBrokerNumberField sellBrokerNumber() {
        return sellBrokerNumber;
    }

    /**
     * The Time At Which The Trade Occurred Manually Set When A Trade Is Added
     *
     * @return the TradeTimeStamp field
     */
    public TradeTimeStampField tradeTimeStamp() {
        return tradeTimeStamp;
    }

    /**
     * Last Sale Price Of A Stock
     *
     * @return the LastSalePrice field
     */
    public LastSalePriceField lastSalePrice() {
        return lastSalePrice;
    }

    /**
     * The Market On Which A Security Is Listed
     *
     * @return the ListingMarket field
     */
    public ListingMarketField listingMarket() {
        return listingMarket;
    }

    /**
     * The Product Type For A Symbol
     *
     * @return the ProductType field
     */
    public ProductTypeField productType() {
        return productType;
    }

    /**
     * A Unique Identifier Per Stock Assigned To Each Trade
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * Effective Date Of The Trade Will Only Be Filled When The Effective Date Is Different From The Current Date
     *
     * @return the TradeDate field
     */
    public TradeDateField tradeDate() {
        return tradeDate;
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return the TradingSystemTimeStamp field
     */
    public TradingSystemTimeStampField tradingSystemTimeStamp() {
        return tradingSystemTimeStamp;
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
        return Optional.ofNullable(tradingSystemTimeStamp.value());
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!buyBrokerNumber.parse(data, cursor)) {
            return false;
        }
        cursor += BuyBrokerNumberField.BYTE_LENGTH;
        if (!sellBrokerNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SellBrokerNumberField.BYTE_LENGTH;
        if (!tradeTimeStamp.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTimeStampField.BYTE_LENGTH;
        if (!lastSalePrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastSalePriceField.BYTE_LENGTH;
        if (!listingMarket.parse(data, cursor)) {
            return false;
        }
        cursor += ListingMarketField.BYTE_LENGTH;
        if (!productType.parse(data, cursor)) {
            return false;
        }
        cursor += ProductTypeField.BYTE_LENGTH;
        if (!tradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeNumberField.BYTE_LENGTH;
        if (!tradeDate.parse(data, cursor)) {
            return false;
        }
        cursor += TradeDateField.BYTE_LENGTH;
        return tradingSystemTimeStamp.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = buyBrokerNumber.encode(data, cursor);
        cursor = sellBrokerNumber.encode(data, cursor);
        cursor = tradeTimeStamp.encode(data, cursor);
        cursor = lastSalePrice.encode(data, cursor);
        cursor = listingMarket.encode(data, cursor);
        cursor = productType.encode(data, cursor);
        cursor = tradeNumber.encode(data, cursor);
        cursor = tradeDate.encode(data, cursor);
        cursor = tradingSystemTimeStamp.encode(data, cursor);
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
            case "Symbol" -> Optional.of(symbol);
            case "Volume" -> Optional.of(volume);
            case "Price" -> Optional.of(price);
            case "BuyBrokerNumber" -> Optional.of(buyBrokerNumber);
            case "SellBrokerNumber" -> Optional.of(sellBrokerNumber);
            case "TradeTimeStamp" -> Optional.of(tradeTimeStamp);
            case "LastSalePrice" -> Optional.of(lastSalePrice);
            case "ListingMarket" -> Optional.of(listingMarket);
            case "ProductType" -> Optional.of(productType);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "TradeDate" -> Optional.of(tradeDate);
            case "TradingSystemTimeStamp" -> Optional.of(tradingSystemTimeStamp);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeCancelledMessage message)) {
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
        if (!(other instanceof TradeCancelledMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
