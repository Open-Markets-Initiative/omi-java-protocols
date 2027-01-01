package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.Message;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.TextView;

/**
 * Represents the MassCancelResponseMessage message from the Otto protocol.
 *
 * <p>
 * Mass Cancel Response is sent out upon completion of processing of a valid Mass Cancel Request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 8;

    /**
     * Where {@link #clRequestId()} starts, from the message's start.
     */
    public static final int CL_REQUEST_ID_OFFSET = 12;

    /**
     * Where {@link #numCanceled()} starts, from the message's start.
     */
    public static final int NUM_CANCELED_OFFSET = 28;

    /**
     * Where {@link #numPending()} starts, from the message's start.
     */
    public static final int NUM_PENDING_OFFSET = 32;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clRequestIdView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelResponseMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client's identifier of the request. It is echoed back with either Mass Cancel Response or Reject
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clRequestId() {
        return clRequestIdView.wrap(buffer, offset + CL_REQUEST_ID_OFFSET);
    }

    /**
     * Number of order canceled
     *
     * @return the value
     */
    public long numCanceled() {
        return Codec.getIntBE(buffer, offset + NUM_CANCELED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of order where cancelation is pending due to paused instrument state
     *
     * @return the value
     */
    public long numPending() {
        return Codec.getIntBE(buffer, offset + NUM_PENDING_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", firmId=").append(firmId());
        builder.append(", clRequestId=").append(clRequestId());
        builder.append(", numCanceled=").append(numCanceled());
        builder.append(", numPending=").append(numPending());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
