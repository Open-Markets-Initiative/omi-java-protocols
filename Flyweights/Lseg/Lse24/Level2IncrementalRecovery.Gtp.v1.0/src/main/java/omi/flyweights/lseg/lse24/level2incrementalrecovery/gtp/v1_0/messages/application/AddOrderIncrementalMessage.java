package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.messages.application;

import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.OrderBookType;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.OrderType;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.Side;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.Codec;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.Flyweight;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.Message;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.TextView;

/**
 * Represents the AddOrderIncrementalMessage message from the Level2IncrementalRecovery protocol.
 *
 * <p>
 * Sent to instruct recipients to add a new displayable order to the retrospective order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderIncrementalMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Incremental Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 17;

    /**
     * The decimal places of {@link #size()}: its raw integer is the value times ten to this power.
     */
    public static final int SIZE_DECIMALS = 8;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 25;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 41;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 49;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 51;

    /**
     * Where {@link #participant()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OFFSET = 52;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 63;

    /**
     * Where {@link #rfqId()} starts, from the message's start.
     */
    public static final int RFQ_ID_OFFSET = 64;

    private final TextView participantView = new TextView(11, (byte) ' ', false, true);

    private final TextView rfqIdView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderIncrementalMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Unique identifier of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Displayed Size of the order.
     *
     * @return the raw integer, the value times ten to the power of SIZE_DECIMALS
     */
    public long size() {
        return Codec.getLongLE(buffer, offset + SIZE_OFFSET);
    }

    /**
     * GTP Instrument identifier if Request Level is 0. Blank if not.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getSignMagnitudeLE(buffer, offset + PRICE_OFFSET, 8);
    }

    /**
     * Transaction execution timestamp as reported by the upstream system.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * Order book the status applies to.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Order book the status applies to.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identity of trading participant that submitted the order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participant() {
        return participantView.wrap(buffer, offset + PARTICIPANT_OFFSET);
    }

    /**
     * Type of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Type of the order.
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Unique ID assigned to a particular RFQ by the system. Only relevant when Order Book Type is 4 = Private RFQ.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rfqId() {
        return rfqIdView.wrap(buffer, offset + RFQ_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", size=").append(Long.toUnsignedString(size()));
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        builder.append(", price=").append(price());
        builder.append(", transactionTime=").append(transactionTime());
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        builder.append(", participant=").append(participant());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", rfqId=").append(rfqId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
