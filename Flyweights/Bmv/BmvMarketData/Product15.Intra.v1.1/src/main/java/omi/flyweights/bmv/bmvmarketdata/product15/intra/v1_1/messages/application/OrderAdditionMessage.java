package omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.enums.Direction;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.TextView;

/**
 * Represents the OrderAdditionMessage message from the Product15 protocol.
 *
 * <p>
 * The moment an order is being accepted by the BMV central system; this message is diffused to the corresponding media.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAdditionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Addition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #dateAndTime()} starts, from the message's start.
     */
    public static final int DATE_AND_TIME_OFFSET = 4;

    /**
     * Where {@link #number()} starts, from the message's start.
     */
    public static final int NUMBER_OFFSET = 12;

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

    private final TextView participantView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAdditionMessage() {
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
     * Date and time for the addition of order
     *
     * @return the value
     */
    public long dateAndTime() {
        return Codec.getLongBE(buffer, offset + DATE_AND_TIME_OFFSET);
    }

    /**
     * Virtual trade number
     *
     * @return the value
     */
    public int number() {
        return Codec.getIntBE(buffer, offset + NUMBER_OFFSET);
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

    /**
     * Short key of participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participant() {
        return participantView.wrap(buffer, offset + PARTICIPANT_OFFSET);
    }

    /**
     * Short key of participant
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTICIPANT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", dateAndTime=").append(dateAndTime());
        builder.append(", number=").append(number());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
