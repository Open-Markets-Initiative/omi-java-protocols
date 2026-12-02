package omi.flyweights.biva.bivaequities.totalview.itch.v1_12.messages.application;

import omi.flyweights.biva.bivaequities.totalview.itch.v1_12.enums.Printable;
import omi.flyweights.biva.bivaequities.totalview.itch.v1_12.enums.StatUpdate;
import omi.flyweights.biva.bivaequities.totalview.itch.v1_12.enums.TradeIndicator;
import omi.flyweights.biva.bivaequities.totalview.itch.v1_12.types.Codec;
import omi.flyweights.biva.bivaequities.totalview.itch.v1_12.types.Flyweight;
import omi.flyweights.biva.bivaequities.totalview.itch.v1_12.types.Message;

/**
 * Represents the OrderExecutedWithPriceMessage message from the TotalView protocol.
 *
 * <p>
 * Order executed with price
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedWithPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed With Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 4;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 20;

    /**
     * Where {@link #tradeIndicator()} starts, from the message's start.
     */
    public static final int TRADE_INDICATOR_OFFSET = 28;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 29;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 30;

    /**
     * Where {@link #statUpdate()} starts, from the message's start.
     */
    public static final int STAT_UPDATE_OFFSET = 34;

    /**
     * Where {@link #counterpartyParticipantId()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_PARTICIPANT_ID_OFFSET = 35;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedWithPriceMessage() {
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
     * Nanoseconds since last Time Stamp seconds message
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique reference number assigned to the new order, zero indicates a reference price update
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * The number of shares executed
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executedQuantity() {
        return Codec.getLongBE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * The unique match identifier
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Regular trade or unintentional self-cross
     *
     * @return the value, or null when the protocol declares none for {@link #tradeIndicatorRaw()}
     */
    public TradeIndicator tradeIndicator() {
        return TradeIndicator.get(tradeIndicatorRaw());
    }

    /**
     * Regular trade or unintentional self-cross
     *
     * @return the value as it was sent
     */
    public char tradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the execution should be reflected in volume calculations
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Indicates if the execution should be reflected in volume calculations
     *
     * @return the value as it was sent
     */
    public char printableRaw() {
        return (char) (buffer.getByte(offset + PRINTABLE_OFFSET) & 0xFF);
    }

    /**
     * The price at which the execution occurred
     *
     * @return the value
     */
    public long executionPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates which stats are updated by this trade
     *
     * @return the value, or null when the protocol declares none for {@link #statUpdateRaw()}
     */
    public StatUpdate statUpdate() {
        return StatUpdate.get(statUpdateRaw());
    }

    /**
     * Indicates which stats are updated by this trade
     *
     * @return the value as it was sent
     */
    public char statUpdateRaw() {
        return (char) (buffer.getByte(offset + STAT_UPDATE_OFFSET) & 0xFF);
    }

    /**
     * Unique participant firm identifier for the aggressor order
     *
     * @return the value
     */
    public long counterpartyParticipantId() {
        return Codec.getIntBE(buffer, offset + COUNTERPARTY_PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderNumber=").append(Long.toUnsignedString(orderNumber()));
        builder.append(", executedQuantity=").append(Long.toUnsignedString(executedQuantity()));
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        TradeIndicator tradeIndicator = tradeIndicator();
        if (tradeIndicator == null) {
            builder.append(", tradeIndicator=").append(tradeIndicatorRaw());
        }
        else {
            builder.append(", tradeIndicator=").append(tradeIndicator.name());
        }
        Printable printable = printable();
        if (printable == null) {
            builder.append(", printable=").append(printableRaw());
        }
        else {
            builder.append(", printable=").append(printable.name());
        }
        builder.append(", executionPrice=").append(executionPrice());
        StatUpdate statUpdate = statUpdate();
        if (statUpdate == null) {
            builder.append(", statUpdate=").append(statUpdateRaw());
        }
        else {
            builder.append(", statUpdate=").append(statUpdate.name());
        }
        builder.append(", counterpartyParticipantId=").append(counterpartyParticipantId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
