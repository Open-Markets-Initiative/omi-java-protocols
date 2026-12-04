package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_33.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_33.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_33.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_33.types.Message;

/**
 * Represents the HealthStatusMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * HealthStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class HealthStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Health Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public HealthStatusMessage() {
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
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNum() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OFFSET);
    }

    /**
     * eventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", eventTime=").append(eventTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
