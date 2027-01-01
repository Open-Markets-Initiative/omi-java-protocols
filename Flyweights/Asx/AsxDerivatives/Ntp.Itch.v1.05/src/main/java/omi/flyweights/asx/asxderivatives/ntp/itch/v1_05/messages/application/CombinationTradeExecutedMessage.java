package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application;

import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums.BuyerSide;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums.SellerSide;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums.TradeType;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Codec;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Flyweight;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Message;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.TextView;

/**
 * Represents the CombinationTradeExecutedMessage message from the Ntp protocol.
 *
 * <p>
 * The Combination Trade Executed Message is designed to provide details for executions where one or both orders are resting from a different order book id from the order book id of the trade
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CombinationTradeExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Combination Trade Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 79;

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
     * Where {@link #buyerTradeableInstrumentId()} starts, from the message's start.
     */
    public static final int BUYER_TRADEABLE_INSTRUMENT_ID_OFFSET = 31;

    /**
     * Where {@link #buyerSide()} starts, from the message's start.
     */
    public static final int BUYER_SIDE_OFFSET = 35;

    /**
     * Where {@link #buyerOrderId()} starts, from the message's start.
     */
    public static final int BUYER_ORDER_ID_OFFSET = 36;

    /**
     * Where {@link #buyerCombinationTradeId()} starts, from the message's start.
     */
    public static final int BUYER_COMBINATION_TRADE_ID_OFFSET = 44;

    /**
     * Where {@link #buyerParticipantId()} starts, from the message's start.
     */
    public static final int BUYER_PARTICIPANT_ID_OFFSET = 52;

    /**
     * Where {@link #sellerTradeableInstrumentId()} starts, from the message's start.
     */
    public static final int SELLER_TRADEABLE_INSTRUMENT_ID_OFFSET = 55;

    /**
     * Where {@link #sellerSide()} starts, from the message's start.
     */
    public static final int SELLER_SIDE_OFFSET = 59;

    /**
     * Where {@link #sellerOrderId()} starts, from the message's start.
     */
    public static final int SELLER_ORDER_ID_OFFSET = 60;

    /**
     * Where {@link #sellerCombinationTradeId()} starts, from the message's start.
     */
    public static final int SELLER_COMBINATION_TRADE_ID_OFFSET = 68;

    /**
     * Where {@link #sellerParticipantId()} starts, from the message's start.
     */
    public static final int SELLER_PARTICIPANT_ID_OFFSET = 76;

    private final TextView buyerParticipantIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView sellerParticipantIdView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CombinationTradeExecutedMessage() {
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
     * Identifier of the Buyers Order Book.
     *
     * @return the value
     */
    public long buyerTradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + BUYER_TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of order
     *
     * @return the value, or null when the protocol declares none for {@link #buyerSideRaw()}
     */
    public BuyerSide buyerSide() {
        return BuyerSide.get(buyerSideRaw());
    }

    /**
     * Type of order
     *
     * @return the value as it was sent
     */
    public char buyerSideRaw() {
        return (char) (buffer.getByte(offset + BUYER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Reference number of the Buyer’s order – 0 if order is aggressive.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long buyerOrderId() {
        return Codec.getLongBE(buffer, offset + BUYER_ORDER_ID_OFFSET);
    }

    /**
     * A non-zero value indicates that this trade is part of an execution cycle for a combination trade from the E or P message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long buyerCombinationTradeId() {
        return Codec.getLongBE(buffer, offset + BUYER_COMBINATION_TRADE_ID_OFFSET);
    }

    /**
     * Buying participant identifier of the owner of the aggressive order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyerParticipantId() {
        return buyerParticipantIdView.wrap(buffer, offset + BUYER_PARTICIPANT_ID_OFFSET);
    }

    /**
     * Buying participant identifier of the owner of the aggressive order.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long buyerParticipantIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BUYER_PARTICIPANT_ID_OFFSET);
    }

    /**
     * Identifier of the Seller’s Order Book.
     *
     * @return the value
     */
    public long sellerTradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + SELLER_TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of order
     *
     * @return the value, or null when the protocol declares none for {@link #sellerSideRaw()}
     */
    public SellerSide sellerSide() {
        return SellerSide.get(sellerSideRaw());
    }

    /**
     * Type of order
     *
     * @return the value as it was sent
     */
    public char sellerSideRaw() {
        return (char) (buffer.getByte(offset + SELLER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Reference number of the Seller’s order – 0 if order is aggressive.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sellerOrderId() {
        return Codec.getLongBE(buffer, offset + SELLER_ORDER_ID_OFFSET);
    }

    /**
     * A non-zero value indicates that this trade is part of an execution cycle for a combination trade from the E or P message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sellerCombinationTradeId() {
        return Codec.getLongBE(buffer, offset + SELLER_COMBINATION_TRADE_ID_OFFSET);
    }

    /**
     * Selling participant identifier of the owner of the aggressive order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellerParticipantId() {
        return sellerParticipantIdView.wrap(buffer, offset + SELLER_PARTICIPANT_ID_OFFSET);
    }

    /**
     * Selling participant identifier of the owner of the aggressive order.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sellerParticipantIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SELLER_PARTICIPANT_ID_OFFSET);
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
        builder.append(", buyerTradeableInstrumentId=").append(buyerTradeableInstrumentId());
        BuyerSide buyerSide = buyerSide();
        if (buyerSide == null) {
            builder.append(", buyerSide=").append(buyerSideRaw());
        }
        else {
            builder.append(", buyerSide=").append(buyerSide.name());
        }
        builder.append(", buyerOrderId=").append(Long.toUnsignedString(buyerOrderId()));
        builder.append(", buyerCombinationTradeId=").append(Long.toUnsignedString(buyerCombinationTradeId()));
        builder.append(", buyerParticipantId=").append(buyerParticipantId());
        builder.append(", sellerTradeableInstrumentId=").append(sellerTradeableInstrumentId());
        SellerSide sellerSide = sellerSide();
        if (sellerSide == null) {
            builder.append(", sellerSide=").append(sellerSideRaw());
        }
        else {
            builder.append(", sellerSide=").append(sellerSide.name());
        }
        builder.append(", sellerOrderId=").append(Long.toUnsignedString(sellerOrderId()));
        builder.append(", sellerCombinationTradeId=").append(Long.toUnsignedString(sellerCombinationTradeId()));
        builder.append(", sellerParticipantId=").append(sellerParticipantId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
