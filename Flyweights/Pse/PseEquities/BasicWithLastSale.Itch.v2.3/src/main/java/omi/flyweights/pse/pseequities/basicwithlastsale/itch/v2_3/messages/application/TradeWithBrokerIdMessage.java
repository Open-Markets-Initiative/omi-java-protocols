package omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.messages.application;

import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums.Printable;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums.TradeIndicator;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Codec;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Flyweight;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Message;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.TextView;

/**
 * Represents the TradeWithBrokerIdMessage message from the BasicWithLastSale protocol.
 *
 * <p>
 * Trade (with Broker ID) Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeWithBrokerIdMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade With Broker Id Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 12;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 16;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 17;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 21;

    /**
     * Where {@link #tradeIndicator()} starts, from the message's start.
     */
    public static final int TRADE_INDICATOR_OFFSET = 29;

    /**
     * Where {@link #buyBrokerId()} starts, from the message's start.
     */
    public static final int BUY_BROKER_ID_OFFSET = 30;

    /**
     * Where {@link #sellBrokerId()} starts, from the message's start.
     */
    public static final int SELL_BROKER_ID_OFFSET = 34;

    private final TextView buyBrokerIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView sellBrokerIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeWithBrokerIdMessage() {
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
     * Nanoseconds since last Time Stamp seconds message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of shares executed.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executedQuantity() {
        return Codec.getLongBE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * Used to identify if the event applies to a single orderbook within the Group.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates if the execution should be reflected in volume calculations.
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Indicates if the execution should be reflected in volume calculations.
     *
     * @return the value as it was sent
     */
    public char printableRaw() {
        return (char) (buffer.getByte(offset + PRINTABLE_OFFSET) & 0xFF);
    }

    /**
     * The price at which the execution occurred.
     *
     * @return the value
     */
    public long executionPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The day unique match identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Indicates the type of trade.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeIndicatorRaw()}
     */
    public TradeIndicator tradeIndicator() {
        return TradeIndicator.get(tradeIndicatorRaw());
    }

    /**
     * Indicates the type of trade.
     *
     * @return the value as it was sent
     */
    public char tradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Broker identifier of the buy side of the trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyBrokerId() {
        return buyBrokerIdView.wrap(buffer, offset + BUY_BROKER_ID_OFFSET);
    }

    /**
     * Broker identifier of the buy side of the trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long buyBrokerIdRaw() {
        return (Codec.getIntBE(buffer, offset + BUY_BROKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Broker identifier of the sell side of the trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellBrokerId() {
        return sellBrokerIdView.wrap(buffer, offset + SELL_BROKER_ID_OFFSET);
    }

    /**
     * Broker identifier of the sell side of the trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sellBrokerIdRaw() {
        return (Codec.getIntBE(buffer, offset + SELL_BROKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", executedQuantity=").append(Long.toUnsignedString(executedQuantity()));
        builder.append(", orderbook=").append(orderbook());
        Printable printable = printable();
        if (printable == null) {
            builder.append(", printable=").append(printableRaw());
        }
        else {
            builder.append(", printable=").append(printable.name());
        }
        builder.append(", executionPrice=").append(executionPrice());
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        TradeIndicator tradeIndicator = tradeIndicator();
        if (tradeIndicator == null) {
            builder.append(", tradeIndicator=").append(tradeIndicatorRaw());
        }
        else {
            builder.append(", tradeIndicator=").append(tradeIndicator.name());
        }
        builder.append(", buyBrokerId=").append(buyBrokerId());
        builder.append(", sellBrokerId=").append(sellBrokerId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
