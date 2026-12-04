package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.fields.ConditionField;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.fields.NanosecondsField;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.fields.PriceShortField;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.fields.PriorityCustomerSizeShortField;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.fields.SizeShortField;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.fields.StrategyIdField;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Field;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Message;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.PrintOptions;

/**
 * Represents the ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>This is the message format that will be used to disseminate each side of the Sapphire Complex Top of Market for strategies with low Net Price and small aggregate Sapphire Best Bid or Offer (SBBO) size. Sapphire Complex Top of Market on Offer side.</p>
 */
public final class ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'o';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Complex Top Of Market Best Bid Or Offer Compact Format Offer Message";

    /**
     * Time at which this product is added/updated on Sapphire system today.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * Sapphire Strategy ID is assigned per trading day and is valid only for that day.
     */
    private final StrategyIdField strategyId = new StrategyIdField();

    /**
     * Sapphire Best price at the time stated in Timestamp and side specified in Message Type. The net limit price for the strategy.
     */
    private final PriceShortField priceShort = new PriceShortField();

    /**
     * Aggregate size at Sapphire Best Price at the time stated in Timestamp and side specified in Message Type
     */
    private final SizeShortField sizeShort = new SizeShortField();

    /**
     * Aggregate size of Priority Customer contracts at Sapphire Best Price for the Complex Strategy
     */
    private final PriorityCustomerSizeShortField priorityCustomerSizeShort = new PriorityCustomerSizeShortField();

    /**
     * Top of Strategy Market Quote Conditions
     */
    private final ConditionField condition = new ConditionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, strategyId, priceShort, sizeShort, priorityCustomerSizeShort, condition);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time at which this product is added/updated on Sapphire system today.
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * Sapphire Strategy ID is assigned per trading day and is valid only for that day.
     *
     * @return the StrategyId field
     */
    public StrategyIdField strategyId() {
        return strategyId;
    }

    /**
     * Sapphire Best price at the time stated in Timestamp and side specified in Message Type. The net limit price for the strategy.
     *
     * @return the PriceShort field
     */
    public PriceShortField priceShort() {
        return priceShort;
    }

    /**
     * Aggregate size at Sapphire Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the SizeShort field
     */
    public SizeShortField sizeShort() {
        return sizeShort;
    }

    /**
     * Aggregate size of Priority Customer contracts at Sapphire Best Price for the Complex Strategy
     *
     * @return the PriorityCustomerSizeShort field
     */
    public PriorityCustomerSizeShortField priorityCustomerSizeShort() {
        return priorityCustomerSizeShort;
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the Condition field
     */
    public ConditionField condition() {
        return condition;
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
        if (!strategyId.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyIdField.BYTE_LENGTH;
        if (!priceShort.parse(data, cursor)) {
            return false;
        }
        cursor += PriceShortField.BYTE_LENGTH;
        if (!sizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += SizeShortField.BYTE_LENGTH;
        if (!priorityCustomerSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += PriorityCustomerSizeShortField.BYTE_LENGTH;
        return condition.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = strategyId.encode(data, cursor);
        cursor = priceShort.encode(data, cursor);
        cursor = sizeShort.encode(data, cursor);
        cursor = priorityCustomerSizeShort.encode(data, cursor);
        cursor = condition.encode(data, cursor);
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
            case "StrategyId" -> Optional.of(strategyId);
            case "PriceShort" -> Optional.of(priceShort);
            case "SizeShort" -> Optional.of(sizeShort);
            case "PriorityCustomerSizeShort" -> Optional.of(priorityCustomerSizeShort);
            case "Condition" -> Optional.of(condition);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage message)) {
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
        if (!(other instanceof ComplexTopOfMarketBestBidOrOfferCompactFormatOfferMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
