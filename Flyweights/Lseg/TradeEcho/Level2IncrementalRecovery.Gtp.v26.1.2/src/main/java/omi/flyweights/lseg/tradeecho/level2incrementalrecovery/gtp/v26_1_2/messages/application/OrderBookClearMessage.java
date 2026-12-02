package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.messages.application;

import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.enums.OrderBookType;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.enums.SourceVenue;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.types.Codec;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.types.Flyweight;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.types.Message;

/**
 * Represents the OrderBookClearMessage message from the Level2IncrementalRecovery protocol.
 *
 * <p>
 * Sent to instruct recipients to remove all quotes from the book for the specified instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookClearMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Clear Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 8;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 10;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookClearMessage() {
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
     * Venue from which market data is received for the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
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
     * Only considered if the Request Level is 0. If specified, only data related to the specified order book type is provided. If not specified, data for all available book types for the instrument are provided.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Only considered if the Request Level is 0. If specified, only data related to the specified order book type is provided. If not specified, data for all available book types for the instrument are provided.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
