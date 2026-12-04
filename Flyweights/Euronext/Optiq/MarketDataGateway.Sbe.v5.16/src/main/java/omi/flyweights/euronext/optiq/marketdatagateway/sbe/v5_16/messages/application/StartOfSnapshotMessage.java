package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_16.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_16.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_16.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_16.types.Message;

/**
 * Represents the StartOfSnapshotMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * StartOfSnapshotMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StartOfSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Start Of Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #lastMdSeqNum()} starts, from the message's start.
     */
    public static final int LAST_MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #snapshotTime()} starts, from the message's start.
     */
    public static final int SNAPSHOT_TIME_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StartOfSnapshotMessage() {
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
     * lastMDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastMdSeqNum() {
        return Codec.getLongLE(buffer, offset + LAST_MD_SEQ_NUM_OFFSET);
    }

    /**
     * snapshotTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long snapshotTime() {
        return Codec.getLongLE(buffer, offset + SNAPSHOT_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastMdSeqNum=").append(Long.toUnsignedString(lastMdSeqNum()));
        builder.append(", snapshotTime=").append(snapshotTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
