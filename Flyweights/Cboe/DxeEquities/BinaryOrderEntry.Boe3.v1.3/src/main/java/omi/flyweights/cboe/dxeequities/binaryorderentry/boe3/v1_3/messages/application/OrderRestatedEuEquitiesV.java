package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.messages.application;

import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.enums.OrderRestatementReason;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.Codec;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.Flyweight;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.Message;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.TextView;

/**
 * Represents the OrderRestatedEuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * An order was modified without an explicit Modify Order request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRestatedEuEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Restated Eu Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 96;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 10;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 14;

    /**
     * Where {@link #orderRestatementReason()} starts, from the message's start.
     */
    public static final int ORDER_RESTATEMENT_REASON_OFFSET = 34;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 35;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 36;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 44;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 52;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #displayPrice()} starts, from the message's start.
     */
    public static final int DISPLAY_PRICE_OFFSET = 60;

    /**
     * The decimal places of {@link #displayPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_PRICE_DECIMALS = 4;

    /**
     * Where {@link #workingPrice()} starts, from the message's start.
     */
    public static final int WORKING_PRICE_OFFSET = 68;

    /**
     * The decimal places of {@link #workingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int WORKING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 76;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 80;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 84;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 92;

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRestatedEuEquitiesV() {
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
     * Total number of messages received by the order handler which have not yet been acknowledged by the matching engine
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The time the event occurred in the Cboe matching engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Day-unique ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Reason for an Order Restated message
     *
     * @return the value, or null when the protocol declares none for {@link #orderRestatementReasonRaw()}
     */
    public OrderRestatementReason orderRestatementReason() {
        return OrderRestatementReason.get(orderRestatementReasonRaw());
    }

    /**
     * Reason for an Order Restated message
     *
     * @return the value as it was sent
     */
    public char orderRestatementReasonRaw() {
        return (char) (buffer.getByte(offset + ORDER_RESTATEMENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Whether the trade added or removed liquidity, or was routed to another market
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Whether the trade added or removed liquidity, or was routed to another market
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Order identifier supplied by Cboe
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Alternative OrderID present on Cboe market data feeds, or OrderID of the contra side of a prevented match
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
    }

    /**
     * Limit price, or an optional cap price for pegged orders
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Price the order is displayed at; zero when the order is not booked
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_PRICE_DECIMALS
     */
    public long displayPrice() {
        return Codec.getLongLE(buffer, offset + DISPLAY_PRICE_OFFSET);
    }

    /**
     * Price the order is working at; zero when the order is not booked
     *
     * @return the raw integer, the value times ten to the power of WORKING_PRICE_DECIMALS
     */
    public long workingPrice() {
        return Codec.getLongLE(buffer, offset + WORKING_PRICE_OFFSET);
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity still open for further execution; if zero, the order is complete
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of this fill
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Executed share quantity
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clOrdId=").append(clOrdId());
        OrderRestatementReason orderRestatementReason = orderRestatementReason();
        if (orderRestatementReason == null) {
            builder.append(", orderRestatementReason=").append(orderRestatementReasonRaw());
        }
        else {
            builder.append(", orderRestatementReason=").append(orderRestatementReason.name());
        }
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", price=").append(price());
        builder.append(", displayPrice=").append(displayPrice());
        builder.append(", workingPrice=").append(workingPrice());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastShares=").append(lastShares());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
