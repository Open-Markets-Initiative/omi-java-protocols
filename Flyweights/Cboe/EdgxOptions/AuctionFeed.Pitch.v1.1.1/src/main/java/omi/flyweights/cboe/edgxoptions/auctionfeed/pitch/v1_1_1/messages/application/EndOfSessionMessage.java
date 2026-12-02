package omi.flyweights.cboe.edgxoptions.auctionfeed.pitch.v1_1_1.messages.application;

import omi.flyweights.cboe.edgxoptions.auctionfeed.pitch.v1_1_1.types.Codec;
import omi.flyweights.cboe.edgxoptions.auctionfeed.pitch.v1_1_1.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.auctionfeed.pitch.v1_1_1.types.Message;

/**
 * Represents the EndOfSessionMessage message from the AuctionFeed protocol.
 *
 * <p>
 * The Width Update message is used to communicate opening quote width multiplier. This message will be sent at the beginning of the day for all underlyings and in the event that the exchange decides to change the quote width multiplier on a per underlying basis.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfSessionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Session Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfSessionMessage() {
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
     * Nanosecond offset from last unit timestamp
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
