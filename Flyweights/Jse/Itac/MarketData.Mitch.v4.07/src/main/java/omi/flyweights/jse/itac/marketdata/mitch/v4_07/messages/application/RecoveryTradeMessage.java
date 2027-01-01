package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.ActionType;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.AuctionType;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.SubBook;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.TextView;

/**
 * Represents the RecoveryTradeMessage message from the MarketData protocol.
 *
 * <p>
 * Sent on the recovery channel in place of the individual trade messages, carrying every trade shape in one layout.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RecoveryTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Recovery Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 90;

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
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 30;

    /**
     * Where {@link #offBookRfqTradeType()} starts, from the message's start.
     */
    public static final int OFF_BOOK_RFQ_TRADE_TYPE_OFFSET = 31;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 35;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 43;

    /**
     * Where {@link #actionType()} starts, from the message's start.
     */
    public static final int ACTION_TYPE_OFFSET = 51;

    /**
     * Where {@link #subBook()} starts, from the message's start.
     */
    public static final int SUB_BOOK_OFFSET = 52;

    /**
     * Where {@link #recoveryTradeFlags()} starts, from the message's start.
     */
    public static final int RECOVERY_TRADE_FLAGS_OFFSET = 53;

    /**
     * Where {@link #lastOptPx()} starts, from the message's start.
     */
    public static final int LAST_OPT_PX_OFFSET = 54;

    /**
     * The decimal places of {@link #lastOptPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_OPT_PX_DECIMALS = 8;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 62;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 8;

    /**
     * Where {@link #underlyingReferencePrice()} starts, from the message's start.
     */
    public static final int UNDERLYING_REFERENCE_PRICE_OFFSET = 70;

    /**
     * The decimal places of {@link #underlyingReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #venueOfExecution()} starts, from the message's start.
     */
    public static final int VENUE_OF_EXECUTION_OFFSET = 78;

    /**
     * Where {@link #ptCancellationFlag()} starts, from the message's start.
     */
    public static final int PT_CANCELLATION_FLAG_OFFSET = 82;

    /**
     * Where {@link #ptAmendmentFlag()} starts, from the message's start.
     */
    public static final int PT_AMENDMENT_FLAG_OFFSET = 86;

    private final TextView offBookRfqTradeTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView venueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptCancellationFlagView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptAmendmentFlagView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RecoveryTradeMessage() {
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
     * Type of auction that produced the trade.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Type of auction that produced the trade.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Type of off book or request for quote trade. Contains only spaces for on book trades.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView offBookRfqTradeType() {
        return offBookRfqTradeTypeView.wrap(buffer, offset + OFF_BOOK_RFQ_TRADE_TYPE_OFFSET);
    }

    /**
     * Type of off book or request for quote trade. Contains only spaces for on book trades.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long offBookRfqTradeTypeRaw() {
        return (Codec.getIntBE(buffer, offset + OFF_BOOK_RFQ_TRADE_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Time the off book trade was agreed between the firms, in local server time.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long tradeTime() {
        return Codec.getClock(buffer, offset + TRADE_TIME_OFFSET, 8, "hh:ii:ss");
    }

    /**
     * Date the off book trade was agreed between the firms.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long tradeDate() {
        return Codec.getClock(buffer, offset + TRADE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Whether the message reports a trade or the cancellation of one.
     *
     * @return the value, or null when the protocol declares none for {@link #actionTypeRaw()}
     */
    public ActionType actionType() {
        return ActionType.get(actionTypeRaw());
    }

    /**
     * Whether the message reports a trade or the cancellation of one.
     *
     * @return the value as it was sent
     */
    public char actionTypeRaw() {
        return (char) (buffer.getByte(offset + ACTION_TYPE_OFFSET) & 0xFF);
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
     * Trade level flags carried on the Recovery Trade message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte recoveryTradeFlags() {
        return buffer.getByte(offset + RECOVERY_TRADE_FLAGS_OFFSET);
    }

    /**
     * Trade Condition Flag
     *
     * @return bit 0 of {@link #recoveryTradeFlags()}
     */
    public boolean recoveryTradeFlagsTradeConditionFlag() {
        return (recoveryTradeFlags() & 1L) != 0L;
    }

    /**
     * Crossed Order
     *
     * @return bit 1 of {@link #recoveryTradeFlags()}
     */
    public boolean recoveryTradeFlagsCrossedOrder() {
        return ((recoveryTradeFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 2 through 7 of {@link #recoveryTradeFlags()}
     */
    public int recoveryTradeFlagsUnused() {
        return (int) ((recoveryTradeFlags() >>> 2) & 0x3FL);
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
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", offBookRfqTradeType=").append(offBookRfqTradeType());
        builder.append(", tradeTime=");
        Codec.appendText(builder, buffer, offset + TRADE_TIME_OFFSET, 8);
        builder.append(", tradeDate=");
        Codec.appendText(builder, buffer, offset + TRADE_DATE_OFFSET, 8);
        ActionType actionType = actionType();
        if (actionType == null) {
            builder.append(", actionType=").append(actionTypeRaw());
        }
        else {
            builder.append(", actionType=").append(actionType.name());
        }
        SubBook subBook = subBook();
        if (subBook == null) {
            builder.append(", subBook=").append(subBookRaw());
        }
        else {
            builder.append(", subBook=").append(subBook.name());
        }
        builder.append(", recoveryTradeFlags=").append(recoveryTradeFlags());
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
