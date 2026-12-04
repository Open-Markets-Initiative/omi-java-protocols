package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ComplexInstrumentSymbolField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.GroupField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.InstrumentIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.MaximumPriceLimitField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.MinimumPriceLimitField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.NumberOfLegsField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ProductIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.TickIncrementIndicatorField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups.LegEntry;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups.LegList;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Field;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.PrintOptions;

/**
 * Represents the ComplexNonFlexInstrumentMessage message from the BinaryRetransmission protocol.
 *
 * <p>Complex Instrument with Non-FLEX Legs</p>
 */
public final class ComplexNonFlexInstrumentMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0019';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 64;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Complex Non Flex Instrument Message";

    /**
     * System-wide unique identifier for the instrument
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Group identification within the Trading Slice
     */
    private final GroupField group = new GroupField();

    /**
     * Exchange code Identifying the instrument
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Exchange defined Complex Instrument Symbology
     */
    private final ComplexInstrumentSymbolField complexInstrumentSymbol = new ComplexInstrumentSymbolField();

    /**
     * Minimum price authorized for the complex order instrument
     */
    private final MinimumPriceLimitField minimumPriceLimit = new MinimumPriceLimitField();

    /**
     * Maximum price authorized for the complex order instrument
     */
    private final MaximumPriceLimitField maximumPriceLimit = new MaximumPriceLimitField();

    /**
     * Defined in Tick Table (refer to Section 5.1)
     */
    private final TickIncrementIndicatorField tickIncrementIndicator = new TickIncrementIndicatorField();

    /**
     * Number of legs of complex order instrument. Range from 2 to 16
     */
    private final NumberOfLegsField numberOfLegs = new NumberOfLegsField();

    /**
     * Leg
     */
    private final LegList leg = new LegList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(productId, group, instrumentId, complexInstrumentSymbol, minimumPriceLimit, maximumPriceLimit, tickIncrementIndicator, numberOfLegs);

    private byte[] buffer;

    private boolean decoded;

    /**
     * System-wide unique identifier for the instrument
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * Group identification within the Trading Slice
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Exchange code Identifying the instrument
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Exchange defined Complex Instrument Symbology
     *
     * @return the ComplexInstrumentSymbol field
     */
    public ComplexInstrumentSymbolField complexInstrumentSymbol() {
        return complexInstrumentSymbol;
    }

    /**
     * Minimum price authorized for the complex order instrument
     *
     * @return the MinimumPriceLimit field
     */
    public MinimumPriceLimitField minimumPriceLimit() {
        return minimumPriceLimit;
    }

    /**
     * Maximum price authorized for the complex order instrument
     *
     * @return the MaximumPriceLimit field
     */
    public MaximumPriceLimitField maximumPriceLimit() {
        return maximumPriceLimit;
    }

    /**
     * Defined in Tick Table (refer to Section 5.1)
     *
     * @return the TickIncrementIndicator field
     */
    public TickIncrementIndicatorField tickIncrementIndicator() {
        return tickIncrementIndicator;
    }

    /**
     * Number of legs of complex order instrument. Range from 2 to 16
     *
     * @return the NumberOfLegs field
     */
    public NumberOfLegsField numberOfLegs() {
        return numberOfLegs;
    }

    /**
     * Leg
     *
     * <p>Encode writes this list's size to the NumberOfLegs field.</p>
     *
     * @return the Leg entries
     */
    public LegList leg() {
        return leg;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + leg.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 4;
        cursor += 2;
        cursor += 4;
        cursor += 30;
        cursor += 8;
        cursor += 8;
        cursor += 2;
        runs.add(cursor).add(5);
        cursor += 5;
        cursor += 1;
        cursor += leg.byteLength();
        return cursor;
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!complexInstrumentSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += ComplexInstrumentSymbolField.BYTE_LENGTH;
        if (!minimumPriceLimit.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumPriceLimitField.BYTE_LENGTH;
        if (!maximumPriceLimit.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumPriceLimitField.BYTE_LENGTH;
        if (!tickIncrementIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += TickIncrementIndicatorField.BYTE_LENGTH;
        cursor += 5; // padding
        if (!numberOfLegs.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfLegsField.BYTE_LENGTH;
        if (!leg.parse(data, cursor, end, numberOfLegs.value())) {
            return false;
        }
        cursor += leg.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (leg.size() > 255) {
            throw new IllegalStateException("leg holds " + leg.size() + " entries, more than its count field can state");
        }
        numberOfLegs.value((short) leg.size());
        int cursor = offset;
        cursor = productId.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = complexInstrumentSymbol.encode(data, cursor);
        cursor = minimumPriceLimit.encode(data, cursor);
        cursor = maximumPriceLimit.encode(data, cursor);
        cursor = tickIncrementIndicator.encode(data, cursor);
        if (buffer != null && buffer.length >= 63) {
            System.arraycopy(buffer, 58, data, cursor, 5); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 5, (byte) 0); // padding
        }
        cursor += 5;
        cursor = numberOfLegs.encode(data, cursor);
        cursor = leg.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        leg.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfLegs && !field.isRecognized()) {
                return false;
            }
        }
        return leg.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfLegs && !field.isValid()) {
                return false;
            }
        }
        if (!leg.isValid()) {
            return false;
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
        if (!productId.isDecoded()) {
            return Optional.of(productId);
        }
        if (!group.isDecoded()) {
            return Optional.of(group);
        }
        if (!instrumentId.isDecoded()) {
            return Optional.of(instrumentId);
        }
        if (!complexInstrumentSymbol.isDecoded()) {
            return Optional.of(complexInstrumentSymbol);
        }
        if (!minimumPriceLimit.isDecoded()) {
            return Optional.of(minimumPriceLimit);
        }
        if (!maximumPriceLimit.isDecoded()) {
            return Optional.of(maximumPriceLimit);
        }
        if (!tickIncrementIndicator.isDecoded()) {
            return Optional.of(tickIncrementIndicator);
        }
        if (!numberOfLegs.isDecoded()) {
            return Optional.of(numberOfLegs);
        }
        if (!leg.isDecoded()) {
            return Optional.of(leg.failedEntry().flatMap(LegEntry::failedAt).orElse(numberOfLegs));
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
            case "ProductId" -> Optional.of(productId);
            case "Group" -> Optional.of(group);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "ComplexInstrumentSymbol" -> Optional.of(complexInstrumentSymbol);
            case "MinimumPriceLimit" -> Optional.of(minimumPriceLimit);
            case "MaximumPriceLimit" -> Optional.of(maximumPriceLimit);
            case "TickIncrementIndicator" -> Optional.of(tickIncrementIndicator);
            case "NumberOfLegs" -> Optional.of(numberOfLegs);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ComplexNonFlexInstrumentMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(leg.diffFields(message.leg));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            leg.toFormattedString(builder, options);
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
        leg.toFormattedString(builder, nested);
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
        if (!(other instanceof ComplexNonFlexInstrumentMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && leg.equals(message.leg);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, leg);
    }
}
