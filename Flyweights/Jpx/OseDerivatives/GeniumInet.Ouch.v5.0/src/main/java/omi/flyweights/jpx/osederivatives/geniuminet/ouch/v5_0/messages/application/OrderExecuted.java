package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums.DealSource;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Message;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.TextView;

/**
 * Represents the OrderExecuted message from the GeniumInet protocol.
 *
 * <p>
 * System notification indicating that an order (or order leg) has been executed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecuted extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 22;

    /**
     * Where {@link #tradedQuantity()} starts, from the message's start.
     */
    public static final int TRADED_QUANTITY_OFFSET = 26;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 34;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 38;

    /**
     * Where {@link #comboGroupId()} starts, from the message's start.
     */
    public static final int COMBO_GROUP_ID_OFFSET = 46;

    /**
     * Where {@link #dealSource()} starts, from the message's start.
     */
    public static final int DEAL_SOURCE_OFFSET = 50;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecuted() {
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
     * UNIX timestamp in nanoseconds since 1970-01-01 00:00:00 UTC.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestampNanoseconds() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET);
    }

    /**
     * Client-generated unique order identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * Order book identifier. The Order Book ID can be obtained via ITCH.
     *
     * @return the value
     */
    public int orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET);
    }

    /**
     * Quantity executed in this trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradedQuantity() {
        return Codec.getLongBE(buffer, offset + TRADED_QUANTITY_OFFSET);
    }

    /**
     * Signed integer trade price. Number of decimals is defined by the Order Book Directory message in ITCH.
     *
     * @return the value
     */
    public int tradePrice() {
        return Codec.getIntBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Backend-generated match identifier. May not be unique; quantities with the same MatchID should be aggregated.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchId() {
        return Codec.getLongBE(buffer, offset + MATCH_ID_OFFSET);
    }

    /**
     * Identifier for combination trading executions. Zero for trades not related to combination trading.
     *
     * @return the value
     */
    public long comboGroupId() {
        return Codec.getIntBE(buffer, offset + COMBO_GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Deal source code equivalent to the OMNet deal_source indicating how the execution occurred.
     *
     * @return the value, or null when the protocol declares none for {@link #dealSourceRaw()}
     */
    public DealSource dealSource() {
        return DealSource.get(dealSourceRaw());
    }

    /**
     * Deal source code equivalent to the OMNet deal_source indicating how the execution occurred.
     *
     * @return the value as it was sent
     */
    public short dealSourceRaw() {
        return (short) (buffer.getByte(offset + DEAL_SOURCE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderToken=").append(orderToken());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", tradedQuantity=").append(Long.toUnsignedString(tradedQuantity()));
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", matchId=").append(Long.toUnsignedString(matchId()));
        builder.append(", comboGroupId=").append(comboGroupId());
        DealSource dealSource = dealSource();
        if (dealSource == null) {
            builder.append(", dealSource=").append(dealSourceRaw());
        }
        else {
            builder.append(", dealSource=").append(dealSource.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
