package omi.flyweights.jpx.nseequities.marketbyorder.flex.v1_3.messages.application;

import omi.flyweights.jpx.nseequities.marketbyorder.flex.v1_3.types.Codec;
import omi.flyweights.jpx.nseequities.marketbyorder.flex.v1_3.types.Flyweight;
import omi.flyweights.jpx.nseequities.marketbyorder.flex.v1_3.types.Message;

/**
 * Represents the SecondsTimestampMessage message from the MarketByOrder protocol.
 *
 * <p>
 * Provides information about the time of processing on the Trading Server to the nearest second. Always delivered at the time the information is generated, except for Reset and Communication Control. Only one tag is delivered per process and stored at the top of the first packet.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecondsTimestampMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Seconds Timestamp Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #timeSeconds()} starts, from the message's start.
     */
    public static final int TIME_SECONDS_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecondsTimestampMessage() {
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
     * Set to UNIX time (seconds since 1970-01-01 00:00:00 UTC)
     *
     * @return the value
     */
    public long timeSeconds() {
        return Codec.getIntBE(buffer, offset + TIME_SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeSeconds=").append(timeSeconds());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
