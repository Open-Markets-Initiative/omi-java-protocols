package omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.groups;

import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.enums.MarketCenterCloseIndicator;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Market Center Closing Price And Volume Summary.
 *
 * <p>
 * Market Center Closing Price and Volume Summary attachment following the Closing Trade Summary Report Message. Repeats Number of Market Center Attachments times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MarketCenterClosingPriceAndVolumeSummaryEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #marketCenterIdentifier()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketCenterClosingPrice()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_CLOSING_PRICE_OFFSET = 1;

    /**
     * The decimal places of {@link #marketCenterClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_CENTER_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketCenterVolume()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_VOLUME_OFFSET = 9;

    /**
     * The decimal places of {@link #marketCenterVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_CENTER_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #marketCenterCloseIndicator()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_CLOSE_INDICATOR_OFFSET = 17;

    /**
     * Where {@link #marketParticipantHighPrice()} starts, from the entry's start.
     */
    public static final int MARKET_PARTICIPANT_HIGH_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #marketParticipantHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PARTICIPANT_HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #marketParticipantLowPrice()} starts, from the entry's start.
     */
    public static final int MARKET_PARTICIPANT_LOW_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #marketParticipantLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PARTICIPANT_LOW_PRICE_DECIMALS = 6;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MarketCenterClosingPriceAndVolumeSummaryEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Market Center Identifier
     *
     * @return the character
     */
    public char marketCenterIdentifier() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Market Center Closing Price
     *
     * @return the raw integer, the value times ten to the power of MARKET_CENTER_CLOSING_PRICE_DECIMALS
     */
    public long marketCenterClosingPrice() {
        return Codec.getLongBE(buffer, offset + MARKET_CENTER_CLOSING_PRICE_OFFSET);
    }

    /**
     * Market Center Volume
     *
     * @return the raw integer, the value times ten to the power of MARKET_CENTER_VOLUME_DECIMALS
     */
    public long marketCenterVolume() {
        return Codec.getLongBE(buffer, offset + MARKET_CENTER_VOLUME_OFFSET);
    }

    /**
     * Market Center Close Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterCloseIndicatorRaw()}
     */
    public MarketCenterCloseIndicator marketCenterCloseIndicator() {
        return MarketCenterCloseIndicator.get(marketCenterCloseIndicatorRaw());
    }

    /**
     * Market Center Close Indicator
     *
     * @return the value as it was sent
     */
    public char marketCenterCloseIndicatorRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_CLOSE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Market Participant High Price
     *
     * @return the raw integer, the value times ten to the power of MARKET_PARTICIPANT_HIGH_PRICE_DECIMALS
     */
    public long marketParticipantHighPrice() {
        return Codec.getLongBE(buffer, offset + MARKET_PARTICIPANT_HIGH_PRICE_OFFSET);
    }

    /**
     * Market Participant Low Price
     *
     * @return the raw integer, the value times ten to the power of MARKET_PARTICIPANT_LOW_PRICE_DECIMALS
     */
    public long marketParticipantLowPrice() {
        return Codec.getLongBE(buffer, offset + MARKET_PARTICIPANT_LOW_PRICE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("marketCenterIdentifier=").append(marketCenterIdentifier());
        builder.append(", marketCenterClosingPrice=").append(Long.toUnsignedString(marketCenterClosingPrice()));
        builder.append(", marketCenterVolume=").append(Long.toUnsignedString(marketCenterVolume()));
        MarketCenterCloseIndicator marketCenterCloseIndicator = marketCenterCloseIndicator();
        if (marketCenterCloseIndicator == null) {
            builder.append(", marketCenterCloseIndicator=").append(marketCenterCloseIndicatorRaw());
        }
        else {
            builder.append(", marketCenterCloseIndicator=").append(marketCenterCloseIndicator.name());
        }
        builder.append(", marketParticipantHighPrice=").append(Long.toUnsignedString(marketParticipantHighPrice()));
        builder.append(", marketParticipantLowPrice=").append(Long.toUnsignedString(marketParticipantLowPrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
