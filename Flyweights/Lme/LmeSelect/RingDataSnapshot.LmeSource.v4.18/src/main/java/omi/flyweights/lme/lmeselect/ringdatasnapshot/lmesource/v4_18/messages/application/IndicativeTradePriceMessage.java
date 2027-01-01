package omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.enums.IndicativePriceType;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the IndicativeTradePriceMessage message from the RingDataSnapshot protocol.
 *
 * <p>
 * Generated each time there is a trade price and when a price has been deleted.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndicativeTradePriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Indicative Trade Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #timeofEvent()} starts, from the message's start.
     */
    public static final int TIMEOF_EVENT_OFFSET = 0;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 16;

    /**
     * Where {@link #ringSession()} starts, from the message's start.
     */
    public static final int RING_SESSION_OFFSET = 18;

    /**
     * Where {@link #indicativePriceType()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_TYPE_OFFSET = 20;

    /**
     * Where {@link #indicativeTradePrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_TRADE_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #indicativeTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_TRADE_PRICE_DECIMALS = 6;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final TextView ringSessionView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndicativeTradePriceMessage() {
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
     * Time of event. The specification spells this field TimeofEvent, where every other message spells it TimeOfEvent; the name is carried as the specification gives it.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeofEvent() {
        return Codec.getLongLE(buffer, offset + TIMEOF_EVENT_OFFSET);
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
     * This identifies the ring trading session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ringSession() {
        return ringSessionView.wrap(buffer, offset + RING_SESSION_OFFSET);
    }

    /**
     * This identifies the ring trading session.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ringSessionRaw() {
        return (Codec.getShortBE(buffer, offset + RING_SESSION_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicative trade price type.
     *
     * @return the value, or null when the protocol declares none for {@link #indicativePriceTypeRaw()}
     */
    public IndicativePriceType indicativePriceType() {
        return IndicativePriceType.get(indicativePriceTypeRaw());
    }

    /**
     * Indicative trade price type.
     *
     * @return the value as it was sent
     */
    public short indicativePriceTypeRaw() {
        return (short) (buffer.getByte(offset + INDICATIVE_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The price of the trade, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_TRADE_PRICE_DECIMALS
     */
    public long indicativeTradePrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_TRADE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeofEvent=").append(timeofEvent());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", tradingVenue=").append(tradingVenue());
        builder.append(", ringSession=").append(ringSession());
        IndicativePriceType indicativePriceType = indicativePriceType();
        if (indicativePriceType == null) {
            builder.append(", indicativePriceType=").append(indicativePriceTypeRaw());
        }
        else {
            builder.append(", indicativePriceType=").append(indicativePriceType.name());
        }
        builder.append(", indicativeTradePrice=").append(indicativeTradePrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
