package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.TextView;

/**
 * Represents the IndicativeQuoteInfoMessage message from the MarketData protocol.
 *
 * <p>
 * Disseminates the indicative bid and offer of a request for quote.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndicativeQuoteInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Indicative Quote Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #rfqId()} starts, from the message's start.
     */
    public static final int RFQ_ID_OFFSET = 8;

    /**
     * Where {@link #indicativeBidPrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_BID_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #indicativeBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #indicativeOfferPrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_OFFER_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #indicativeOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_OFFER_PRICE_DECIMALS = 8;

    private final TextView rfqIdView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndicativeQuoteInfoMessage() {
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
     * Nanoseconds since the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier assigned to each request for quote in the system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rfqId() {
        return rfqIdView.wrap(buffer, offset + RFQ_ID_OFFSET);
    }

    /**
     * Indicative price of the quotes on the buy side for the request for quote.
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_BID_PRICE_DECIMALS
     */
    public long indicativeBidPrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_BID_PRICE_OFFSET);
    }

    /**
     * Indicative price of the quotes on the sell side for the request for quote.
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_OFFER_PRICE_DECIMALS
     */
    public long indicativeOfferPrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_OFFER_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", rfqId=").append(rfqId());
        builder.append(", indicativeBidPrice=").append(indicativeBidPrice());
        builder.append(", indicativeOfferPrice=").append(indicativeOfferPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
