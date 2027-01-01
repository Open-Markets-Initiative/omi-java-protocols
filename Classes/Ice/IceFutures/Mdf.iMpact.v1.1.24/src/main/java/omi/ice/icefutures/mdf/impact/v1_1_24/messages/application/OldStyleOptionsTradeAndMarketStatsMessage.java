package omi.ice.icefutures.mdf.impact.v1_1_24.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.EventCodeField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleBlockVolumeField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleEfpVolumeField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleEfsVolumeField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleHighField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleLowField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleOffMarketTradeTypeField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleOptionTypeField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStylePriceField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleStrikePriceField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleTradeIdField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleUnderlyingMarketIdField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.OldStyleVwapField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.QuantityField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.TotalVolumeField;
import omi.ice.icefutures.mdf.impact.v1_1_24.fields.TransactDateTimeField;
import omi.ice.icefutures.mdf.impact.v1_1_24.types.Field;
import omi.ice.icefutures.mdf.impact.v1_1_24.types.Message;
import omi.ice.icefutures.mdf.impact.v1_1_24.types.PrintOptions;

/**
 * Represents the OldStyleOptionsTradeAndMarketStatsMessage message from the Mdf protocol.
 *
 * <p>Old style options markets are not pre-defined and do not have their own market IDs. Deals and market statistics for old style options will be sent out via this message type. These messages can be ignored if clients are not interested in old style options. Currently it is only used for OTC options (except Henry Hub).</p>
 */
