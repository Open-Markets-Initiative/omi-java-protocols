package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application;

import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.RestatementReason;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Codec;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Flyweight;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Message;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.TextView;

/**
 * Represents the OrderRestatedAuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order restatement for an iceberg reload or a Self-Trade Protection reduction or cancellation
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRestatedAuEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Restated Au Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #tradingParticipantId()} starts, from the message's start.
     */
    public static final int TRADING_PARTICIPANT_ID_OFFSET = 8;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 30;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 38;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 50;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 54;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 62;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 70;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 74;

    /**
     * Where {@link #restatementReason()} starts, from the message's start.
     */
    public static final int RESTATEMENT_REASON_OFFSET = 75;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRestatedAuEquitiesV() {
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
     * The time the event occurred in the Matching Engine (not the time the message was sent)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * The (4 digit) trading participant identifier
     *
     * @return the value
     */
    public int tradingParticipantId() {
        return Codec.getShortLE(buffer, offset + TRADING_PARTICIPANT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Unique Id chosen by the participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Order identifier supplied by Cboe Australia
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Order quantity. System limit is 999,999,999
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity still open for further execution. If zero, the order is complete
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Alternative Cboe OrderId: contra side of a prevented match, or the displayed portion of an iceberg order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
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
     * Executed quantity
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates whether the trade added or removed liquidity
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Indicates whether the trade added or removed liquidity
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The reason for this Order Restated message
     *
     * @return the value, or null when the protocol declares none for {@link #restatementReasonRaw()}
     */
    public RestatementReason restatementReason() {
        return RestatementReason.get(restatementReasonRaw());
    }

    /**
     * The reason for this Order Restated message
     *
     * @return the value as it was sent
     */
    public char restatementReasonRaw() {
        return (char) (buffer.getByte(offset + RESTATEMENT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", tradingParticipantId=").append(tradingParticipantId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderQty=").append(orderQty());
        builder.append(", price=").append(price());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastShares=").append(lastShares());
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        RestatementReason restatementReason = restatementReason();
        if (restatementReason == null) {
            builder.append(", restatementReason=").append(restatementReasonRaw());
        }
        else {
            builder.append(", restatementReason=").append(restatementReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
