package omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_24.messages.application;

import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_24.enums.AuctionType;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_24.enums.IncludesPrimary;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_24.enums.OutsideTolerance;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_24.types.Codec;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_24.types.Flyweight;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_24.types.Message;
import omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_24.types.TextView;

/**
 * Represents the AuctionUpdateMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Auction Update Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 4;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 12;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #indicativePrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #indicativePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #indicativeShares()} starts, from the message's start.
     */
    public static final int INDICATIVE_SHARES_OFFSET = 29;

    /**
     * Where {@link #outsideTolerance()} starts, from the message's start.
     */
    public static final int OUTSIDE_TOLERANCE_OFFSET = 33;

    /**
     * Where {@link #includesPrimary()} starts, from the message's start.
     */
    public static final int INCLUDES_PRIMARY_OFFSET = 34;

    private final TextView symbolLongView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionUpdateMessage() {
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
     * Nanosecond offset from last unit timestamp
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolLongRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * O = Opening Auction C = Closing Auction H = Halt Auction V = Volatility Auction P = Periodic Auction
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * O = Opening Auction C = Closing Auction H = Halt Auction V = Volatility Auction P = Periodic Auction
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Reference price used in tie-breaker situations
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Price at which the auction would match if executed at the time of the message
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_PRICE_DECIMALS
     */
    public long indicativePrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_PRICE_OFFSET);
    }

    /**
     * Number of shares at the Indicative Price
     *
     * @return the value
     */
    public long indicativeShares() {
        return Codec.getIntLE(buffer, offset + INDICATIVE_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates whether the price on this update is outside the Cboe EBBO collar: O = Outside tolerance I = Inside tolerance - = Not specified
     *
     * @return the value, or null when the protocol declares none for {@link #outsideToleranceRaw()}
     */
    public OutsideTolerance outsideTolerance() {
        return OutsideTolerance.get(outsideToleranceRaw());
    }

    /**
     * Indicates whether the price on this update is outside the Cboe EBBO collar: O = Outside tolerance I = Inside tolerance - = Not specified
     *
     * @return the value as it was sent
     */
    public char outsideToleranceRaw() {
        return (char) (buffer.getByte(offset + OUTSIDE_TOLERANCE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the Cboe EBBO used to collar this update includes the Primary Market quotes: P = Includes Primary N = Excludes Primary - = Not specified
     *
     * @return the value, or null when the protocol declares none for {@link #includesPrimaryRaw()}
     */
    public IncludesPrimary includesPrimary() {
        return IncludesPrimary.get(includesPrimaryRaw());
    }

    /**
     * Indicates whether the Cboe EBBO used to collar this update includes the Primary Market quotes: P = Includes Primary N = Excludes Primary - = Not specified
     *
     * @return the value as it was sent
     */
    public char includesPrimaryRaw() {
        return (char) (buffer.getByte(offset + INCLUDES_PRIMARY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbolLong=").append(symbolLong());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", referencePrice=").append(Long.toUnsignedString(referencePrice()));
        builder.append(", indicativePrice=").append(Long.toUnsignedString(indicativePrice()));
        builder.append(", indicativeShares=").append(indicativeShares());
        OutsideTolerance outsideTolerance = outsideTolerance();
        if (outsideTolerance == null) {
            builder.append(", outsideTolerance=").append(outsideToleranceRaw());
        }
        else {
            builder.append(", outsideTolerance=").append(outsideTolerance.name());
        }
        IncludesPrimary includesPrimary = includesPrimary();
        if (includesPrimary == null) {
            builder.append(", includesPrimary=").append(includesPrimaryRaw());
        }
        else {
            builder.append(", includesPrimary=").append(includesPrimary.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
