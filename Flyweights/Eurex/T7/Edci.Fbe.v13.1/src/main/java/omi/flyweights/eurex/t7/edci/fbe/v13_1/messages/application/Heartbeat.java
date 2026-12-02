package omi.flyweights.eurex.t7.edci.fbe.v13_1.messages.application;

import omi.flyweights.eurex.t7.edci.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v13_1.types.Message;

/**
 * Represents the Heartbeat message from the Edci protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Heartbeat extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Heartbeat";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Heartbeat() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
