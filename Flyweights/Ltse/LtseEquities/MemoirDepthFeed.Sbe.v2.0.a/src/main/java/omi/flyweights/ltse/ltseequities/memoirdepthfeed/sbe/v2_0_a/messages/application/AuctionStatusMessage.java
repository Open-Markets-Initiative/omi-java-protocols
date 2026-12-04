package omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application;

import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.enums.AuctionType;
import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.types.Codec;
import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.types.Flyweight;
import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.types.Message;

/**
 * Represents the AuctionStatusMessage message from the MemoirDepthFeed protocol.
 *
 * <p>
 * AuctionStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 87;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 10;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 18;

    /**
     * Where {@link #tieBreakerPrice()} starts, from the message's start.
     */
    public static final int TIE_BREAKER_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #tieBreakerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TIE_BREAKER_PRICE_DECIMALS = 6;

    /**
     * Where {@link #lowerCollarPrice()} starts, from the message's start.
     */
    public static final int LOWER_COLLAR_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #lowerCollarPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_COLLAR_PRICE_DECIMALS = 6;

    /**
     * Where {@link #upperCollarPrice()} starts, from the message's start.
     */
    public static final int UPPER_COLLAR_PRICE_OFFSET = 35;

    /**
     * The decimal places of {@link #upperCollarPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_COLLAR_PRICE_DECIMALS = 6;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 43;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #referenceBuyQuantity()} starts, from the message's start.
     */
    public static final int REFERENCE_BUY_QUANTITY_OFFSET = 51;

    /**
     * Where {@link #referenceSellQuantity()} starts, from the message's start.
     */
    public static final int REFERENCE_SELL_QUANTITY_OFFSET = 59;

    /**
     * Where {@link #indicativePrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_OFFSET = 67;

    /**
     * The decimal places of {@link #indicativePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #auctionOnlyPrice()} starts, from the message's start.
     */
    public static final int AUCTION_ONLY_PRICE_OFFSET = 75;

    /**
     * The decimal places of {@link #auctionOnlyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_ONLY_PRICE_DECIMALS = 6;

    /**
     * Where {@link #numberOfExtensions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_EXTENSIONS_OFFSET = 83;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionStatusMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * AuctionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongBE(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * AuctionType
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * AuctionType
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * TieBreakerPrice
     *
     * @return the raw integer, the value times ten to the power of TIE_BREAKER_PRICE_DECIMALS
     */
    public long tieBreakerPrice() {
        return Codec.getLongBE(buffer, offset + TIE_BREAKER_PRICE_OFFSET);
    }

    /**
     * LowerCollarPrice
     *
     * @return the raw integer, the value times ten to the power of LOWER_COLLAR_PRICE_DECIMALS
     */
    public long lowerCollarPrice() {
        return Codec.getLongBE(buffer, offset + LOWER_COLLAR_PRICE_OFFSET);
    }

    /**
     * UpperCollarPrice
     *
     * @return the raw integer, the value times ten to the power of UPPER_COLLAR_PRICE_DECIMALS
     */
    public long upperCollarPrice() {
        return Codec.getLongBE(buffer, offset + UPPER_COLLAR_PRICE_OFFSET);
    }

    /**
     * ReferencePrice
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongBE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * ReferenceBuyQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long referenceBuyQuantity() {
        return Codec.getLongBE(buffer, offset + REFERENCE_BUY_QUANTITY_OFFSET);
    }

    /**
     * ReferenceSellQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long referenceSellQuantity() {
        return Codec.getLongBE(buffer, offset + REFERENCE_SELL_QUANTITY_OFFSET);
    }

    /**
     * IndicativePrice
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_PRICE_DECIMALS
     */
    public long indicativePrice() {
        return Codec.getLongBE(buffer, offset + INDICATIVE_PRICE_OFFSET);
    }

    /**
     * AuctionOnlyPrice
     *
     * @return the raw integer, the value times ten to the power of AUCTION_ONLY_PRICE_DECIMALS
     */
    public long auctionOnlyPrice() {
        return Codec.getLongBE(buffer, offset + AUCTION_ONLY_PRICE_OFFSET);
    }

    /**
     * NumberOfExtensions
     *
     * @return the value
     */
    public long numberOfExtensions() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_EXTENSIONS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", tieBreakerPrice=").append(tieBreakerPrice());
        builder.append(", lowerCollarPrice=").append(lowerCollarPrice());
        builder.append(", upperCollarPrice=").append(upperCollarPrice());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", referenceBuyQuantity=").append(Long.toUnsignedString(referenceBuyQuantity()));
        builder.append(", referenceSellQuantity=").append(Long.toUnsignedString(referenceSellQuantity()));
        builder.append(", indicativePrice=").append(indicativePrice());
        builder.append(", auctionOnlyPrice=").append(auctionOnlyPrice());
        builder.append(", numberOfExtensions=").append(numberOfExtensions());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
