package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.types.Message;

/**
 * Represents the ClosingPriceMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * The Closing Price message is generated near the end of the business day for each security. If the closing price is not available, ClosingPrice is set to 0. NumberOfTrades is not populated for SS (OMD Securities Standard) clients.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClosingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Closing Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #closingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_DECIMALS = 3;

    /**
     * Where {@link #numberOfTrades()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADES_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClosingPriceMessage() {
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
     * Uniquely identifies a security available for trading.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current Day Closing Price. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_DECIMALS
     */
    public int closingPrice() {
        return Codec.getIntLE(buffer, offset + CLOSING_PRICE_OFFSET);
    }

    /**
     * Total Number of Trades performed on the given instrument.
     *
     * @return the value
     */
    public long numberOfTrades() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", closingPrice=").append(closingPrice());
        builder.append(", numberOfTrades=").append(numberOfTrades());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
