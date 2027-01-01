package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums.ExchangeId;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.Message;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.TextView;

/**
 * Represents the StrategyAuctionEndingMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * Strategy auction ending
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StrategyAuctionEndingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strategy Auction Ending Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #strategySymbol()} starts, from the message's start.
     */
    public static final int STRATEGY_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 31;

    private final TextView strategySymbolView = new TextView(30, (byte) ' ', false, true);

    private final TextView auctionIdView = new TextView(6, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StrategyAuctionEndingMessage() {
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
     * Identification of the strategy. The legs (underlying) are defined in message type NS
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategySymbol() {
        return strategySymbolView.wrap(buffer, offset + STRATEGY_SYMBOL_OFFSET);
    }

    /**
     * Identifier of an auction
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView auctionId() {
        return auctionIdView.wrap(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * Identifier of an auction
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long auctionIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + AUCTION_ID_OFFSET);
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
        builder.append(", strategySymbol=").append(strategySymbol());
        builder.append(", auctionId=").append(auctionId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
