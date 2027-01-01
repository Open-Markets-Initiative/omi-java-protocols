package omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.messages.application;

import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.enums.AuctionType;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.Codec;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.Message;
import omi.flyweights.cboe.edgxoptions.complextop.pitch.v1_1_54.types.TextView;

/**
 * Represents the AuctionSummaryMessage message from the ComplexTop protocol.
 *
 * <p>
 * Auction Summary messages are used to disseminate the results of an auction of a complex instrument. An Opening or Re-Opening Auction Summary message for each complex instrument is sent at the conclusion of its Opening or Re-Opening auction and represents the Cboe opening price.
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
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 12;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 13;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #quantityLong()} starts, from the message's start.
     */
    public static final int QUANTITY_LONG_OFFSET = 21;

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
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * G = GTH Opening (C1 Only), O = RTH Opening (C1 Only), H = Halt Re-Opening.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price (may be a zero or negative price for some instruments).
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * Total number of contracts on the inside book (customer and non-customer). A zero value denotes there is no Bid/Ask.
     *
     * @return the value
     */
    public long quantityLong() {
        return Codec.getIntLE(buffer, offset + QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentIdLong=").append(complexInstrumentIdLong());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", priceLong=").append(priceLong());
        builder.append(", quantityLong=").append(quantityLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
