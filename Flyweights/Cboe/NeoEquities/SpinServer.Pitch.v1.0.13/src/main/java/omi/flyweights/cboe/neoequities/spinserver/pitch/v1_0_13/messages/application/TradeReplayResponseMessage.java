package omi.flyweights.cboe.neoequities.spinserver.pitch.v1_0_13.messages.application;

import omi.flyweights.cboe.neoequities.spinserver.pitch.v1_0_13.enums.Status;
import omi.flyweights.cboe.neoequities.spinserver.pitch.v1_0_13.types.Codec;
import omi.flyweights.cboe.neoequities.spinserver.pitch.v1_0_13.types.Flyweight;
import omi.flyweights.cboe.neoequities.spinserver.pitch.v1_0_13.types.Message;

/**
 * Represents the TradeReplayResponseMessage message from the SpinServer protocol.
 *
 * <p>
 * Indicates whether a spin will be sent in response to a Member's Trade Replay Request message.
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
     * Where {@link #tradeCount()} starts, from the message's start.
     */
    public static final int TRADE_COUNT_OFFSET = 4;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 12;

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
     * Number of Trade, Trade Break, and Trade Correction messages which will be contained in this spin.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeCount() {
        return Codec.getLongLE(buffer, offset + TRADE_COUNT_OFFSET);
    }

    /**
     * Accepted or reason for reject.
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Accepted or reason for reject.
     *
     * @return the value as it was sent
     */
    public char statusRaw() {
        return (char) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequence=").append(sequence());
        builder.append(", tradeCount=").append(Long.toUnsignedString(tradeCount()));
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
