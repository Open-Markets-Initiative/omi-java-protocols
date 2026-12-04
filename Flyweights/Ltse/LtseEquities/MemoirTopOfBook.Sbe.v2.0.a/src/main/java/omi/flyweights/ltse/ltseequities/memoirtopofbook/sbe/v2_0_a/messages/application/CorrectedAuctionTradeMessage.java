package omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.messages.application;

import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.CorrectedSaleCondition1;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.CorrectedSaleCondition2;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.CorrectedSaleCondition3;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.CorrectedSaleCondition4;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.OriginalSaleCondition1;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.OriginalSaleCondition2;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.OriginalSaleCondition3;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.OriginalSaleCondition4;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Codec;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Flyweight;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Message;

/**
 * Represents the CorrectedAuctionTradeMessage message from the MemoirTopOfBook protocol.
 *
 * <p>
 * CorrectedAuctionTradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CorrectedAuctionTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Corrected Auction Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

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
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 18;

    /**
     * Where {@link #originalAuctionQuantity()} starts, from the message's start.
     */
    public static final int ORIGINAL_AUCTION_QUANTITY_OFFSET = 26;

    /**
     * Where {@link #originalAuctionPrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_AUCTION_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #originalAuctionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_AUCTION_PRICE_DECIMALS = 6;

    /**
     * Where {@link #originalSaleCondition1()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_1_OFFSET = 42;

    /**
     * Where {@link #originalSaleCondition2()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_2_OFFSET = 43;

    /**
     * Where {@link #originalSaleCondition3()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_3_OFFSET = 44;

    /**
     * Where {@link #originalSaleCondition4()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_4_OFFSET = 45;

    /**
     * Where {@link #correctedAuctionQuantity()} starts, from the message's start.
     */
    public static final int CORRECTED_AUCTION_QUANTITY_OFFSET = 46;

    /**
     * Where {@link #correctedAuctionPrice()} starts, from the message's start.
     */
    public static final int CORRECTED_AUCTION_PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #correctedAuctionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_AUCTION_PRICE_DECIMALS = 6;

    /**
     * Where {@link #correctedSaleCondition1()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_1_OFFSET = 62;

    /**
     * Where {@link #correctedSaleCondition2()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_2_OFFSET = 63;

    /**
     * Where {@link #correctedSaleCondition3()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_3_OFFSET = 64;

    /**
     * Where {@link #correctedSaleCondition4()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_4_OFFSET = 65;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CorrectedAuctionTradeMessage() {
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
     * TradeID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * OriginalAuctionQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalAuctionQuantity() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_AUCTION_QUANTITY_OFFSET);
    }

    /**
     * OriginalAuctionPrice
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_AUCTION_PRICE_DECIMALS
     */
    public long originalAuctionPrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_AUCTION_PRICE_OFFSET);
    }

    /**
     * OriginalSaleCondition1
     *
     * @return the value, or null when the protocol declares none for {@link #originalSaleCondition1Raw()}
     */
    public OriginalSaleCondition1 originalSaleCondition1() {
        return OriginalSaleCondition1.get(originalSaleCondition1Raw());
    }

    /**
     * OriginalSaleCondition1
     *
     * @return the value as it was sent
     */
    public char originalSaleCondition1Raw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SALE_CONDITION_1_OFFSET) & 0xFF);
    }

    /**
     * OriginalSaleCondition2
     *
     * @return the value, or null when the protocol declares none for {@link #originalSaleCondition2Raw()}
     */
    public OriginalSaleCondition2 originalSaleCondition2() {
        return OriginalSaleCondition2.get(originalSaleCondition2Raw());
    }

    /**
     * OriginalSaleCondition2
     *
     * @return the value as it was sent
     */
    public char originalSaleCondition2Raw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SALE_CONDITION_2_OFFSET) & 0xFF);
    }

    /**
     * OriginalSaleCondition3
     *
     * @return the value, or null when the protocol declares none for {@link #originalSaleCondition3Raw()}
     */
    public OriginalSaleCondition3 originalSaleCondition3() {
        return OriginalSaleCondition3.get(originalSaleCondition3Raw());
    }

    /**
     * OriginalSaleCondition3
     *
     * @return the value as it was sent
     */
    public char originalSaleCondition3Raw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SALE_CONDITION_3_OFFSET) & 0xFF);
    }

    /**
     * OriginalSaleCondition4
     *
     * @return the value, or null when the protocol declares none for {@link #originalSaleCondition4Raw()}
     */
    public OriginalSaleCondition4 originalSaleCondition4() {
        return OriginalSaleCondition4.get(originalSaleCondition4Raw());
    }

    /**
     * OriginalSaleCondition4
     *
     * @return the value as it was sent
     */
    public char originalSaleCondition4Raw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SALE_CONDITION_4_OFFSET) & 0xFF);
    }

    /**
     * CorrectedAuctionQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long correctedAuctionQuantity() {
        return Codec.getLongBE(buffer, offset + CORRECTED_AUCTION_QUANTITY_OFFSET);
    }

    /**
     * CorrectedAuctionPrice
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_AUCTION_PRICE_DECIMALS
     */
    public long correctedAuctionPrice() {
        return Codec.getLongBE(buffer, offset + CORRECTED_AUCTION_PRICE_OFFSET);
    }

    /**
     * CorrectedSaleCondition1
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSaleCondition1Raw()}
     */
    public CorrectedSaleCondition1 correctedSaleCondition1() {
        return CorrectedSaleCondition1.get(correctedSaleCondition1Raw());
    }

    /**
     * CorrectedSaleCondition1
     *
     * @return the value as it was sent
     */
    public char correctedSaleCondition1Raw() {
        return (char) (buffer.getByte(offset + CORRECTED_SALE_CONDITION_1_OFFSET) & 0xFF);
    }

    /**
     * CorrectedSaleCondition2
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSaleCondition2Raw()}
     */
    public CorrectedSaleCondition2 correctedSaleCondition2() {
        return CorrectedSaleCondition2.get(correctedSaleCondition2Raw());
    }

    /**
     * CorrectedSaleCondition2
     *
     * @return the value as it was sent
     */
    public char correctedSaleCondition2Raw() {
        return (char) (buffer.getByte(offset + CORRECTED_SALE_CONDITION_2_OFFSET) & 0xFF);
    }

    /**
     * CorrectedSaleCondition3
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSaleCondition3Raw()}
     */
    public CorrectedSaleCondition3 correctedSaleCondition3() {
        return CorrectedSaleCondition3.get(correctedSaleCondition3Raw());
    }

    /**
     * CorrectedSaleCondition3
     *
     * @return the value as it was sent
     */
    public char correctedSaleCondition3Raw() {
        return (char) (buffer.getByte(offset + CORRECTED_SALE_CONDITION_3_OFFSET) & 0xFF);
    }

    /**
     * CorrectedSaleCondition4
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSaleCondition4Raw()}
     */
    public CorrectedSaleCondition4 correctedSaleCondition4() {
        return CorrectedSaleCondition4.get(correctedSaleCondition4Raw());
    }

    /**
     * CorrectedSaleCondition4
     *
     * @return the value as it was sent
     */
    public char correctedSaleCondition4Raw() {
        return (char) (buffer.getByte(offset + CORRECTED_SALE_CONDITION_4_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", originalAuctionQuantity=").append(Long.toUnsignedString(originalAuctionQuantity()));
        builder.append(", originalAuctionPrice=").append(originalAuctionPrice());
        OriginalSaleCondition1 originalSaleCondition1 = originalSaleCondition1();
        if (originalSaleCondition1 == null) {
            builder.append(", originalSaleCondition1=").append(originalSaleCondition1Raw());
        }
        else {
            builder.append(", originalSaleCondition1=").append(originalSaleCondition1.name());
        }
        OriginalSaleCondition2 originalSaleCondition2 = originalSaleCondition2();
        if (originalSaleCondition2 == null) {
            builder.append(", originalSaleCondition2=").append(originalSaleCondition2Raw());
        }
        else {
            builder.append(", originalSaleCondition2=").append(originalSaleCondition2.name());
        }
        OriginalSaleCondition3 originalSaleCondition3 = originalSaleCondition3();
        if (originalSaleCondition3 == null) {
            builder.append(", originalSaleCondition3=").append(originalSaleCondition3Raw());
        }
        else {
            builder.append(", originalSaleCondition3=").append(originalSaleCondition3.name());
        }
        OriginalSaleCondition4 originalSaleCondition4 = originalSaleCondition4();
        if (originalSaleCondition4 == null) {
            builder.append(", originalSaleCondition4=").append(originalSaleCondition4Raw());
        }
        else {
            builder.append(", originalSaleCondition4=").append(originalSaleCondition4.name());
        }
        builder.append(", correctedAuctionQuantity=").append(Long.toUnsignedString(correctedAuctionQuantity()));
        builder.append(", correctedAuctionPrice=").append(correctedAuctionPrice());
        CorrectedSaleCondition1 correctedSaleCondition1 = correctedSaleCondition1();
        if (correctedSaleCondition1 == null) {
            builder.append(", correctedSaleCondition1=").append(correctedSaleCondition1Raw());
        }
        else {
            builder.append(", correctedSaleCondition1=").append(correctedSaleCondition1.name());
        }
        CorrectedSaleCondition2 correctedSaleCondition2 = correctedSaleCondition2();
        if (correctedSaleCondition2 == null) {
            builder.append(", correctedSaleCondition2=").append(correctedSaleCondition2Raw());
        }
        else {
            builder.append(", correctedSaleCondition2=").append(correctedSaleCondition2.name());
        }
        CorrectedSaleCondition3 correctedSaleCondition3 = correctedSaleCondition3();
        if (correctedSaleCondition3 == null) {
            builder.append(", correctedSaleCondition3=").append(correctedSaleCondition3Raw());
        }
        else {
            builder.append(", correctedSaleCondition3=").append(correctedSaleCondition3.name());
        }
        CorrectedSaleCondition4 correctedSaleCondition4 = correctedSaleCondition4();
        if (correctedSaleCondition4 == null) {
            builder.append(", correctedSaleCondition4=").append(correctedSaleCondition4Raw());
        }
        else {
            builder.append(", correctedSaleCondition4=").append(correctedSaleCondition4.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
