package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.Message;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.TextView;

/**
 * Represents the ResetOptionsFillProtectionRejectMessage message from the OrdersApi protocol.
 *
 * <p>
 * ResetOptionsFillProtectionRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResetOptionsFillProtectionRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reset Options Fill Protection Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 8;

    /**
     * Where {@link #errorMessage()} starts, from the message's start.
     */
    public static final int ERROR_MESSAGE_OFFSET = 16;

    private final TextView errorMessageView = new TextView(32, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResetOptionsFillProtectionRejectMessage() {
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
     * Nanoseconds since epoch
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
     * errorMessage
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView errorMessage() {
        return errorMessageView.wrap(buffer, offset + ERROR_MESSAGE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", errorMessage=").append(errorMessage());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
