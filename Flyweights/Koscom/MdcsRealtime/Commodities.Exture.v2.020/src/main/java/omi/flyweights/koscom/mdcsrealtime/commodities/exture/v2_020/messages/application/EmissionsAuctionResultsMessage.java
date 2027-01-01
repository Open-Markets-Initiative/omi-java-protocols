package omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_020.types.TextView;

/**
 * Represents the EmissionsAuctionResultsMessage message from the Commodities protocol.
 *
 * <p>
 * Emissions Auction Results per Issue.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EmissionsAuctionResultsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Emissions Auction Results Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 90;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 12;

    /**
     * Where {@link #auctionBidVolume()} starts, from the message's start.
     */
    public static final int AUCTION_BID_VOLUME_OFFSET = 18;

    /**
     * Where {@link #auctionPrice()} starts, from the message's start.
     */
    public static final int AUCTION_PRICE_OFFSET = 30;

    /**
     * Where {@link #auctionVolume()} starts, from the message's start.
     */
    public static final int AUCTION_VOLUME_OFFSET = 41;

    /**
     * Where {@link #volumeInTheBidInvitation()} starts, from the message's start.
     */
    public static final int VOLUME_IN_THE_BID_INVITATION_OFFSET = 53;

    /**
     * Where {@link #numberOfBidders()} starts, from the message's start.
     */
    public static final int NUMBER_OF_BIDDERS_OFFSET = 65;

    /**
     * Where {@link #bidToCoverRatio()} starts, from the message's start.
     */
    public static final int BID_TO_COVER_RATIO_OFFSET = 78;

    /**
     * The decimal places of {@link #bidToCoverRatio()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BID_TO_COVER_RATIO_DECIMALS = 2;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 89;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView auctionPriceView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EmissionsAuctionResultsMessage() {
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
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * Auction_Bid Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long auctionBidVolume() {
        return Codec.getDigits(buffer, offset + AUCTION_BID_VOLUME_OFFSET, 12);
    }

    /**
     * Auction Price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView auctionPrice() {
        return auctionPriceView.wrap(buffer, offset + AUCTION_PRICE_OFFSET);
    }

    /**
     * Auction Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long auctionVolume() {
        return Codec.getDigits(buffer, offset + AUCTION_VOLUME_OFFSET, 12);
    }

    /**
     * Volume in the Bid Invitation.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long volumeInTheBidInvitation() {
        return Codec.getDigits(buffer, offset + VOLUME_IN_THE_BID_INVITATION_OFFSET, 12);
    }

    /**
     * Number of Bidders.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfBidders() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_BIDDERS_OFFSET, 13);
    }

    /**
     * Bid-to-cover Ratio.
     *
     * @return the raw integer, the value times ten to the power of BID_TO_COVER_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bidToCoverRatio() {
        return Codec.getTextDecimal(buffer, offset + BID_TO_COVER_RATIO_OFFSET, 11, 2, true);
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
        builder.append("isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", auctionBidVolume=");
        Codec.appendText(builder, buffer, offset + AUCTION_BID_VOLUME_OFFSET, 12);
        builder.append(", auctionPrice=").append(auctionPrice());
        builder.append(", auctionVolume=");
        Codec.appendText(builder, buffer, offset + AUCTION_VOLUME_OFFSET, 12);
        builder.append(", volumeInTheBidInvitation=");
        Codec.appendText(builder, buffer, offset + VOLUME_IN_THE_BID_INVITATION_OFFSET, 12);
        builder.append(", numberOfBidders=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_BIDDERS_OFFSET, 13);
        builder.append(", bidToCoverRatio=");
        Codec.appendText(builder, buffer, offset + BID_TO_COVER_RATIO_OFFSET, 11);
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
