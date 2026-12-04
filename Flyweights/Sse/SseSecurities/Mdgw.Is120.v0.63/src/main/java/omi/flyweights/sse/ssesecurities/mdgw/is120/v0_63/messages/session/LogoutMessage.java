package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.messages.session;

import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums.Sessionstatus;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Codec;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Flyweight;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Message;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.TextView;

/**
 * Represents the LogoutMessage message from the Mdgw protocol.
 *
 * <p>
 * The logout message starts or confirms the end of a market data session. A disconnection without an exchange of logout messages is treated as an abnormal disconnection. After sending a logout message, neither side of the connection should send any further message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogoutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logout Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 260;

    /**
     * Where {@link #sessionstatus()} starts, from the message's start.
     */
    public static final int SESSIONSTATUS_OFFSET = 0;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 4;

    private final TextView textView = new TextView(256, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogoutMessage() {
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
     * Session status at logout. 1–999 = Logout in general circumstances, reconnecting can recover; 1000–9999 = Logout in serious circumstances, switching servers is recommended.
     *
     * @return the value, or null when the protocol declares none for {@link #sessionstatusRaw()}
     */
    public Sessionstatus sessionstatus() {
        return Sessionstatus.get(sessionstatusRaw());
    }

    /**
     * Session status at logout. 1–999 = Logout in general circumstances, reconnecting can recover; 1000–9999 = Logout in serious circumstances, switching servers is recommended.
     *
     * @return the value as it was sent
     */
    public long sessionstatusRaw() {
        return Codec.getIntBE(buffer, offset + SESSIONSTATUS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Text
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
        Sessionstatus sessionstatus = sessionstatus();
        if (sessionstatus == null) {
            builder.append("sessionstatus=").append(sessionstatusRaw());
        }
        else {
            builder.append("sessionstatus=").append(sessionstatus.name());
        }
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
