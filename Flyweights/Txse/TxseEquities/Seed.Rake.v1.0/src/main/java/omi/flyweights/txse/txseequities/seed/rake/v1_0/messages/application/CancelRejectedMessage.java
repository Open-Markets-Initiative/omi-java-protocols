package omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_0.enums.CancelRejectedReason;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Message;

/**
 * Represents the CancelRejectedMessage message from the Seed protocol.
 *
 * <p>
 * The requested CancelOrder has been rejected.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #cancelRejectedReason()} starts, from the message's start.
     */
    public static final int CANCEL_REJECTED_REASON_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelRejectedMessage() {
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
     * Transaction time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * The ClOrdId of the order to be canceled.
     *
     * @return the value
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Enum CancelRejectedReason.
     *
     * @return the value, or null when the protocol declares none for {@link #cancelRejectedReasonRaw()}
     */
    public CancelRejectedReason cancelRejectedReason() {
        return CancelRejectedReason.get(cancelRejectedReasonRaw());
    }

    /**
     * Enum CancelRejectedReason.
     *
     * @return the value as it was sent
     */
    public byte cancelRejectedReasonRaw() {
        return buffer.getByte(offset + CANCEL_REJECTED_REASON_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", origClOrdId=").append(origClOrdId());
        CancelRejectedReason cancelRejectedReason = cancelRejectedReason();
        if (cancelRejectedReason == null) {
            builder.append(", cancelRejectedReason=").append(cancelRejectedReasonRaw());
        }
        else {
            builder.append(", cancelRejectedReason=").append(cancelRejectedReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
