package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Message;

/**
 * Represents the SnapshotTrailerMessage message from the MarketDataApi protocol.
 *
 * <p>
 * SnapshotTrailerMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotTrailerMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Trailer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 8;

    /**
     * Where {@link #incrementSeqNum()} starts, from the message's start.
     */
    public static final int INCREMENT_SEQ_NUM_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotTrailerMessage() {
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
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * incrementSeqNum
     *
     * @return the value
     */
    public long incrementSeqNum() {
        return Codec.getLongLE(buffer, offset + INCREMENT_SEQ_NUM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", incrementSeqNum=").append(incrementSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
