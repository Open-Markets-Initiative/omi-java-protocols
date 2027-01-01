package omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.messages.application;

import omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.enums.TradingStatus;
import omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.types.Codec;
import omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.types.Flyweight;
import omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.types.Message;
import omi.flyweights.cboe.matchnow.multicasttrades.pitch.v1_0_14.types.TextView;

/**
 * Represents the TradingStatusMessage message from the MulticastTrades protocol.
 *
 * <p>
 * Indicates the current trading status of a security in the MATCHNow system (9:30 a.m. - 4:00 p.m. ET). Sequenced Trading Status messages are sent upon system startup for all active securities with Trading Status = S (suspended).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #listingExchange()} starts, from the message's start.
     */
    public static final int LISTING_EXCHANGE_OFFSET = 22;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 26;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    private final TextView listingExchangeView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol (right padded with spaces).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Exchange codes of the listing exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView listingExchange() {
        return listingExchangeView.wrap(buffer, offset + LISTING_EXCHANGE_OFFSET);
    }

    /**
     * Exchange codes of the listing exchange.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long listingExchangeRaw() {
        return (Codec.getIntBE(buffer, offset + LISTING_EXCHANGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Current trading status code.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Current trading status code.
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        builder.append(", listingExchange=").append(listingExchange());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
