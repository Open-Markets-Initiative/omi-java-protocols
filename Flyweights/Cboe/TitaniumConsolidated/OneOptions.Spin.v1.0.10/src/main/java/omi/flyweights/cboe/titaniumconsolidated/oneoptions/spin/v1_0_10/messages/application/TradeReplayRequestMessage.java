package omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.types.Message;

/**
 * Represents the TradeReplayRequestMessage message from the OneOptions protocol.
 *
 * <p>
 * The Trade Replay Request message is used by a user's process to request transmission of all Trade and Trade Break messages previously emitted by this unit prior to receiving the user's Trade Replay Request message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReplayRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Replay Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReplayRequestMessage() {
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
     * Spin is available which is current through this sequence number.
     *
     * @return the value
     */
    public long sequence() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequence=").append(sequence());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
