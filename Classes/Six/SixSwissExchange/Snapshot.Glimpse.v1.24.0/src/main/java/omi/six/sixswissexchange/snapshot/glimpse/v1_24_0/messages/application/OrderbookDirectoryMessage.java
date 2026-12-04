package omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.CurrencyField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.DelistingDateField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.DelistingTimeField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.GroupField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.IsinField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.MinimumQuantityField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.OrderbookField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.PriceDecimalsField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.PriceTickTableIdField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.PriceTypeField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.QodPriceDecimalsField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.QuantityTickTableIdField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.ReferenceExchangeField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.SecurityExchangeField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.fields.TimestampField;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Field;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Message;
import omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.PrintOptions;

/**
 * Represents the OrderbookDirectoryMessage message from the Snapshot protocol.
 *
 * <p>Provides the basic reference data for the active Orderbooks for a specific OBM partition</p>
 */
public final class OrderbookDirectoryMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'R';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Orderbook Directory Message";

    /**
     * Nanoseconds since last Time Stamp Seconds Message
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     */
    private final OrderbookField orderbook = new OrderbookField();

    /**
     * Indicates U ('per unit' price type) or P (price as percentage)
     */
    private final PriceTypeField priceType = new PriceTypeField();

    /**
     * ISIN code
     */
    private final IsinField isin = new IsinField();

    /**
     * Trading currency
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * Id for symbol grouping (board level only); left blank if at system level
     */
    private final GroupField group = new GroupField();

    /**
     * Minimum Quantity
     */
    private final MinimumQuantityField minimumQuantity = new MinimumQuantityField();

    /**
     * Indicates the Tick Size Table Id
     */
    private final QuantityTickTableIdField quantityTickTableId = new QuantityTickTableIdField();

    /**
     * Indicates the Tick Size Table Id
     */
    private final PriceTickTableIdField priceTickTableId = new PriceTickTableIdField();

    /**
     * Price Decimals
     */
    private final PriceDecimalsField priceDecimals = new PriceDecimalsField();

    /**
     * YYYYMMDD; 0 represents no delisting date
     */
    private final DelistingDateField delistingDate = new DelistingDateField();

    /**
     * HHMMSS; ignore if delisting date is 0
     */
    private final DelistingTimeField delistingTime = new DelistingTimeField();

    /**
     * Price Decimals for QOD book; 0x7FFFFFFF if the security has no QOD book
     */
    private final QodPriceDecimalsField qodPriceDecimals = new QodPriceDecimalsField();

    /**
     * MIC of the SIX trading venue of the security
     */
    private final SecurityExchangeField securityExchange = new SecurityExchangeField();

    /**
     * MIC of the primary listing venue of the security; spaces unless an ETF multi-currency security trades in QOD
     */
    private final ReferenceExchangeField referenceExchange = new ReferenceExchangeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, orderbook, priceType, isin, currency, group, minimumQuantity, quantityTickTableId, priceTickTableId, priceDecimals, delistingDate, delistingTime, qodPriceDecimals, securityExchange, referenceExchange);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds since last Time Stamp Seconds Message
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     *
     * @return the Orderbook field
     */
    public OrderbookField orderbook() {
        return orderbook;
    }

    /**
     * Indicates U ('per unit' price type) or P (price as percentage)
     *
     * @return the PriceType field
     */
    public PriceTypeField priceType() {
        return priceType;
    }

    /**
     * ISIN code
     *
     * @return the Isin field
     */
    public IsinField isin() {
        return isin;
    }

    /**
     * Trading currency
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
    }

    /**
     * Id for symbol grouping (board level only); left blank if at system level
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Minimum Quantity
     *
     * @return the MinimumQuantity field
     */
    public MinimumQuantityField minimumQuantity() {
        return minimumQuantity;
    }

    /**
     * Indicates the Tick Size Table Id
     *
     * @return the QuantityTickTableId field
     */
    public QuantityTickTableIdField quantityTickTableId() {
        return quantityTickTableId;
    }

    /**
     * Indicates the Tick Size Table Id
     *
     * @return the PriceTickTableId field
     */
    public PriceTickTableIdField priceTickTableId() {
        return priceTickTableId;
    }

    /**
     * Price Decimals
     *
     * @return the PriceDecimals field
     */
    public PriceDecimalsField priceDecimals() {
        return priceDecimals;
    }

    /**
     * YYYYMMDD; 0 represents no delisting date
     *
     * @return the DelistingDate field
     */
    public DelistingDateField delistingDate() {
        return delistingDate;
    }

    /**
     * HHMMSS; ignore if delisting date is 0
     *
     * @return the DelistingTime field
     */
    public DelistingTimeField delistingTime() {
        return delistingTime;
    }

    /**
     * Price Decimals for QOD book; 0x7FFFFFFF if the security has no QOD book
     *
     * @return the QodPriceDecimals field
     */
    public QodPriceDecimalsField qodPriceDecimals() {
        return qodPriceDecimals;
    }

    /**
     * MIC of the SIX trading venue of the security
     *
     * @return the SecurityExchange field
     */
    public SecurityExchangeField securityExchange() {
        return securityExchange;
    }

    /**
     * MIC of the primary listing venue of the security; spaces unless an ETF multi-currency security trades in QOD
     *
     * @return the ReferenceExchange field
     */
    public ReferenceExchangeField referenceExchange() {
        return referenceExchange;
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!orderbook.parse(data, cursor)) {
            return false;
        }
        cursor += OrderbookField.BYTE_LENGTH;
        if (!priceType.parse(data, cursor)) {
            return false;
        }
        cursor += PriceTypeField.BYTE_LENGTH;
        if (!isin.parse(data, cursor)) {
            return false;
        }
        cursor += IsinField.BYTE_LENGTH;
        if (!currency.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyField.BYTE_LENGTH;
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!minimumQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumQuantityField.BYTE_LENGTH;
        if (!quantityTickTableId.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityTickTableIdField.BYTE_LENGTH;
        if (!priceTickTableId.parse(data, cursor)) {
            return false;
        }
        cursor += PriceTickTableIdField.BYTE_LENGTH;
        if (!priceDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += PriceDecimalsField.BYTE_LENGTH;
        if (!delistingDate.parse(data, cursor)) {
            return false;
        }
        cursor += DelistingDateField.BYTE_LENGTH;
        if (!delistingTime.parse(data, cursor)) {
            return false;
        }
        cursor += DelistingTimeField.BYTE_LENGTH;
        if (!qodPriceDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += QodPriceDecimalsField.BYTE_LENGTH;
        if (!securityExchange.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityExchangeField.BYTE_LENGTH;
        return referenceExchange.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = orderbook.encode(data, cursor);
        cursor = priceType.encode(data, cursor);
        cursor = isin.encode(data, cursor);
        cursor = currency.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = minimumQuantity.encode(data, cursor);
        cursor = quantityTickTableId.encode(data, cursor);
        cursor = priceTickTableId.encode(data, cursor);
        cursor = priceDecimals.encode(data, cursor);
        cursor = delistingDate.encode(data, cursor);
        cursor = delistingTime.encode(data, cursor);
        cursor = qodPriceDecimals.encode(data, cursor);
        cursor = securityExchange.encode(data, cursor);
        cursor = referenceExchange.encode(data, cursor);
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
            case "Timestamp" -> Optional.of(timestampField);
            case "Orderbook" -> Optional.of(orderbook);
            case "PriceType" -> Optional.of(priceType);
            case "Isin" -> Optional.of(isin);
            case "Currency" -> Optional.of(currency);
            case "Group" -> Optional.of(group);
            case "MinimumQuantity" -> Optional.of(minimumQuantity);
            case "QuantityTickTableId" -> Optional.of(quantityTickTableId);
            case "PriceTickTableId" -> Optional.of(priceTickTableId);
            case "PriceDecimals" -> Optional.of(priceDecimals);
            case "DelistingDate" -> Optional.of(delistingDate);
            case "DelistingTime" -> Optional.of(delistingTime);
            case "QodPriceDecimals" -> Optional.of(qodPriceDecimals);
            case "SecurityExchange" -> Optional.of(securityExchange);
            case "ReferenceExchange" -> Optional.of(referenceExchange);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderbookDirectoryMessage message)) {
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
        if (!(other instanceof OrderbookDirectoryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
