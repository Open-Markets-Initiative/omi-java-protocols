package omi.nasdaq.index.gids.itch.v1_0_i.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.BrandField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.CurrencyField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.FinancialProductTypeField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.InstrumentIdField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NanosecondsField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.SeriesField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.SettlementTypeField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.SettlementValueField;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Field;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.nasdaq.index.gids.itch.v1_0_i.types.PrintOptions;

/**
 * Represents the SettlementValueMessage message from the Gids protocol.
 *
 * <p>Sends the official settlement price and settlement session used to settle cash derivatives on financial products when they expire.</p>
 */
public final class SettlementValueMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'A';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Settlement Value Message";

    /**
     * Reflects nanosecond portion of timestamp.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     */
    private final FinancialProductTypeField financialProductType = new FinancialProductTypeField();

    /**
     * The Index brand name for the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final BrandField brand = new BrandField();

    /**
     * The Index series identifier for the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final SeriesField series = new SeriesField();

    /**
     * The instrument identifier for the Index.
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * The current calculated settlement value for the instrument ID.
     */
    private final SettlementValueField settlementValue = new SettlementValueField();

    /**
     * The Index Settlement Type for the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final SettlementTypeField settlementType = new SettlementTypeField();

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, financialProductType, brand, series, instrumentId, settlementValue, settlementType, currency);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Reflects nanosecond portion of timestamp.
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the FinancialProductType field
     */
    public FinancialProductTypeField financialProductType() {
        return financialProductType;
    }

    /**
     * The Index brand name for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the Brand field
     */
    public BrandField brand() {
        return brand;
    }

    /**
     * The Index series identifier for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the Series field
     */
    public SeriesField series() {
        return series;
    }

    /**
     * The instrument identifier for the Index.
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * The current calculated settlement value for the instrument ID.
     *
     * @return the SettlementValue field
     */
    public SettlementValueField settlementValue() {
        return settlementValue;
    }

    /**
     * The Index Settlement Type for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the SettlementType field
     */
    public SettlementTypeField settlementType() {
        return settlementType;
    }

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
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
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!financialProductType.parse(data, cursor)) {
            return false;
        }
        cursor += FinancialProductTypeField.BYTE_LENGTH;
        if (!brand.parse(data, cursor)) {
            return false;
        }
        cursor += BrandField.BYTE_LENGTH;
        if (!series.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!settlementValue.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementValueField.BYTE_LENGTH;
        if (!settlementType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementTypeField.BYTE_LENGTH;
        return currency.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = financialProductType.encode(data, cursor);
        cursor = brand.encode(data, cursor);
        cursor = series.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = settlementValue.encode(data, cursor);
        cursor = settlementType.encode(data, cursor);
        cursor = currency.encode(data, cursor);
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
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "FinancialProductType" -> Optional.of(financialProductType);
            case "Brand" -> Optional.of(brand);
            case "Series" -> Optional.of(series);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "SettlementValue" -> Optional.of(settlementValue);
            case "SettlementType" -> Optional.of(settlementType);
            case "Currency" -> Optional.of(currency);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SettlementValueMessage message)) {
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
        if (!(other instanceof SettlementValueMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
