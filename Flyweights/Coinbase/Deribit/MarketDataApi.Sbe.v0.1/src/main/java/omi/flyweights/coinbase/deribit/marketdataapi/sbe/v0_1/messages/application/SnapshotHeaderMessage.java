package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Message;

/**
 * Represents the SnapshotHeaderMessage message from the MarketDataApi protocol.
 *
 * <p>
 * SnapshotHeaderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotHeaderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Header Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #incrementalTimestamp()} starts, from the message's start.
     */
    public static final int INCREMENTAL_TIMESTAMP_OFFSET = 8;

    /**
     * Where {@link #incrementalSeqNum()} starts, from the message's start.
     */
    public static final int INCREMENTAL_SEQ_NUM_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotHeaderMessage() {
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
     * incrementalTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long incrementalTimestamp() {
        return Codec.getLongLE(buffer, offset + INCREMENTAL_TIMESTAMP_OFFSET);
    }

    /**
     * incrementalSeqNum
     *
     * @return the value
     */
    public long incrementalSeqNum() {
        return Codec.getLongLE(buffer, offset + INCREMENTAL_SEQ_NUM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", incrementalTimestamp=").append(incrementalTimestamp());
        builder.append(", incrementalSeqNum=").append(incrementalSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
