package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums.ExchangeId;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums.RequestedMarketSide;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.Message;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.TextView;

/**
 * Represents the StrategyRequestForQuoteMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * Strategy Request for Quote message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StrategyRequestForQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strategy Request For Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 1;

    /**
     * Where {@link #requestedSize()} starts, from the message's start.
     */
    public static final int REQUESTED_SIZE_OFFSET = 31;

    /**
     * Where {@link #requestedMarketSide()} starts, from the message's start.
     */
    public static final int REQUESTED_MARKET_SIDE_OFFSET = 39;

    private final TextView symbolView = new TextView(30, (byte) ' ', false, true);

    private final TextView requestedSizeView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StrategyRequestForQuoteMessage() {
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
     * Exchange on which the trade occurred
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * Exchange on which the trade occurred
     *
     * @return the value as it was sent
     */
    public char exchangeIdRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies the strategy The legs are defined in message type JS Alphanumeric with ".","+","-"
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Size of the market requested
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView requestedSize() {
        return requestedSizeView.wrap(buffer, offset + REQUESTED_SIZE_OFFSET);
    }

    /**
     * Requested quote side
     *
     * @return the value, or null when the protocol declares none for {@link #requestedMarketSideRaw()}
     */
    public RequestedMarketSide requestedMarketSide() {
        return RequestedMarketSide.get(requestedMarketSideRaw());
    }

    /**
     * Requested quote side
     *
     * @return the value as it was sent
     */
    public char requestedMarketSideRaw() {
        return (char) (buffer.getByte(offset + REQUESTED_MARKET_SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append("exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append("exchangeId=").append(exchangeId.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", requestedSize=").append(requestedSize());
        RequestedMarketSide requestedMarketSide = requestedMarketSide();
        if (requestedMarketSide == null) {
            builder.append(", requestedMarketSide=").append(requestedMarketSideRaw());
        }
        else {
            builder.append(", requestedMarketSide=").append(requestedMarketSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
