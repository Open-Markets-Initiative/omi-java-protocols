package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Message;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.TextView;

/**
 * Represents the MassCancelAccepted message from the GeniumInet protocol.
 *
 * <p>
 * System notification indicating acceptance of a mass cancel request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelAccepted extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Accepted";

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
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 22;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelAccepted() {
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
     * Status of the mass cancel indicating the number of cancelled orders.
     *
     * @return the value
     */
    public long status() {
        return Codec.getIntBE(buffer, offset + STATUS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderToken=").append(orderToken());
        builder.append(", status=").append(status());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
