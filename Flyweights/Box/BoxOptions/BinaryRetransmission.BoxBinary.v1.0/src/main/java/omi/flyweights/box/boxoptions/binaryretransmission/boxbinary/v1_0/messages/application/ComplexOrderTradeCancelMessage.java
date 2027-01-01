package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.CustomerIndicator;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.TradeIndicatorOpraCode;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.TextView;

/**
 * Represents the ComplexOrderTradeCancelMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * Complex Order Trade Cancel
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderTradeCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Trade Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 4;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 16;

    /**
     * Where {@link #tradeIndicatorOpraCode()} starts, from the message's start.
     */
    public static final int TRADE_INDICATOR_OPRA_CODE_OFFSET = 20;

    /**
     * Where {@link #customerIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_INDICATOR_OFFSET = 21;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 24;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 32;

    private final TextView matchNumberView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderTradeCancelMessage() {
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
     * System-wide unique identifier for the instrument
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique Trade Identifier for this Product ID
     *
     * @return the value
     */
    public long tradeNumber() {
        return Codec.getIntLE(buffer, offset + TRADE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price at which the trade took place (or trade cancel)
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongLE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Number of contracts of the trade (or trade cancel)
     *
     * @return the value
     */
    public long tradeVolume() {
        return Codec.getIntLE(buffer, offset + TRADE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade indicators use the OPRA Code. Refer to Section 5.2 for description of Trade Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #tradeIndicatorOpraCodeRaw()}
     */
    public TradeIndicatorOpraCode tradeIndicatorOpraCode() {
        return TradeIndicatorOpraCode.get(tradeIndicatorOpraCodeRaw());
    }

    /**
     * Trade indicators use the OPRA Code. Refer to Section 5.2 for description of Trade Indicator
     *
     * @return the value as it was sent
     */
    public char tradeIndicatorOpraCodeRaw() {
        return (char) (buffer.getByte(offset + TRADE_INDICATOR_OPRA_CODE_OFFSET) & 0xFF);
    }

    /**
     * Identifies if Trade is a Public Customer
     *
     * @return the value, or null when the protocol declares none for {@link #customerIndicatorRaw()}
     */
    public CustomerIndicator customerIndicator() {
        return CustomerIndicator.get(customerIndicatorRaw());
    }

    /**
     * Identifies if Trade is a Public Customer
     *
     * @return the value as it was sent
     */
    public short customerIndicatorRaw() {
        return (short) (buffer.getByte(offset + CUSTOMER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Unique Identifier to link all trades resulting from a Complex Order match
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView matchNumber() {
        return matchNumberView.wrap(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Unique Identifier to link all trades resulting from a Complex Order match
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long matchNumberRaw() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Used with ProductId to uniquely identify trades which results from an Auction (PIP, Solicitation, Facilitation)
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntLE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("productId=").append(productId());
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", tradeVolume=").append(tradeVolume());
        TradeIndicatorOpraCode tradeIndicatorOpraCode = tradeIndicatorOpraCode();
        if (tradeIndicatorOpraCode == null) {
            builder.append(", tradeIndicatorOpraCode=").append(tradeIndicatorOpraCodeRaw());
        }
        else {
            builder.append(", tradeIndicatorOpraCode=").append(tradeIndicatorOpraCode.name());
        }
        CustomerIndicator customerIndicator = customerIndicator();
        if (customerIndicator == null) {
            builder.append(", customerIndicator=").append(customerIndicatorRaw());
        }
        else {
            builder.append(", customerIndicator=").append(customerIndicator.name());
        }
        builder.append(", matchNumber=").append(matchNumber());
        builder.append(", auctionId=").append(auctionId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
