package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Message;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.TextView;

/**
 * Represents the TestPacket message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * A Test packet can be sent by either side of a SesM connection at anytime; Test packets are intended to provide human readable text that may aid in debugging problems
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TestPacket extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Test Packet";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 0;

    /**
     * Where {@link #testText()} starts, from the message's start.
     */
    public static final int TEST_TEXT_OFFSET = 0;

    private final TextView testTextView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TestPacket() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #testText()}.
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
    public TextView testText() {
        return testTextView.wrap(buffer, offset + TEST_TEXT_OFFSET, byteLength() - TEST_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("testText=").append(testText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
