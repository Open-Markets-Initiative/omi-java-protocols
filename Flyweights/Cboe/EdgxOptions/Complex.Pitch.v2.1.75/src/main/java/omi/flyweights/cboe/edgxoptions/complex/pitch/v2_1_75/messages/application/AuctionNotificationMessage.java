package omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_75.messages.application;

import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_75.enums.CustomerIndicator;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_75.enums.NotificationAuctionType;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_75.enums.Side;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_75.types.Codec;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_75.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_75.types.Message;
import omi.flyweights.cboe.edgxoptions.complex.pitch.v2_1_75.types.TextView;

/**
 * Represents the AuctionNotificationMessage message from the Complex protocol.
 *
 * <p>
 * Auction Notification messages are used to disseminate order details of a complex auction. Auctions will be available for a defined period of time known as the exposure period.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #complexInstrumentIdShort()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_SHORT_OFFSET = 4;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 10;

    /**
     * Where {@link #notificationAuctionType()} starts, from the message's start.
     */
    public static final int NOTIFICATION_AUCTION_TYPE_OFFSET = 18;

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

    private final TextView complexInstrumentIdShortView = new TextView(6, (byte) ' ', false, true);

    private final TextView participantIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clientIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionNotificationMessage() {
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
    public TextView complexInstrumentIdShort() {
        return complexInstrumentIdShortView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_SHORT_OFFSET);
    }

    /**
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentIdShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + COMPLEX_INSTRUMENT_ID_SHORT_OFFSET);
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
     * C = Complex Order Auction (COA) (or Stop Complex Order Auction (SCOA) effective 01/25/27), S = Complex Solicitation Auction Mechanism, B = Complex AIM, O = COA All or None.
     *
     * @return the value, or null when the protocol declares none for {@link #notificationAuctionTypeRaw()}
     */
    public NotificationAuctionType notificationAuctionType() {
        return NotificationAuctionType.get(notificationAuctionTypeRaw());
    }

    /**
     * C = Complex Order Auction (COA) (or Stop Complex Order Auction (SCOA) effective 01/25/27), S = Complex Solicitation Auction Mechanism, B = Complex AIM, O = COA All or None.
     *
     * @return the value as it was sent
     */
    public char notificationAuctionTypeRaw() {
        return (char) (buffer.getByte(offset + NOTIFICATION_AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * B = Buy, S = Sell.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * B = Buy, S = Sell.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The limit order price.
     *
     * @return the raw integer, the value times ten to the power of SIGNED_PRICE_LONG_DECIMALS
     */
    public long signedPriceLong() {
        return Codec.getLongLE(buffer, offset + SIGNED_PRICE_LONG_OFFSET);
    }

    /**
     * Instrument quantity added to the complex book (may be less than the number entered).
     *
     * @return the value
     */
    public long quantityLong() {
        return Codec.getIntLE(buffer, offset + QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * N = Non-Customer, C = Customer.
     *
     * @return the value, or null when the protocol declares none for {@link #customerIndicatorRaw()}
     */
    public CustomerIndicator customerIndicator() {
        return CustomerIndicator.get(customerIndicatorRaw());
    }

    /**
     * N = Non-Customer, C = Customer.
     *
     * @return the value as it was sent
     */
    public char customerIndicatorRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Optionally specified. If specified the Executing Broker of firm attributed to this quote. Space filled otherwise.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * Optionally specified. If specified the Executing Broker of firm attributed to this quote. Space filled otherwise.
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
     * Optional user specified value attributed to this quote. Space filled otherwise.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientId() {
        return clientIdView.wrap(buffer, offset + CLIENT_ID_OFFSET);
    }

    /**
     * Optional user specified value attributed to this quote. Space filled otherwise.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clientIdRaw() {
        return (Codec.getIntBE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", complexInstrumentIdShort=").append(complexInstrumentIdShort());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        NotificationAuctionType notificationAuctionType = notificationAuctionType();
        if (notificationAuctionType == null) {
            builder.append(", notificationAuctionType=").append(notificationAuctionTypeRaw());
        }
        else {
            builder.append(", notificationAuctionType=").append(notificationAuctionType.name());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
