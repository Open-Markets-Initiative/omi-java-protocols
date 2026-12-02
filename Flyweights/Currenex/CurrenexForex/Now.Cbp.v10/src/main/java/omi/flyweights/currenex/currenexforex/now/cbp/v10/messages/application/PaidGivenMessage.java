package omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application;

import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Codec;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Flyweight;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Message;

/**
 * Represents the PaidGivenMessage message from the Now protocol.
 *
 * <p>
 * Latest trade versus liquidity
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PaidGivenMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Paid Given Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 0;

    /**
     * Where {@link #rate()} starts, from the message's start.
     */
    public static final int RATE_OFFSET = 2;

    /**
     * The decimal places of {@link #rate()}: its raw integer is the value times ten to this power.
     */
    public static final int RATE_DECIMALS = 5;

    /**
     * Where {@link #sizeIndicator()} starts, from the message's start.
     */
    public static final int SIZE_INDICATOR_OFFSET = 6;

    /**
     * Where {@link #paidGivenIndicator()} starts, from the message's start.
     */
    public static final int PAID_GIVEN_INDICATOR_OFFSET = 7;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PaidGivenMessage() {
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
     * Instrument numeric index
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * Trade rate
     *
     * @return the raw integer, the value times ten to the power of RATE_DECIMALS
     */
    public int rate() {
        return Codec.getIntBE(buffer, offset + RATE_OFFSET);
    }

    /**
     * 2M
     *
     * @return the character
     */
    public char sizeIndicator() {
        return (char) (buffer.getByte(offset + SIZE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Paid or given
     *
     * @return the character
     */
    public char paidGivenIndicator() {
        return (char) (buffer.getByte(offset + PAID_GIVEN_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Epoch ms of trade
     *
     * @return the value
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentIndex=").append(instrumentIndex());
        builder.append(", rate=").append(rate());
        builder.append(", sizeIndicator=").append(sizeIndicator());
        builder.append(", paidGivenIndicator=").append(paidGivenIndicator());
        builder.append(", transactTime=").append(transactTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
