package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application;

import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.enums.CommunicationStartEndFlag;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.enums.TestModeFlag;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Flyweight;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Message;

/**
 * Represents the CommunicationControlMessage message from the MarketByOrder protocol.
 *
 * <p>
 * Provides information about communication control. Delivered when communication starts and ends, and in between at minute intervals.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CommunicationControlMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Communication Control Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #testModeFlag()} starts, from the message's start.
     */
    public static final int TEST_MODE_FLAG_OFFSET = 0;

    /**
     * Where {@link #communicationStartEndFlag()} starts, from the message's start.
     */
    public static final int COMMUNICATION_START_END_FLAG_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CommunicationControlMessage() {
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
     * Indicates production or test
     *
     * @return the value, or null when the protocol declares none for {@link #testModeFlagRaw()}
     */
    public TestModeFlag testModeFlag() {
        return TestModeFlag.get(testModeFlagRaw());
    }

    /**
     * Indicates production or test
     *
     * @return the value as it was sent
     */
    public short testModeFlagRaw() {
        return (short) (buffer.getByte(offset + TEST_MODE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the start or end of communication
     *
     * @return the value, or null when the protocol declares none for {@link #communicationStartEndFlagRaw()}
     */
    public CommunicationStartEndFlag communicationStartEndFlag() {
        return CommunicationStartEndFlag.get(communicationStartEndFlagRaw());
    }

    /**
     * Indicates the start or end of communication
     *
     * @return the value as it was sent
     */
    public short communicationStartEndFlagRaw() {
        return (short) (buffer.getByte(offset + COMMUNICATION_START_END_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        TestModeFlag testModeFlag = testModeFlag();
        if (testModeFlag == null) {
            builder.append("testModeFlag=").append(testModeFlagRaw());
        }
        else {
            builder.append("testModeFlag=").append(testModeFlag.name());
        }
        CommunicationStartEndFlag communicationStartEndFlag = communicationStartEndFlag();
        if (communicationStartEndFlag == null) {
            builder.append(", communicationStartEndFlag=").append(communicationStartEndFlagRaw());
        }
        else {
            builder.append(", communicationStartEndFlag=").append(communicationStartEndFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
