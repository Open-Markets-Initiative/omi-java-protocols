package omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.messages.application;

import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Codec;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Message;

/**
 * Represents the RefreshCompleteMessage message from the Mmdh protocol.
 *
 * <p>
 * Published at the end of a refresh cycle. Once received, the client is up to date and will resume receiving normal data flow.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RefreshCompleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Refresh Complete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #lastInternalSeqNum()} starts, from the message's start.
     */
    public static final int LAST_INTERNAL_SEQ_NUM_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RefreshCompleteMessage() {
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
     * The internal sequence number with this refresh (matches the Message Header InternalSeqNum).
     *
     * @return the value
     */
    public long lastInternalSeqNum() {
        return Codec.getIntLE(buffer, offset + LAST_INTERNAL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastInternalSeqNum=").append(lastInternalSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
