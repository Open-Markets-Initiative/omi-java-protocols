package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Message;

/**
 * Represents the ThmTrigger message from the StandardRefresh protocol.
 *
 * <p>
 * Generated when trading halt is triggered on a particular instrument class.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ThmTrigger extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Thm Trigger";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #instrumentClassKey()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_KEY_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ThmTrigger() {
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
     * A short-cut key of the Instrument Class
     *
     * @return the value
     */
    public long instrumentClassKey() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_CLASS_KEY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentClassKey=").append(instrumentClassKey());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
