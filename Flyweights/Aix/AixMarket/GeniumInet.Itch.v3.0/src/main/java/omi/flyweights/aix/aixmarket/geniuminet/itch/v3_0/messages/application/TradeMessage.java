package omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application;

import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.enums.OccurredAtCross;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.enums.Printable;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.enums.Side;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.enums.TradeReport;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.types.Codec;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.types.Flyweight;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.types.Message;

/**
 * Represents the TradeMessage message from the GeniumInet protocol.
 *
 * <p>
 * The Trade Message is designed to provide execution details for normal match events involving non-displayable order types.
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
    public static final int BYTE_LENGTH = 49;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 4;

    /**
     * Where {@link #comboGroupId()} starts, from the message's start.
     */
    public static final int COMBO_GROUP_ID_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 17;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 25;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 29;

    /**
     * Where {@link #tradeReport()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_OFFSET = 33;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 47;

    /**
     * Where {@link #occurredAtCross()} starts, from the message's start.
     */
    public static final int OCCURRED_AT_CROSS_OFFSET = 48;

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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Assigned by the system to each match executed.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchId() {
        return Codec.getLongBE(buffer, offset + MATCH_ID_OFFSET);
    }

    /**
     * Used to group combination order book executions and the trades in the constituent order books together.
     *
     * @return the value
     */
    public long comboGroupId() {
        return Codec.getIntBE(buffer, offset + COMBO_GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * "B" = buy order. "S" = sell order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * "B" = buy order. "S" = sell order.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The visible quantity of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Price
     *
     * @return the value
     */
    public int tradePrice() {
        return Codec.getIntBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Indicates whether the trade is a matched Trade Report.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportRaw()}
     */
    public TradeReport tradeReport() {
        return TradeReport.get(tradeReportRaw());
    }

    /**
     * Indicates whether the trade is a matched Trade Report.
     *
     * @return the value as it was sent
     */
    public char tradeReportRaw() {
        return (char) (buffer.getByte(offset + TRADE_REPORT_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the trade should be included in trade tickers and volume calculations.
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Indicates if the trade should be included in trade tickers and volume calculations.
     *
     * @return the value as it was sent
     */
    public char printableRaw() {
        return (char) (buffer.getByte(offset + PRINTABLE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the trade occurred at the cross.
     *
     * @return the value, or null when the protocol declares none for {@link #occurredAtCrossRaw()}
     */
    public OccurredAtCross occurredAtCross() {
        return OccurredAtCross.get(occurredAtCrossRaw());
    }

    /**
     * Indicates whether the trade occurred at the cross.
     *
     * @return the value as it was sent
     */
    public char occurredAtCrossRaw() {
        return (char) (buffer.getByte(offset + OCCURRED_AT_CROSS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", matchId=").append(Long.toUnsignedString(matchId()));
        builder.append(", comboGroupId=").append(comboGroupId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", tradePrice=").append(tradePrice());
        TradeReport tradeReport = tradeReport();
        if (tradeReport == null) {
            builder.append(", tradeReport=").append(tradeReportRaw());
        }
        else {
            builder.append(", tradeReport=").append(tradeReport.name());
        }
        Printable printable = printable();
        if (printable == null) {
            builder.append(", printable=").append(printableRaw());
        }
        else {
            builder.append(", printable=").append(printable.name());
        }
        OccurredAtCross occurredAtCross = occurredAtCross();
        if (occurredAtCross == null) {
            builder.append(", occurredAtCross=").append(occurredAtCrossRaw());
        }
        else {
            builder.append(", occurredAtCross=").append(occurredAtCross.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
