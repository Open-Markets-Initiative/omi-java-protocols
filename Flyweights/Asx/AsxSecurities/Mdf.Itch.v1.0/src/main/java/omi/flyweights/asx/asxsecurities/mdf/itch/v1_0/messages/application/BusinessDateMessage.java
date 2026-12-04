package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;

/**
 * Represents the BusinessDateMessage message from the Mdf protocol.
 *
 * <p>
 * Relays information on the current business date.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BusinessDateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Business Date Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BusinessDateMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Today's Business Date
     *
     * @return the value
     */
    public long businessDate() {
        return Codec.getIntBE(buffer, offset + BUSINESS_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", businessDate=").append(businessDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
