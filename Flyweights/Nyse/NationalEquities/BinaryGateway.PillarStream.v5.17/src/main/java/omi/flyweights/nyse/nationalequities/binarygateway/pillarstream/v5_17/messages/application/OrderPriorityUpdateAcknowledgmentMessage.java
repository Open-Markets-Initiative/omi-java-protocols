package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.AckType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.WorkingAwayFromDisplay;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the OrderPriorityUpdateAcknowledgmentMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Unsolicited message sent by the Exchange to notify the firm of a Reserve Order replenishment event. The displayed portion of a Reserve Order has been replenished according to MaxFloor and assigned a new OrderID.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderPriorityUpdateAcknowledgmentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Priority Update Acknowledgment Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 12;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 24;

    /**
     * Where {@link #workingPrice()} starts, from the message's start.
     */
    public static final int WORKING_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #workingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int WORKING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 40;

    /**
     * Where {@link #workingAwayFromDisplay()} starts, from the message's start.
     */
    public static final int WORKING_AWAY_FROM_DISPLAY_OFFSET = 44;

    /**
     * Where {@link #preLiquidityIndicator()} starts, from the message's start.
     */
    public static final int PRE_LIQUIDITY_INDICATOR_OFFSET = 45;

    /**
     * Where {@link #ackType()} starts, from the message's start.
     */
    public static final int ACK_TYPE_OFFSET = 49;

    /**
     * Where {@link #userData()} starts, from the message's start.
     */
    public static final int USER_DATA_OFFSET = 50;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preLiquidityIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView userDataView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderPriorityUpdateAcknowledgmentMessage() {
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
     * Exchange application time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Identification number assigned to the security
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm Identifier – MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm Identifier – MPID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Unique order identifier assigned by the Exchange.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Unique ID of the new Order, Cancel/Replace, Cancel, Modify, or Bulk Cancel request as assigned by the firm.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Working price in the range 0.000001 to 999999.999999.
     *
     * @return the raw integer, the value times ten to the power of WORKING_PRICE_DECIMALS
     */
    public long workingPrice() {
        return Codec.getLongLE(buffer, offset + WORKING_PRICE_OFFSET);
    }

    /**
     * 1 - 999,999,999
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates whether the working price differs from the display price.
     *
     * @return the value, or null when the protocol declares none for {@link #workingAwayFromDisplayRaw()}
     */
    public WorkingAwayFromDisplay workingAwayFromDisplay() {
        return WorkingAwayFromDisplay.get(workingAwayFromDisplayRaw());
    }

    /**
     * Indicates whether the working price differs from the display price.
     *
     * @return the value as it was sent
     */
    public short workingAwayFromDisplayRaw() {
        return (short) (buffer.getByte(offset + WORKING_AWAY_FROM_DISPLAY_OFFSET) & 0xFF);
    }

    /**
     * Indicator describing the order’s potential to establish or join a displayed market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView preLiquidityIndicator() {
        return preLiquidityIndicatorView.wrap(buffer, offset + PRE_LIQUIDITY_INDICATOR_OFFSET);
    }

    /**
     * Indicator describing the order’s potential to establish or join a displayed market.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long preLiquidityIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + PRE_LIQUIDITY_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Acknowledgement type indicating the result or status of the order action.
     *
     * @return the value, or null when the protocol declares none for {@link #ackTypeRaw()}
     */
    public AckType ackType() {
        return AckType.get(ackTypeRaw());
    }

    /**
     * Acknowledgement type indicating the result or status of the order action.
     *
     * @return the value as it was sent
     */
    public short ackTypeRaw() {
        return (short) (buffer.getByte(offset + ACK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Customer defined up to 8 characters; only printable ASCII characters allowed, excluding comma, semicolon, pipe delimiter, “at” symbol, greater than/less than, ampersand (&amp;) and single/double quotation mark..
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userData() {
        return userDataView.wrap(buffer, offset + USER_DATA_OFFSET);
    }

    /**
     * Customer defined up to 8 characters; only printable ASCII characters allowed, excluding comma, semicolon, pipe delimiter, “at” symbol, greater than/less than, ampersand (&amp;) and single/double quotation mark..
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long userDataRaw() {
        return Codec.getLongBE(buffer, offset + USER_DATA_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", mpid=").append(mpid());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", workingPrice=").append(workingPrice());
        builder.append(", orderQty=").append(orderQty());
        WorkingAwayFromDisplay workingAwayFromDisplay = workingAwayFromDisplay();
        if (workingAwayFromDisplay == null) {
            builder.append(", workingAwayFromDisplay=").append(workingAwayFromDisplayRaw());
        }
        else {
            builder.append(", workingAwayFromDisplay=").append(workingAwayFromDisplay.name());
        }
        builder.append(", preLiquidityIndicator=").append(preLiquidityIndicator());
        AckType ackType = ackType();
        if (ackType == null) {
            builder.append(", ackType=").append(ackTypeRaw());
        }
        else {
            builder.append(", ackType=").append(ackType.name());
        }
        builder.append(", userData=").append(userData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
