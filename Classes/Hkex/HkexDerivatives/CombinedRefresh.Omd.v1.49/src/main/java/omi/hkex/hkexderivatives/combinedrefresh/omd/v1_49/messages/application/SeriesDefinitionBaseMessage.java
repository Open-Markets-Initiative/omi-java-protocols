package omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.DecimalInStrikePriceField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.ExpirationDateField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.FinancialProductField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.NumberOfDecimalsPriceField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.NumberOfLegsField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.OrderbookIdField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.PutOrCallField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.StrikePriceField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.fields.SymbolField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.types.Field;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.types.Message;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.types.PrintOptions;

/**
 * Represents the SeriesDefinitionBaseMessage message from the CombinedRefresh protocol.
 *
 * <p>Describes basic series information</p>
 */
public final class SeriesDefinitionBaseMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Series Definition Base Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 55, 1 };

    /**
     * Uniquely identifies a series
     */
    private final OrderbookIdField orderbookId = new OrderbookIdField();

    /**
     * Short Name
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Financial Product
     */
    private final FinancialProductField financialProduct = new FinancialProductField();

    /**
     * The number of decimals used in
     */
    private final NumberOfDecimalsPriceField numberOfDecimalsPrice = new NumberOfDecimalsPriceField();

    /**
     * Number of legs in the series
     */
    private final NumberOfLegsField numberOfLegs = new NumberOfLegsField();

    /**
     * In general, it is the price at which a
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Expiry date of the series
     */
    private final ExpirationDateField expirationDate = new ExpirationDateField();

    /**
     * Number of implicit decimals
     */
    private final DecimalInStrikePriceField decimalInStrikePrice = new DecimalInStrikePriceField();

    /**
     * Identifies whether the series is a put or call type
     */
    private final PutOrCallField putOrCall = new PutOrCallField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderbookId, symbol, financialProduct, numberOfDecimalsPrice, numberOfLegs, strikePrice, expirationDate, decimalInStrikePrice, putOrCall);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Uniquely identifies a series
     *
     * @return the OrderbookId field
     */
    public OrderbookIdField orderbookId() {
        return orderbookId;
    }

    /**
     * Short Name
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Financial Product
     *
     * @return the FinancialProduct field
     */
    public FinancialProductField financialProduct() {
        return financialProduct;
    }

    /**
     * The number of decimals used in
     *
     * @return the NumberOfDecimalsPrice field
     */
    public NumberOfDecimalsPriceField numberOfDecimalsPrice() {
        return numberOfDecimalsPrice;
    }

    /**
     * Number of legs in the series
     *
     * @return the NumberOfLegs field
     */
    public NumberOfLegsField numberOfLegs() {
        return numberOfLegs;
    }

    /**
     * In general, it is the price at which a
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Expiry date of the series
     *
     * @return the ExpirationDate field
     */
    public ExpirationDateField expirationDate() {
        return expirationDate;
    }

    /**
     * Number of implicit decimals
     *
     * @return the DecimalInStrikePrice field
     */
    public DecimalInStrikePriceField decimalInStrikePrice() {
        return decimalInStrikePrice;
    }

    /**
     * Identifies whether the series is a put or call type
     *
     * @return the PutOrCall field
     */
    public PutOrCallField putOrCall() {
        return putOrCall;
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
        return PADDING.clone();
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
        if (!orderbookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderbookIdField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!financialProduct.parse(data, cursor)) {
            return false;
        }
        cursor += FinancialProductField.BYTE_LENGTH;
        if (!numberOfDecimalsPrice.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfDecimalsPriceField.BYTE_LENGTH;
        if (!numberOfLegs.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfLegsField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!expirationDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationDateField.BYTE_LENGTH;
        if (!decimalInStrikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInStrikePriceField.BYTE_LENGTH;
        if (!putOrCall.parse(data, cursor)) {
            return false;
        }
        cursor += PutOrCallField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderbookId.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = financialProduct.encode(data, cursor);
        cursor = numberOfDecimalsPrice.encode(data, cursor);
        cursor = numberOfLegs.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = expirationDate.encode(data, cursor);
        cursor = decimalInStrikePrice.encode(data, cursor);
        cursor = putOrCall.encode(data, cursor);
        if (buffer != null && buffer.length >= 56) {
            System.arraycopy(buffer, 55, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
            case "OrderbookId" -> Optional.of(orderbookId);
            case "Symbol" -> Optional.of(symbol);
            case "FinancialProduct" -> Optional.of(financialProduct);
            case "NumberOfDecimalsPrice" -> Optional.of(numberOfDecimalsPrice);
            case "NumberOfLegs" -> Optional.of(numberOfLegs);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "ExpirationDate" -> Optional.of(expirationDate);
            case "DecimalInStrikePrice" -> Optional.of(decimalInStrikePrice);
            case "PutOrCall" -> Optional.of(putOrCall);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SeriesDefinitionBaseMessage message)) {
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
        if (!(other instanceof SeriesDefinitionBaseMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
