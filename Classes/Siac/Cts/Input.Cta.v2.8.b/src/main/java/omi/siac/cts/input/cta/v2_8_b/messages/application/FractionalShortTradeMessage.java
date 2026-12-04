package omi.siac.cts.input.cta.v2_8_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.siac.cts.input.cta.v2_8_b.fields.FractionalTradeVolumeShortField;
import omi.siac.cts.input.cta.v2_8_b.fields.SaleConditionCategoryField;
import omi.siac.cts.input.cta.v2_8_b.fields.SaleConditionShortField;
import omi.siac.cts.input.cta.v2_8_b.fields.SecuritySymbolShortField;
import omi.siac.cts.input.cta.v2_8_b.fields.TradePriceShortField;
import omi.siac.cts.input.cta.v2_8_b.types.Field;
import omi.siac.cts.input.cta.v2_8_b.types.Message;
import omi.siac.cts.input.cta.v2_8_b.types.PrintOptions;

/**
 * Represents the FractionalShortTradeMessage message from the Input protocol.
 *
 * <p>Reports trade information with fractional volume when the trade meets all criteria for the compact Short format; otherwise the Long Trade or Fractional Long Trade message is used.</p>
 */
public final class FractionalShortTradeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Fractional Short Trade Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 13, 3 };

    /**
     * Left justified, space-filled. Short form security symbol used in Short Trade messages
     */
    private final SecuritySymbolShortField securitySymbolShort = new SecuritySymbolShortField();

    /**
     * Sale Condition for Short-form messages. Must belong to the Sale Condition Category given in the message
     */
    private final SaleConditionShortField saleConditionShort = new SaleConditionShortField();

    /**
     * Identifies the Sale Condition Category level associated with a Short Trade
     */
    private final SaleConditionCategoryField saleConditionCategory = new SaleConditionCategoryField();

    /**
     * Monetary value of an individual share at the time of the trade (short form). Implied 2 decimal places
     */
    private final TradePriceShortField tradePriceShort = new TradePriceShortField();

    /**
     * Total number of shares (represented in fraction) traded in a single transaction (short form). Implied 6 decimal places
     */
    private final FractionalTradeVolumeShortField fractionalTradeVolumeShort = new FractionalTradeVolumeShortField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(securitySymbolShort, saleConditionShort, saleConditionCategory, tradePriceShort, fractionalTradeVolumeShort);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Left justified, space-filled. Short form security symbol used in Short Trade messages
     *
     * @return the SecuritySymbolShort field
     */
    public SecuritySymbolShortField securitySymbolShort() {
        return securitySymbolShort;
    }

    /**
     * Sale Condition for Short-form messages. Must belong to the Sale Condition Category given in the message
     *
     * @return the SaleConditionShort field
     */
    public SaleConditionShortField saleConditionShort() {
        return saleConditionShort;
    }

    /**
     * Identifies the Sale Condition Category level associated with a Short Trade
     *
     * @return the SaleConditionCategory field
     */
    public SaleConditionCategoryField saleConditionCategory() {
        return saleConditionCategory;
    }

    /**
     * Monetary value of an individual share at the time of the trade (short form). Implied 2 decimal places
     *
     * @return the TradePriceShort field
     */
    public TradePriceShortField tradePriceShort() {
        return tradePriceShort;
    }

    /**
     * Total number of shares (represented in fraction) traded in a single transaction (short form). Implied 6 decimal places
     *
     * @return the FractionalTradeVolumeShort field
     */
    public FractionalTradeVolumeShortField fractionalTradeVolumeShort() {
        return fractionalTradeVolumeShort;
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
        if (!securitySymbolShort.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolShortField.BYTE_LENGTH;
        if (!saleConditionShort.parse(data, cursor)) {
            return false;
        }
        cursor += SaleConditionShortField.BYTE_LENGTH;
        if (!saleConditionCategory.parse(data, cursor)) {
            return false;
        }
        cursor += SaleConditionCategoryField.BYTE_LENGTH;
        if (!tradePriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += TradePriceShortField.BYTE_LENGTH;
        if (!fractionalTradeVolumeShort.parse(data, cursor)) {
            return false;
        }
        cursor += FractionalTradeVolumeShortField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = securitySymbolShort.encode(data, cursor);
        cursor = saleConditionShort.encode(data, cursor);
        cursor = saleConditionCategory.encode(data, cursor);
        cursor = tradePriceShort.encode(data, cursor);
        cursor = fractionalTradeVolumeShort.encode(data, cursor);
        if (buffer != null && buffer.length >= 16) {
            System.arraycopy(buffer, 13, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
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
            case "SecuritySymbolShort" -> Optional.of(securitySymbolShort);
            case "SaleConditionShort" -> Optional.of(saleConditionShort);
            case "SaleConditionCategory" -> Optional.of(saleConditionCategory);
            case "TradePriceShort" -> Optional.of(tradePriceShort);
            case "FractionalTradeVolumeShort" -> Optional.of(fractionalTradeVolumeShort);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FractionalShortTradeMessage message)) {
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
        if (!(other instanceof FractionalShortTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
