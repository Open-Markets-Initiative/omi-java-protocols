package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Message;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.TextView;

/**
 * Represents the OrderRejected message from the GeniumInet protocol.
 *
 * <p>
 * Used to reject Enter Order messages, Cancel Order messages, and Replace Order messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRejected extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Rejected";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #rejectCode()} starts, from the message's start.
     */
    public static final int REJECT_CODE_OFFSET = 22;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRejected() {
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
     * UNIX time (number of nanoseconds since 1970-01-01 00:00:00 UTC)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long nanoseconds() {
        return Codec.getLongBE(buffer, offset + NANOSECONDS_OFFSET);
    }

    /**
     * Client-generated order identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * Backend error code. See System Error Messages Reference for more information
     *
     * @return the value
     */
    public int rejectCode() {
        return Codec.getIntBE(buffer, offset + REJECT_CODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderToken=").append(orderToken());
        builder.append(", rejectCode=").append(rejectCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
