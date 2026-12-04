package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application;

import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Codec;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Flyweight;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;

/**
 * Represents the ReRequestMessage message from the MarketData protocol.
 *
 * <p>
 * Re-Request of 59 messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Re Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #fromSequence()} starts, from the message's start.
     */
    public static final int FROM_SEQUENCE_OFFSET = 0;

    /**
     * Where {@link #toSequence()} starts, from the message's start.
     */
    public static final int TO_SEQUENCE_OFFSET = 4;

    /**
     * Where {@link #marketShardNumberI()} starts, from the message's start.
     */
    public static final int MARKET_SHARD_NUMBER_I_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReRequestMessage() {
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
     * From this sequence number.
     *
     * @return the value
     */
    public int fromSequence() {
        return Codec.getIntLE(buffer, offset + FROM_SEQUENCE_OFFSET);
    }

    /**
     * To this sequence number.
     *
     * @return the value
     */
    public int toSequence() {
        return Codec.getIntLE(buffer, offset + TO_SEQUENCE_OFFSET);
    }

    /**
     * Indicates the market shard number on which you would like to re-request data from.
     *
     * @return the value
     */
    public int marketShardNumberI() {
        return Codec.getIntLE(buffer, offset + MARKET_SHARD_NUMBER_I_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("fromSequence=").append(fromSequence());
        builder.append(", toSequence=").append(toSequence());
        builder.append(", marketShardNumberI=").append(marketShardNumberI());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
