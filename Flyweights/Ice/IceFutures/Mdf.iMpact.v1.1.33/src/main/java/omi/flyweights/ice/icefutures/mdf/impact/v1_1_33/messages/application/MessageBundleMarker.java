package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.enums.StartOrEnd;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Message;

/**
 * Represents the MessageBundleMarker message from the Mdf protocol.
 *
 * <p>
 * This message indicates where a bundle of messages starts or ends.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MessageBundleMarker extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Message Bundle Marker";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #startOrEnd()} starts, from the message's start.
     */
    public static final int START_OR_END_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MessageBundleMarker() {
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
     * Marker
     *
     * @return the value, or null when the protocol declares none for {@link #startOrEndRaw()}
     */
    public StartOrEnd startOrEnd() {
        return StartOrEnd.get(startOrEndRaw());
    }

    /**
     * Marker
     *
     * @return the value as it was sent
     */
    public char startOrEndRaw() {
        return (char) (buffer.getByte(offset + START_OR_END_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        StartOrEnd startOrEnd = startOrEnd();
        if (startOrEnd == null) {
            builder.append("startOrEnd=").append(startOrEndRaw());
        }
        else {
            builder.append("startOrEnd=").append(startOrEnd.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
