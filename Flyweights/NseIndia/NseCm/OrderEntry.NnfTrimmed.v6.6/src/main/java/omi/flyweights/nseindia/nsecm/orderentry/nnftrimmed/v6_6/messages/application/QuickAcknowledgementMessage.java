package omi.flyweights.nseindia.nsecm.orderentry.nnftrimmed.v6_6.messages.application;

import omi.flyweights.nseindia.nsecm.orderentry.nnftrimmed.v6_6.types.Codec;
import omi.flyweights.nseindia.nsecm.orderentry.nnftrimmed.v6_6.types.Flyweight;
import omi.flyweights.nseindia.nsecm.orderentry.nnftrimmed.v6_6.types.Message;

/**
 * Represents the QuickAcknowledgementMessage message from the OrderEntry protocol.
 *
 * <p>
 * Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuickAcknowledgementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quick Acknowledgement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 12;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 16;

    /**
     * Where {@link #messageLength()} starts, from the message's start.
     */
    public static final int MESSAGE_LENGTH_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuickAcknowledgementMessage() {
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
     * User ID of the user entering the order
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Time stamped at the matching engine, in nanoseconds from January 1 1980 for the transaction codes the appendix lists
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Echo of the value received in the filler or reference field of the order packet
     *
     * @return the value
     */
    public int reference() {
        return Codec.getIntBE(buffer, offset + REFERENCE_OFFSET);
    }

    /**
     * Type of error, zero while sending to the host
     *
     * @return the value
     */
    public short errorCode() {
        return Codec.getShortBE(buffer, offset + ERROR_CODE_OFFSET);
    }

    /**
     * Length of the entire message
     *
     * @return the value
     */
    public short messageLength() {
        return Codec.getShortBE(buffer, offset + MESSAGE_LENGTH_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("traderId=").append(traderId());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", reference=").append(reference());
        builder.append(", errorCode=").append(errorCode());
        builder.append(", messageLength=").append(messageLength());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
