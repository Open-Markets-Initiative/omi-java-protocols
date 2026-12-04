package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums.AuctionSummaryType;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Message;

/**
 * Represents the OptionsAuctionSummaryMessage message from the MarketData protocol.
 *
 * <p>
 * OptionsAuctionSummaryMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsAuctionSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Auction Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #auctionSummaryType()} starts, from the message's start.
     */
    public static final int AUCTION_SUMMARY_TYPE_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #contracts()} starts, from the message's start.
     */
    public static final int CONTRACTS_OFFSET = 21;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsAuctionSummaryMessage() {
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
     * time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long time() {
        return Codec.getLongLE(buffer, offset + TIME_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * auctionSummaryType
     *
     * @return the value, or null when the protocol declares none for {@link #auctionSummaryTypeRaw()}
     */
    public AuctionSummaryType auctionSummaryType() {
        return AuctionSummaryType.get(auctionSummaryTypeRaw());
    }

    /**
     * auctionSummaryType
     *
     * @return the value as it was sent
     */
    public byte auctionSummaryTypeRaw() {
        return buffer.getByte(offset + AUCTION_SUMMARY_TYPE_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * contracts
     *
     * @return the value
     */
    public long contracts() {
        return Codec.getIntLE(buffer, offset + CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", instrumentId=").append(instrumentId());
        AuctionSummaryType auctionSummaryType = auctionSummaryType();
        if (auctionSummaryType == null) {
            builder.append(", auctionSummaryType=").append(auctionSummaryTypeRaw());
        }
        else {
            builder.append(", auctionSummaryType=").append(auctionSummaryType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", contracts=").append(contracts());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
