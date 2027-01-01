package omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.TextView;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the Establish message from the iLink3 protocol.
 *
 * <p>
 * After negotiation is complete, the customer must send an Establish message to start assigning sequence numbers. Once established, customers can submit orders and quotes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Establish extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establish";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 134;

    /**
     * Where {@link #hmacSignature()} starts, from the message's start.
     */
    public static final int HMAC_SIGNATURE_OFFSET = 0;

    /**
     * Where {@link #accessKeyId()} starts, from the message's start.
     */
    public static final int ACCESS_KEY_ID_OFFSET = 32;

    /**
     * Where {@link #tradingSystemName()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_NAME_OFFSET = 52;

    /**
     * Where {@link #tradingSystemVersion()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_VERSION_OFFSET = 82;

    /**
     * Where {@link #tradingSystemVendor()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_VENDOR_OFFSET = 92;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 102;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 110;

    /**
     * Where {@link #nextSeqNo()} starts, from the message's start.
     */
    public static final int NEXT_SEQ_NO_OFFSET = 118;

    /**
     * Where {@link #session()} starts, from the message's start.
     */
    public static final int SESSION_OFFSET = 122;

    /**
     * Where {@link #firm()} starts, from the message's start.
     */
    public static final int FIRM_OFFSET = 125;

    /**
     * Where {@link #keepAliveInterval()} starts, from the message's start.
     */
    public static final int KEEP_ALIVE_INTERVAL_OFFSET = 130;

    /**
     * Where {@link #credentialsCredentialsLength()} starts, from the message's start.
     */
    public static final int CREDENTIALS_CREDENTIALS_LENGTH_OFFSET = 132;

    /**
     * Where {@link #credentialsData()} starts, from the message's start.
     */
    public static final int CREDENTIALS_DATA_OFFSET = 134;

    private final UnsafeBuffer hmacSignatureView = new UnsafeBuffer(new byte[0]);

    private final TextView accessKeyIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView tradingSystemNameView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView tradingSystemVersionView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView tradingSystemVendorView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView sessionView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView firmView = new TextView(5, (byte) '\u0000', false, true);

    private final UnsafeBuffer credentialsDataView = new UnsafeBuffer(new byte[0]);

    private int credentialsDataStart;

    private int credentialsDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Establish() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = CREDENTIALS_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = credentialsCredentialsLength();
        if (count < 0) {
            throw new DecodeException("Establish states a Credentials Data of " + count + " bytes");
        }
        credentialsDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        credentialsDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Hmac Signature
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer hmacSignature() {
        hmacSignatureView.wrap(buffer, offset + HMAC_SIGNATURE_OFFSET, 32);
        return hmacSignatureView;
    }

    /**
     * Contains the AccessKeyID assigned to this session on this port.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accessKeyId() {
        return accessKeyIdView.wrap(buffer, offset + ACCESS_KEY_ID_OFFSET);
    }

    /**
     * Provides the name of the application system being used to generate FIX application messages.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSystemName() {
        return tradingSystemNameView.wrap(buffer, offset + TRADING_SYSTEM_NAME_OFFSET);
    }

    /**
     * Provides the version of the application system being used to initiate FIX application messages.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSystemVersion() {
        return tradingSystemVersionView.wrap(buffer, offset + TRADING_SYSTEM_VERSION_OFFSET);
    }

    /**
     * Provides the vendor of the application system
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSystemVendor() {
        return tradingSystemVendorView.wrap(buffer, offset + TRADING_SYSTEM_VENDOR_OFFSET);
    }

    /**
     * Session Identifier defined as type long (uInt64); recommended to use timestamp as number of microseconds since epoch (Jan 1, 1970)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * Time of request; recommended to use timestamp as number of nanoseconds since epoch (Jan 1, 1970)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTimestamp() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIMESTAMP_OFFSET);
    }

    /**
     * Next expected message sequence number
     *
     * @return the value
     */
    public long nextSeqNo() {
        return Codec.getIntLE(buffer, offset + NEXT_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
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
        return Codec.getUnsigned3BE(buffer, offset + SESSION_OFFSET);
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

    /**
     * The longest time in milliseconds the customer or CME could remain silent before sending a keep alive message
     *
     * @return the value
     */
    public int keepAliveInterval() {
        return Codec.getShortLE(buffer, offset + KEEP_ALIVE_INTERVAL_OFFSET) & 0xFFFF;
    }

    /**
     * Length Field
     *
     * @return the value
     */
    public int credentialsCredentialsLength() {
        return Codec.getShortLE(buffer, offset + CREDENTIALS_CREDENTIALS_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Variable Length Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes, as many as the message states
     */
    public DirectBuffer credentialsData() {
        credentialsDataView.wrap(buffer, offset + CREDENTIALS_DATA_OFFSET, credentialsDataEnd - credentialsDataStart);
        return credentialsDataView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("hmacSignature=");
        Codec.appendHex(builder, buffer, offset + HMAC_SIGNATURE_OFFSET, 32);
        builder.append(", accessKeyId=").append(accessKeyId());
        builder.append(", tradingSystemName=").append(tradingSystemName());
        builder.append(", tradingSystemVersion=").append(tradingSystemVersion());
        builder.append(", tradingSystemVendor=").append(tradingSystemVendor());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
        builder.append(", nextSeqNo=").append(nextSeqNo());
        builder.append(", session=").append(session());
        builder.append(", firm=").append(firm());
        builder.append(", keepAliveInterval=").append(keepAliveInterval());
        builder.append(", credentialsCredentialsLength=").append(credentialsCredentialsLength());
        builder.append(", credentialsData=").append('[').append(credentialsData().capacity()).append(" bytes]");
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
