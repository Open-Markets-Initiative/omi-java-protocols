package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.CouponInEffectField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ExchangeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.IsinField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.IssuingCompanyField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.LastPriceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.MarketField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.MarketabilityField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.MseInstrumentNumberField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.NumericalMarketabilityField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.PppWeightedAveragePriceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ReferenceDateField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ReferenceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.RegisteredValuesField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.SeriesField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ValueOfTypeField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.PrintOptions;

/**
 * Represents the CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage message from the Snapshot protocol.
 *
 * <p>Catalog of instruments from the local and global stock markets.</p>
 */
public final class CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 73;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Catalog For Instruments Belonging To The Local And Global Stock Market Message";

    /**
     * Unique code during instruments life
     */
    private final MseInstrumentNumberField mseInstrumentNumber = new MseInstrumentNumberField();

    /**
     * Code of the Type of Value
     */
    private final ValueOfTypeField valueOfType = new ValueOfTypeField();

    /**
     * Code of the issuing Company
     */
    private final IssuingCompanyField issuingCompany = new IssuingCompanyField();

    /**
     * Series code
     */
    private final SeriesField series = new SeriesField();

    /**
     * Last price
     */
    private final LastPriceField lastPrice = new LastPriceField();

    /**
     * Weighted average price
     */
    private final PppWeightedAveragePriceField pppWeightedAveragePrice = new PppWeightedAveragePriceField();

    /**
     * Last reference date
     */
    private final ReferenceDateField referenceDate = new ReferenceDateField();

    /**
     * N – Prior, “ ” – W/O Price, V – Adjusted Nominal Value
     */
    private final ReferenceField reference = new ReferenceField();

    /**
     * Coupon number in effect
     */
    private final CouponInEffectField couponInEffect = new CouponInEffectField();

    /**
     * See Marketability Catalog on the Connections and Appendix document
     */
    private final MarketabilityField marketability = new MarketabilityField();

    /**
     * Refer to the BMV Marketability Indices Methodology
     */
    private final NumericalMarketabilityField numericalMarketability = new NumericalMarketabilityField();

    /**
     * ISIN Code of the instrument
     */
    private final IsinField isin = new IsinField();

    /**
     * See the table of Markets Catalog (only used when there is an official recess) on the Connections and Appendix document
     */
    private final MarketField market = new MarketField();

    /**
     * Outstanding shares
     */
    private final RegisteredValuesField registeredValues = new RegisteredValuesField();

    /**
     * Exchange where the value was listed. M-BMV I-BIVA (Document label: Registered Values)
     */
    private final ExchangeField exchange = new ExchangeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mseInstrumentNumber, valueOfType, issuingCompany, series, lastPrice, pppWeightedAveragePrice, referenceDate, reference, couponInEffect, marketability, numericalMarketability, isin, market, registeredValues, exchange);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique code during instruments life
     *
     * @return the MseInstrumentNumber field
     */
    public MseInstrumentNumberField mseInstrumentNumber() {
        return mseInstrumentNumber;
    }

    /**
     * Code of the Type of Value
     *
     * @return the ValueOfType field
     */
    public ValueOfTypeField valueOfType() {
        return valueOfType;
    }

    /**
     * Code of the issuing Company
     *
     * @return the IssuingCompany field
     */
    public IssuingCompanyField issuingCompany() {
        return issuingCompany;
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
     * Last price
     *
     * @return the LastPrice field
     */
    public LastPriceField lastPrice() {
        return lastPrice;
    }

    /**
     * Weighted average price
     *
     * @return the PppWeightedAveragePrice field
     */
    public PppWeightedAveragePriceField pppWeightedAveragePrice() {
        return pppWeightedAveragePrice;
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
     * N – Prior, “ ” – W/O Price, V – Adjusted Nominal Value
     *
     * @return the Reference field
     */
    public ReferenceField reference() {
        return reference;
    }

    /**
     * Coupon number in effect
     *
     * @return the CouponInEffect field
     */
    public CouponInEffectField couponInEffect() {
        return couponInEffect;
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
     * Refer to the BMV Marketability Indices Methodology
     *
     * @return the NumericalMarketability field
     */
    public NumericalMarketabilityField numericalMarketability() {
        return numericalMarketability;
    }

    /**
     * ISIN Code of the instrument
     *
     * @return the Isin field
     */
    public IsinField isin() {
        return isin;
    }

    /**
     * See the table of Markets Catalog (only used when there is an official recess) on the Connections and Appendix document
     *
     * @return the Market field
     */
    public MarketField market() {
        return market;
    }

    /**
     * Outstanding shares
     *
     * @return the RegisteredValues field
     */
    public RegisteredValuesField registeredValues() {
        return registeredValues;
    }

    /**
     * Exchange where the value was listed. M-BMV I-BIVA (Document label: Registered Values)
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
        if (!mseInstrumentNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MseInstrumentNumberField.BYTE_LENGTH;
        if (!valueOfType.parse(data, cursor)) {
            return false;
        }
        cursor += ValueOfTypeField.BYTE_LENGTH;
        if (!issuingCompany.parse(data, cursor)) {
            return false;
        }
        cursor += IssuingCompanyField.BYTE_LENGTH;
        if (!series.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesField.BYTE_LENGTH;
        if (!lastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceField.BYTE_LENGTH;
        if (!pppWeightedAveragePrice.parse(data, cursor)) {
            return false;
        }
        cursor += PppWeightedAveragePriceField.BYTE_LENGTH;
        if (!referenceDate.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceDateField.BYTE_LENGTH;
        if (!reference.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceField.BYTE_LENGTH;
        if (!couponInEffect.parse(data, cursor)) {
            return false;
        }
        cursor += CouponInEffectField.BYTE_LENGTH;
        if (!marketability.parse(data, cursor)) {
            return false;
        }
        cursor += MarketabilityField.BYTE_LENGTH;
        if (!numericalMarketability.parse(data, cursor)) {
            return false;
        }
        cursor += NumericalMarketabilityField.BYTE_LENGTH;
        if (!isin.parse(data, cursor)) {
            return false;
        }
        cursor += IsinField.BYTE_LENGTH;
        if (!market.parse(data, cursor)) {
            return false;
        }
        cursor += MarketField.BYTE_LENGTH;
        if (!registeredValues.parse(data, cursor)) {
            return false;
        }
        cursor += RegisteredValuesField.BYTE_LENGTH;
        return exchange.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = mseInstrumentNumber.encode(data, cursor);
        cursor = valueOfType.encode(data, cursor);
        cursor = issuingCompany.encode(data, cursor);
        cursor = series.encode(data, cursor);
        cursor = lastPrice.encode(data, cursor);
        cursor = pppWeightedAveragePrice.encode(data, cursor);
        cursor = referenceDate.encode(data, cursor);
        cursor = reference.encode(data, cursor);
        cursor = couponInEffect.encode(data, cursor);
        cursor = marketability.encode(data, cursor);
        cursor = numericalMarketability.encode(data, cursor);
        cursor = isin.encode(data, cursor);
        cursor = market.encode(data, cursor);
        cursor = registeredValues.encode(data, cursor);
        cursor = exchange.encode(data, cursor);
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
            case "MseInstrumentNumber" -> Optional.of(mseInstrumentNumber);
            case "ValueOfType" -> Optional.of(valueOfType);
            case "IssuingCompany" -> Optional.of(issuingCompany);
            case "Series" -> Optional.of(series);
            case "LastPrice" -> Optional.of(lastPrice);
            case "PppWeightedAveragePrice" -> Optional.of(pppWeightedAveragePrice);
            case "ReferenceDate" -> Optional.of(referenceDate);
            case "Reference" -> Optional.of(reference);
            case "CouponInEffect" -> Optional.of(couponInEffect);
            case "Marketability" -> Optional.of(marketability);
            case "NumericalMarketability" -> Optional.of(numericalMarketability);
            case "Isin" -> Optional.of(isin);
            case "Market" -> Optional.of(market);
            case "RegisteredValues" -> Optional.of(registeredValues);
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
