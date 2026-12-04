package omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.CashComponentField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ExcludedSecuritiesField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.ExcludedValueField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.NumberOfCertificatesField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.PriceField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.SecuritiesField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.TheoreticalPriceField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.TracNameField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.TracNumberField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.UnderlyingIssuerField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.fields.UnderlyingSeriesField;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.PrintOptions;

/**
 * Represents the CatalogSentForInstrumentsBelongingToCapitalTracsMessage message from the Product40 protocol.
 *
 * <p>Catalog sent for instruments belonging to capital TRACS</p>
 */
public final class CatalogSentForInstrumentsBelongingToCapitalTracsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 101;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Catalog Sent For Instruments Belonging To Capital Tracs Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 81, 20 };

    /**
     * Unique code during instruments life
     */
    private final TracNumberField tracNumber = new TracNumberField();

    /**
     * Identifies trac name
     */
    private final TracNameField tracName = new TracNameField();

    /**
     * Underlying value issuer code
     */
    private final UnderlyingIssuerField underlyingIssuer = new UnderlyingIssuerField();

    /**
     * Underlying value series code
     */
    private final UnderlyingSeriesField underlyingSeries = new UnderlyingSeriesField();

    /**
     * Number of underlying value certificates
     */
    private final SecuritiesField securities = new SecuritiesField();

    /**
     * Number of excluded underlying value securities
     */
    private final ExcludedSecuritiesField excludedSecurities = new ExcludedSecuritiesField();

    /**
     * Underlying value price
     */
    private final PriceField price = new PriceField();

    /**
     * Cash component by unit
     */
    private final CashComponentField cashComponent = new CashComponentField();

    /**
     * Estimated value of excluded assets by unit
     */
    private final ExcludedValueField excludedValue = new ExcludedValueField();

    /**
     * Number of Certificates by unit
     */
    private final NumberOfCertificatesField numberOfCertificates = new NumberOfCertificatesField();

    /**
     * Theoretical Price by certificate
     */
    private final TheoreticalPriceField theoreticalPrice = new TheoreticalPriceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(tracNumber, tracName, underlyingIssuer, underlyingSeries, securities, excludedSecurities, price, cashComponent, excludedValue, numberOfCertificates, theoreticalPrice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique code during instruments life
     *
     * @return the TracNumber field
     */
    public TracNumberField tracNumber() {
        return tracNumber;
    }

    /**
     * Identifies trac name
     *
     * @return the TracName field
     */
    public TracNameField tracName() {
        return tracName;
    }

    /**
     * Underlying value issuer code
     *
     * @return the UnderlyingIssuer field
     */
    public UnderlyingIssuerField underlyingIssuer() {
        return underlyingIssuer;
    }

    /**
     * Underlying value series code
     *
     * @return the UnderlyingSeries field
     */
    public UnderlyingSeriesField underlyingSeries() {
        return underlyingSeries;
    }

    /**
     * Number of underlying value certificates
     *
     * @return the Securities field
     */
    public SecuritiesField securities() {
        return securities;
    }

    /**
     * Number of excluded underlying value securities
     *
     * @return the ExcludedSecurities field
     */
    public ExcludedSecuritiesField excludedSecurities() {
        return excludedSecurities;
    }

    /**
     * Underlying value price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Cash component by unit
     *
     * @return the CashComponent field
     */
    public CashComponentField cashComponent() {
        return cashComponent;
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
     * Number of Certificates by unit
     *
     * @return the NumberOfCertificates field
     */
    public NumberOfCertificatesField numberOfCertificates() {
        return numberOfCertificates;
    }

    /**
     * Theoretical Price by certificate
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
        if (!tracNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TracNumberField.BYTE_LENGTH;
        if (!tracName.parse(data, cursor)) {
            return false;
        }
        cursor += TracNameField.BYTE_LENGTH;
        if (!underlyingIssuer.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIssuerField.BYTE_LENGTH;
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
        if (!cashComponent.parse(data, cursor)) {
            return false;
        }
        cursor += CashComponentField.BYTE_LENGTH;
        if (!excludedValue.parse(data, cursor)) {
            return false;
        }
        cursor += ExcludedValueField.BYTE_LENGTH;
        if (!numberOfCertificates.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfCertificatesField.BYTE_LENGTH;
        if (!theoreticalPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TheoreticalPriceField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = tracNumber.encode(data, cursor);
        cursor = tracName.encode(data, cursor);
        cursor = underlyingIssuer.encode(data, cursor);
        cursor = underlyingSeries.encode(data, cursor);
        cursor = securities.encode(data, cursor);
        cursor = excludedSecurities.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = cashComponent.encode(data, cursor);
        cursor = excludedValue.encode(data, cursor);
        cursor = numberOfCertificates.encode(data, cursor);
        cursor = theoreticalPrice.encode(data, cursor);
        if (buffer != null && buffer.length >= 101) {
            System.arraycopy(buffer, 81, data, cursor, 20); // padding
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
            case "TracNumber" -> Optional.of(tracNumber);
            case "TracName" -> Optional.of(tracName);
            case "UnderlyingIssuer" -> Optional.of(underlyingIssuer);
            case "UnderlyingSeries" -> Optional.of(underlyingSeries);
            case "Securities" -> Optional.of(securities);
            case "ExcludedSecurities" -> Optional.of(excludedSecurities);
            case "Price" -> Optional.of(price);
            case "CashComponent" -> Optional.of(cashComponent);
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
