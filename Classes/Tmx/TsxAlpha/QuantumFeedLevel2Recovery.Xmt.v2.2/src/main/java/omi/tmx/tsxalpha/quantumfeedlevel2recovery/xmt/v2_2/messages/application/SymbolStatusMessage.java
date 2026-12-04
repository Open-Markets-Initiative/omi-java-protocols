package omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.BoardLotField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.CurrencyField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.CusipField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.FaceValueField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.LastSaleField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.ListingMarketField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.MinPoQtyField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.ProductTypeField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.StockGroupField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.StockStateField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.SymbolField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.TestSymbolField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Field;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Message;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.PrintOptions;

/**
 * Represents the SymbolStatusMessage message from the QuantumFeedLevel2Recovery protocol.
 */
public final class SymbolStatusMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'J';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Symbol Status Message";

    /**
     * A Unique Alphanumeric Identifier For A Security
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * An Identifier Of The Stock Group
     */
    private final StockGroupField stockGroup = new StockGroupField();

    /**
     * The Market On Which A Security Is Listed
     */
    private final ListingMarketField listingMarket = new ListingMarketField();

    /**
     * The Product Type Of The Symbol
     */
    private final ProductTypeField productType = new ProductTypeField();

    /**
     * Clearing And Settlement Registration Number
     */
    private final CusipField cusip = new CusipField();

    /**
     * Contains The Board Lot Size
     */
    private final BoardLotField boardLot = new BoardLotField();

    /**
     * The Currency Associated With A Reported Price
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * The Face Value Of A Debenture
     */
    private final FaceValueField faceValue = new FaceValueField();

    /**
     * Last Sale Price Of A Stock
     */
    private final LastSaleField lastSale = new LastSaleField();

    /**
     * The Minimum Volume Required For Post Only Orders
     */
    private final MinPoQtyField minPoQty = new MinPoQtyField();

    /**
     * The State Of The Stock
     */
    private final StockStateField stockState = new StockStateField();

    /**
     * Indicates The Symbol Is A Test Symbol
     */
    private final TestSymbolField testSymbol = new TestSymbolField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, stockGroup, listingMarket, productType, cusip, boardLot, currency, faceValue, lastSale, minPoQty, stockState, testSymbol);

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
     * An Identifier Of The Stock Group
     *
     * @return the StockGroup field
     */
    public StockGroupField stockGroup() {
        return stockGroup;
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
     * The Product Type Of The Symbol
     *
     * @return the ProductType field
     */
    public ProductTypeField productType() {
        return productType;
    }

    /**
     * Clearing And Settlement Registration Number
     *
     * @return the Cusip field
     */
    public CusipField cusip() {
        return cusip;
    }

    /**
     * Contains The Board Lot Size
     *
     * @return the BoardLot field
     */
    public BoardLotField boardLot() {
        return boardLot;
    }

    /**
     * The Currency Associated With A Reported Price
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
    }

    /**
     * The Face Value Of A Debenture
     *
     * @return the FaceValue field
     */
    public FaceValueField faceValue() {
        return faceValue;
    }

    /**
     * Last Sale Price Of A Stock
     *
     * @return the LastSale field
     */
    public LastSaleField lastSale() {
        return lastSale;
    }

    /**
     * The Minimum Volume Required For Post Only Orders
     *
     * @return the MinPoQty field
     */
    public MinPoQtyField minPoQty() {
        return minPoQty;
    }

    /**
     * The State Of The Stock
     *
     * @return the StockState field
     */
    public StockStateField stockState() {
        return stockState;
    }

    /**
     * Indicates The Symbol Is A Test Symbol
     *
     * @return the TestSymbol field
     */
    public TestSymbolField testSymbol() {
        return testSymbol;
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!stockGroup.parse(data, cursor)) {
            return false;
        }
        cursor += StockGroupField.BYTE_LENGTH;
        if (!listingMarket.parse(data, cursor)) {
            return false;
        }
        cursor += ListingMarketField.BYTE_LENGTH;
        if (!productType.parse(data, cursor)) {
            return false;
        }
        cursor += ProductTypeField.BYTE_LENGTH;
        if (!cusip.parse(data, cursor)) {
            return false;
        }
        cursor += CusipField.BYTE_LENGTH;
        if (!boardLot.parse(data, cursor)) {
            return false;
        }
        cursor += BoardLotField.BYTE_LENGTH;
        if (!currency.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyField.BYTE_LENGTH;
        if (!faceValue.parse(data, cursor)) {
            return false;
        }
        cursor += FaceValueField.BYTE_LENGTH;
        if (!lastSale.parse(data, cursor)) {
            return false;
        }
        cursor += LastSaleField.BYTE_LENGTH;
        if (!minPoQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinPoQtyField.BYTE_LENGTH;
        if (!stockState.parse(data, cursor)) {
            return false;
        }
        cursor += StockStateField.BYTE_LENGTH;
        return testSymbol.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = stockGroup.encode(data, cursor);
        cursor = listingMarket.encode(data, cursor);
        cursor = productType.encode(data, cursor);
        cursor = cusip.encode(data, cursor);
        cursor = boardLot.encode(data, cursor);
        cursor = currency.encode(data, cursor);
        cursor = faceValue.encode(data, cursor);
        cursor = lastSale.encode(data, cursor);
        cursor = minPoQty.encode(data, cursor);
        cursor = stockState.encode(data, cursor);
        cursor = testSymbol.encode(data, cursor);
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
            case "StockGroup" -> Optional.of(stockGroup);
            case "ListingMarket" -> Optional.of(listingMarket);
            case "ProductType" -> Optional.of(productType);
            case "Cusip" -> Optional.of(cusip);
            case "BoardLot" -> Optional.of(boardLot);
            case "Currency" -> Optional.of(currency);
            case "FaceValue" -> Optional.of(faceValue);
            case "LastSale" -> Optional.of(lastSale);
            case "MinPoQty" -> Optional.of(minPoQty);
            case "StockState" -> Optional.of(stockState);
            case "TestSymbol" -> Optional.of(testSymbol);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SymbolStatusMessage message)) {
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
        if (!(other instanceof SymbolStatusMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
