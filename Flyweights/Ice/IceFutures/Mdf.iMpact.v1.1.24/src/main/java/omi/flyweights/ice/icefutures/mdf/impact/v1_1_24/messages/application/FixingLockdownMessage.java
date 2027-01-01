package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.IsBalanced;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.IsFinal;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.TextView;

/**
 * Represents the FixingLockdownMessage message from the Mdf protocol.
 *
 * <p>
 * This message supports ICE Benchmark Administration’s (IBA) electronic Gold Auction and it is disseminated at the end of each auction round, and again once the auction end, and the final price is published.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FixingLockdownMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fixing Lockdown Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 78;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #auctionDate()} starts, from the message's start.
     */
    public static final int AUCTION_DATE_OFFSET = 4;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 14;

    /**
     * Where {@link #description()} starts, from the message's start.
     */
    public static final int DESCRIPTION_OFFSET = 22;

    /**
     * Where {@link #round()} starts, from the message's start.
     */
    public static final int ROUND_OFFSET = 42;

    /**
     * Where {@link #aggBidQty()} starts, from the message's start.
     */
    public static final int AGG_BID_QTY_OFFSET = 44;

    /**
     * Where {@link #aggOfferQty()} starts, from the message's start.
     */
    public static final int AGG_OFFER_QTY_OFFSET = 48;

    /**
     * Where {@link #usdPrice()} starts, from the message's start.
     */
    public static final int USD_PRICE_OFFSET = 52;

    /**
     * The decimal places of {@link #usdPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int USD_PRICE_DECIMALS = 2;

    /**
     * Where {@link #isBalanced()} starts, from the message's start.
     */
    public static final int IS_BALANCED_OFFSET = 60;

    /**
     * Where {@link #isFinal()} starts, from the message's start.
     */
    public static final int IS_FINAL_OFFSET = 61;

    /**
     * Where {@link #gbpPrice()} starts, from the message's start.
     */
    public static final int GBP_PRICE_OFFSET = 62;

    /**
     * The decimal places of {@link #gbpPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int GBP_PRICE_DECIMALS = 3;

    /**
     * Where {@link #eurPrice()} starts, from the message's start.
     */
    public static final int EUR_PRICE_OFFSET = 70;

    /**
     * The decimal places of {@link #eurPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EUR_PRICE_DECIMALS = 3;

    private final TextView descriptionView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FixingLockdownMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Date format
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long auctionDate() {
        return Codec.getClock(buffer, offset + AUCTION_DATE_OFFSET, 10, "oo-dd-yyyy");
    }

    /**
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    /**
     * The auction runs twice daily at 10:30am and 3:00pm London time. The values disseminated via this field are: ‘GOLD_1030’, ‘GOLD_1500’
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView description() {
        return descriptionView.wrap(buffer, offset + DESCRIPTION_OFFSET);
    }

    /**
     * Round
     *
     * @return the value
     */
    public short round() {
        return Codec.getShortBE(buffer, offset + ROUND_OFFSET);
    }

    /**
     * Aggregate bid quantity
     *
     * @return the value
     */
    public int aggBidQty() {
        return Codec.getIntBE(buffer, offset + AGG_BID_QTY_OFFSET);
    }

    /**
     * Aggregate offer quantity
     *
     * @return the value
     */
    public int aggOfferQty() {
        return Codec.getIntBE(buffer, offset + AGG_OFFER_QTY_OFFSET);
    }

    /**
     * Auctioneers price for the round in USD. Use 2 decimal places for USD Price.
     *
     * @return the raw integer, the value times ten to the power of USD_PRICE_DECIMALS
     */
    public long usdPrice() {
        return Codec.getLongBE(buffer, offset + USD_PRICE_OFFSET);
    }

    /**
     * ‘Y’/’N’
     *
     * @return the value, or null when the protocol declares none for {@link #isBalancedRaw()}
     */
    public IsBalanced isBalanced() {
        return IsBalanced.get(isBalancedRaw());
    }

    /**
     * ‘Y’/’N’
     *
     * @return the value as it was sent
     */
    public char isBalancedRaw() {
        return (char) (buffer.getByte(offset + IS_BALANCED_OFFSET) & 0xFF);
    }

    /**
     * ‘Y’/’N’
     *
     * @return the value, or null when the protocol declares none for {@link #isFinalRaw()}
     */
    public IsFinal isFinal() {
        return IsFinal.get(isFinalRaw());
    }

    /**
     * ‘Y’/’N’
     *
     * @return the value as it was sent
     */
    public char isFinalRaw() {
        return (char) (buffer.getByte(offset + IS_FINAL_OFFSET) & 0xFF);
    }

    /**
     * Auctioneers price for the round in GBP. Use 3 decimal places for GBP Price.
     *
     * @return the raw integer, the value times ten to the power of GBP_PRICE_DECIMALS
     */
    public long gbpPrice() {
        return Codec.getLongBE(buffer, offset + GBP_PRICE_OFFSET);
    }

    /**
     * Auctioneers price for the round in EUR. Use 3 decimal places for EUR Price.
     *
     * @return the raw integer, the value times ten to the power of EUR_PRICE_DECIMALS
     */
    public long eurPrice() {
        return Codec.getLongBE(buffer, offset + EUR_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", auctionDate=");
        Codec.appendText(builder, buffer, offset + AUCTION_DATE_OFFSET, 10);
        builder.append(", messageDateTime=").append(messageDateTime());
        builder.append(", description=").append(description());
        builder.append(", round=").append(round());
        builder.append(", aggBidQty=").append(aggBidQty());
        builder.append(", aggOfferQty=").append(aggOfferQty());
        builder.append(", usdPrice=").append(usdPrice());
        IsBalanced isBalanced = isBalanced();
        if (isBalanced == null) {
            builder.append(", isBalanced=").append(isBalancedRaw());
        }
        else {
            builder.append(", isBalanced=").append(isBalanced.name());
        }
        IsFinal isFinal = isFinal();
        if (isFinal == null) {
            builder.append(", isFinal=").append(isFinalRaw());
        }
        else {
            builder.append(", isFinal=").append(isFinal.name());
        }
        builder.append(", gbpPrice=").append(gbpPrice());
        builder.append(", eurPrice=").append(eurPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
