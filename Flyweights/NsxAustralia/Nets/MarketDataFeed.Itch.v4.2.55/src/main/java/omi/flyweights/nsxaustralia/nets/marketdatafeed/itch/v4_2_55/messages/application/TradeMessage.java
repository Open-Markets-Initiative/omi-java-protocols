package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums.Printable;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums.TradeIndicator;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums.TradeSource;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Codec;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Flyweight;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;

/**
 * Represents the TradeMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * This message is sent to provide information about off-book matching.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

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
    public static final int MATCH_NUMBER_OFFSET = 25;

    /**
     * Where {@link #tradeIndicator()} starts, from the message's start.
     */
    public static final int TRADE_INDICATOR_OFFSET = 33;

    /**
     * Where {@link #buyFirmId()} starts, from the message's start.
     */
    public static final int BUY_FIRM_ID_OFFSET = 34;

    /**
     * Where {@link #sellFirmId()} starts, from the message's start.
     */
    public static final int SELL_FIRM_ID_OFFSET = 38;

    /**
     * Where {@link #tradeSource()} starts, from the message's start.
     */
    public static final int TRADE_SOURCE_OFFSET = 42;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Nanoseconds since last ITCH Timestamp "T" message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The quantity executed.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executedQuantity() {
        return Codec.getLongBE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * Identifies the Orderbook for which this event applies. Set to 0 if not at Orderbook level.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates if execution reflects in volume calculations.
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Indicates if execution reflects in volume calculations.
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
        return Codec.getLongBE(buffer, offset + EXECUTION_PRICE_OFFSET);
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
     * Trade type. Blank for regular trade.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeIndicatorRaw()}
     */
    public TradeIndicator tradeIndicator() {
        return TradeIndicator.get(tradeIndicatorRaw());
    }

    /**
     * Trade type. Blank for regular trade.
     *
     * @return the value as it was sent
     */
    public char tradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Firm ID of buy-side counterparty.
     *
     * @return the value
     */
    public long buyFirmId() {
        return Codec.getIntBE(buffer, offset + BUY_FIRM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm ID of sell-side counterparty.
     *
     * @return the value
     */
    public long sellFirmId() {
        return Codec.getIntBE(buffer, offset + SELL_FIRM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * NSX source code (A-Z). Supplied only when TradeIndicator = B.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeSourceRaw()}
     */
    public TradeSource tradeSource() {
        return TradeSource.get(tradeSourceRaw());
    }

    /**
     * NSX source code (A-Z). Supplied only when TradeIndicator = B.
     *
     * @return the value as it was sent
     */
    public char tradeSourceRaw() {
        return (char) (buffer.getByte(offset + TRADE_SOURCE_OFFSET) & 0xFF);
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
        builder.append(", buyFirmId=").append(buyFirmId());
        builder.append(", sellFirmId=").append(sellFirmId());
        TradeSource tradeSource = tradeSource();
        if (tradeSource == null) {
            builder.append(", tradeSource=").append(tradeSourceRaw());
        }
        else {
            builder.append(", tradeSource=").append(tradeSource.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
