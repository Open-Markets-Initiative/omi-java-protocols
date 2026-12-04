package omi.gpw.bondspot.pricesandtrades.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.HighestPriceField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.LowestPriceField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.PriceField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.PriceScaleCodeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.SystemIdField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.TypeOfPriceField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.VariationLastPriceField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.VariationScaleCodeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.types.Field;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.types.Message;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.types.PrintOptions;

/**
 * Represents the PriceUpdateMessage message from the PricesAndTrades protocol.
 *
 * <p>The Price update message contains a bid price or an ask price in case of alternative indicative price (AIP), or the modification of the last reference price on a given instrument</p>
 */
public final class PriceUpdateMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Price Update Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 36, 2 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the Trade generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * Last Price of the trading day (To be calculated with the ScaleCode)
     */
    private final PriceField price = new PriceField();

    /**
     * Highest Price traded during the day(To be calculated with the PriceScaleCode)
     */
    private final HighestPriceField highestPrice = new HighestPriceField();

    /**
     * Lowest Price traded during the day(To be calculated with the PriceScaleCode)
     */
    private final LowestPriceField lowestPrice = new LowestPriceField();

    /**
     * Percentage variation of Last Traded Price to last reference price (signed) (To be calculated with the VariationScaleCode)
     */
    private final VariationLastPriceField variationLastPrice = new VariationLastPriceField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Market- Code identifying the type of price that is updated
     */
    private final TypeOfPriceField typeOfPrice = new TypeOfPriceField();

    /**
     * Applicable to all prices in the message except for the field "Price"
     */
    private final PriceScaleCodeField priceScaleCode = new PriceScaleCodeField();

    /**
     * To be combined with VariationLastPrice
     */
    private final VariationScaleCodeField variationScaleCode = new VariationScaleCodeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, sourceSeqNum, price, highestPrice, lowestPrice, variationLastPrice, systemId, sourceTimeMicroSecs, typeOfPrice, priceScaleCode, variationScaleCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the Trade generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * Last Price of the trading day (To be calculated with the ScaleCode)
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Highest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the HighestPrice field
     */
    public HighestPriceField highestPrice() {
        return highestPrice;
    }

    /**
     * Lowest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the LowestPrice field
     */
    public LowestPriceField lowestPrice() {
        return lowestPrice;
    }

    /**
     * Percentage variation of Last Traded Price to last reference price (signed) (To be calculated with the VariationScaleCode)
     *
     * @return the VariationLastPrice field
     */
    public VariationLastPriceField variationLastPrice() {
        return variationLastPrice;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Number of micro seconds
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * Market- Code identifying the type of price that is updated
     *
     * @return the TypeOfPrice field
     */
    public TypeOfPriceField typeOfPrice() {
        return typeOfPrice;
    }

    /**
     * Applicable to all prices in the message except for the field "Price"
     *
     * @return the PriceScaleCode field
     */
    public PriceScaleCodeField priceScaleCode() {
        return priceScaleCode;
    }

    /**
     * To be combined with VariationLastPrice
     *
     * @return the VariationScaleCode field
     */
    public VariationScaleCodeField variationScaleCode() {
        return variationScaleCode;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!highestPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighestPriceField.BYTE_LENGTH;
        if (!lowestPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowestPriceField.BYTE_LENGTH;
        if (!variationLastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += VariationLastPriceField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!typeOfPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfPriceField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!priceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PriceScaleCodeField.BYTE_LENGTH;
        return variationScaleCode.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = highestPrice.encode(data, cursor);
        cursor = lowestPrice.encode(data, cursor);
        cursor = variationLastPrice.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = typeOfPrice.encode(data, cursor);
        if (buffer != null && buffer.length >= 38) {
            System.arraycopy(buffer, 36, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = priceScaleCode.encode(data, cursor);
        cursor = variationScaleCode.encode(data, cursor);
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceTime" -> Optional.of(sourceTime);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "Price" -> Optional.of(price);
            case "HighestPrice" -> Optional.of(highestPrice);
            case "LowestPrice" -> Optional.of(lowestPrice);
            case "VariationLastPrice" -> Optional.of(variationLastPrice);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "TypeOfPrice" -> Optional.of(typeOfPrice);
            case "PriceScaleCode" -> Optional.of(priceScaleCode);
            case "VariationScaleCode" -> Optional.of(variationScaleCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof PriceUpdateMessage message)) {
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
        if (!(other instanceof PriceUpdateMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
