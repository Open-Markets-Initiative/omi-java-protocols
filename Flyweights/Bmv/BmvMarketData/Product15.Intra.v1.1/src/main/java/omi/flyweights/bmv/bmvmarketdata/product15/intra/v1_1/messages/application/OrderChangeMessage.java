package omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.enums.Direction;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Message;

/**
 * Represents the OrderChangeMessage message from the Product15 protocol.
 *
 * <p>
 * Message sent when the order changes one of its data, the system allocates to it a new priority in the electronic book, the order to be replaced is identified with the original Instrument, Date and Number, the new allocation of priority in the electronic book appears in the New Date and Number fields.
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
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #originalDate()} starts, from the message's start.
     */
    public static final int ORIGINAL_DATE_OFFSET = 4;

    /**
     * Where {@link #originalNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_NUMBER_OFFSET = 12;

    /**
     * Where {@link #newDate()} starts, from the message's start.
     */
    public static final int NEW_DATE_OFFSET = 16;

    /**
     * Where {@link #newNumber()} starts, from the message's start.
     */
    public static final int NEW_NUMBER_OFFSET = 24;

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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Date and time when the order was registered
     *
     * @return the value
     */
    public long originalDate() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_DATE_OFFSET);
    }

    /**
     * Number originally allocated to the order
     *
     * @return the value
     */
    public int originalNumber() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_NUMBER_OFFSET);
    }

    /**
     * New Date and time when the order was registered (Document label: Original date)
     *
     * @return the value
     */
    public long newDate() {
        return Codec.getLongBE(buffer, offset + NEW_DATE_OFFSET);
    }

    /**
     * Number allocated to the new order
     *
     * @return the value
     */
    public int newNumber() {
        return Codec.getIntBE(buffer, offset + NEW_NUMBER_OFFSET);
    }

    /**
     * C - Buy V - Sell
     *
     * @return the value, or null when the protocol declares none for {@link #directionRaw()}
     */
    public Direction direction() {
        return Direction.get(directionRaw());
    }

    /**
     * C - Buy V - Sell
     *
     * @return the value as it was sent
     */
    public char directionRaw() {
        return (char) (buffer.getByte(offset + DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Traded stocks
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Operation price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", originalDate=").append(originalDate());
        builder.append(", originalNumber=").append(originalNumber());
        builder.append(", newDate=").append(newDate());
        builder.append(", newNumber=").append(newNumber());
        Direction direction = direction();
        if (direction == null) {
            builder.append(", direction=").append(directionRaw());
        }
        else {
            builder.append(", direction=").append(direction.name());
        }
        builder.append(", volume=").append(volume());
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
