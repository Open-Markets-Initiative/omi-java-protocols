package omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.BaseCurrencyField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.CommodityCodeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.CommodityIdField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.CommodityNameField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.DecimalInUnderlyingPriceField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.EffectiveTomorrowField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.IsinCodeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.NominalValueField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.UnderlyingCodeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.UnderlyingPriceUnitField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.fields.UnderlyingTypeField;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.Field;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.Message;
import omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.PrintOptions;

/**
 * Represents the CommodityDefinitionMessage message from the StandardRefresh protocol.
 *
 * <p>Describes individual commodities available from the OMD-D system</p>
 */
public final class CommodityDefinitionMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 90;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Commodity Definition Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 88, 2 };

    /**
     * Numerical identifier of the Underlying This
     */
    private final CommodityCodeField commodityCode = new CommodityCodeField();

    /**
     * Number of implicit decimals in the underlying
     */
    private final DecimalInUnderlyingPriceField decimalInUnderlyingPrice = new DecimalInUnderlyingPriceField();

    /**
     * A code which uniquely identifies a specific
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * underlying The representation of the
     */
    private final BaseCurrencyField baseCurrency = new BaseCurrencyField();

    /**
     * The price unit for the underlying
     */
    private final UnderlyingPriceUnitField underlyingPriceUnit = new UnderlyingPriceUnitField();

    /**
     * Descriptive Name of the underlying
     */
    private final CommodityNameField commodityName = new CommodityNameField();

    /**
     * Nominal Value of the Commodity
     */
    private final NominalValueField nominalValue = new NominalValueField();

    /**
     * Underlying Code of the Commodity
     */
    private final UnderlyingCodeField underlyingCode = new UnderlyingCodeField();

    /**
     * Type of the underlying
     */
    private final UnderlyingTypeField underlyingType = new UnderlyingTypeField();

    /**
     * This declaration is for series to be traded the
     */
    private final EffectiveTomorrowField effectiveTomorrow = new EffectiveTomorrowField();

    /**
     * Commodity ID of the underlying
     */
    private final CommodityIdField commodityId = new CommodityIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(commodityCode, decimalInUnderlyingPrice, isinCode, baseCurrency, underlyingPriceUnit, commodityName, nominalValue, underlyingCode, underlyingType, effectiveTomorrow, commodityId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Numerical identifier of the Underlying This
     *
     * @return the CommodityCode field
     */
    public CommodityCodeField commodityCode() {
        return commodityCode;
    }

    /**
     * Number of implicit decimals in the underlying
     *
     * @return the DecimalInUnderlyingPrice field
     */
    public DecimalInUnderlyingPriceField decimalInUnderlyingPrice() {
        return decimalInUnderlyingPrice;
    }

    /**
     * A code which uniquely identifies a specific
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * underlying The representation of the
     *
     * @return the BaseCurrency field
     */
    public BaseCurrencyField baseCurrency() {
        return baseCurrency;
    }

    /**
     * The price unit for the underlying
     *
     * @return the UnderlyingPriceUnit field
     */
    public UnderlyingPriceUnitField underlyingPriceUnit() {
        return underlyingPriceUnit;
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
     * Nominal Value of the Commodity
     *
     * @return the NominalValue field
     */
    public NominalValueField nominalValue() {
        return nominalValue;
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
     * This declaration is for series to be traded the
     *
     * @return the EffectiveTomorrow field
     */
    public EffectiveTomorrowField effectiveTomorrow() {
        return effectiveTomorrow;
    }

    /**
     * Commodity ID of the underlying
     *
     * @return the CommodityId field
     */
    public CommodityIdField commodityId() {
        return commodityId;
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
        if (!decimalInUnderlyingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalInUnderlyingPriceField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!baseCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += BaseCurrencyField.BYTE_LENGTH;
        if (!underlyingPriceUnit.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingPriceUnitField.BYTE_LENGTH;
        if (!commodityName.parse(data, cursor)) {
            return false;
        }
        cursor += CommodityNameField.BYTE_LENGTH;
        if (!nominalValue.parse(data, cursor)) {
            return false;
        }
        cursor += NominalValueField.BYTE_LENGTH;
        if (!underlyingCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingCodeField.BYTE_LENGTH;
        if (!underlyingType.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingTypeField.BYTE_LENGTH;
        if (!effectiveTomorrow.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveTomorrowField.BYTE_LENGTH;
        if (!commodityId.parse(data, cursor)) {
            return false;
        }
        cursor += CommodityIdField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = commodityCode.encode(data, cursor);
        cursor = decimalInUnderlyingPrice.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = baseCurrency.encode(data, cursor);
        cursor = underlyingPriceUnit.encode(data, cursor);
        cursor = commodityName.encode(data, cursor);
        cursor = nominalValue.encode(data, cursor);
        cursor = underlyingCode.encode(data, cursor);
        cursor = underlyingType.encode(data, cursor);
        cursor = effectiveTomorrow.encode(data, cursor);
        cursor = commodityId.encode(data, cursor);
        if (buffer != null && buffer.length >= 90) {
            System.arraycopy(buffer, 88, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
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
            case "DecimalInUnderlyingPrice" -> Optional.of(decimalInUnderlyingPrice);
            case "IsinCode" -> Optional.of(isinCode);
            case "BaseCurrency" -> Optional.of(baseCurrency);
            case "UnderlyingPriceUnit" -> Optional.of(underlyingPriceUnit);
            case "CommodityName" -> Optional.of(commodityName);
            case "NominalValue" -> Optional.of(nominalValue);
            case "UnderlyingCode" -> Optional.of(underlyingCode);
            case "UnderlyingType" -> Optional.of(underlyingType);
            case "EffectiveTomorrow" -> Optional.of(effectiveTomorrow);
            case "CommodityId" -> Optional.of(commodityId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CommodityDefinitionMessage message)) {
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
        if (!(other instanceof CommodityDefinitionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
