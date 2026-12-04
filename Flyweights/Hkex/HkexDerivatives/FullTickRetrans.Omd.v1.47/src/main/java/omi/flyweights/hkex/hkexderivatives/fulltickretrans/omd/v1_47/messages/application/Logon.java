package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v1_47.types.Message;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v1_47.types.TextView;

/**
 * Represents the Logon message from the FullTickRetrans protocol.
 *
 * <p>
 * Logon
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Logon extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 0;

    private final TextView usernameView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Logon() {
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
     * Username to log on, padded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("username=").append(username());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
