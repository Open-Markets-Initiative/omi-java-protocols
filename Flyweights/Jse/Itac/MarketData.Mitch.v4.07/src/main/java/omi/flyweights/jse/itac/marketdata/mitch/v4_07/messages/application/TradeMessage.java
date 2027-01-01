package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.SubBook;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.TextView;

/**
 * Represents the TradeMessage message from the MarketData protocol.
 *
 * <p>
 * Sent for a trade that does not result from an order resting on a displayed order book.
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
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 22;

    /**
     * Where {@link #subBook()} starts, from the message's start.
     */
    public static final int SUB_BOOK_OFFSET = 30;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 31;

    /**
     * Where {@link #tradeSubType()} starts, from the message's start.
     */
    public static final int TRADE_SUB_TYPE_OFFSET = 32;

    /**
     * Where {@link #lastOptPx()} starts, from the message's start.
     */
    public static final int LAST_OPT_PX_OFFSET = 36;

    /**
     * The decimal places of {@link #lastOptPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_OPT_PX_DECIMALS = 8;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 44;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 8;

    /**
     * Where {@link #underlyingReferencePrice()} starts, from the message's start.
     */
    public static final int UNDERLYING_REFERENCE_PRICE_OFFSET = 52;

    /**
     * The decimal places of {@link #underlyingReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #venueOfExecution()} starts, from the message's start.
     */
    public static final int VENUE_OF_EXECUTION_OFFSET = 60;

    /**
     * Where {@link #ptCancellationFlag()} starts, from the message's start.
     */
    public static final int PT_CANCELLATION_FLAG_OFFSET = 64;

    /**
     * Where {@link #ptAmendmentFlag()} starts, from the message's start.
     */
    public static final int PT_AMENDMENT_FLAG_OFFSET = 68;

    private final TextView tradeSubTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView venueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptCancellationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptAmendmentFlagView = new TextView(4, (byte) ' ', false, true);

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
     * Nanoseconds since the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Unique identifier of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Order book to be cleared.
     *
     * @return the value, or null when the protocol declares none for {@link #subBookRaw()}
     */
    public SubBook subBook() {
        return SubBook.get(subBookRaw());
    }

    /**
     * Order book to be cleared.
     *
     * @return the value as it was sent
     */
    public short subBookRaw() {
        return (short) (buffer.getByte(offset + SUB_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Trade level flags carried on the Trade message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeFlags() {
        return buffer.getByte(offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * Trade Condition Flag
     *
     * @return bit 0 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsTradeConditionFlag() {
        return (tradeFlags() & 1L) != 0L;
    }

    /**
     * Crossed Order Trade
     *
     * @return bit 1 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsCrossedOrderTrade() {
        return ((tradeFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * FX Auction Trade
     *
     * @return bit 2 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsFxAuctionTrade() {
        return ((tradeFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 3 through 7 of {@link #tradeFlags()}
     */
    public int tradeFlagsUnused() {
        return (int) ((tradeFlags() >>> 3) & 0x1FL);
    }

    /**
     * Type of request for quote trade. Applicable only when Sub Book is negotiated trades.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeSubType() {
        return tradeSubTypeView.wrap(buffer, offset + TRADE_SUB_TYPE_OFFSET);
    }

    /**
     * Type of request for quote trade. Applicable only when Sub Book is negotiated trades.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradeSubTypeRaw() {
        return (Codec.getIntBE(buffer, offset + TRADE_SUB_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Converted price of the executed volatility of the options instrument. Blank for equity instruments.
     *
     * @return the raw integer, the value times ten to the power of LAST_OPT_PX_DECIMALS
     */
    public long lastOptPx() {
        return Codec.getLongLE(buffer, offset + LAST_OPT_PX_OFFSET);
    }

    /**
     * Converted volatility of the executed price of the options instrument. Blank for equity instruments.
     *
     * @return the raw integer, the value times ten to the power of VOLATILITY_DECIMALS
     */
    public long volatility() {
        return Codec.getLongLE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * Underlying reference price related to the converted value calculated upon an options instrument trade execution. Blank for equity instruments.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_REFERENCE_PRICE_DECIMALS
     */
    public long underlyingReferencePrice() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Identification of the venue where the trade was executed, derived from the instrument level parameter Security Exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfExecution() {
        return venueOfExecutionView.wrap(buffer, offset + VENUE_OF_EXECUTION_OFFSET);
    }

    /**
     * Identification of the venue where the trade was executed, derived from the instrument level parameter Security Exchange.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueOfExecutionRaw() {
        return (Codec.getIntBE(buffer, offset + VENUE_OF_EXECUTION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates the trade represented by the message has been cancelled. Carries CANC when set.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptCancellationFlag() {
        return ptCancellationFlagView.wrap(buffer, offset + PT_CANCELLATION_FLAG_OFFSET);
    }

    /**
     * Indicates the trade represented by the message has been cancelled. Carries CANC when set.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ptCancellationFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PT_CANCELLATION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates the trade represented by the message has been amended. Carries AMND when set.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptAmendmentFlag() {
        return ptAmendmentFlagView.wrap(buffer, offset + PT_AMENDMENT_FLAG_OFFSET);
    }

    /**
     * Indicates the trade represented by the message has been amended. Carries AMND when set.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ptAmendmentFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PT_AMENDMENT_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", price=").append(price());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        SubBook subBook = subBook();
        if (subBook == null) {
            builder.append(", subBook=").append(subBookRaw());
        }
        else {
            builder.append(", subBook=").append(subBook.name());
        }
        builder.append(", tradeFlags=").append(tradeFlags());
        builder.append(", tradeSubType=").append(tradeSubType());
        builder.append(", lastOptPx=").append(lastOptPx());
        builder.append(", volatility=").append(volatility());
        builder.append(", underlyingReferencePrice=").append(underlyingReferencePrice());
        builder.append(", venueOfExecution=").append(venueOfExecution());
        builder.append(", ptCancellationFlag=").append(ptCancellationFlag());
        builder.append(", ptAmendmentFlag=").append(ptAmendmentFlag());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
