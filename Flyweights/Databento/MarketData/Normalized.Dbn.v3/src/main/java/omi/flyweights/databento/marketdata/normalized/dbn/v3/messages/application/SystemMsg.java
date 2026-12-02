package omi.flyweights.databento.marketdata.normalized.dbn.v3.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.SystemCode;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Message;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.TextView;

/**
 * Represents the SystemMsg message from the Normalized protocol.
 *
 * <p>
 * A non-error message from the Databento Live Subscription Gateway (LSG); also used for heartbeating
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemMsg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Msg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 304;

    /**
     * Where {@link #msg()} starts, from the message's start.
     */
    public static final int MSG_OFFSET = 0;

    /**
     * Where {@link #systemCode()} starts, from the message's start.
     */
    public static final int SYSTEM_CODE_OFFSET = 303;

    private final TextView msgView = new TextView(303, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemMsg() {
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
     * The message from the Databento Live Subscription Gateway (LSG)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView msg() {
        return msgView.wrap(buffer, offset + MSG_OFFSET);
    }

    /**
     * Type of system message
     *
     * @return the value, or null when the protocol declares none for {@link #systemCodeRaw()}
     */
    public SystemCode systemCode() {
        return SystemCode.get(systemCodeRaw());
    }

    /**
     * Type of system message
     *
     * @return the value as it was sent
     */
    public short systemCodeRaw() {
        return (short) (buffer.getByte(offset + SYSTEM_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msg=").append(msg());
        SystemCode systemCode = systemCode();
        if (systemCode == null) {
            builder.append(", systemCode=").append(systemCodeRaw());
        }
        else {
            builder.append(", systemCode=").append(systemCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
