package omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_49.messages.application;

import omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_49.enums.AuctionSummaryAuctionType;
import omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_49.types.Codec;
import omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_49.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_49.types.Message;
import omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_49.types.TextView;

/**
 * Represents the AuctionSummaryMessage message from the ComplexAuction protocol.
 *
 * <p>
 * Auction Summary messages are used to disseminate the results of the Opening and Re-Opening process of a complex instrument. An Opening or Re-Opening Auction Summary message for each complex instrument is sent at the conclusion of the Opening or Re-Opening process and represents the Cboe opening price. See the Cboe Titanium U.S. Options Complex Book Process for more information.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #complexInstrumentIdLong()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_LONG_OFFSET = 4;

    /**
     * Where {@link #auctionSummaryAuctionType()} starts, from the message's start.
     */
    public static final int AUCTION_SUMMARY_AUCTION_TYPE_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 21;

    private final TextView complexInstrumentIdLongView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionSummaryMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Complex Instrument right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentIdLong() {
        return complexInstrumentIdLongView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_LONG_OFFSET);
    }

    /**
     * Complex Instrument right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentIdLongRaw() {
        return Codec.getLongBE(buffer, offset + COMPLEX_INSTRUMENT_ID_LONG_OFFSET);
    }

    /**
     * G = GTH Opening (C1 Only), O = RTH Opening (C1 Only), H = Halt Re-Opening.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionSummaryAuctionTypeRaw()}
     */
    public AuctionSummaryAuctionType auctionSummaryAuctionType() {
        return AuctionSummaryAuctionType.get(auctionSummaryAuctionTypeRaw());
    }

    /**
     * G = GTH Opening (C1 Only), O = RTH Opening (C1 Only), H = Halt Re-Opening.
     *
     * @return the value as it was sent
     */
    public char auctionSummaryAuctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_SUMMARY_AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Auction price. The price field will be populated for all Auctions on EDGX Options, and for Complex SAM Auctions on C1. This field will reflect the auction start price for SPX, SPXW, and SPXO Complex AIMs on C1. For all other Complex AIMs on C1, this field will be set to zero. This field will be set to zero for COA on C1, C2, and BZX.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Instrument quantity.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentIdLong=").append(complexInstrumentIdLong());
        AuctionSummaryAuctionType auctionSummaryAuctionType = auctionSummaryAuctionType();
        if (auctionSummaryAuctionType == null) {
            builder.append(", auctionSummaryAuctionType=").append(auctionSummaryAuctionTypeRaw());
        }
        else {
            builder.append(", auctionSummaryAuctionType=").append(auctionSummaryAuctionType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
