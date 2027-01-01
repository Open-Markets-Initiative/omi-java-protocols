package omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application;

import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.enums.TradeDesignation;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.enums.TradeReportType;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.enums.TradeType;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.Codec;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.Flyweight;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.Message;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.TextView;

/**
 * Represents the TradeMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Provides information about executions of non-displayed and undisclosed orders (including auction executions of undisclosed orders), on the CXA book or executions that occur off-exchange and reported to CXA. Trade messages for on-exchange electronic executions are necessary to calculate CXA execution-based data. Trade messages do not alter the book and can be ignored if messages are being used solely to build a book.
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
    public static final int BYTE_LENGTH = 70;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 14;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 7;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 26;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 34;

    /**
     * Where {@link #contraOrderId()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_ID_OFFSET = 42;

    /**
     * Where {@link #pid()} starts, from the message's start.
     */
    public static final int PID_OFFSET = 50;

    /**
     * Where {@link #contraPid()} starts, from the message's start.
     */
    public static final int CONTRA_PID_OFFSET = 54;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 58;

    /**
     * Where {@link #tradeDesignation()} starts, from the message's start.
     */
    public static final int TRADE_DESIGNATION_OFFSET = 59;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 60;

    /**
     * Where {@link #tradeTransactionTime()} starts, from the message's start.
     */
    public static final int TRADE_TRANSACTION_TIME_OFFSET = 61;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 69;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView pidView = new TextView(4, (byte) ' ', false, true);

    private final TextView contraPidView = new TextView(4, (byte) ' ', false, true);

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
     * Nanoseconds since epoch.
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
     * Symbol (right padded with spaces).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Number of shares being added to the book. For undisclosed orders, the number of shares is zero.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * CXA generated day-unique execution identifier of this execution. Execution Id is also referenced in the Trade Break message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Day-specific identifier assigned to this order. Order Ids received on PITCH may be compared to those received on order acknowledgements in FIX or BOE by converting the decimal value to a base 36 value.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Order Id of the contra order that matched with this order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long contraOrderId() {
        return Codec.getLongLE(buffer, offset + CONTRA_ORDER_ID_OFFSET);
    }

    /**
     * Participant ID (right padded with spaces). Blank (spaces) if not attributed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView pid() {
        return pidView.wrap(buffer, offset + PID_OFFSET);
    }

    /**
     * Participant ID (right padded with spaces). Blank (spaces) if not attributed.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long pidRaw() {
        return (Codec.getIntBE(buffer, offset + PID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Contra Participant ID (right padded with spaces). Blank (spaces) if not attributed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraPid() {
        return contraPidView.wrap(buffer, offset + CONTRA_PID_OFFSET);
    }

    /**
     * Contra Participant ID (right padded with spaces). Blank (spaces) if not attributed.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraPidRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_PID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trade type. Auction executions of Undisclosed orders will include one of O, C, or H.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Trade type. Auction executions of Undisclosed orders will include one of O, C, or H.
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade designation. Valid only for on-exchange executions, space otherwise.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeDesignationRaw()}
     */
    public TradeDesignation tradeDesignation() {
        return TradeDesignation.get(tradeDesignationRaw());
    }

    /**
     * Trade designation. Valid only for on-exchange executions, space otherwise.
     *
     * @return the value as it was sent
     */
    public char tradeDesignationRaw() {
        return (char) (buffer.getByte(offset + TRADE_DESIGNATION_OFFSET) & 0xFF);
    }

    /**
     * Trade report type. Valid only for off-exchange trade reports, space otherwise.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTypeRaw()}
     */
    public TradeReportType tradeReportType() {
        return TradeReportType.get(tradeReportTypeRaw());
    }

    /**
     * Trade report type. Valid only for off-exchange trade reports, space otherwise.
     *
     * @return the value as it was sent
     */
    public char tradeReportTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Nanosecond timestamp of the off-exchange trade as specified in the Trade Report submitted by the trading participant. Valid only for off-exchange trade reports, zero otherwise.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTransactionTime() {
        return Codec.getLongLE(buffer, offset + TRADE_TRANSACTION_TIME_OFFSET);
    }

    /**
     * Trade flags.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flags() {
        return buffer.getByte(offset + FLAGS_OFFSET);
    }

    /**
     * Unused.
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsUnused1() {
        return (flags() & 1L) != 0L;
    }

    /**
     * 0 = Normal trade, 1 = Trade from converted order.
     *
     * @return bit 1 of {@link #flags()}
     */
    public boolean flagsTradeFromConvertedOrder() {
        return ((flags() >>> 1) & 1L) != 0L;
    }

    /**
     * Unused.
     *
     * @return bits 2 through 7 of {@link #flags()}
     */
    public int flagsUnused6() {
        return (int) ((flags() >>> 2) & 0x3FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", contraOrderId=").append(Long.toUnsignedString(contraOrderId()));
        builder.append(", pid=").append(pid());
        builder.append(", contraPid=").append(contraPid());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        TradeDesignation tradeDesignation = tradeDesignation();
        if (tradeDesignation == null) {
            builder.append(", tradeDesignation=").append(tradeDesignationRaw());
        }
        else {
            builder.append(", tradeDesignation=").append(tradeDesignation.name());
        }
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        builder.append(", tradeTransactionTime=").append(tradeTransactionTime());
        builder.append(", flags=").append(flags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
