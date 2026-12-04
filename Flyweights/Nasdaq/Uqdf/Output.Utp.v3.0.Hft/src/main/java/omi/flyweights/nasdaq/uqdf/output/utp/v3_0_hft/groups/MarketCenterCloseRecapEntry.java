package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.groups;

import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.types.Codec;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.types.Flyweight;

/**
 * One entry of Market Center Close Recap.
 *
 * <p>
 * Market Center Close Recap attachment following the Session Close Recap Message. Reflects each UTP participant's most recent BBO quote at the market close. Repeats Number of Market Center Attachments times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MarketCenterCloseRecapEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #marketCenterIdentifier()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketCenterBidPrice()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_BID_PRICE_OFFSET = 1;

    /**
     * The decimal places of {@link #marketCenterBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_CENTER_BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketCenterBidSize()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_BID_SIZE_OFFSET = 9;

    /**
     * Where {@link #marketCenterAskPrice()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_ASK_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #marketCenterAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_CENTER_ASK_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketCenterAskSize()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_ASK_SIZE_OFFSET = 25;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MarketCenterCloseRecapEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Market Center Identifier
     *
     * @return the character
     */
    public char marketCenterIdentifier() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Market Center Bid Price
     *
     * @return the raw integer, the value times ten to the power of MARKET_CENTER_BID_PRICE_DECIMALS
     */
    public long marketCenterBidPrice() {
        return Codec.getLongBE(buffer, offset + MARKET_CENTER_BID_PRICE_OFFSET);
    }

    /**
     * Market Center Bid Size
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long marketCenterBidSize() {
        return Codec.getLongBE(buffer, offset + MARKET_CENTER_BID_SIZE_OFFSET);
    }

    /**
     * Market Center Ask Price
     *
     * @return the raw integer, the value times ten to the power of MARKET_CENTER_ASK_PRICE_DECIMALS
     */
    public long marketCenterAskPrice() {
        return Codec.getLongBE(buffer, offset + MARKET_CENTER_ASK_PRICE_OFFSET);
    }

    /**
     * Market Center Ask Size
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long marketCenterAskSize() {
        return Codec.getLongBE(buffer, offset + MARKET_CENTER_ASK_SIZE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("marketCenterIdentifier=").append(marketCenterIdentifier());
        builder.append(", marketCenterBidPrice=").append(Long.toUnsignedString(marketCenterBidPrice()));
        builder.append(", marketCenterBidSize=").append(Long.toUnsignedString(marketCenterBidSize()));
        builder.append(", marketCenterAskPrice=").append(Long.toUnsignedString(marketCenterAskPrice()));
        builder.append(", marketCenterAskSize=").append(Long.toUnsignedString(marketCenterAskSize()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
