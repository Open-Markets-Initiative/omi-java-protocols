package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.messages.application;

import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.enums.PurgeRejectReason;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.types.Codec;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.types.Flyweight;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.types.Message;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.types.TextView;

/**
 * Represents the PurgeRejectedUsEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Purge Rejected message is sent in response to a Purge Orders message to indicate that the mass cancellation cannot occur
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PurgeRejectedUsEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Purge Rejected Us Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 91;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 10;

    /**
     * Where {@link #purgeRejectReason()} starts, from the message's start.
     */
    public static final int PURGE_REJECT_REASON_OFFSET = 30;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 31;

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PurgeRejectedUsEquitiesV() {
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
     * Total number of messages received by the order handler which have not yet been acknowledged by the matching engine
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * Transaction Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Copied from the MassCancelID passed on the original Purge Orders message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView massCancelId() {
        return massCancelIdView.wrap(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * Single character code for a purge rejection reason
     *
     * @return the value, or null when the protocol declares none for {@link #purgeRejectReasonRaw()}
     */
    public PurgeRejectReason purgeRejectReason() {
        return PurgeRejectReason.get(purgeRejectReasonRaw());
    }

    /**
     * Single character code for a purge rejection reason
     *
     * @return the value as it was sent
     */
    public char purgeRejectReasonRaw() {
        return (char) (buffer.getByte(offset + PURGE_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Human readable text with more information about the reject reason
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", massCancelId=").append(massCancelId());
        PurgeRejectReason purgeRejectReason = purgeRejectReason();
        if (purgeRejectReason == null) {
            builder.append(", purgeRejectReason=").append(purgeRejectReasonRaw());
        }
        else {
            builder.append(", purgeRejectReason=").append(purgeRejectReason.name());
        }
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
