package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums.MmpStatusRejectReason;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Message;

/**
 * Represents the GetMassQuoteMmpStatusRejectMessage message from the OrdersApi protocol.
 *
 * <p>
 * GetMassQuoteMmpStatusRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GetMassQuoteMmpStatusRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Get Mass Quote Mmp Status Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 8;

    /**
     * Where {@link #mmpStatusRejectReason()} starts, from the message's start.
     */
    public static final int MMP_STATUS_REJECT_REASON_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GetMassQuoteMmpStatusRejectMessage() {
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
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * reason
     *
     * @return the value, or null when the protocol declares none for {@link #mmpStatusRejectReasonRaw()}
     */
    public MmpStatusRejectReason mmpStatusRejectReason() {
        return MmpStatusRejectReason.get(mmpStatusRejectReasonRaw());
    }

    /**
     * reason
     *
     * @return the value as it was sent
     */
    public byte mmpStatusRejectReasonRaw() {
        return buffer.getByte(offset + MMP_STATUS_REJECT_REASON_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", correlationId=").append(correlationId());
        MmpStatusRejectReason mmpStatusRejectReason = mmpStatusRejectReason();
        if (mmpStatusRejectReason == null) {
            builder.append(", mmpStatusRejectReason=").append(mmpStatusRejectReasonRaw());
        }
        else {
            builder.append(", mmpStatusRejectReason=").append(mmpStatusRejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
