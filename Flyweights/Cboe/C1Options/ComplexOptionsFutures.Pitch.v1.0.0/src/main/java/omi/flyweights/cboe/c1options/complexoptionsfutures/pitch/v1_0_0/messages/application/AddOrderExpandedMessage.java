package omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.messages.application;

import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.enums.CustomerIndicator;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.enums.SideIndicator;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Codec;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Flyweight;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Message;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.TextView;

/**
 * Represents the AddOrderExpandedMessage message from the ComplexOptionsFutures protocol.
 *
 * <p>
 * An Add Order message represents a newly accepted visible order on the Cboe complex book. It includes a day-specific Order Id assigned by Cboe to the complex order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderExpandedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Expanded Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #sideIndicator()} starts, from the message's start.
     */
    public static final int SIDE_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #quantityLong()} starts, from the message's start.
     */
    public static final int QUANTITY_LONG_OFFSET = 13;

    /**
     * Where {@link #complexInstrumentIdLong()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_LONG_OFFSET = 17;

    /**
     * Where {@link #signedPriceLong()} starts, from the message's start.
     */
    public static final int SIGNED_PRICE_LONG_OFFSET = 25;

    /**
     * The decimal places of {@link #signedPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int SIGNED_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 34;

    /**
     * Where {@link #customerIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_INDICATOR_OFFSET = 38;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 39;

    private final TextView complexInstrumentIdLongView = new TextView(8, (byte) ' ', false, true);

    private final TextView participantIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clientIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderExpandedMessage() {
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
     * Day-specific identifier assigned to this order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * B = Buy Order S = Sell Order
     *
     * @return the value, or null when the protocol declares none for {@link #sideIndicatorRaw()}
     */
    public SideIndicator sideIndicator() {
        return SideIndicator.get(sideIndicatorRaw());
    }

    /**
     * B = Buy Order S = Sell Order
     *
     * @return the value as it was sent
     */
    public char sideIndicatorRaw() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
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
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentIdLong() {
        return complexInstrumentIdLongView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_LONG_OFFSET);
    }

    /**
     * Complex Instrument Id right padded with spaces.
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
     * The limit order price. This is the price of the option legs only and does not include the futures leg price.
     *
     * @return the raw integer, the value times ten to the power of SIGNED_PRICE_LONG_DECIMALS
     */
    public long signedPriceLong() {
        return Codec.getLongLE(buffer, offset + SIGNED_PRICE_LONG_OFFSET);
    }

    /**
     * Optionally specified.If specified the Executing Broker of firm attributed to this quote. Space filled otherwise.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * Optionally specified.If specified the Executing Broker of firm attributed to this quote. Space filled otherwise.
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
     * N = Non-Customer C = Customer
     *
     * @return the value, or null when the protocol declares none for {@link #customerIndicatorRaw()}
     */
    public CustomerIndicator customerIndicator() {
        return CustomerIndicator.get(customerIndicatorRaw());
    }

    /**
     * N = Non-Customer C = Customer
     *
     * @return the value as it was sent
     */
    public char customerIndicatorRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_INDICATOR_OFFSET) & 0xFF);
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
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        SideIndicator sideIndicator = sideIndicator();
        if (sideIndicator == null) {
            builder.append(", sideIndicator=").append(sideIndicatorRaw());
        }
        else {
            builder.append(", sideIndicator=").append(sideIndicator.name());
        }
        builder.append(", quantityLong=").append(quantityLong());
        builder.append(", complexInstrumentIdLong=").append(complexInstrumentIdLong());
        builder.append(", signedPriceLong=").append(signedPriceLong());
        builder.append(", participantId=").append(participantId());
        CustomerIndicator customerIndicator = customerIndicator();
        if (customerIndicator == null) {
            builder.append(", customerIndicator=").append(customerIndicatorRaw());
        }
        else {
            builder.append(", customerIndicator=").append(customerIndicator.name());
        }
        builder.append(", clientId=").append(clientId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
