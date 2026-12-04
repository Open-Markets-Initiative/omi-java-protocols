package omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application;

import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.enums.AuctionType;
import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.enums.SaleCondition1;
import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.enums.SaleCondition2;
import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.enums.SaleCondition3;
import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.enums.SaleCondition4;
import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.types.Codec;
import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.types.Flyweight;
import omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.types.Message;

/**
 * Represents the AuctionTradeMessage message from the MemoirDepthFeed protocol.
 *
 * <p>
 * AuctionTradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 47;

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
     * Where {@link #auctionQuantity()} starts, from the message's start.
     */
    public static final int AUCTION_QUANTITY_OFFSET = 19;

    /**
     * Where {@link #auctionPrice()} starts, from the message's start.
     */
    public static final int AUCTION_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #auctionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_PRICE_DECIMALS = 6;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 35;

    /**
     * Where {@link #saleCondition1()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_1_OFFSET = 43;

    /**
     * Where {@link #saleCondition2()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_2_OFFSET = 44;

    /**
     * Where {@link #saleCondition3()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_3_OFFSET = 45;

    /**
     * Where {@link #saleCondition4()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_4_OFFSET = 46;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionTradeMessage() {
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
     * AuctionQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionQuantity() {
        return Codec.getLongBE(buffer, offset + AUCTION_QUANTITY_OFFSET);
    }

    /**
     * AuctionPrice
     *
     * @return the raw integer, the value times ten to the power of AUCTION_PRICE_DECIMALS
     */
    public long auctionPrice() {
        return Codec.getLongBE(buffer, offset + AUCTION_PRICE_OFFSET);
    }

    /**
     * TradeId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * SaleCondition1
     *
     * @return the value, or null when the protocol declares none for {@link #saleCondition1Raw()}
     */
    public SaleCondition1 saleCondition1() {
        return SaleCondition1.get(saleCondition1Raw());
    }

    /**
     * SaleCondition1
     *
     * @return the value as it was sent
     */
    public char saleCondition1Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_1_OFFSET) & 0xFF);
    }

    /**
     * SaleCondition2
     *
     * @return the value, or null when the protocol declares none for {@link #saleCondition2Raw()}
     */
    public SaleCondition2 saleCondition2() {
        return SaleCondition2.get(saleCondition2Raw());
    }

    /**
     * SaleCondition2
     *
     * @return the value as it was sent
     */
    public char saleCondition2Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_2_OFFSET) & 0xFF);
    }

    /**
     * SaleCondition3
     *
     * @return the value, or null when the protocol declares none for {@link #saleCondition3Raw()}
     */
    public SaleCondition3 saleCondition3() {
        return SaleCondition3.get(saleCondition3Raw());
    }

    /**
     * SaleCondition3
     *
     * @return the value as it was sent
     */
    public char saleCondition3Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_3_OFFSET) & 0xFF);
    }

    /**
     * SaleCondition4
     *
     * @return the value, or null when the protocol declares none for {@link #saleCondition4Raw()}
     */
    public SaleCondition4 saleCondition4() {
        return SaleCondition4.get(saleCondition4Raw());
    }

    /**
     * SaleCondition4
     *
     * @return the value as it was sent
     */
    public char saleCondition4Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_4_OFFSET) & 0xFF);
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
        builder.append(", auctionQuantity=").append(Long.toUnsignedString(auctionQuantity()));
        builder.append(", auctionPrice=").append(auctionPrice());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        SaleCondition1 saleCondition1 = saleCondition1();
        if (saleCondition1 == null) {
            builder.append(", saleCondition1=").append(saleCondition1Raw());
        }
        else {
            builder.append(", saleCondition1=").append(saleCondition1.name());
        }
        SaleCondition2 saleCondition2 = saleCondition2();
        if (saleCondition2 == null) {
            builder.append(", saleCondition2=").append(saleCondition2Raw());
        }
        else {
            builder.append(", saleCondition2=").append(saleCondition2.name());
        }
        SaleCondition3 saleCondition3 = saleCondition3();
        if (saleCondition3 == null) {
            builder.append(", saleCondition3=").append(saleCondition3Raw());
        }
        else {
            builder.append(", saleCondition3=").append(saleCondition3.name());
        }
        SaleCondition4 saleCondition4 = saleCondition4();
        if (saleCondition4 == null) {
            builder.append(", saleCondition4=").append(saleCondition4Raw());
        }
        else {
            builder.append(", saleCondition4=").append(saleCondition4.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
