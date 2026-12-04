package omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Message;

/**
 * Represents the ExecutionOfOrdersMessage message from the Product15 protocol.
 *
 * <p>
 * The message is disseminated at the time there is a matching or closing in BMV’s electronic system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionOfOrdersMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Of Orders Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 4;

    /**
     * Where {@link #number()} starts, from the message's start.
     */
    public static final int NUMBER_OFFSET = 12;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 16;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 20;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionOfOrdersMessage() {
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
     * Date for the addition of order
     *
     * @return the value
     */
    public long date() {
        return Codec.getLongBE(buffer, offset + DATE_OFFSET);
    }

    /**
     * Virtual trade number
     *
     * @return the value
     */
    public int number() {
        return Codec.getIntBE(buffer, offset + NUMBER_OFFSET);
    }

    /**
     * Traded stocks
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Stamp number by instrument
     *
     * @return the value
     */
    public int tradeNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_NUMBER_OFFSET);
    }

    /**
     * Price with which the trade was made.
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getLongBE(buffer, offset + EXECUTION_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", date=").append(date());
        builder.append(", number=").append(number());
        builder.append(", volume=").append(volume());
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", executionPrice=").append(executionPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
