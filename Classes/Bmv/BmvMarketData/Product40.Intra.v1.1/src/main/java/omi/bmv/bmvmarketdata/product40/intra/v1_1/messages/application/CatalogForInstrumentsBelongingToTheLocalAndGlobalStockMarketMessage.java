package omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.BlocksAmountField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ClosingPriceField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.CurrentCouponField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ExchangeField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.IsinField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.IssuerField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.LastPriceField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.MarketField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.MarketabilityField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.NumericMarketabilityField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ReferenceDateField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ReferenceField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.SeriesField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.SharesOutstandingField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ValueTypeField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.WapField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.PrintOptions;

/**
 * Represents the CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage message from the Product40 protocol.
 *
 * <p>It disseminates information on the local and global stock market.</p>
 */
public final class CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 111;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Catalog For Instruments Belonging To The Local And Global Stock Market Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 91, 20 };

    /**
     * Unique code during instruments life
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * Value type code
     */
    private final ValueTypeField valueType = new ValueTypeField();

    /**
     * Issuer code
     */
    private final IssuerField issuer = new IssuerField();

    /**
     * Series code
     */
    private final SeriesField series = new SeriesField();

    /**
     * Last reference price
     */
    private final LastPriceField lastPrice = new LastPriceField();

    /**
     * Weighted Average Price (WAP)
     */
    private final WapField wap = new WapField();

    /**
     * Close price of the day
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Last reference date
     */
    private final ReferenceDateField referenceDate = new ReferenceDateField();

    /**
     * See Reference Catalog
     */
    private final ReferenceField reference = new ReferenceField();

    /**
     * Current coupon number
     */
    private final CurrentCouponField currentCoupon = new CurrentCouponField();

    /**
     * See Marketability Catalog on the Connections and Appendix document
     */
    private final MarketabilityField marketability = new MarketabilityField();

    /**
     * View BMV Marketability Index Methodology on the Connections and Appendix document
     */
    private final NumericMarketabilityField numericMarketability = new NumericMarketabilityField();

    /**
     * ISIN instrument code
     */
    private final IsinField isin = new IsinField();

    /**
     * See Markets Catalog on the Connections and Appendix document
     */
    private final MarketField market = new MarketField();

    /**
     * Shares Outstanding
     */
    private final SharesOutstandingField sharesOutstanding = new SharesOutstandingField();

    /**
     * Minimum amount for block trade
     */
    private final BlocksAmountField blocksAmount = new BlocksAmountField();

    /**
     * Exchange where the issuer was listed M-BMV I- BIVA
     */
    private final ExchangeField exchange = new ExchangeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, valueType, issuer, series, lastPrice, wap, closingPrice, referenceDate, reference, currentCoupon, marketability, numericMarketability, isin, market, sharesOutstanding, blocksAmount, exchange);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique code during instruments life
     *
     * @return the InstrumentNumber field
     */
    public InstrumentNumberField instrumentNumber() {
        return instrumentNumber;
    }

    /**
     * Value type code
     *
     * @return the ValueType field
     */
    public ValueTypeField valueType() {
        return valueType;
    }

    /**
     * Issuer code
     *
     * @return the Issuer field
     */
    public IssuerField issuer() {
        return issuer;
    }

    /**
     * Series code
     *
     * @return the Series field
     */
    public SeriesField series() {
        return series;
    }

    /**
     * Last reference price
     *
     * @return the LastPrice field
     */
    public LastPriceField lastPrice() {
        return lastPrice;
    }

    /**
     * Weighted Average Price (WAP)
     *
     * @return the Wap field
     */
    public WapField wap() {
        return wap;
    }

    /**
     * Close price of the day
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Last reference date
     *
     * @return the ReferenceDate field
     */
    public ReferenceDateField referenceDate() {
        return referenceDate;
    }

    /**
     * See Reference Catalog
     *
     * @return the Reference field
     */
    public ReferenceField reference() {
        return reference;
    }

    /**
     * Current coupon number
     *
     * @return the CurrentCoupon field
     */
    public CurrentCouponField currentCoupon() {
        return currentCoupon;
    }

    /**
     * See Marketability Catalog on the Connections and Appendix document
     *
     * @return the Marketability field
     */
    public MarketabilityField marketability() {
        return marketability;
    }

    /**
     * View BMV Marketability Index Methodology on the Connections and Appendix document
     *
     * @return the NumericMarketability field
     */
    public NumericMarketabilityField numericMarketability() {
        return numericMarketability;
    }

    /**
     * ISIN instrument code
     *
     * @return the Isin field
     */
    public IsinField isin() {
        return isin;
    }

    /**
     * See Markets Catalog on the Connections and Appendix document
     *
     * @return the Market field
     */
    public MarketField market() {
        return market;
    }

    /**
     * Shares Outstanding
     *
     * @return the SharesOutstanding field
     */
    public SharesOutstandingField sharesOutstanding() {
        return sharesOutstanding;
    }

    /**
     * Minimum amount for block trade
     *
     * @return the BlocksAmount field
     */
    public BlocksAmountField blocksAmount() {
        return blocksAmount;
    }

    /**
     * Exchange where the issuer was listed M-BMV I- BIVA
     *
     * @return the Exchange field
     */
    public ExchangeField exchange() {
        return exchange;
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
        if (!instrumentNumber.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentNumberField.BYTE_LENGTH;
        if (!valueType.parse(data, cursor)) {
            return false;
        }
        cursor += ValueTypeField.BYTE_LENGTH;
        if (!issuer.parse(data, cursor)) {
            return false;
        }
        cursor += IssuerField.BYTE_LENGTH;
        if (!series.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesField.BYTE_LENGTH;
        if (!lastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceField.BYTE_LENGTH;
        if (!wap.parse(data, cursor)) {
            return false;
        }
        cursor += WapField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!referenceDate.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceDateField.BYTE_LENGTH;
        if (!reference.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceField.BYTE_LENGTH;
        if (!currentCoupon.parse(data, cursor)) {
            return false;
        }
        cursor += CurrentCouponField.BYTE_LENGTH;
        if (!marketability.parse(data, cursor)) {
            return false;
        }
        cursor += MarketabilityField.BYTE_LENGTH;
        if (!numericMarketability.parse(data, cursor)) {
            return false;
        }
        cursor += NumericMarketabilityField.BYTE_LENGTH;
        if (!isin.parse(data, cursor)) {
            return false;
        }
        cursor += IsinField.BYTE_LENGTH;
        if (!market.parse(data, cursor)) {
            return false;
        }
        cursor += MarketField.BYTE_LENGTH;
        if (!sharesOutstanding.parse(data, cursor)) {
            return false;
        }
        cursor += SharesOutstandingField.BYTE_LENGTH;
        if (!blocksAmount.parse(data, cursor)) {
            return false;
        }
        cursor += BlocksAmountField.BYTE_LENGTH;
        if (!exchange.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = valueType.encode(data, cursor);
        cursor = issuer.encode(data, cursor);
        cursor = series.encode(data, cursor);
        cursor = lastPrice.encode(data, cursor);
        cursor = wap.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = referenceDate.encode(data, cursor);
        cursor = reference.encode(data, cursor);
        cursor = currentCoupon.encode(data, cursor);
        cursor = marketability.encode(data, cursor);
        cursor = numericMarketability.encode(data, cursor);
        cursor = isin.encode(data, cursor);
        cursor = market.encode(data, cursor);
        cursor = sharesOutstanding.encode(data, cursor);
        cursor = blocksAmount.encode(data, cursor);
        cursor = exchange.encode(data, cursor);
        if (buffer != null && buffer.length >= 111) {
            System.arraycopy(buffer, 91, data, cursor, 20); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 20, (byte) 0); // padding
        }
        cursor += 20;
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
            case "ValueType" -> Optional.of(valueType);
            case "Issuer" -> Optional.of(issuer);
            case "Series" -> Optional.of(series);
            case "LastPrice" -> Optional.of(lastPrice);
            case "Wap" -> Optional.of(wap);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "ReferenceDate" -> Optional.of(referenceDate);
            case "Reference" -> Optional.of(reference);
            case "CurrentCoupon" -> Optional.of(currentCoupon);
            case "Marketability" -> Optional.of(marketability);
            case "NumericMarketability" -> Optional.of(numericMarketability);
            case "Isin" -> Optional.of(isin);
            case "Market" -> Optional.of(market);
            case "SharesOutstanding" -> Optional.of(sharesOutstanding);
            case "BlocksAmount" -> Optional.of(blocksAmount);
            case "Exchange" -> Optional.of(exchange);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage message)) {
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
        if (!(other instanceof CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
