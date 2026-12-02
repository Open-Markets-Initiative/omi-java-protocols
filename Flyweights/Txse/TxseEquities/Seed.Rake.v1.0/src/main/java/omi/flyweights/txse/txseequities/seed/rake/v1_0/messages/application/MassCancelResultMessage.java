package omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Message;

/**
 * Represents the MassCancelResultMessage message from the Seed protocol.
 *
 * <p>
 * Confirms sweep completion. Sent after all affected orders have been canceled.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelResultMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Result Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #massCancelRequestId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_ID_OFFSET = 8;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 16;

    /**
     * Where {@link #canceledCount()} starts, from the message's start.
     */
    public static final int CANCELED_COUNT_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelResultMessage() {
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
     * Unique identifier assigned by the Member for this mass cancel request.
     *
     * @return the value
     */
    public long massCancelRequestId() {
        return Codec.getLongLE(buffer, offset + MASS_CANCEL_REQUEST_ID_OFFSET);
    }

    /**
     * An identifier assigned by the Exchange for this Mass Cancel request.
     *
     * @return the value
     */
    public long massCancelId() {
        return Codec.getLongLE(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * The number of orders canceled from the request.
     *
     * @return the value
     */
    public int canceledCount() {
        return Codec.getIntLE(buffer, offset + CANCELED_COUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", massCancelRequestId=").append(massCancelRequestId());
        builder.append(", massCancelId=").append(massCancelId());
        builder.append(", canceledCount=").append(canceledCount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
