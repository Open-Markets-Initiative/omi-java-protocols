package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums.PendingReason;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.TextView;

/**
 * Represents the PendingResponseMessage message from the Otto protocol.
 *
 * <p>
 * A Pending Response is sent by OTTO when a Request cannot be immediately, fully processed or validated, and indicates that the final status of the Request is not yet known (typically, any Request for a pending instrument). It is eventually followed by the Notification associated with the Request or a Reject.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PendingResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Pending Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 12;

    /**
     * Where {@link #pendingMsgType()} starts, from the message's start.
     */
    public static final int PENDING_MSG_TYPE_OFFSET = 16;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 17;

    /**
     * Where {@link #pendingReason()} starts, from the message's start.
     */
    public static final int PENDING_REASON_OFFSET = 33;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clOrdIdView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PendingResponseMessage() {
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
     * Instrument ID, as specified by Option Directory notifications
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of the message placed in pending state
     *
     * @return the character
     */
    public char pendingMsgType() {
        return (char) (buffer.getByte(offset + PENDING_MSG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * See Client Order Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * A=Request In Progress
     *
     * @return the value, or null when the protocol declares none for {@link #pendingReasonRaw()}
     */
    public PendingReason pendingReason() {
        return PendingReason.get(pendingReasonRaw());
    }

    /**
     * A=Request In Progress
     *
     * @return the value as it was sent
     */
    public char pendingReasonRaw() {
        return (char) (buffer.getByte(offset + PENDING_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", firmId=").append(firmId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", pendingMsgType=").append(pendingMsgType());
        builder.append(", clOrdId=").append(clOrdId());
        PendingReason pendingReason = pendingReason();
        if (pendingReason == null) {
            builder.append(", pendingReason=").append(pendingReasonRaw());
        }
        else {
            builder.append(", pendingReason=").append(pendingReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
