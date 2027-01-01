package omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.messages.application;

import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.enums.TradeType;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.types.Codec;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.types.Flyweight;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.types.Message;
import omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.types.TextView;

/**
 * Represents the ReportedTrade message from the MarketData protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReportedTrade extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reported Trade";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #tradedQuantity()} starts, from the message's start.
     */
    public static final int TRADED_QUANTITY_OFFSET = 8;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 16;

    /**
     * Where {@link #comboGroupId()} starts, from the message's start.
     */
    public static final int COMBO_GROUP_ID_OFFSET = 24;

    /**
     * Where {@link #timeOfTradeExecution()} starts, from the message's start.
     */
    public static final int TIME_OF_TRADE_EXECUTION_OFFSET = 28;

    /**
     * Where {@link #timeOfTradeAgreement()} starts, from the message's start.
     */
    public static final int TIME_OF_TRADE_AGREEMENT_OFFSET = 36;

    /**
     * Where {@link #timeOfTradeDissemination()} starts, from the message's start.
     */
    public static final int TIME_OF_TRADE_DISSEMINATION_OFFSET = 44;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 52;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 56;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 58;

    /**
     * Where {@link #secondReserved()} starts, from the message's start.
     */
    public static final int SECOND_RESERVED_OFFSET = 65;

    private final TextView reservedView = new TextView(7, (byte) ' ', false, true);

    private final TextView secondReservedView = new TextView(7, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReportedTrade() {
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
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Traded Quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradedQuantity() {
        return Codec.getLongBE(buffer, offset + TRADED_QUANTITY_OFFSET);
    }

    /**
     * Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchId() {
        return Codec.getLongBE(buffer, offset + MATCH_ID_OFFSET);
    }

    /**
     * Used to group combination order book executions and the trades in the constituent order books to- gether.
     *
     * @return the value
     */
    public long comboGroupId() {
        return Codec.getIntBE(buffer, offset + COMBO_GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time Of Trade Execution
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timeOfTradeExecution() {
        return Codec.getLongBE(buffer, offset + TIME_OF_TRADE_EXECUTION_OFFSET);
    }

    /**
     * Time Of Trade Agreement
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timeOfTradeAgreement() {
        return Codec.getLongBE(buffer, offset + TIME_OF_TRADE_AGREEMENT_OFFSET);
    }

    /**
     * Time Of Trade Dissemination
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timeOfTradeDissemination() {
        return Codec.getLongBE(buffer, offset + TIME_OF_TRADE_DISSEMINATION_OFFSET);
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
     * Values: 1 = Block Trade 2 = Exchange for Physical 11 = Exchange for Risk 14 = Exchange for Options
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Values: 1 = Block Trade 2 = Exchange for Physical 11 = Exchange for Risk 14 = Exchange for Options
     *
     * @return the value as it was sent
     */
    public int tradeTypeRaw() {
        return Codec.getShortBE(buffer, offset + TRADE_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Reserved
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * Reserved
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return Codec.getUnsigned7BE(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * Second Reserved
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secondReserved() {
        return secondReservedView.wrap(buffer, offset + SECOND_RESERVED_OFFSET);
    }

    /**
     * Second Reserved
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long secondReservedRaw() {
        return Codec.getUnsigned7BE(buffer, offset + SECOND_RESERVED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", tradedQuantity=").append(Long.toUnsignedString(tradedQuantity()));
        builder.append(", matchId=").append(Long.toUnsignedString(matchId()));
        builder.append(", comboGroupId=").append(comboGroupId());
        builder.append(", timeOfTradeExecution=").append(Long.toUnsignedString(timeOfTradeExecution()));
        builder.append(", timeOfTradeAgreement=").append(Long.toUnsignedString(timeOfTradeAgreement()));
        builder.append(", timeOfTradeDissemination=").append(Long.toUnsignedString(timeOfTradeDissemination()));
        builder.append(", tradePrice=").append(tradePrice());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", reserved=").append(reserved());
        builder.append(", secondReserved=").append(secondReserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
