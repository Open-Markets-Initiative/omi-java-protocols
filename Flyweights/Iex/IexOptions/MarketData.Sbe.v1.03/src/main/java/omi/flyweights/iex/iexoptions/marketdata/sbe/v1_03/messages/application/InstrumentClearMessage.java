package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Message;

/**
 * Represents the InstrumentClearMessage message from the MarketData protocol.
 *
 * <p>
 * InstrumentClearMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentClearMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Clear Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentClearMessage() {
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
     * time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long time() {
        return Codec.getLongLE(buffer, offset + TIME_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", instrumentId=").append(instrumentId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
