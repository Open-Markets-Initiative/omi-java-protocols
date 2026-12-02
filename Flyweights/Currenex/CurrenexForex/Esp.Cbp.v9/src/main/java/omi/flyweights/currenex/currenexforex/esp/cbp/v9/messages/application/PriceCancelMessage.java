package omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application;

import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Codec;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Flyweight;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Message;

/**
 * Represents the PriceCancelMessage message from the Esp protocol.
 *
 * <p>
 * Price Cancel
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 0;

    /**
     * Where {@link #priceId()} starts, from the message's start.
     */
    public static final int PRICE_ID_OFFSET = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceCancelMessage() {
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
     * Numeric identifier for currency pair identified by the instrument id
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * Id assigned to the price, unique across all currency pairs for the scope of the session
     *
     * @return the value
     */
    public int priceId() {
        return Codec.getIntBE(buffer, offset + PRICE_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentIndex=").append(instrumentIndex());
        builder.append(", priceId=").append(priceId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
