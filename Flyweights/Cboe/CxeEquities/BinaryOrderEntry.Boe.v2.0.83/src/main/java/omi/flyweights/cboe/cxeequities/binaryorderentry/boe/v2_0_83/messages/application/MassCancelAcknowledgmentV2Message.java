package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application;

import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.Codec;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.Flyweight;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.TextView;

/**
 * Represents the MassCancelAcknowledgmentV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Mass Cancel Acknowledgment V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelAcknowledgmentV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Acknowledgment V 2 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 8;

    /**
     * Where {@link #cancelledOrderCount()} starts, from the message's start.
     */
    public static final int CANCELLED_ORDER_COUNT_OFFSET = 28;

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelAcknowledgmentV2Message() {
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
     * The time the event occurred in the Cboe match- ing engine (not the time the message was sent). Nanosecond precision.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Mass Cancel Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView massCancelId() {
        return massCancelIdView.wrap(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * Number of orders cancelled. This field corre- sponds to CancelledOrderCount (7696) in Cboe FIX.
     *
     * @return the value
     */
    public long cancelledOrderCount() {
        return Codec.getIntLE(buffer, offset + CANCELLED_ORDER_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", massCancelId=").append(massCancelId());
        builder.append(", cancelledOrderCount=").append(cancelledOrderCount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
