package omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.fields.BaseCurrencyField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.fields.CaCreatedField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.fields.CommodityCodeField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.fields.CommodityIdField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.fields.CommodityNameField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.fields.DecimalInUnderlyingPriceField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.fields.EffectiveTomorrowField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.fields.UnderlyingCodeField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.fields.UnderlyingSourceField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.fields.UnderlyingTypeField;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Field;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.Message;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v2_3.types.PrintOptions;

/**
 * Represents the CommodityDefinition message from the FullTickRetrans protocol.
 *
 * <p>Describes individual commodities available from the OMD-D system</p>
 */
public final class CommodityDefinition implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 89;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Commodity Definition";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 83, 6 };

    /**
     * Numerical identifier of the Underlying
     */
    private final CommodityCodeField commodityCode = new CommodityCodeField();

    /**
     * Descriptive Name of the underlying
     */
    private final CommodityNameField commodityName = new CommodityNameField();

    /**
     * Commodity ID of the underlying
     */
    private final CommodityIdField commodityId = new CommodityIdField();

    /**
     * Underlying Code of the Commodity
     */
    private final UnderlyingCodeField underlyingCode = new UnderlyingCodeField();

    /**
     * Type of the underlying
     */
    private final UnderlyingTypeField underlyingType = new UnderlyingTypeField();

    /**
     * Number of implicit decimals in the underlying price
     */
    private final DecimalInUnderlyingPriceField decimalInUnderlyingPrice = new DecimalInUnderlyingPriceField();

    /**
     * Defines the trading currency
     */
    private final BaseCurrencyField baseCurrency = new BaseCurrencyField();

    /**
     * Underlying Code Reference source
     */
    private final UnderlyingSourceField underlyingSource = new UnderlyingSourceField();

    /**
     * Whether it is created by Capital Adjustment (CA) process
     */
    private final CaCreatedField caCreated = new CaCreatedField();

    /**
     * Declaration for instrument to be traded the next day
     */
    private final EffectiveTomorrowField effectiveTomorrow = new EffectiveTomorrowField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(commodityCode, commodityName, commodityId, underlyingCode, underlyingType, decimalInUnderlyingPrice, baseCurrency, underlyingSource, caCreated, effectiveTomorrow);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Numerical identifier of the Underlying
     *
     * @return the CommodityCode field
     */
    public CommodityCodeField commodityCode() {
        return commodityCode;
    }

    /**
     * Descriptive Name of the underlying
     *
     * @return the CommodityName field
     */
    public CommodityNameField commodityName() {
        return commodityName;
    }

    /**
     * Commodity ID of the underlying
     *
     * @return the CommodityId field
     */
    public CommodityIdField commodityId() {
        return commodityId;
    }

    /**
     * Underlying Code of the Commodity
     *
     * @return the UnderlyingCode field
     */
    public UnderlyingCodeField underlyingCode() {
        return underlyingCode;
    }

    /**
     * Type of the underlying
     *
     * @return the UnderlyingType field
     */
    public UnderlyingTypeField underlyingType() {
        return underlyingType;
    }

    /**
     * Number of implicit decimals in the underlying price
     *
     * @return the DecimalInUnderlyingPrice field
     */
    public DecimalInUnderlyingPriceField decimalInUnderlyingPrice() {
        return decimalInUnderlyingPrice;
    }

    /**
     * Defines the trading currency
     *
     * @return the BaseCurrency field
     */
    public BaseCurrencyField baseCurrency() {
        return baseCurrency;
    }

    /**
     * Underlying Code Reference source
     *
     * @return the UnderlyingSource field
     */
    public UnderlyingSourceField underlyingSource() {
        return underlyingSource;
    }

    /**
     * Whether it is created by Capital Adjustment (CA) process
     *
     * @return the CaCreated field
     */
    public CaCreatedField caCreated() {
        return caCreated;
    }

    /**
     * Declaration for instrument to be traded the next day
     *
     * @return the EffectiveTomorrow field
     */
    public EffectiveTomorrowField effectiveTomorrow() {
        return effectiveTomorrow;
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
        if (!commodityCode.parse(data, cursor)) {
            return false;
        }
        cursor += CommodityCodeField.BYTE_LENGTH;
        if (!commodityName.parse(data, cursor)) {
            return false;
        }
        cursor += CommodityNameField.BYTE_LENGTH;
        if (!commodityId.parse(data, cursor)) {
            return false;
        }
        cursor += CommodityIdField.BYTE_LENGTH;
        if (!underlyingCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingCodeField.BYTE_LENGTH;
        if (!underlyingType.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingTypeField.BYTE_LENGTH;
        if (!decimalInUnderlyingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInUnderlyingPriceField.BYTE_LENGTH;
        if (!baseCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += BaseCurrencyField.BYTE_LENGTH;
        if (!underlyingSource.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSourceField.BYTE_LENGTH;
        if (!caCreated.parse(data, cursor)) {
            return false;
        }
        cursor += CaCreatedField.BYTE_LENGTH;
        if (!effectiveTomorrow.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveTomorrowField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = commodityCode.encode(data, cursor);
        cursor = commodityName.encode(data, cursor);
        cursor = commodityId.encode(data, cursor);
        cursor = underlyingCode.encode(data, cursor);
        cursor = underlyingType.encode(data, cursor);
        cursor = decimalInUnderlyingPrice.encode(data, cursor);
        cursor = baseCurrency.encode(data, cursor);
        cursor = underlyingSource.encode(data, cursor);
        cursor = caCreated.encode(data, cursor);
        cursor = effectiveTomorrow.encode(data, cursor);
        if (buffer != null && buffer.length >= 89) {
            System.arraycopy(buffer, 83, data, cursor, 6); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 6, (byte) 0); // padding
        }
        cursor += 6;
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
            case "CommodityCode" -> Optional.of(commodityCode);
            case "CommodityName" -> Optional.of(commodityName);
            case "CommodityId" -> Optional.of(commodityId);
            case "UnderlyingCode" -> Optional.of(underlyingCode);
            case "UnderlyingType" -> Optional.of(underlyingType);
            case "DecimalInUnderlyingPrice" -> Optional.of(decimalInUnderlyingPrice);
            case "BaseCurrency" -> Optional.of(baseCurrency);
            case "UnderlyingSource" -> Optional.of(underlyingSource);
            case "CaCreated" -> Optional.of(caCreated);
            case "EffectiveTomorrow" -> Optional.of(effectiveTomorrow);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CommodityDefinition message)) {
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
        if (!(other instanceof CommodityDefinition message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
