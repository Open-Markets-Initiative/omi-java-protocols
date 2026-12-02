package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Codec;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Flyweight;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;

/**
 * Represents the TimestampMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * This message is sent to provide the time since Epoch. It should be used in combination with the Timestamp field of individual messages to determine the exact time for each message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TimestampMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Timestamp Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TimestampMessage() {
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
     * Nanoseconds since Epoch.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long nanosecond() {
        return Codec.getLongBE(buffer, offset + NANOSECOND_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
