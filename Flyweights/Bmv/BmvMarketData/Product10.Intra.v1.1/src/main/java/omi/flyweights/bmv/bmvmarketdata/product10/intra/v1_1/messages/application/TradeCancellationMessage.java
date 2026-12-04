package omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.types.Message;

/**
 * Represents the TradeCancellationMessage message from the Product10 protocol.
 *
 * <p>
 * This message is sent when a transaction is cancelled from the BMV system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancellationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancellation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancellationMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Stamp number by instrument
     *
     * @return the value
     */
    public int tradeNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", tradeNumber=").append(tradeNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
