package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application;

import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Flyweight;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Message;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.TextView;

/**
 * Represents the TestResponseMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Sent in response to a Test Request, echoing back any text the request carried.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TestResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Test Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #testMessage()} starts, from the message's start.
     */
    public static final int TEST_MESSAGE_OFFSET = 0;

    private final TextView testMessageView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TestResponseMessage() {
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
     * Text sent in the Test Request message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView testMessage() {
        return testMessageView.wrap(buffer, offset + TEST_MESSAGE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("testMessage=").append(testMessage());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
