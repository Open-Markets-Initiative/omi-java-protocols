package omi.flyweights.omi.sbe.example.sbe.v2.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v2.enums.ExchangeId;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.TickerType;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Message;
import omi.flyweights.omi.sbe.example.sbe.v2.types.TextView;

/**
 * Represents the SymbolUniverseMessage message from the Example protocol.
 *
 * <p>
 * SymbolUniverseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolUniverseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Universe Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 49;

    /**
     * Where {@link #tickerType()} starts, from the message's start.
     */
    public static final int TICKER_TYPE_OFFSET = 0;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 1;

    /**
     * Where {@link #tickerSymbol()} starts, from the message's start.
     */
    public static final int TICKER_SYMBOL_OFFSET = 5;

    /**
     * Where {@link #sourceFeeds()} starts, from the message's start.
     */
    public static final int SOURCE_FEEDS_OFFSET = 25;

    /**
     * Where {@link #firstSeenTimestamp()} starts, from the message's start.
     */
    public static final int FIRST_SEEN_TIMESTAMP_OFFSET = 41;

    private final TextView tickerSymbolView = new TextView(20, (byte) ' ', false, true);

    private final TextView sourceFeedsView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolUniverseMessage() {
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
     * tickerType
     *
     * @return the value, or null when the protocol declares none for {@link #tickerTypeRaw()}
     */
    public TickerType tickerType() {
        return TickerType.get(tickerTypeRaw());
    }

    /**
     * tickerType
     *
     * @return the value as it was sent
     */
    public char tickerTypeRaw() {
        return (char) (buffer.getByte(offset + TICKER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * exchangeId
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * exchangeId
     *
     * @return the value as it was sent
     */
    public long exchangeIdRaw() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tickerSymbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tickerSymbol() {
        return tickerSymbolView.wrap(buffer, offset + TICKER_SYMBOL_OFFSET);
    }

    /**
     * sourceFeeds
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sourceFeeds() {
        return sourceFeedsView.wrap(buffer, offset + SOURCE_FEEDS_OFFSET);
    }

    /**
     * firstSeenTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long firstSeenTimestamp() {
        return Codec.getLongLE(buffer, offset + FIRST_SEEN_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        TickerType tickerType = tickerType();
        if (tickerType == null) {
            builder.append("tickerType=").append(tickerTypeRaw());
        }
        else {
            builder.append("tickerType=").append(tickerType.name());
        }
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append(", exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append(", exchangeId=").append(exchangeId.name());
        }
        builder.append(", tickerSymbol=").append(tickerSymbol());
        builder.append(", sourceFeeds=").append(sourceFeeds());
        builder.append(", firstSeenTimestamp=").append(firstSeenTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
