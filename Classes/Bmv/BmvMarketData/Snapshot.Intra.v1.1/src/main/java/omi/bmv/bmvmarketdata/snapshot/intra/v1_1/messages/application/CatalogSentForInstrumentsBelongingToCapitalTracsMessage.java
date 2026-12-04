package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ComponentInCashField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ExcludedSecuritiesField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ExcludedValueField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.NameOfTheTracField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.NumberOfCertificatesField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.NumberOfTheTracField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.OriginField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.PriceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.SecuritiesField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TheoreticalPriceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.UnderlyingIssuingCompanyField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.UnderlyingSeriesField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.PrintOptions;

/**
 * Represents the CatalogSentForInstrumentsBelongingToCapitalTracsMessage message from the Snapshot protocol.
 *
 * <p>Catalogue sent for instruments pertaining to the equities TRACS.</p>
 */
public final class CatalogSentForInstrumentsBelongingToCapitalTracsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 82;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Catalog Sent For Instruments Belonging To Capital Tracs Message";

    /**
     * Sole code throughout the life of the instrument
     */
    private final NumberOfTheTracField numberOfTheTrac = new NumberOfTheTracField();

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     */
    private final OriginField origin = new OriginField();

    /**
     * Identifies the name of the Trac
     */
    private final NameOfTheTracField nameOfTheTrac = new NameOfTheTracField();

    /**
     * Code of the issuing company of the underlying value
     */
    private final UnderlyingIssuingCompanyField underlyingIssuingCompany = new UnderlyingIssuingCompanyField();

    /**
     * Code of the series of the underlying value
     */
    private final UnderlyingSeriesField underlyingSeries = new UnderlyingSeriesField();

    /**
     * Number of Securities of the underlying value
     */
    private final SecuritiesField securities = new SecuritiesField();

    /**
     * Number of securities excluded from the underlying value
     */
    private final ExcludedSecuritiesField excludedSecurities = new ExcludedSecuritiesField();

    /**
     * Operation price
     */
    private final PriceField price = new PriceField();

    /**
     * Cash component per unit
     */
    private final ComponentInCashField componentInCash = new ComponentInCashField();

    /**
     * Estimated value of excluded assets by unit
     */
    private final ExcludedValueField excludedValue = new ExcludedValueField();

    /**
     * Estimated value of the excluded assets per unit (Document label: Excluded Value)
     */
    private final NumberOfCertificatesField numberOfCertificates = new NumberOfCertificatesField();

    /**
     * Theoretical Price
     */
    private final TheoreticalPriceField theoreticalPrice = new TheoreticalPriceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(numberOfTheTrac, origin, nameOfTheTrac, underlyingIssuingCompany, underlyingSeries, securities, excludedSecurities, price, componentInCash, excludedValue, numberOfCertificates, theoreticalPrice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Sole code throughout the life of the instrument
     *
     * @return the NumberOfTheTrac field
     */
    public NumberOfTheTracField numberOfTheTrac() {
        return numberOfTheTrac;
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the Origin field
     */
    public OriginField origin() {
        return origin;
    }

    /**
     * Identifies the name of the Trac
     *
     * @return the NameOfTheTrac field
     */
    public NameOfTheTracField nameOfTheTrac() {
        return nameOfTheTrac;
    }

    /**
     * Code of the issuing company of the underlying value
     *
     * @return the UnderlyingIssuingCompany field
     */
    public UnderlyingIssuingCompanyField underlyingIssuingCompany() {
        return underlyingIssuingCompany;
    }

    /**
     * Code of the series of the underlying value
     *
     * @return the UnderlyingSeries field
     */
    public UnderlyingSeriesField underlyingSeries() {
        return underlyingSeries;
    }

    /**
     * Number of Securities of the underlying value
     *
     * @return the Securities field
     */
    public SecuritiesField securities() {
        return securities;
    }

    /**
     * Number of securities excluded from the underlying value
     *
     * @return the ExcludedSecurities field
     */
    public ExcludedSecuritiesField excludedSecurities() {
        return excludedSecurities;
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
     * Cash component per unit
     *
     * @return the ComponentInCash field
     */
    public ComponentInCashField componentInCash() {
        return componentInCash;
    }

    /**
     * Estimated value of excluded assets by unit
     *
     * @return the ExcludedValue field
     */
    public ExcludedValueField excludedValue() {
        return excludedValue;
    }

    /**
     * Estimated value of the excluded assets per unit (Document label: Excluded Value)
     *
     * @return the NumberOfCertificates field
     */
    public NumberOfCertificatesField numberOfCertificates() {
        return numberOfCertificates;
    }

    /**
     * Theoretical Price
     *
     * @return the TheoreticalPrice field
     */
    public TheoreticalPriceField theoreticalPrice() {
        return theoreticalPrice;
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
        if (!numberOfTheTrac.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfTheTracField.BYTE_LENGTH;
        if (!origin.parse(data, cursor)) {
            return false;
        }
        cursor += OriginField.BYTE_LENGTH;
        if (!nameOfTheTrac.parse(data, cursor)) {
            return false;
        }
        cursor += NameOfTheTracField.BYTE_LENGTH;
        if (!underlyingIssuingCompany.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIssuingCompanyField.BYTE_LENGTH;
        if (!underlyingSeries.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSeriesField.BYTE_LENGTH;
        if (!securities.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritiesField.BYTE_LENGTH;
        if (!excludedSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += ExcludedSecuritiesField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!componentInCash.parse(data, cursor)) {
            return false;
        }
        cursor += ComponentInCashField.BYTE_LENGTH;
        if (!excludedValue.parse(data, cursor)) {
            return false;
        }
        cursor += ExcludedValueField.BYTE_LENGTH;
        if (!numberOfCertificates.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfCertificatesField.BYTE_LENGTH;
        return theoreticalPrice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = numberOfTheTrac.encode(data, cursor);
        cursor = origin.encode(data, cursor);
        cursor = nameOfTheTrac.encode(data, cursor);
        cursor = underlyingIssuingCompany.encode(data, cursor);
        cursor = underlyingSeries.encode(data, cursor);
        cursor = securities.encode(data, cursor);
        cursor = excludedSecurities.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = componentInCash.encode(data, cursor);
        cursor = excludedValue.encode(data, cursor);
        cursor = numberOfCertificates.encode(data, cursor);
        cursor = theoreticalPrice.encode(data, cursor);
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
            case "NumberOfTheTrac" -> Optional.of(numberOfTheTrac);
            case "Origin" -> Optional.of(origin);
            case "NameOfTheTrac" -> Optional.of(nameOfTheTrac);
            case "UnderlyingIssuingCompany" -> Optional.of(underlyingIssuingCompany);
            case "UnderlyingSeries" -> Optional.of(underlyingSeries);
            case "Securities" -> Optional.of(securities);
            case "ExcludedSecurities" -> Optional.of(excludedSecurities);
            case "Price" -> Optional.of(price);
            case "ComponentInCash" -> Optional.of(componentInCash);
            case "ExcludedValue" -> Optional.of(excludedValue);
            case "NumberOfCertificates" -> Optional.of(numberOfCertificates);
            case "TheoreticalPrice" -> Optional.of(theoreticalPrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CatalogSentForInstrumentsBelongingToCapitalTracsMessage message)) {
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
        if (!(other instanceof CatalogSentForInstrumentsBelongingToCapitalTracsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
