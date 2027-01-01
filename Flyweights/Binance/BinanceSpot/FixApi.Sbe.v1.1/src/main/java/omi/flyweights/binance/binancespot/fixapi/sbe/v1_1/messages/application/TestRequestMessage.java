package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the TestRequestMessage message from the FixApi protocol.
 *
 * <p>
 * TestRequestMessage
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
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 1;

    /**
     * Where {@link #testReqIdTestReqIdLength()} starts, from the message's start.
     */
    public static final int TEST_REQ_ID_TEST_REQ_ID_LENGTH_OFFSET = 0;

    /**
     * Where {@link #testReqIdData()} starts, from the message's start.
     */
    public static final int TEST_REQ_ID_DATA_OFFSET = 1;

    private final TextView testReqIdDataView = new TextView(0, (byte) ' ', false, false);

    private int testReqIdDataStart;

    private int testReqIdDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TestRequestMessage() {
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

        at = TEST_REQ_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = testReqIdTestReqIdLength();
        if (count < 0) {
            throw new DecodeException("Test Request Message states a Test Req Id Data of " + count + " bytes");
        }
        testReqIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        testReqIdDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Test Req Id Length
     *
     * @return the value
     */
    public short testReqIdTestReqIdLength() {
        return (short) (buffer.getByte(offset + TEST_REQ_ID_TEST_REQ_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Test Req Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView testReqIdData() {
        return testReqIdDataView.wrap(buffer, offset + TEST_REQ_ID_DATA_OFFSET, testReqIdDataEnd - testReqIdDataStart);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("testReqIdTestReqIdLength=").append(testReqIdTestReqIdLength());
        builder.append(", testReqIdData=").append(testReqIdData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
