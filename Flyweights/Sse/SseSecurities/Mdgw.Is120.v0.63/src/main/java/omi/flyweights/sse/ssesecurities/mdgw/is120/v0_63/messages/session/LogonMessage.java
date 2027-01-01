package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.messages.session;

import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Codec;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Flyweight;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Message;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.TextView;

/**
 * Represents the LogonMessage message from the Mdgw protocol.
 *
 * <p>
 * The client must send this message first when starting a market data session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #sendercompid()} starts, from the message's start.
     */
    public static final int SENDERCOMPID_OFFSET = 0;

    /**
     * Where {@link #targetcompid()} starts, from the message's start.
     */
    public static final int TARGETCOMPID_OFFSET = 32;

    /**
     * Where {@link #heartbtint()} starts, from the message's start.
     */
    public static final int HEARTBTINT_OFFSET = 64;

    /**
     * Where {@link #applverid()} starts, from the message's start.
     */
    public static final int APPLVERID_OFFSET = 66;

    private final TextView sendercompidView = new TextView(32, (byte) ' ', false, true);

    private final TextView targetcompidView = new TextView(32, (byte) ' ', false, true);

    private final TextView applveridView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonMessage() {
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
     * Sender code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sendercompid() {
        return sendercompidView.wrap(buffer, offset + SENDERCOMPID_OFFSET);
    }

    /**
     * Receiver code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetcompid() {
        return targetcompidView.wrap(buffer, offset + TARGETCOMPID_OFFSET);
    }

    /**
     * Heartbeat interval, in seconds
     *
     * @return the value
     */
    public int heartbtint() {
        return Codec.getShortBE(buffer, offset + HEARTBTINT_OFFSET) & 0xFFFF;
    }

    /**
     * Protocol version, in the format mm.nn, where mm is the major version number and nn is the minor version number, for example 0.30, 12.22
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applverid() {
        return applveridView.wrap(buffer, offset + APPLVERID_OFFSET);
    }

    /**
     * Protocol version, in the format mm.nn, where mm is the major version number and nn is the minor version number, for example 0.30, 12.22
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long applveridRaw() {
        return Codec.getLongBE(buffer, offset + APPLVERID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendercompid=").append(sendercompid());
        builder.append(", targetcompid=").append(targetcompid());
        builder.append(", heartbtint=").append(heartbtint());
        builder.append(", applverid=").append(applverid());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
