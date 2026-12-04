package omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.BookValueField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.BuyVolumeField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.NumberOfBuyTransactionsField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.NumberOfSalesTransactionsField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.PriceField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.SalesVolumeField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.fields.TradeDateField;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.types.PrintOptions;

/**
 * Represents the MutualFundTradesMessage message from the Product15 protocol.
 *
 * <p>Contains any mutual funds operation realized.</p>
 */
public final class MutualFundTradesMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mutual Fund Trades Message";

    /**
     * Always zero
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * Date operation was carried out
     */
    private final TradeDateField tradeDate = new TradeDateField();

    /**
     * Operation price
     */
    private final PriceField price = new PriceField();

    /**
     * Book value by stock
     */
    private final BookValueField bookValue = new BookValueField();

    /**
     * Number of sales transactions
     */
    private final NumberOfSalesTransactionsField numberOfSalesTransactions = new NumberOfSalesTransactionsField();

    /**
     * Sales volume
     */
    private final SalesVolumeField salesVolume = new SalesVolumeField();

    /**
     * Number of buy transactions
     */
    private final NumberOfBuyTransactionsField numberOfBuyTransactions = new NumberOfBuyTransactionsField();

    /**
     * Buy volume
     */
    private final BuyVolumeField buyVolume = new BuyVolumeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, tradeDate, price, bookValue, numberOfSalesTransactions, salesVolume, numberOfBuyTransactions, buyVolume);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Always zero
     *
     * @return the InstrumentNumber field
     */
    public InstrumentNumberField instrumentNumber() {
        return instrumentNumber;
    }

    /**
     * Date operation was carried out
     *
     * @return the TradeDate field
     */
    public TradeDateField tradeDate() {
        return tradeDate;
    }

    /**
     * Operation price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Book value by stock
     *
     * @return the BookValue field
     */
    public BookValueField bookValue() {
        return bookValue;
    }

    /**
     * Number of sales transactions
     *
     * @return the NumberOfSalesTransactions field
     */
    public NumberOfSalesTransactionsField numberOfSalesTransactions() {
        return numberOfSalesTransactions;
    }

    /**
     * Sales volume
     *
     * @return the SalesVolume field
     */
    public SalesVolumeField salesVolume() {
        return salesVolume;
    }

    /**
     * Number of buy transactions
     *
     * @return the NumberOfBuyTransactions field
     */
    public NumberOfBuyTransactionsField numberOfBuyTransactions() {
        return numberOfBuyTransactions;
    }

    /**
     * Buy volume
     *
     * @return the BuyVolume field
     */
    public BuyVolumeField buyVolume() {
        return buyVolume;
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
        if (!instrumentNumber.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNumberField.BYTE_LENGTH;
        if (!tradeDate.parse(data, cursor)) {
            return false;
        }
        cursor += TradeDateField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!bookValue.parse(data, cursor)) {
            return false;
        }
        cursor += BookValueField.BYTE_LENGTH;
        if (!numberOfSalesTransactions.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfSalesTransactionsField.BYTE_LENGTH;
        if (!salesVolume.parse(data, cursor)) {
            return false;
        }
        cursor += SalesVolumeField.BYTE_LENGTH;
        if (!numberOfBuyTransactions.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfBuyTransactionsField.BYTE_LENGTH;
        return buyVolume.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = tradeDate.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = bookValue.encode(data, cursor);
        cursor = numberOfSalesTransactions.encode(data, cursor);
        cursor = salesVolume.encode(data, cursor);
        cursor = numberOfBuyTransactions.encode(data, cursor);
        cursor = buyVolume.encode(data, cursor);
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
            case "InstrumentNumber" -> Optional.of(instrumentNumber);
            case "TradeDate" -> Optional.of(tradeDate);
            case "Price" -> Optional.of(price);
            case "BookValue" -> Optional.of(bookValue);
            case "NumberOfSalesTransactions" -> Optional.of(numberOfSalesTransactions);
            case "SalesVolume" -> Optional.of(salesVolume);
            case "NumberOfBuyTransactions" -> Optional.of(numberOfBuyTransactions);
            case "BuyVolume" -> Optional.of(buyVolume);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MutualFundTradesMessage message)) {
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
        if (!(other instanceof MutualFundTradesMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
