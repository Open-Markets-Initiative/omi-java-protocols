package omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application;

import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.enums.TradeDesignation;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.enums.TradeReportType;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.enums.TradeType;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.Codec;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.Message;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.TextView;

/**
 * Represents the TopTradeMessage message from the MulticastTopOfBook protocol.
 *
 * <p>
 * Provides information about executions of orders on the CXA book or executions that occur off-exchange and reported to CXA. TOP Trade messages for on-exchange electronic executions are necessary to calculate CXA execution-based data. TOP Trade messages do not alter the book. A TOP Trade message is also sent whenever an execution or trade report is broken with the Flags field value indicating trade break.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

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
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 34;

    /**
     * Where {@link #pid()} starts, from the message's start.
     */
    public static final int PID_OFFSET = 38;

    /**
     * Where {@link #contraPid()} starts, from the message's start.
     */
    public static final int CONTRA_PID_OFFSET = 42;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 46;

    /**
     * Where {@link #tradeDesignation()} starts, from the message's start.
     */
    public static final int TRADE_DESIGNATION_OFFSET = 47;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 48;

    /**
     * Where {@link #tradeTransactionTime()} starts, from the message's start.
     */
    public static final int TRADE_TRANSACTION_TIME_OFFSET = 49;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 57;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView pidView = new TextView(4, (byte) ' ', false, true);

    private final TextView contraPidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopTradeMessage() {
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
     * Number of shares on the inside book. May be zero if only undisclosed orders exist on the inside book.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the update.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * CXA generated day-unique execution identifier of this trade. Execution Id is also referenced in trade breaks.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Total number of shares executed on the CXA book, or off-exchange reported trades, for the symbol on the current business day (may decrease if the Flags field indicates a trade break).
     *
     * @return the value
     */
    public long totalVolume() {
        return Codec.getIntLE(buffer, offset + TOTAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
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
     * Trade type.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Trade type.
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
     * 0 = Normal trade, 1 = Trade break.
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsTradeBreak() {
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
    public int flagsUnused() {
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
        builder.append(", totalVolume=").append(totalVolume());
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
