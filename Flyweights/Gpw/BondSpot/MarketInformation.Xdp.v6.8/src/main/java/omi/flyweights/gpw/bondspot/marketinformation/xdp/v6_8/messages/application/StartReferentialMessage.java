package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.messages.application;

import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Message;

/**
 * Represents the StartReferentialMessage message from the MarketInformation protocol.
 *
 * <p>
 * The Start referential message is sent to signal the start of transmission of the Instrument Reference Data Flow
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StartReferentialMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Start Referential Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #indicator()} starts, from the message's start.
     */
    public static final int INDICATOR_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StartReferentialMessage() {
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
     * This field indicates the start of the Referential flow
     *
     * @return the character
     */
    public char indicator() {
        return (char) (buffer.getByte(offset + INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("indicator=").append(indicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
