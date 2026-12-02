package omi.flyweights.moex.spectra.orderslogreplay.simba.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderslogreplay.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderslogreplay.simba.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderslogreplay.simba.v9_12_0.types.Message;

/**
 * Represents the MarketDataRequestMessage message from the OrdersLogReplay protocol.
 *
 * <p>
 * MarketDataRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #applBegSeqNum()} starts, from the message's start.
     */
    public static final int APPL_BEG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #applEndSeqNum()} starts, from the message's start.
     */
    public static final int APPL_END_SEQ_NUM_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataRequestMessage() {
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
     * ApplBegSeqNum
     *
     * @return the value
     */
    public long applBegSeqNum() {
        return Codec.getIntLE(buffer, offset + APPL_BEG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ApplEndSeqNum
     *
     * @return the value
     */
    public long applEndSeqNum() {
        return Codec.getIntLE(buffer, offset + APPL_END_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("applBegSeqNum=").append(applBegSeqNum());
        builder.append(", applEndSeqNum=").append(applEndSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
