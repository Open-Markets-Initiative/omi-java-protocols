package omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.messages.application;

import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.enums.AuctionType;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.enums.CustomerIndicator;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.enums.Side;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.groups.DacDeltaEntry;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.groups.DacDeltaList;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Codec;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Flyweight;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Message;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.TextView;

/**
 * Represents the DacAuctionNotificationMessage message from the Flex protocol.
 *
 * <p>
 * DAC Auction Notification messages are used to disseminate order details of a DAC FLEX Auction.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DacAuctionNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dac Auction Notification Message";

    /**
     * The least length of the message in bytes, with no Dac Delta entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 54;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #flexInstrumentId()} starts, from the message's start.
     */
    public static final int FLEX_INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 10;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 18;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 19;

    /**
     * Where {@link #signedPriceLong()} starts, from the message's start.
     */
    public static final int SIGNED_PRICE_LONG_OFFSET = 20;

    /**
     * The decimal places of {@link #signedPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int SIGNED_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #quantityLong()} starts, from the message's start.
     */
    public static final int QUANTITY_LONG_OFFSET = 28;

    /**
     * Where {@link #customerIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_INDICATOR_OFFSET = 32;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 33;

    /**
     * Where {@link #auctionEndOffset()} starts, from the message's start.
     */
    public static final int AUCTION_END_OFFSET_OFFSET = 37;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 41;

    /**
     * Where {@link #dacReferencePrice()} starts, from the message's start.
     */
    public static final int DAC_REFERENCE_PRICE_OFFSET = 45;

    /**
     * The decimal places of {@link #dacReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DAC_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #dacDeltaCount()} starts, from the message's start.
     */
    public static final int DAC_DELTA_COUNT_OFFSET = 53;

    /**
     * Where {@link #dacDelta()} starts, from the message's start.
     */
    public static final int DAC_DELTA_OFFSET = 54;

    private final TextView flexInstrumentIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView participantIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clientIdView = new TextView(4, (byte) ' ', false, true);

    private final DacDeltaList dacDeltaList = new DacDeltaList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DacAuctionNotificationMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Dac Delta entries as {@link #dacDeltaCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = DAC_DELTA_OFFSET + (long) dacDeltaCount() * DacDeltaEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * FLEX Instrument ID right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView flexInstrumentId() {
        return flexInstrumentIdView.wrap(buffer, offset + FLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * FLEX Instrument ID right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long flexInstrumentIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + FLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Day specific identifier assigned to this auction.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongLE(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * Auction type indicator
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Auction type indicator
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Side indicator
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side indicator
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Auction price. Price will be zero for Auction Type = B and F. Price will be included for Auction Type = S.
     *
     * @return the raw integer, the value times ten to the power of SIGNED_PRICE_LONG_DECIMALS
     */
    public long signedPriceLong() {
        return Codec.getLongLE(buffer, offset + SIGNED_PRICE_LONG_OFFSET);
    }

    /**
     * Instrument quantity.
     *
     * @return the value
     */
    public long quantityLong() {
        return Codec.getIntLE(buffer, offset + QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer indicator
     *
     * @return the value, or null when the protocol declares none for {@link #customerIndicatorRaw()}
     */
    public CustomerIndicator customerIndicator() {
        return CustomerIndicator.get(customerIndicatorRaw());
    }

    /**
     * Customer indicator
     *
     * @return the value as it was sent
     */
    public char customerIndicatorRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Executing Broker (optional) of firm attributed to this auction.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * Executing Broker (optional) of firm attributed to this auction.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdRaw() {
        return (Codec.getIntBE(buffer, offset + PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Nanosecond offset from last timestamp.
     *
     * @return the value
     */
    public long auctionEndOffset() {
        return Codec.getIntLE(buffer, offset + AUCTION_END_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * User defined identifier for quote attribution.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientId() {
        return clientIdView.wrap(buffer, offset + CLIENT_ID_OFFSET);
    }

    /**
     * User defined identifier for quote attribution.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clientIdRaw() {
        return (Codec.getIntBE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Value used as the initial reference price for a delta adjust at close auction.
     *
     * @return the raw integer, the value times ten to the power of DAC_REFERENCE_PRICE_DECIMALS
     */
    public long dacReferencePrice() {
        return Codec.getLongLE(buffer, offset + DAC_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Number of delta values for this auction.
     *
     * @return the value
     */
    public short dacDeltaCount() {
        return (short) (buffer.getByte(offset + DAC_DELTA_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Repeating delta value for DAC auctions. Repeats DAC Delta Count times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #dacDeltaCount()} counts
     */
    public DacDeltaList dacDelta() {
        return dacDeltaList.wrap(buffer, offset + DAC_DELTA_OFFSET, (int) dacDeltaCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", flexInstrumentId=").append(flexInstrumentId());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", signedPriceLong=").append(signedPriceLong());
        builder.append(", quantityLong=").append(quantityLong());
        CustomerIndicator customerIndicator = customerIndicator();
        if (customerIndicator == null) {
            builder.append(", customerIndicator=").append(customerIndicatorRaw());
        }
        else {
            builder.append(", customerIndicator=").append(customerIndicator.name());
        }
        builder.append(", participantId=").append(participantId());
        builder.append(", auctionEndOffset=").append(auctionEndOffset());
        builder.append(", clientId=").append(clientId());
        builder.append(", dacReferencePrice=").append(dacReferencePrice());
        builder.append(", dacDeltaCount=").append(dacDeltaCount());
        builder.append(", dacDelta=[");
        DacDeltaList entries = dacDelta();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