public final class OldStyleOptionsTradeAndMarketStatsMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'W';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 83;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Old Style Options Trade And Market Stats Message";

    /**
     * The underlying market ID of this options market
     */
    private final OldStyleUnderlyingMarketIdField oldStyleUnderlyingMarketId = new OldStyleUnderlyingMarketIdField();

    /**
     * Old Style Trade Id
     */
    private final OldStyleTradeIdField oldStyleTradeId = new OldStyleTradeIdField();

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price.
     */
    private final OldStylePriceField oldStylePrice = new OldStylePriceField();

    /**
     * Quantity
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Only for off market trade. The value is ‘ ‘ when it is a regular trade. See Appendix B for the codes and descriptions.
     */
    private final OldStyleOffMarketTradeTypeField oldStyleOffMarketTradeType = new OldStyleOffMarketTradeTypeField();

    /**
     * Deal date time
     */
    private final TransactDateTimeField transactDateTime = new TransactDateTimeField();

    /**
     * ‘1’ – Call, ‘2’ – Put
     */
    private final OldStyleOptionTypeField oldStyleOptionType = new OldStyleOptionTypeField();

    /**
     * NumDecimalsStrikePrice from the underlying market should be applied to get the real strike price
     */
    private final OldStyleStrikePriceField oldStyleStrikePrice = new OldStyleStrikePriceField();

    /**
     * ‘0’ – Normal trade, ‘1’ – Cancelled trade, ‘2’ – Adjusted trade
     */
    private final EventCodeField eventCode = new EventCodeField();

    /**
     * N/A if set to -1
     */
    private final TotalVolumeField totalVolume = new TotalVolumeField();

    /**
     * N/A if set to -1
     */
    private final OldStyleBlockVolumeField oldStyleBlockVolume = new OldStyleBlockVolumeField();

    /**
     * N/A if set to -1
     */
    private final OldStyleEfsVolumeField oldStyleEfsVolume = new OldStyleEfsVolumeField();

    /**
     * N/A if set to -1
     */
    private final OldStyleEfpVolumeField oldStyleEfpVolume = new OldStyleEfpVolumeField();

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price. N/A if set to -1
     */
    private final OldStyleHighField oldStyleHigh = new OldStyleHighField();

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price. N/A if set to -1
     */
    private final OldStyleLowField oldStyleLow = new OldStyleLowField();

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price. N/A if set to -1
     */
    private final OldStyleVwapField oldStyleVwap = new OldStyleVwapField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(oldStyleUnderlyingMarketId, oldStyleTradeId, oldStylePrice, quantity, oldStyleOffMarketTradeType, transactDateTime, oldStyleOptionType, oldStyleStrikePrice, eventCode, totalVolume, oldStyleBlockVolume, oldStyleEfsVolume, oldStyleEfpVolume, oldStyleHigh, oldStyleLow, oldStyleVwap);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The underlying market ID of this options market
     *
     * @return the OldStyleUnderlyingMarketId field
     */
    public OldStyleUnderlyingMarketIdField oldStyleUnderlyingMarketId() {
        return oldStyleUnderlyingMarketId;
    }

    /**
     * Old Style Trade Id
     *
     * @return the OldStyleTradeId field
     */
    public OldStyleTradeIdField oldStyleTradeId() {
        return oldStyleTradeId;
    }

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price.
     *
     * @return the OldStylePrice field
     */
    public OldStylePriceField oldStylePrice() {
        return oldStylePrice;
    }

    /**
     * Quantity
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Only for off market trade. The value is ‘ ‘ when it is a regular trade. See Appendix B for the codes and descriptions.
     *
     * @return the OldStyleOffMarketTradeType field
     */
    public OldStyleOffMarketTradeTypeField oldStyleOffMarketTradeType() {
        return oldStyleOffMarketTradeType;
    }

    /**
     * Deal date time
     *
     * @return the TransactDateTime field
     */
    public TransactDateTimeField transactDateTime() {
        return transactDateTime;
    }

    /**
     * ‘1’ – Call, ‘2’ – Put
     *
     * @return the OldStyleOptionType field
     */
    public OldStyleOptionTypeField oldStyleOptionType() {
        return oldStyleOptionType;
    }

    /**
     * NumDecimalsStrikePrice from the underlying market should be applied to get the real strike price
     *
     * @return the OldStyleStrikePrice field
     */
    public OldStyleStrikePriceField oldStyleStrikePrice() {
        return oldStyleStrikePrice;
    }

    /**
     * ‘0’ – Normal trade, ‘1’ – Cancelled trade, ‘2’ – Adjusted trade
     *
     * @return the EventCode field
     */
    public EventCodeField eventCode() {
        return eventCode;
    }

    /**
     * N/A if set to -1
     *
     * @return the TotalVolume field
     */
    public TotalVolumeField totalVolume() {
        return totalVolume;
    }

    /**
     * N/A if set to -1
     *
     * @return the OldStyleBlockVolume field
     */
    public OldStyleBlockVolumeField oldStyleBlockVolume() {
        return oldStyleBlockVolume;
    }

    /**
     * N/A if set to -1
     *
     * @return the OldStyleEfsVolume field
     */
    public OldStyleEfsVolumeField oldStyleEfsVolume() {
        return oldStyleEfsVolume;
    }

    /**
     * N/A if set to -1
     *
     * @return the OldStyleEfpVolume field
     */
    public OldStyleEfpVolumeField oldStyleEfpVolume() {
        return oldStyleEfpVolume;
    }

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price. N/A if set to -1
     *
     * @return the OldStyleHigh field
     */
    public OldStyleHighField oldStyleHigh() {
        return oldStyleHigh;
    }

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price. N/A if set to -1
     *
     * @return the OldStyleLow field
     */
    public OldStyleLowField oldStyleLow() {
        return oldStyleLow;
    }

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price. N/A if set to -1
     *
     * @return the OldStyleVwap field
     */
    public OldStyleVwapField oldStyleVwap() {
        return oldStyleVwap;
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
        if (!oldStyleUnderlyingMarketId.parse(data, cursor)) {
            return false;
        }
        cursor += OldStyleUnderlyingMarketIdField.BYTE_LENGTH;
        if (!oldStyleTradeId.parse(data, cursor)) {
            return false;
        }
        cursor += OldStyleTradeIdField.BYTE_LENGTH;
        if (!oldStylePrice.parse(data, cursor)) {
            return false;
        }
        cursor += OldStylePriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!oldStyleOffMarketTradeType.parse(data, cursor)) {
            return false;
        }
        cursor += OldStyleOffMarketTradeTypeField.BYTE_LENGTH;
        if (!transactDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactDateTimeField.BYTE_LENGTH;
        if (!oldStyleOptionType.parse(data, cursor)) {
            return false;
        }
        cursor += OldStyleOptionTypeField.BYTE_LENGTH;
        if (!oldStyleStrikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += OldStyleStrikePriceField.BYTE_LENGTH;
        if (!eventCode.parse(data, cursor)) {
            return false;
        }
        cursor += EventCodeField.BYTE_LENGTH;
        if (!totalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeField.BYTE_LENGTH;
        if (!oldStyleBlockVolume.parse(data, cursor)) {
            return false;
        }
        cursor += OldStyleBlockVolumeField.BYTE_LENGTH;
        if (!oldStyleEfsVolume.parse(data, cursor)) {
            return false;
        }
        cursor += OldStyleEfsVolumeField.BYTE_LENGTH;
        if (!oldStyleEfpVolume.parse(data, cursor)) {
            return false;
        }
        cursor += OldStyleEfpVolumeField.BYTE_LENGTH;
        if (!oldStyleHigh.parse(data, cursor)) {
            return false;
        }
        cursor += OldStyleHighField.BYTE_LENGTH;
        if (!oldStyleLow.parse(data, cursor)) {
            return false;
        }
        cursor += OldStyleLowField.BYTE_LENGTH;
        return oldStyleVwap.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = oldStyleUnderlyingMarketId.encode(data, cursor);
        cursor = oldStyleTradeId.encode(data, cursor);
        cursor = oldStylePrice.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = oldStyleOffMarketTradeType.encode(data, cursor);
        cursor = transactDateTime.encode(data, cursor);
        cursor = oldStyleOptionType.encode(data, cursor);
        cursor = oldStyleStrikePrice.encode(data, cursor);
        cursor = eventCode.encode(data, cursor);
        cursor = totalVolume.encode(data, cursor);
        cursor = oldStyleBlockVolume.encode(data, cursor);
        cursor = oldStyleEfsVolume.encode(data, cursor);
        cursor = oldStyleEfpVolume.encode(data, cursor);
        cursor = oldStyleHigh.encode(data, cursor);
        cursor = oldStyleLow.encode(data, cursor);
        cursor = oldStyleVwap.encode(data, cursor);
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
            case "OldStyleUnderlyingMarketId" -> Optional.of(oldStyleUnderlyingMarketId);
            case "OldStyleTradeId" -> Optional.of(oldStyleTradeId);
            case "OldStylePrice" -> Optional.of(oldStylePrice);
            case "Quantity" -> Optional.of(quantity);
            case "OldStyleOffMarketTradeType" -> Optional.of(oldStyleOffMarketTradeType);
            case "TransactDateTime" -> Optional.of(transactDateTime);
            case "OldStyleOptionType" -> Optional.of(oldStyleOptionType);
            case "OldStyleStrikePrice" -> Optional.of(oldStyleStrikePrice);
            case "EventCode" -> Optional.of(eventCode);
            case "TotalVolume" -> Optional.of(totalVolume);
            case "OldStyleBlockVolume" -> Optional.of(oldStyleBlockVolume);
            case "OldStyleEfsVolume" -> Optional.of(oldStyleEfsVolume);
            case "OldStyleEfpVolume" -> Optional.of(oldStyleEfpVolume);
            case "OldStyleHigh" -> Optional.of(oldStyleHigh);
            case "OldStyleLow" -> Optional.of(oldStyleLow);
            case "OldStyleVwap" -> Optional.of(oldStyleVwap);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OldStyleOptionsTradeAndMarketStatsMessage message)) {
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
        if (!(other instanceof OldStyleOptionsTradeAndMarketStatsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
