package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.session;

import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Flyweight;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Message;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.TextView;

/**
 * Represents the TestRequestMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Signals or tests that the Tcp connection is open. Any text given is echoed back
 * in a Test Response
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TestRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Test Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #testRequestText()} starts, from the message's start.
     */
    public static final int TEST_REQUEST_TEXT_OFFSET = 0;

    /**
     * Where {@link #etx()} starts, from the message's start.
     */
    public static final int ETX_OFFSET = 20;

    private final TextView testRequestTextView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TestRequestMessage() {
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
     * Optional text for the exchange to echo back
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView testRequestText() {
        return testRequestTextView.wrap(buffer, offset + TEST_REQUEST_TEXT_OFFSET);
    }

    /**
     * Message terminating character, 0x03
     *
     * @return the value
     */
    public short etx() {
        return (short) (buffer.getByte(offset + ETX_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("testRequestText=").append(testRequestText());
        builder.append(", etx=").append(etx());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
