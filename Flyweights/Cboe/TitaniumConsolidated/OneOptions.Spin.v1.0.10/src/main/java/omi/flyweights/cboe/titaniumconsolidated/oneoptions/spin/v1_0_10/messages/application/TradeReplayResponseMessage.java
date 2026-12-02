package omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.enums.TradeReplayResponseStatus;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.types.Message;

/**
 * Represents the TradeReplayResponseMessage message from the OneOptions protocol.
 *
 * <p>
 * The Trade Replay Response message is sent in response to a user's Trade Replay Request message indicating whether a spin will be sent.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReplayResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Replay Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 0;

    /**
     * Where {@link #tradeReplayMessageCount()} starts, from the message's start.
     */
    public static final int TRADE_REPLAY_MESSAGE_COUNT_OFFSET = 4;

    /**
     * Where {@link #tradeReplayResponseStatus()} starts, from the message's start.
     */
    public static final int TRADE_REPLAY_RESPONSE_STATUS_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReplayResponseMessage() {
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

    /**
     * Number of Trade and Trade Break messages which will be contained in this spin.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeReplayMessageCount() {
        return Codec.getLongLE(buffer, offset + TRADE_REPLAY_MESSAGE_COUNT_OFFSET);
    }

    /**
     * Accepted or reason for reject.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReplayResponseStatusRaw()}
     */
    public TradeReplayResponseStatus tradeReplayResponseStatus() {
        return TradeReplayResponseStatus.get(tradeReplayResponseStatusRaw());
    }

    /**
     * Accepted or reason for reject.
     *
     * @return the value as it was sent
     */
    public char tradeReplayResponseStatusRaw() {
        return (char) (buffer.getByte(offset + TRADE_REPLAY_RESPONSE_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequence=").append(sequence());
        builder.append(", tradeReplayMessageCount=").append(Long.toUnsignedString(tradeReplayMessageCount()));
        TradeReplayResponseStatus tradeReplayResponseStatus = tradeReplayResponseStatus();
        if (tradeReplayResponseStatus == null) {
            builder.append(", tradeReplayResponseStatus=").append(tradeReplayResponseStatusRaw());
        }
        else {
            builder.append(", tradeReplayResponseStatus=").append(tradeReplayResponseStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
