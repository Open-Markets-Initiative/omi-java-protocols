package omi.flyweights.nasdaq.mrxoptions.spreaddepthofmarket.glimpse.v2_02.messages.session;

import omi.flyweights.nasdaq.mrxoptions.spreaddepthofmarket.glimpse.v2_02.types.Flyweight;
import omi.flyweights.nasdaq.mrxoptions.spreaddepthofmarket.glimpse.v2_02.types.Message;
import omi.flyweights.nasdaq.mrxoptions.spreaddepthofmarket.glimpse.v2_02.types.TextView;

/**
 * Represents the DebugPacket message from the SpreadDepthOfMarket protocol.
 *
 * <p>
 * Debug packets are intended to provide human readable text that may aid in debugging problems
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DebugPacket extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Debug Packet";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 0;

    /**
     * Where {@link #debugText()} starts, from the message's start.
     */
    public static final int DEBUG_TEXT_OFFSET = 0;

    private final TextView debugTextView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DebugPacket() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #debugText()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        long given = (long) end - offset;
        return (int) (given < length ? length : given);
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Free form human readable text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView debugText() {
        return debugTextView.wrap(buffer, offset + DEBUG_TEXT_OFFSET, byteLength() - DEBUG_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("debugText=").append(debugText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
