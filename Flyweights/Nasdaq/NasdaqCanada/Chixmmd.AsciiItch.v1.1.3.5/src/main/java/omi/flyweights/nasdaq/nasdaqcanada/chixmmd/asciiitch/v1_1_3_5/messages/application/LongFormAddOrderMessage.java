package omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.enums.BuySellIndicator;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Message;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.TextView;

/**
 * Represents the LongFormAddOrderMessage message from the Chixmmd protocol.
 *
 * <p>
 * An Add Order Message indicates that CXC or CX2 has accepted a visible order into the book. It includes a day-unique Order Reference key assigned to the order. The issuing of an Add Order Message is not necessarily always for a new order (see Modification of Existing Orders). Not applicable to CXD. Long form messages are used when either the price or size is larger than the standard messages can permit.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongFormAddOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long Form Add Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #orderReference()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_OFFSET = 0;

    /**
     * Where {@link #buySellIndicator()} starts, from the message's start.
     */
    public static final int BUY_SELL_INDICATOR_OFFSET = 9;

    /**
     * Where {@link #longShares()} starts, from the message's start.
     */
    public static final int LONG_SHARES_OFFSET = 10;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 20;

    /**
     * Where {@link #longPrice()} starts, from the message's start.
     */
    public static final int LONG_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #longPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LONG_PRICE_DECIMALS = 7;

    /**
     * Where {@link #broker()} starts, from the message's start.
     */
    public static final int BROKER_OFFSET = 49;

    private final TextView stockView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongFormAddOrderMessage() {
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
     * Day unique order reference number
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderReference() {
        return Codec.getDigits(buffer, offset + ORDER_REFERENCE_OFFSET, 9);
    }

    /**
     * B = Buy Order; S = Sell Order
     *
     * @return the value, or null when the protocol declares none for {@link #buySellIndicatorRaw()}
     */
    public BuySellIndicator buySellIndicator() {
        return BuySellIndicator.get(buySellIndicatorRaw());
    }

    /**
     * B = Buy Order; S = Sell Order
     *
     * @return the value as it was sent
     */
    public char buySellIndicatorRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Total number of shares being added to the book (may be less than the number of shares entered because part of the order may trade before being posted to the book).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long longShares() {
        return Codec.getDigits(buffer, offset + LONG_SHARES_OFFSET, 10);
    }

    /**
     * Stock symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * The display price of the order. Long form price: 12 whole number places followed by 7 implied decimal digits.
     *
     * @return the raw integer, the value times ten to the power of LONG_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long longPrice() {
        return Codec.getTextDecimal(buffer, offset + LONG_PRICE_OFFSET, 19, 7, false);
    }

    /**
     * The three digit numeric TSX Broker Number or 001 for anonymous.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long broker() {
        return Codec.getDigits(buffer, offset + BROKER_OFFSET, 3);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderReference=");
        Codec.appendText(builder, buffer, offset + ORDER_REFERENCE_OFFSET, 9);
        BuySellIndicator buySellIndicator = buySellIndicator();
        if (buySellIndicator == null) {
            builder.append(", buySellIndicator=").append(buySellIndicatorRaw());
        }
        else {
            builder.append(", buySellIndicator=").append(buySellIndicator.name());
        }
        builder.append(", longShares=");
        Codec.appendText(builder, buffer, offset + LONG_SHARES_OFFSET, 10);
        builder.append(", stock=").append(stock());
        builder.append(", longPrice=");
        Codec.appendText(builder, buffer, offset + LONG_PRICE_OFFSET, 19);
        builder.append(", broker=");
        Codec.appendText(builder, buffer, offset + BROKER_OFFSET, 3);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
