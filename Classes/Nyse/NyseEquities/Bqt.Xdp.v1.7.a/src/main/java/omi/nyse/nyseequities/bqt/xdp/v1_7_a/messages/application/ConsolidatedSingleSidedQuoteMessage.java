package omi.nyse.nyseequities.bqt.xdp.v1_7_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.MarketIdField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.PriceField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.QuoteConditionField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.RetailPricingIndicatorField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.SideField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.SymbolIndexField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.SymbolSeqNumberField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.fields.VolumeField;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.types.Field;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.types.Message;
import omi.nyse.nyseequities.bqt.xdp.v1_7_a.types.PrintOptions;

/**
 * Represents the ConsolidatedSingleSidedQuoteMessage message from the Bqt protocol.
 *
 * <p>This message is sent when an event causes a change in only one side of a BBO.</p>
 */
public final class ConsolidatedSingleSidedQuoteMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Consolidated Single Sided Quote Message";

    /**
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * The unique ID of this message in the sequence of messages published for this specific symbol.
     */
    private final SymbolSeqNumberField symbolSeqNumber = new SymbolSeqNumberField();

    /**
     * The side of the order
     */
    private final SideField side = new SideField();

    /**
     * The price. Use the PriceScaleCode in the Symbol Mapping msg). See the XDP Common Client Specification.
     */
    private final PriceField price = new PriceField();

    /**
     * The order quantity in shares.
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Quote Condition value
     */
    private final QuoteConditionField quoteCondition = new QuoteConditionField();

    /**
     * Retail Pricing Indicator
     */
    private final RetailPricingIndicatorField retailPricingIndicator = new RetailPricingIndicatorField();

    /**
     * ID of the Originating Market
     */
    private final MarketIdField marketId = new MarketIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, symbolSeqNumber, side, price, volume, quoteCondition, retailPricingIndicator, marketId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * The unique ID of this message in the sequence of messages published for this specific symbol.
     *
     * @return the SymbolSeqNumber field
     */
    public SymbolSeqNumberField symbolSeqNumber() {
        return symbolSeqNumber;
    }

    /**
     * The side of the order
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * The price. Use the PriceScaleCode in the Symbol Mapping msg). See the XDP Common Client Specification.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * The order quantity in shares.
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Quote Condition value
     *
     * @return the QuoteCondition field
     */
    public QuoteConditionField quoteCondition() {
        return quoteCondition;
    }

    /**
     * Retail Pricing Indicator
     *
     * @return the RetailPricingIndicator field
     */
    public RetailPricingIndicatorField retailPricingIndicator() {
        return retailPricingIndicator;
    }

    /**
     * ID of the Originating Market
     *
     * @return the MarketId field
     */
    public MarketIdField marketId() {
        return marketId;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!symbolSeqNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolSeqNumberField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!quoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteConditionField.BYTE_LENGTH;
        if (!retailPricingIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RetailPricingIndicatorField.BYTE_LENGTH;
        return marketId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = symbolSeqNumber.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = quoteCondition.encode(data, cursor);
        cursor = retailPricingIndicator.encode(data, cursor);
        cursor = marketId.encode(data, cursor);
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
            case "SymbolSeqNumber" -> Optional.of(symbolSeqNumber);
            case "Side" -> Optional.of(side);
            case "Price" -> Optional.of(price);
            case "Volume" -> Optional.of(volume);
            case "QuoteCondition" -> Optional.of(quoteCondition);
            case "RetailPricingIndicator" -> Optional.of(retailPricingIndicator);
            case "MarketId" -> Optional.of(marketId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ConsolidatedSingleSidedQuoteMessage message)) {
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
        if (!(other instanceof ConsolidatedSingleSidedQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
