package omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.enums.Direction;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.enums.OperationType;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Message;

/**
 * Represents the OrderChangeMessage message from the Product37 protocol.
 *
 * <p>
 * Message sent when the order modifies any of its data, the system assigns it a new priority in the electronic book, the order to be replaced is identified with the original Instrument, Date, and Folio, and the new priority assignment in the electronic book appears in the New Date and Folio fields.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #idInstrument()} starts, from the message's start.
     */
    public static final int ID_INSTRUMENT_OFFSET = 0;

    /**
     * Where {@link #originalDate()} starts, from the message's start.
     */
    public static final int ORIGINAL_DATE_OFFSET = 4;

    /**
     * Where {@link #originalFolio()} starts, from the message's start.
     */
    public static final int ORIGINAL_FOLIO_OFFSET = 12;

    /**
     * Where {@link #newDate()} starts, from the message's start.
     */
    public static final int NEW_DATE_OFFSET = 16;

    /**
     * Where {@link #newFolio()} starts, from the message's start.
     */
    public static final int NEW_FOLIO_OFFSET = 24;

    /**
     * Where {@link #direction()} starts, from the message's start.
     */
    public static final int DIRECTION_OFFSET = 28;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 29;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 41;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderChangeMessage() {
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
     * Date and time of the original order
     *
     * @return the value
     */
    public long originalDate() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_DATE_OFFSET);
    }

    /**
     * Folio of the original order
     *
     * @return the value
     */
    public int originalFolio() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_FOLIO_OFFSET);
    }

    /**
     * New date and time of the order
     *
     * @return the value
     */
    public long newDate() {
        return Codec.getLongBE(buffer, offset + NEW_DATE_OFFSET);
    }

    /**
     * New Folio of the order
     *
     * @return the value
     */
    public int newFolio() {
        return Codec.getIntBE(buffer, offset + NEW_FOLIO_OFFSET);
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
        builder.append(", originalDate=").append(originalDate());
        builder.append(", originalFolio=").append(originalFolio());
        builder.append(", newDate=").append(newDate());
        builder.append(", newFolio=").append(newFolio());
        Direction direction = direction();
        if (direction == null) {
            builder.append(", direction=").append(directionRaw());
        }
        else {
            builder.append(", direction=").append(direction.name());
        }
        builder.append(", volume=").append(volume());
        builder.append(", price=").append(price());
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
