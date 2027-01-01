package omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.messages.application;

import omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.enums.AuctionOpeningType;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.types.Codec;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.types.Flyweight;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.types.Message;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.types.TextView;

/**
 * Represents the AuctionSummaryMessage message from the Complex protocol.
 *
 * <p>
 * Auction Summary messages are used to disseminate the results of an auction of a complex instrument. An Opening or Re-Opening Auction Summary message for each complex instrument is sent at the conclusion of its Opening or Re-Opening auction and represents Cboe opening price.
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
     * Where {@link #complexInstrumentId()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #auctionOpeningType()} starts, from the message's start.
     */
    public static final int AUCTION_OPENING_TYPE_OFFSET = 12;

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

    private final TextView complexInstrumentIdView = new TextView(8, (byte) ' ', false, true);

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
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentId() {
        return complexInstrumentIdView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentIdRaw() {
        return Codec.getLongBE(buffer, offset + COMPLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Auction Opening Type
     *
     * @return the value, or null when the protocol declares none for {@link #auctionOpeningTypeRaw()}
     */
    public AuctionOpeningType auctionOpeningType() {
        return AuctionOpeningType.get(auctionOpeningTypeRaw());
    }

    /**
     * Auction Opening Type
     *
     * @return the value as it was sent
     */
    public char auctionOpeningTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_OPENING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The limit order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Instrument quantity added to the complex book (may be less than the number entered).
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
        builder.append(", complexInstrumentId=").append(complexInstrumentId());
        AuctionOpeningType auctionOpeningType = auctionOpeningType();
        if (auctionOpeningType == null) {
            builder.append(", auctionOpeningType=").append(auctionOpeningTypeRaw());
        }
        else {
            builder.append(", auctionOpeningType=").append(auctionOpeningType.name());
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
