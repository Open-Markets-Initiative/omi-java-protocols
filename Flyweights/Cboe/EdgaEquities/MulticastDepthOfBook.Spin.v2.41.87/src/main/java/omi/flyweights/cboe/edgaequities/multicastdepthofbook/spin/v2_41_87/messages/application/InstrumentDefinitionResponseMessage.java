package omi.flyweights.cboe.edgaequities.multicastdepthofbook.spin.v2_41_87.messages.application;

import omi.flyweights.cboe.edgaequities.multicastdepthofbook.spin.v2_41_87.enums.InstrumentDefinitionResponseStatus;
import omi.flyweights.cboe.edgaequities.multicastdepthofbook.spin.v2_41_87.types.Codec;
import omi.flyweights.cboe.edgaequities.multicastdepthofbook.spin.v2_41_87.types.Flyweight;
import omi.flyweights.cboe.edgaequities.multicastdepthofbook.spin.v2_41_87.types.Message;

/**
 * Represents the InstrumentDefinitionResponseMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Instrument Definition Response message is sent in response to a user's Instrument Definition Request message indicating whether a spin will be sent.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentDefinitionResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Definition Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 0;

    /**
     * Where {@link #instrumentCount()} starts, from the message's start.
     */
    public static final int INSTRUMENT_COUNT_OFFSET = 4;

    /**
     * Where {@link #instrumentDefinitionResponseStatus()} starts, from the message's start.
     */
    public static final int INSTRUMENT_DEFINITION_RESPONSE_STATUS_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentDefinitionResponseMessage() {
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
     * Spin is available which is current through this sequence number.
     *
     * @return the value
     */
    public long sequence() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of Symbol Mapping and Complex Instrument Definition messages (if applicable) which will be contained in this spin.
     *
     * @return the value
     */
    public long instrumentCount() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Accepted or reason for reject. All non-A status codes should be interpreted as a reject. A = Accepted, O = Out of range, S = Spin already in process.
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentDefinitionResponseStatusRaw()}
     */
    public InstrumentDefinitionResponseStatus instrumentDefinitionResponseStatus() {
        return InstrumentDefinitionResponseStatus.get(instrumentDefinitionResponseStatusRaw());
    }

    /**
     * Accepted or reason for reject. All non-A status codes should be interpreted as a reject. A = Accepted, O = Out of range, S = Spin already in process.
     *
     * @return the value as it was sent
     */
    public char instrumentDefinitionResponseStatusRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_DEFINITION_RESPONSE_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequence=").append(sequence());
        builder.append(", instrumentCount=").append(instrumentCount());
        InstrumentDefinitionResponseStatus instrumentDefinitionResponseStatus = instrumentDefinitionResponseStatus();
        if (instrumentDefinitionResponseStatus == null) {
            builder.append(", instrumentDefinitionResponseStatus=").append(instrumentDefinitionResponseStatusRaw());
        }
        else {
            builder.append(", instrumentDefinitionResponseStatus=").append(instrumentDefinitionResponseStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
