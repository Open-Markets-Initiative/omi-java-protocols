package omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums.AskBidTypeCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesOneSidedAuctionMessage message from the SecuritiesB protocol.
 *
 * <p>
 * One-Sided Auction (IFMSBTD0015) — Securities B KONEX. Auction application quantity, minimum trading volume/price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesOneSidedAuctionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities One Sided Auction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #askBidTypeCode()} starts, from the message's start.
     */
    public static final int ASK_BID_TYPE_CODE_OFFSET = 20;

    /**
     * Where {@link #memberNumber()} starts, from the message's start.
     */
    public static final int MEMBER_NUMBER_OFFSET = 21;

    /**
     * Where {@link #oneSidedAuctionApplicationQuantity()} starts, from the message's start.
     */
    public static final int ONE_SIDED_AUCTION_APPLICATION_QUANTITY_OFFSET = 26;

    /**
     * Where {@link #oneSidedAuctionMinimumTradingVolume()} starts, from the message's start.
     */
    public static final int ONE_SIDED_AUCTION_MINIMUM_TRADING_VOLUME_OFFSET = 38;

    /**
     * Where {@link #oneSidedAuctionMinimumBiddingPrice()} starts, from the message's start.
     */
    public static final int ONE_SIDED_AUCTION_MINIMUM_BIDDING_PRICE_OFFSET = 50;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 61;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView memberNumberView = new TextView(5, (byte) ' ', false, true);

    private final TextView oneSidedAuctionMinimumBiddingPriceView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesOneSidedAuctionMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Ask/Bid Type Code 1: ASK 2: BID 3: BID + ASK
     *
     * @return the value, or null when the protocol declares none for {@link #askBidTypeCodeRaw()}
     */
    public AskBidTypeCode askBidTypeCode() {
        return AskBidTypeCode.get(askBidTypeCodeRaw());
    }

    /**
     * Ask/Bid Type Code 1: ASK 2: BID 3: BID + ASK
     *
     * @return the value as it was sent
     */
    public char askBidTypeCodeRaw() {
        return (char) (buffer.getByte(offset + ASK_BID_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Member Number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberNumber() {
        return memberNumberView.wrap(buffer, offset + MEMBER_NUMBER_OFFSET);
    }

    /**
     * Member Number
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberNumberRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MEMBER_NUMBER_OFFSET);
    }

    /**
     * One-Sided Auction_Ask Application Quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long oneSidedAuctionApplicationQuantity() {
        return Codec.getDigits(buffer, offset + ONE_SIDED_AUCTION_APPLICATION_QUANTITY_OFFSET, 12);
    }

    /**
     * One-Sided Auction_Minimum Ask Trading Volume
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long oneSidedAuctionMinimumTradingVolume() {
        return Codec.getDigits(buffer, offset + ONE_SIDED_AUCTION_MINIMUM_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * One-Sided Auction_Minimum Bidding Price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oneSidedAuctionMinimumBiddingPrice() {
        return oneSidedAuctionMinimumBiddingPriceView.wrap(buffer, offset + ONE_SIDED_AUCTION_MINIMUM_BIDDING_PRICE_OFFSET);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", isinCode=").append(isinCode());
        AskBidTypeCode askBidTypeCode = askBidTypeCode();
        if (askBidTypeCode == null) {
            builder.append(", askBidTypeCode=").append(askBidTypeCodeRaw());
        }
        else {
            builder.append(", askBidTypeCode=").append(askBidTypeCode.name());
        }
        builder.append(", memberNumber=").append(memberNumber());
        builder.append(", oneSidedAuctionApplicationQuantity=");
        Codec.appendText(builder, buffer, offset + ONE_SIDED_AUCTION_APPLICATION_QUANTITY_OFFSET, 12);
        builder.append(", oneSidedAuctionMinimumTradingVolume=");
        Codec.appendText(builder, buffer, offset + ONE_SIDED_AUCTION_MINIMUM_TRADING_VOLUME_OFFSET, 12);
        builder.append(", oneSidedAuctionMinimumBiddingPrice=").append(oneSidedAuctionMinimumBiddingPrice());
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
