package omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.enums.Direction;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.TextView;

/**
 * Represents the RegistrationOfOrderMessage message from the Product27 protocol.
 *
 * <p>
 * When the order is accepted by the central system of the BMV or BIVA, this message is sent to the appropriate media.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RegistrationOfOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Registration Of Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #dateAndTime()} starts, from the message's start.
     */
    public static final int DATE_AND_TIME_OFFSET = 5;

    /**
     * Where {@link #consecutiveNumber()} starts, from the message's start.
     */
    public static final int CONSECUTIVE_NUMBER_OFFSET = 13;

    /**
     * Where {@link #direction()} starts, from the message's start.
     */
    public static final int DIRECTION_OFFSET = 21;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 22;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #participant()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OFFSET = 38;

    private final TextView participantView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RegistrationOfOrderMessage() {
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
     * Sole code throughout the life on the instrument
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * M-BMV
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * M-BMV
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Date and time when the order was registered
     *
     * @return the value
     */
    public long dateAndTime() {
        return Codec.getLongBE(buffer, offset + DATE_AND_TIME_OFFSET);
    }

    /**
     * Consecutive Number Assigned to the order when it is recorded
     *
     * @return the value
     */
    public long consecutiveNumber() {
        return Codec.getLongBE(buffer, offset + CONSECUTIVE_NUMBER_OFFSET);
    }

    /**
     * C- Purchase V- Sale
     *
     * @return the value, or null when the protocol declares none for {@link #directionRaw()}
     */
    public Direction direction() {
        return Direction.get(directionRaw());
    }

    /**
     * C- Purchase V- Sale
     *
     * @return the value as it was sent
     */
    public char directionRaw() {
        return (char) (buffer.getByte(offset + DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Maximum volume to be traded
     *
     * @return the value
     */
    public long volume() {
        return Codec.getLongBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Market price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Short key of the aggressive Brokerage House (only when the order comes from BIVA)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participant() {
        return participantView.wrap(buffer, offset + PARTICIPANT_OFFSET);
    }

    /**
     * Short key of the aggressive Brokerage House (only when the order comes from BIVA)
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
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", dateAndTime=").append(dateAndTime());
        builder.append(", consecutiveNumber=").append(consecutiveNumber());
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
