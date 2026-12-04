package omi.bmv.bmvmarketdata.product37.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.DateAndHourField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.DirectionField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.FolioField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.IdInstrumentField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.OperationTypeField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.ParticipantField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.PriceField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.fields.VolumeField;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.types.PrintOptions;

/**
 * Represents the OrderAditionMessage message from the Product37 protocol.
 *
 * <p>When the order is accepted by the BMV central system, this message is disseminated to the relevant media.</p>
 */
public final class OrderAditionMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Adition Message";

    /**
     * Unique code during instrument life
     */
    private final IdInstrumentField idInstrument = new IdInstrumentField();

    /**
     * Date and time for the order adition
     */
    private final DateAndHourField dateAndHour = new DateAndHourField();

    /**
     * Assigned number to the order when registered
     */
    private final FolioField folio = new FolioField();

    /**
     * C - Bid V - Ask
     */
    private final DirectionField direction = new DirectionField();

    /**
     * Order Volume
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Order price
     */
    private final PriceField price = new PriceField();

    /**
     * Short key of participant (empty field)
     */
    private final ParticipantField participant = new ParticipantField();

    /**
     * Operation type, see operation type table in page 2
     */
    private final OperationTypeField operationType = new OperationTypeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(idInstrument, dateAndHour, folio, direction, volume, price, participant, operationType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique code during instrument life
     *
     * @return the IdInstrument field
     */
    public IdInstrumentField idInstrument() {
        return idInstrument;
    }

    /**
     * Date and time for the order adition
     *
     * @return the DateAndHour field
     */
    public DateAndHourField dateAndHour() {
        return dateAndHour;
    }

    /**
     * Assigned number to the order when registered
     *
     * @return the Folio field
     */
    public FolioField folio() {
        return folio;
    }

    /**
     * C - Bid V - Ask
     *
     * @return the Direction field
     */
    public DirectionField direction() {
        return direction;
    }

    /**
     * Order Volume
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Order price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Short key of participant (empty field)
     *
     * @return the Participant field
     */
    public ParticipantField participant() {
        return participant;
    }

    /**
     * Operation type, see operation type table in page 2
     *
     * @return the OperationType field
     */
    public OperationTypeField operationType() {
        return operationType;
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
        if (!idInstrument.parse(data, cursor)) {
            return false;
        }
        cursor += IdInstrumentField.BYTE_LENGTH;
        if (!dateAndHour.parse(data, cursor)) {
            return false;
        }
        cursor += DateAndHourField.BYTE_LENGTH;
        if (!folio.parse(data, cursor)) {
            return false;
        }
        cursor += FolioField.BYTE_LENGTH;
        if (!direction.parse(data, cursor)) {
            return false;
        }
        cursor += DirectionField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!participant.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantField.BYTE_LENGTH;
        return operationType.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = idInstrument.encode(data, cursor);
        cursor = dateAndHour.encode(data, cursor);
        cursor = folio.encode(data, cursor);
        cursor = direction.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = participant.encode(data, cursor);
        cursor = operationType.encode(data, cursor);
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
            case "IdInstrument" -> Optional.of(idInstrument);
            case "DateAndHour" -> Optional.of(dateAndHour);
            case "Folio" -> Optional.of(folio);
            case "Direction" -> Optional.of(direction);
            case "Volume" -> Optional.of(volume);
            case "Price" -> Optional.of(price);
            case "Participant" -> Optional.of(participant);
            case "OperationType" -> Optional.of(operationType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderAditionMessage message)) {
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
        if (!(other instanceof OrderAditionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
