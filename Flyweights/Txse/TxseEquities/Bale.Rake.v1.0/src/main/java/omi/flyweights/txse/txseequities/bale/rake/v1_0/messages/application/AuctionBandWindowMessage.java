package omi.flyweights.txse.txseequities.bale.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.bale.rake.v1_0.enums.AuctionType;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.bale.rake.v1_0.types.Message;

/**
 * Represents the AuctionBandWindowMessage message from the Bale protocol.
 *
 * <p>
 * Published every 5 seconds during the Band Window to report Auction-Only volume positioned at each Participation Band boundary. The Participation Band is a volatility-based price range; its derivation methodology is described in the Participation Bands specification. Auction-Only orders entered during the Band Window that are priced outside the band have their price adjusted to the nearest boundary. The Continuous Book is excluded. Volume counting at boundaries: a limit order is counted at each boundary price at which it would be eligible to execute; a market order is counted at both boundaries. Example: a limit buy at $10.05 counts at the lower boundary if lower = $10.05, but not at the upper boundary if upper = $10.10.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionBandWindowMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Band Window Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 10;

    /**
     * Where {@link #auctionStart()} starts, from the message's start.
     */
    public static final int AUCTION_START_OFFSET = 11;

    /**
     * Where {@link #extensionCycleCount()} starts, from the message's start.
     */
    public static final int EXTENSION_CYCLE_COUNT_OFFSET = 19;

    /**
     * Where {@link #lowerParticipationBand()} starts, from the message's start.
     */
    public static final int LOWER_PARTICIPATION_BAND_OFFSET = 20;

    /**
     * The decimal places of {@link #lowerParticipationBand()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_PARTICIPATION_BAND_DECIMALS = 8;

    /**
     * Where {@link #buySharesAtLower()} starts, from the message's start.
     */
    public static final int BUY_SHARES_AT_LOWER_OFFSET = 28;

    /**
     * Where {@link #sellSharesAtLower()} starts, from the message's start.
     */
    public static final int SELL_SHARES_AT_LOWER_OFFSET = 32;

    /**
     * Where {@link #upperParticipationBand()} starts, from the message's start.
     */
    public static final int UPPER_PARTICIPATION_BAND_OFFSET = 36;

    /**
     * The decimal places of {@link #upperParticipationBand()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_PARTICIPATION_BAND_DECIMALS = 8;

    /**
     * Where {@link #buySharesAtUpper()} starts, from the message's start.
     */
    public static final int BUY_SHARES_AT_UPPER_OFFSET = 44;

    /**
     * Where {@link #sellSharesAtUpper()} starts, from the message's start.
     */
    public static final int SELL_SHARES_AT_UPPER_OFFSET = 48;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 52;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionBandWindowMessage() {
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
     * Transaction time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Symbol identifier
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Enum AuctionType. Type of auction event.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Enum AuctionType. Type of auction event.
     *
     * @return the value as it was sent
     */
    public byte auctionTypeRaw() {
        return buffer.getByte(offset + AUCTION_TYPE_OFFSET);
    }

    /**
     * Scheduled cross time for this auction, expressed as nanoseconds since the Unix epoch (UTC). For Opening and Closing auctions, reflects the Exchange's published session schedule. For Halt and IPO auctions, reflects the cross time announced for this specific event.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long auctionStart() {
        return Codec.getLongLE(buffer, offset + AUCTION_START_OFFSET);
    }

    /**
     * Extension cycle number. 0 on the first Band Window cycle. Incremented by 1 on each extension triggered by a projected clearing price outside the Participation Band. Always 0 for OPENING and CLOSING auctions, which do not support Band Window extensions.
     *
     * @return the value
     */
    public byte extensionCycleCount() {
        return buffer.getByte(offset + EXTENSION_CYCLE_COUNT_OFFSET);
    }

    /**
     * Price of the lower boundary of the Participation Band. Auction-Only sell orders entered during the Band Window and priced below this value have their price adjusted to this price.
     *
     * @return the raw integer, the value times ten to the power of LOWER_PARTICIPATION_BAND_DECIMALS
     */
    public long lowerParticipationBand() {
        return Codec.getLongLE(buffer, offset + LOWER_PARTICIPATION_BAND_OFFSET);
    }

    /**
     * Total shares of Auction-Only buy interest eligible to execute if the auction cleared at the lower Participation Band boundary.
     *
     * @return the value
     */
    public int buySharesAtLower() {
        return Codec.getIntLE(buffer, offset + BUY_SHARES_AT_LOWER_OFFSET);
    }

    /**
     * Total shares of Auction-Only sell interest eligible to execute if the auction cleared at the lower Participation Band boundary.
     *
     * @return the value
     */
    public int sellSharesAtLower() {
        return Codec.getIntLE(buffer, offset + SELL_SHARES_AT_LOWER_OFFSET);
    }

    /**
     * Price of the upper boundary of the Participation Band. Auction-Only buy orders entered during the Band Window and priced above this value have their price adjusted to this price.
     *
     * @return the raw integer, the value times ten to the power of UPPER_PARTICIPATION_BAND_DECIMALS
     */
    public long upperParticipationBand() {
        return Codec.getLongLE(buffer, offset + UPPER_PARTICIPATION_BAND_OFFSET);
    }

    /**
     * Total shares of Auction-Only buy interest eligible to execute if the auction cleared at the upper Participation Band boundary.
     *
     * @return the value
     */
    public int buySharesAtUpper() {
        return Codec.getIntLE(buffer, offset + BUY_SHARES_AT_UPPER_OFFSET);
    }

    /**
     * Total shares of Auction-Only sell interest eligible to execute if the auction cleared at the upper Participation Band boundary.
     *
     * @return the value
     */
    public int sellSharesAtUpper() {
        return Codec.getIntLE(buffer, offset + SELL_SHARES_AT_UPPER_OFFSET);
    }

    /**
     * Reserved for future use. Set to 0 by the Exchange; receivers must ignore.
     *
     * @return the value
     */
    public long reserved() {
        return Codec.getLongLE(buffer, offset + RESERVED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", auctionStart=").append(auctionStart());
        builder.append(", extensionCycleCount=").append(extensionCycleCount());
        builder.append(", lowerParticipationBand=").append(lowerParticipationBand());
        builder.append(", buySharesAtLower=").append(buySharesAtLower());
        builder.append(", sellSharesAtLower=").append(sellSharesAtLower());
        builder.append(", upperParticipationBand=").append(upperParticipationBand());
        builder.append(", buySharesAtUpper=").append(buySharesAtUpper());
        builder.append(", sellSharesAtUpper=").append(sellSharesAtUpper());
        builder.append(", reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
