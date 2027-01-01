package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.Qualifier;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.TextView;

/**
 * Represents the OrderModify message from the OrderEntry protocol.
 *
 * <p>
 * Message used to modify the submitted order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModify extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 83;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #triggerPrice()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #triggerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRIGGER_PRICE_DECIMALS = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 24;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 32;

    /**
     * Where {@link #expire()} starts, from the message's start.
     */
    public static final int EXPIRE_OFFSET = 40;

    /**
     * Where {@link #clientShortCode()} starts, from the message's start.
     */
    public static final int CLIENT_SHORT_CODE_OFFSET = 48;

    /**
     * Where {@link #clientQualifier()} starts, from the message's start.
     */
    public static final int CLIENT_QUALIFIER_OFFSET = 52;

    /**
     * Where {@link #executingTraderShortCode()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_SHORT_CODE_OFFSET = 53;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 57;

    /**
     * Where {@link #investmentDecisionMakerShortCode()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_SHORT_CODE_OFFSET = 58;

    /**
     * Where {@link #investmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 62;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 63;

    private final TextView clientOrderIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModify() {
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
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * A sequence number of the OrderAdd message
     *
     * @return bits 0 through 27 of {@link #orderId()}
     */
    public int orderIdSeqNum() {
        return (int) (orderId() & 0xFFFFFFFL);
    }

    /**
     * Zero for single orders, for example Market and Limit, and the value of subsequent orders for messages carrying several orders or quotes, for example MassQuote
     *
     * @return bits 28 through 35 of {@link #orderId()}
     */
    public int orderIdBulkSeqNum() {
        return (int) ((orderId() >>> 28) & 0xFFL);
    }

    /**
     * A session number received during the login process
     *
     * @return bits 36 through 49 of {@link #orderId()}
     */
    public int orderIdSessionIdOrderId() {
        return (int) ((orderId() >>> 36) & 0x3FFFL);
    }

    /**
     * A connection number, a connectivity parameter provided by GPW
     *
     * @return bits 50 through 63 of {@link #orderId()}
     */
    public int orderIdConnectionIdOrderId() {
        return (int) ((orderId() >>> 50) & 0x3FFFL);
    }

    /**
     * Indicates the price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Indicates the trigger price (Last Trade Price - LTP) after which the order should be added to the order book. Optional: Required for OrderType::StopLimit and OrderType::StopLoss, otherwise 0
     *
     * @return the raw integer, the value times ten to the power of TRIGGER_PRICE_DECIMALS
     */
    public long triggerPrice() {
        return Codec.getLongLE(buffer, offset + TRIGGER_PRICE_OFFSET);
    }

    /**
     * Indicates the quantity of the instrument included in the order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Used only for iceberg order. The quantity to be displayed. Optional: Required for OrderType::Iceberg, otherwise 0
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long displayQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * Expiration time indicating the validity of the order - relevant only when TimeInForce is set to GTD (Good Till Date) or GTT (Good Till Time). Optional: Required for TimeInForce::GTD or TimeInForce::GTT, otherwise 0
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expire() {
        return Codec.getLongLE(buffer, offset + EXPIRE_OFFSET);
    }

    /**
     * Short code of MiFID participant
     *
     * @return the value
     */
    public long clientShortCode() {
        return Codec.getIntLE(buffer, offset + CLIENT_SHORT_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value, or null when the protocol declares none for {@link #clientQualifierRaw()}
     */
    public Qualifier clientQualifier() {
        return Qualifier.get(clientQualifierRaw());
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value as it was sent
     */
    public short clientQualifierRaw() {
        return (short) (buffer.getByte(offset + CLIENT_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Short code of MiFID participant
     *
     * @return the value
     */
    public long executingTraderShortCode() {
        return Codec.getIntLE(buffer, offset + EXECUTING_TRADER_SHORT_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value, or null when the protocol declares none for {@link #executingTraderQualifierRaw()}
     */
    public Qualifier executingTraderQualifier() {
        return Qualifier.get(executingTraderQualifierRaw());
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value as it was sent
     */
    public short executingTraderQualifierRaw() {
        return (short) (buffer.getByte(offset + EXECUTING_TRADER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Short code of MiFID participant
     *
     * @return the value
     */
    public long investmentDecisionMakerShortCode() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_MAKER_SHORT_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value, or null when the protocol declares none for {@link #investmentDecisionMakerQualifierRaw()}
     */
    public Qualifier investmentDecisionMakerQualifier() {
        return Qualifier.get(investmentDecisionMakerQualifierRaw());
    }

    /**
     * Qualifier of MiFID participant
     *
     * @return the value as it was sent
     */
    public short investmentDecisionMakerQualifierRaw() {
        return (short) (buffer.getByte(offset + INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(orderId());
        builder.append(", price=").append(price());
        builder.append(", triggerPrice=").append(triggerPrice());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", displayQty=").append(Long.toUnsignedString(displayQty()));
        builder.append(", expire=").append(expire());
        builder.append(", clientShortCode=").append(clientShortCode());
        Qualifier clientQualifier = clientQualifier();
        if (clientQualifier == null) {
            builder.append(", clientQualifier=").append(clientQualifierRaw());
        }
        else {
            builder.append(", clientQualifier=").append(clientQualifier.name());
        }
        builder.append(", executingTraderShortCode=").append(executingTraderShortCode());
        Qualifier executingTraderQualifier = executingTraderQualifier();
        if (executingTraderQualifier == null) {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifierRaw());
        }
        else {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifier.name());
        }
        builder.append(", investmentDecisionMakerShortCode=").append(investmentDecisionMakerShortCode());
        Qualifier investmentDecisionMakerQualifier = investmentDecisionMakerQualifier();
        if (investmentDecisionMakerQualifier == null) {
            builder.append(", investmentDecisionMakerQualifier=").append(investmentDecisionMakerQualifierRaw());
        }
        else {
            builder.append(", investmentDecisionMakerQualifier=").append(investmentDecisionMakerQualifier.name());
        }
        builder.append(", clientOrderId=").append(clientOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
