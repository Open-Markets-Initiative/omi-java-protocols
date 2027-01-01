package omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.enums.BuySell;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.enums.QuoteRequestType;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.TextView;

/**
 * Represents the QuoteRequestMessage message from the Level2Retransmission protocol.
 *
 * <p>
 * Generated when a request for quote is accepted by the Matching Engine.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 0;

    /**
     * Where {@link #timeOfEvent()} starts, from the message's start.
     */
    public static final int TIME_OF_EVENT_OFFSET = 2;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #quoteRequestType()} starts, from the message's start.
     */
    public static final int QUOTE_REQUEST_TYPE_OFFSET = 18;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 19;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 20;

    /**
     * Where {@link #fillerString()} starts, from the message's start.
     */
    public static final int FILLER_STRING_OFFSET = 24;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final TextView fillerStringView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRequestMessage() {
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
     * Trading venue.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingVenue() {
        return tradingVenueView.wrap(buffer, offset + TRADING_VENUE_OFFSET);
    }

    /**
     * Trading venue.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingVenueRaw() {
        return (Codec.getShortBE(buffer, offset + TRADING_VENUE_OFFSET) & 0xFFFFL);
    }

    /**
     * Time of event.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeOfEvent() {
        return Codec.getLongLE(buffer, offset + TIME_OF_EVENT_OFFSET);
    }

    /**
     * Tradable Instrument ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Type of Quote Request.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteRequestTypeRaw()}
     */
    public QuoteRequestType quoteRequestType() {
        return QuoteRequestType.get(quoteRequestTypeRaw());
    }

    /**
     * Type of Quote Request.
     *
     * @return the value as it was sent
     */
    public short quoteRequestTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Side of order. Null for a two sided quote.
     *
     * @return the value, or null when the protocol declares none for {@link #buySellRaw()}
     */
    public BuySell buySell() {
        return BuySell.get(buySellRaw());
    }

    /**
     * Side of order. Null for a two sided quote.
     *
     * @return the value as it was sent
     */
    public char buySellRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_OFFSET) & 0xFF);
    }

    /**
     * Amended delta quantity.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Filler.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fillerString() {
        return fillerStringView.wrap(buffer, offset + FILLER_STRING_OFFSET);
    }

    /**
     * Filler.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillerStringRaw() {
        return (Codec.getShortBE(buffer, offset + FILLER_STRING_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingVenue=").append(tradingVenue());
        builder.append(", timeOfEvent=").append(timeOfEvent());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        QuoteRequestType quoteRequestType = quoteRequestType();
        if (quoteRequestType == null) {
            builder.append(", quoteRequestType=").append(quoteRequestTypeRaw());
        }
        else {
            builder.append(", quoteRequestType=").append(quoteRequestType.name());
        }
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        builder.append(", volume=").append(volume());
        builder.append(", fillerString=").append(fillerString());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
