package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.messages.application;

import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Codec;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Flyweight;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Message;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.TextView;

/**
 * Represents the Negotiate message from the SessionMgmt protocol.
 *
 * <p>
 * Negotiate
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Negotiate extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Negotiate";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 78;

    /**
     * Where {@link #hmacSignature()} starts, from the message's start.
     */
    public static final int HMAC_SIGNATURE_OFFSET = 0;

    /**
     * Where {@link #accessKeyId()} starts, from the message's start.
     */
    public static final int ACCESS_KEY_ID_OFFSET = 32;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 52;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 60;

    /**
     * Where {@link #session()} starts, from the message's start.
     */
    public static final int SESSION_OFFSET = 68;

    /**
     * Where {@link #firm()} starts, from the message's start.
     */
    public static final int FIRM_OFFSET = 73;

    private final TextView hmacSignatureView = new TextView(32, (byte) '\u0000', false, true);

    private final TextView accessKeyIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView sessionView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView firmView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Negotiate() {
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
     * Contains the HMAC signature
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView hmacSignature() {
        return hmacSignatureView.wrap(buffer, offset + HMAC_SIGNATURE_OFFSET);
    }

    /**
     * Contains the AccessKeyID assigned to this session on this port
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accessKeyId() {
        return accessKeyIdView.wrap(buffer, offset + ACCESS_KEY_ID_OFFSET);
    }

    /**
     * Session Identifier defined as type long uInt64, recommended to use timestamp as number of microseconds since Unix epoch
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * Time of request, recommended to use timestamp as number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTimestamp() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIMESTAMP_OFFSET);
    }

    /**
     * Session ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView session() {
        return sessionView.wrap(buffer, offset + SESSION_OFFSET);
    }

    /**
     * Session ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SESSION_OFFSET);
    }

    /**
     * Firm ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firm() {
        return firmView.wrap(buffer, offset + FIRM_OFFSET);
    }

    /**
     * Firm ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + FIRM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("hmacSignature=").append(hmacSignature());
        builder.append(", accessKeyId=").append(accessKeyId());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
        builder.append(", session=").append(session());
        builder.append(", firm=").append(firm());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
