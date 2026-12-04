package omi.bmv.bmvmarketdata.product18.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.FirmField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.IncomeField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.IssuerField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.MaximumVolumeField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.MovementField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.OfferTypeField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.PriceRateField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.RegisteredVolumeField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.SeriesField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.SettlementDateField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.ValueTypeField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.types.PrintOptions;

/**
 * Represents the RegistryOperationsMessage message from the Product18 protocol.
 *
 * <p>Sent whenever there is a debt or capital instrument placement.</p>
 */
public final class RegistryOperationsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Registry Operations Message";

    /**
     * Always zero
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * See the Public Offerings Catalog on the Connections and Appendix document
     */
    private final OfferTypeField offerType = new OfferTypeField();

    /**
     * V-Variable income F-Fixed Income W-Warrants
     */
    private final IncomeField income = new IncomeField();

    /**
     * Value type
     */
    private final ValueTypeField valueType = new ValueTypeField();

    /**
     * Issuers code
     */
    private final IssuerField issuer = new IssuerField();

    /**
     * Series code
     */
    private final SeriesField series = new SeriesField();

    /**
     * Maximum Volume
     */
    private final MaximumVolumeField maximumVolume = new MaximumVolumeField();

    /**
     * Registered Volume
     */
    private final RegisteredVolumeField registeredVolume = new RegisteredVolumeField();

    /**
     * Operation registry price
     */
    private final PriceRateField priceRate = new PriceRateField();

    /**
     * Settlement date
     */
    private final SettlementDateField settlementDate = new SettlementDateField();

    /**
     * Managing Brokerage Firm
     */
    private final FirmField firm = new FirmField();

    /**
     * A-Registry operation U-Operation authorization C-Placement operation B-Delete operation
     */
    private final MovementField movement = new MovementField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, offerType, income, valueType, issuer, series, maximumVolume, registeredVolume, priceRate, settlementDate, firm, movement);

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
     * See the Public Offerings Catalog on the Connections and Appendix document
     *
     * @return the OfferType field
     */
    public OfferTypeField offerType() {
        return offerType;
    }

    /**
     * V-Variable income F-Fixed Income W-Warrants
     *
     * @return the Income field
     */
    public IncomeField income() {
        return income;
    }

    /**
     * Value type
     *
     * @return the ValueType field
     */
    public ValueTypeField valueType() {
        return valueType;
    }

    /**
     * Issuers code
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
     * Maximum Volume
     *
     * @return the MaximumVolume field
     */
    public MaximumVolumeField maximumVolume() {
        return maximumVolume;
    }

    /**
     * Registered Volume
     *
     * @return the RegisteredVolume field
     */
    public RegisteredVolumeField registeredVolume() {
        return registeredVolume;
    }

    /**
     * Operation registry price
     *
     * @return the PriceRate field
     */
    public PriceRateField priceRate() {
        return priceRate;
    }

    /**
     * Settlement date
     *
     * @return the SettlementDate field
     */
    public SettlementDateField settlementDate() {
        return settlementDate;
    }

    /**
     * Managing Brokerage Firm
     *
     * @return the Firm field
     */
    public FirmField firm() {
        return firm;
    }

    /**
     * A-Registry operation U-Operation authorization C-Placement operation B-Delete operation
     *
     * @return the Movement field
     */
    public MovementField movement() {
        return movement;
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
        if (!offerType.parse(data, cursor)) {
            return false;
        }
        cursor += OfferTypeField.BYTE_LENGTH;
        if (!income.parse(data, cursor)) {
            return false;
        }
        cursor += IncomeField.BYTE_LENGTH;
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
        if (!maximumVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumVolumeField.BYTE_LENGTH;
        if (!registeredVolume.parse(data, cursor)) {
            return false;
        }
        cursor += RegisteredVolumeField.BYTE_LENGTH;
        if (!priceRate.parse(data, cursor)) {
            return false;
        }
        cursor += PriceRateField.BYTE_LENGTH;
        if (!settlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementDateField.BYTE_LENGTH;
        if (!firm.parse(data, cursor)) {
            return false;
        }
        cursor += FirmField.BYTE_LENGTH;
        return movement.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = offerType.encode(data, cursor);
        cursor = income.encode(data, cursor);
        cursor = valueType.encode(data, cursor);
        cursor = issuer.encode(data, cursor);
        cursor = series.encode(data, cursor);
        cursor = maximumVolume.encode(data, cursor);
        cursor = registeredVolume.encode(data, cursor);
        cursor = priceRate.encode(data, cursor);
        cursor = settlementDate.encode(data, cursor);
        cursor = firm.encode(data, cursor);
        cursor = movement.encode(data, cursor);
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
            case "OfferType" -> Optional.of(offerType);
            case "Income" -> Optional.of(income);
            case "ValueType" -> Optional.of(valueType);
            case "Issuer" -> Optional.of(issuer);
            case "Series" -> Optional.of(series);
            case "MaximumVolume" -> Optional.of(maximumVolume);
            case "RegisteredVolume" -> Optional.of(registeredVolume);
            case "PriceRate" -> Optional.of(priceRate);
            case "SettlementDate" -> Optional.of(settlementDate);
            case "Firm" -> Optional.of(firm);
            case "Movement" -> Optional.of(movement);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RegistryOperationsMessage message)) {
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
        if (!(other instanceof RegistryOperationsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
