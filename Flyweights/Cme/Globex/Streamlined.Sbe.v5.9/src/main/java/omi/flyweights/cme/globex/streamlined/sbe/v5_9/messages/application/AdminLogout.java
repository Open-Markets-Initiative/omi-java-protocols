package omi.flyweights.cme.globex.streamlined.sbe.v5_9.messages.application;

import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Flyweight;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Message;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.TextView;

/**
 * Represents the AdminLogout message from the Streamlined protocol.
 *
 * <p>
 * AdminLogout
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AdminLogout extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Admin Logout";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 180;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 0;

    private final TextView textView = new TextView(180, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AdminLogout() {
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
     * Free format text string. May include logout confirmation or reason for logout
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
        builder.append("text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
