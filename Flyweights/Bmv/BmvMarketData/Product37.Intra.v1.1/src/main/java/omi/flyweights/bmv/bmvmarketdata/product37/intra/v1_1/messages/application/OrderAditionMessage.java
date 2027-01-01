package omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.enums.Direction;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.enums.OperationType;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.TextView;

/**
 * Represents the OrderAditionMessage message from the Product37 protocol.
 *
 * <p>
 * When the order is accepted by the BMV central system, this message is disseminated to the relevant media.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAditionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Adition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #idInstrument()} starts, from the message's start.
     */
    public static final int ID_INSTRUMENT_OFFSET = 0;

    /**
     * Where {@link #dateAndHour()} starts, from the message's start.
     */
    public static final int DATE_AND_HOUR_OFFSET = 4;

    /**
     * Where {@link #folio()} starts, from the message's start.
     */
    public static final int FOLIO_OFFSET = 12;

    /**
     * Where {@link #direction()} starts, from the message's start.
     */
    public static final int DIRECTION_OFFSET = 16;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 17;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #participant()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OFFSET = 29;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 34;

    private final TextView participantView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAditionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Unique code during instrument life
     *
     * @return the value
     */
    public int idInstrument() {
        return Codec.getIntBE(buffer, offset + ID_INSTRUMENT_OFFSET);
    }

    /**
     * Date and time for the order adition
     *
     * @return the value
     */
    public long dateAndHour() {
        return Codec.getLongBE(buffer, offset + DATE_AND_HOUR_OFFSET);
    }

    /**
     * Assigned number to the order when registered
     *
     * @return the value
     */
    public int folio() {
        return Codec.getIntBE(buffer, offset + FOLIO_OFFSET);
    }

    /**
     * C - Bid V - Ask
     *
     * @return the value, or null when the protocol declares none for {@link #directionRaw()}
     */
    public Direction direction() {
        return Direction.get(directionRaw());
    }

    /**
     * C - Bid V - Ask
     *
     * @return the value as it was sent
     */
    public char directionRaw() {
        return (char) (buffer.getByte(offset + DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Order Volume
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Short key of participant (empty field)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participant() {
        return participantView.wrap(buffer, offset + PARTICIPANT_OFFSET);
    }

    /**
     * Short key of participant (empty field)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTICIPANT_OFFSET);
    }

    /**
     * Operation type, see operation type table in page 2
     *
     * @return the value, or null when the protocol declares none for {@link #operationTypeRaw()}
     */
    public OperationType operationType() {
        return OperationType.get(operationTypeRaw());
    }

    /**
     * Operation type, see operation type table in page 2
     *
     * @return the value as it was sent
     */
    public char operationTypeRaw() {
        return (char) (buffer.getByte(offset + OPERATION_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("idInstrument=").append(idInstrument());
        builder.append(", dateAndHour=").append(dateAndHour());
        builder.append(", folio=").append(folio());
        Direction direction = direction();
        if (direction == null) {
            builder.append(", direction=").append(directionRaw());
        }
        else {
            builder.append(", direction=").append(direction.name());
        }
        builder.append(", volume=").append(volume());
        builder.append(", price=").append(price());
        builder.append(", participant=").append(participant());
        OperationType operationType = operationType();
        if (operationType == null) {
            builder.append(", operationType=").append(operationTypeRaw());
        }
        else {
            builder.append(", operationType=").append(operationType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
