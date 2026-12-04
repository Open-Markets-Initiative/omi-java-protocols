package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Message;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.TextView;

/**
 * Represents the SetTraderMessage message from the OrdersApi protocol.
 *
 * <p>
 * SetTraderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SetTraderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Set Trader Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 0;

    /**
     * Where {@link #trader()} starts, from the message's start.
     */
    public static final int TRADER_OFFSET = 8;

    private final TextView traderView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SetTraderMessage() {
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
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * Trader, a zero padded ascii string
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView trader() {
        return traderView.wrap(buffer, offset + TRADER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("correlationId=").append(correlationId());
        builder.append(", trader=").append(trader());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
