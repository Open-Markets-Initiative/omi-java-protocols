package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums.RejectCode;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Message;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.TextView;

/**
 * Represents the OrderRejected message from the GeniumInet protocol.
 *
 * <p>
 * System notification indicating that an order has been rejected.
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
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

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
     * UNIX timestamp in nanoseconds since 1970-01-01 00:00:00 UTC.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestampNanoseconds() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET);
    }

    /**
     * Client-generated unique order identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * Backend error code. See System Error Messages Reference for more information.
     *
     * @return the value, or null when the protocol declares none for {@link #rejectCodeRaw()}
     */
    public RejectCode rejectCode() {
        return RejectCode.get(rejectCodeRaw());
    }

    /**
     * Backend error code. See System Error Messages Reference for more information.
     *
     * @return the value as it was sent
     */
    public int rejectCodeRaw() {
        return Codec.getIntBE(buffer, offset + REJECT_CODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderToken=").append(orderToken());
        RejectCode rejectCode = rejectCode();
        if (rejectCode == null) {
            builder.append(", rejectCode=").append(rejectCodeRaw());
        }
        else {
            builder.append(", rejectCode=").append(rejectCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
