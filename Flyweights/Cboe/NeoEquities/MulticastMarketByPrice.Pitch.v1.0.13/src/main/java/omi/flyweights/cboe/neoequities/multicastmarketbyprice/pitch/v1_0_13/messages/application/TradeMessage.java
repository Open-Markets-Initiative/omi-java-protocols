package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.messages.application;

import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.enums.CrossType;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.enums.OrderBookType;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.enums.SettlementType;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.types.Codec;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.types.Flyweight;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.types.Message;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.types.TextView;

/**
 * Represents the TradeMessage message from the MulticastMarketByPrice protocol.
 *
 * <p>
 * Provides information about executions of orders not displayed on any Cboe Canada trading book. Trade messages may also provide information about displayed orders that are traded at a price other than their displayed price. Trade messages do not alter the book and can be ignored if messages are being used solely to build a book.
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
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 9;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 23;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 35;

    /**
     * Where {@link #buyBrokerId()} starts, from the message's start.
     */
    public static final int BUY_BROKER_ID_OFFSET = 43;

    /**
     * Where {@link #sellBrokerId()} starts, from the message's start.
     */
    public static final int SELL_BROKER_ID_OFFSET = 45;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 47;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 48;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 49;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 50;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Order book to which the trading status applies.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Order book to which the trading status applies.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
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
     * Incremental number of shares executed or reported.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the trade.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Cboe Canada NEO generated day-unique execution identifier of this execution. Execution Id is also referenced in the Trade Break and Trade Correction messages.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Trading participant identity of the buyer of the trade (or 1 for anonymous).
     *
     * @return the value
     */
    public int buyBrokerId() {
        return Codec.getShortLE(buffer, offset + BUY_BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Trading participant identity of the seller of the trade (or 1 for anonymous).
     *
     * @return the value
     */
    public int sellBrokerId() {
        return Codec.getShortLE(buffer, offset + SELL_BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * The type of the Cross order.
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * The type of the Cross order.
     *
     * @return the value as it was sent
     */
    public short crossTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade flags.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeFlags() {
        return buffer.getByte(offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * 0 = No Bypass, 1 = Bypass (always 0 if Cross Type is 0).
     *
     * @return bit 0 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsBypass() {
        return (tradeFlags() & 1L) != 0L;
    }

    /**
     * 0 = Not an Auction Trade, 1 = Auction Trade.
     *
     * @return bit 1 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsAuction() {
        return ((tradeFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved.
     *
     * @return bits 2 through 7 of {@link #tradeFlags()}
     */
    public int tradeFlagsUnused() {
        return (int) ((tradeFlags() >>> 2) & 0x3FL);
    }

    /**
     * Settlement terms of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Settlement terms of the order.
     *
     * @return the value as it was sent
     */
    public short settlementTypeRaw() {
        return (short) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The date the order would settle.
     *
     * @return the value
     */
    public long settlementDate() {
        return Codec.getIntLE(buffer, offset + SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", buyBrokerId=").append(buyBrokerId());
        builder.append(", sellBrokerId=").append(sellBrokerId());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", tradeFlags=").append(tradeFlags());
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        builder.append(", settlementDate=").append(settlementDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
