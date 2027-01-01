package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application;

import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums.TradeType;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Codec;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Flyweight;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Message;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.TextView;

/**
 * Represents the TradeExecutedMessage message from the Ntp protocol.
 *
 * <p>
 * The Trade Message is designed to provide details for executions in combination order books. Trade Executed messages are reported in the same sequence as order execution messages are reported
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #tradeableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADEABLE_INSTRUMENT_ID_OFFSET = 6;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 10;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 11;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 19;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #combinationTradeId()} starts, from the message's start.
     */
    public static final int COMBINATION_TRADE_ID_OFFSET = 31;

    /**
     * Where {@link #participantIdBuyer()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_BUYER_OFFSET = 39;

    /**
     * Where {@link #participantIdSeller()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_SELLER_OFFSET = 42;

    private final TextView participantIdBuyerView = new TextView(3, (byte) ' ', false, true);

    private final TextView participantIdSellerView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeExecutedMessage() {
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
     * Nanoseconds portion of the Nanoseconds, accurate to 1,000 nanoseconds.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date. Represented as number of days since 1 January 1970.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier of the Order Book.
     *
     * @return the value
     */
    public long tradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nature of the match
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Nature of the match
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Public trade id of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Volume traded.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntBE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of trade (may be negative for combination trades).
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * A non-zero value indicates that this trade is part of an execution cycle for a combination trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long combinationTradeId() {
        return Codec.getLongBE(buffer, offset + COMBINATION_TRADE_ID_OFFSET);
    }

    /**
     * Participant identifier of the owner of the buying order. Blank for anonymous instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantIdBuyer() {
        return participantIdBuyerView.wrap(buffer, offset + PARTICIPANT_ID_BUYER_OFFSET);
    }

    /**
     * Participant identifier of the owner of the buying order. Blank for anonymous instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdBuyerRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PARTICIPANT_ID_BUYER_OFFSET);
    }

    /**
     * Participant identifier of the owner of the selling order. Blank for anonymous instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantIdSeller() {
        return participantIdSellerView.wrap(buffer, offset + PARTICIPANT_ID_SELLER_OFFSET);
    }

    /**
     * Participant identifier of the owner of the selling order. Blank for anonymous instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdSellerRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PARTICIPANT_ID_SELLER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradeableInstrumentId=").append(tradeableInstrumentId());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", combinationTradeId=").append(Long.toUnsignedString(combinationTradeId()));
        builder.append(", participantIdBuyer=").append(participantIdBuyer());
        builder.append(", participantIdSeller=").append(participantIdSeller());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
