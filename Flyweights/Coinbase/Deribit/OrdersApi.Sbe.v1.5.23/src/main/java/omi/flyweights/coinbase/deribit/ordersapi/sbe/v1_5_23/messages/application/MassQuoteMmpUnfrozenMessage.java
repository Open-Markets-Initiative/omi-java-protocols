package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Message;

/**
 * Represents the MassQuoteMmpUnfrozenMessage message from the OrdersApi protocol.
 *
 * <p>
 * MassQuoteMmpUnfrozenMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteMmpUnfrozenMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Mmp Unfrozen Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #mmpGroupId()} starts, from the message's start.
     */
    public static final int MMP_GROUP_ID_OFFSET = 16;

    /**
     * Where {@link #correlationIdOptional()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OPTIONAL_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteMmpUnfrozenMessage() {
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
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * execId
     *
     * @return the value
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * mmpGroupId
     *
     * @return the value
     */
    public long mmpGroupId() {
        return Codec.getLongLE(buffer, offset + MMP_GROUP_ID_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationIdOptional() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OPTIONAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", execId=").append(execId());
        builder.append(", mmpGroupId=").append(mmpGroupId());
        builder.append(", correlationIdOptional=").append(correlationIdOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
