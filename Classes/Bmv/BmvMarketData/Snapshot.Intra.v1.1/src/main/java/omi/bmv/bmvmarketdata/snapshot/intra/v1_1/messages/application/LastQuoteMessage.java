package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.DirectionOfTheBidField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.InstrumentNumberField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.OriginField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.PriceRateField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TypeOfTradingField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.VolumeLongField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.PrintOptions;

/**
 * Represents the LastQuoteMessage message from the Snapshot protocol.
 *
 * <p>Message sent by instrument when the best bid is modified in the electronic book by the Origin Exchange; denotes the side that is modified, the sale or the purchase.</p>
 */
public final class LastQuoteMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Last Quote Message";

    /**
     * Always zero
     */
    private final InstrumentNumberField instrumentNumber = new InstrumentNumberField();

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     */
    private final OriginField origin = new OriginField();

    /**
     * Traded volume
     */
    private final VolumeLongField volumeLong = new VolumeLongField();

    /**
     * Operation registry price
     */
    private final PriceRateField priceRate = new PriceRateField();

    /**
     * C- Purchase V-Sale
     */
    private final DirectionOfTheBidField directionOfTheBid = new DirectionOfTheBidField();

    /**
     * See Catalogue of Type of BIVA operations on the Connections and Appendix document
     */
    private final TypeOfTradingField typeOfTrading = new TypeOfTradingField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentNumber, origin, volumeLong, priceRate, directionOfTheBid, typeOfTrading);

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
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the Origin field
     */
    public OriginField origin() {
        return origin;
    }

    /**
     * Traded volume
     *
     * @return the VolumeLong field
     */
    public VolumeLongField volumeLong() {
        return volumeLong;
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
     * C- Purchase V-Sale
     *
     * @return the DirectionOfTheBid field
     */
    public DirectionOfTheBidField directionOfTheBid() {
        return directionOfTheBid;
    }

    /**
     * See Catalogue of Type of BIVA operations on the Connections and Appendix document
     *
     * @return the TypeOfTrading field
     */
    public TypeOfTradingField typeOfTrading() {
        return typeOfTrading;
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
        if (!origin.parse(data, cursor)) {
            return false;
        }
        cursor += OriginField.BYTE_LENGTH;
        if (!volumeLong.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeLongField.BYTE_LENGTH;
        if (!priceRate.parse(data, cursor)) {
            return false;
        }
        cursor += PriceRateField.BYTE_LENGTH;
        if (!directionOfTheBid.parse(data, cursor)) {
            return false;
        }
        cursor += DirectionOfTheBidField.BYTE_LENGTH;
        return typeOfTrading.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentNumber.encode(data, cursor);
        cursor = origin.encode(data, cursor);
        cursor = volumeLong.encode(data, cursor);
        cursor = priceRate.encode(data, cursor);
        cursor = directionOfTheBid.encode(data, cursor);
        cursor = typeOfTrading.encode(data, cursor);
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
            case "Origin" -> Optional.of(origin);
            case "VolumeLong" -> Optional.of(volumeLong);
            case "PriceRate" -> Optional.of(priceRate);
            case "DirectionOfTheBid" -> Optional.of(directionOfTheBid);
            case "TypeOfTrading" -> Optional.of(typeOfTrading);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LastQuoteMessage message)) {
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
        if (!(other instanceof LastQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
