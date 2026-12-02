package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application;

import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.LeiOrderOrigin;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.LeiRoutingArrangementIndicator;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.TimeInForce;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.UmirAccountType;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Codec;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Flyweight;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Message;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.TextView;

/**
 * Represents the OrderModifiedCaEquitiesV message from the OrderEntry protocol.
 *
 * <p>
 * Order Modified message sent in response to a Modify Order indicating successful modification
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifiedCaEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modified Ca Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 242;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 28;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 30;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 38;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 54;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 55;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 59;

    /**
     * Where {@link #leiOrderOrigin()} starts, from the message's start.
     */
    public static final int LEI_ORDER_ORIGIN_OFFSET = 63;

    /**
     * Where {@link #leiRoutingArrangementIndicator()} starts, from the message's start.
     */
    public static final int LEI_ROUTING_ARRANGEMENT_INDICATOR_OFFSET = 64;

    /**
     * Where {@link #umirAccountType()} starts, from the message's start.
     */
    public static final int UMIR_ACCOUNT_TYPE_OFFSET = 65;

    /**
     * Where {@link #leiCustomerAccount()} starts, from the message's start.
     */
    public static final int LEI_CUSTOMER_ACCOUNT_OFFSET = 66;

    /**
     * Where {@link #leiAlgorithmId()} starts, from the message's start.
     */
    public static final int LEI_ALGORITHM_ID_OFFSET = 86;

    /**
     * Where {@link #customerLei()} starts, from the message's start.
     */
    public static final int CUSTOMER_LEI_OFFSET = 106;

    /**
     * Where {@link #brokerLei()} starts, from the message's start.
     */
    public static final int BROKER_LEI_OFFSET = 158;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 178;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 182;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 202;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 206;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 214;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * Where {@link #trueMinQty()} starts, from the message's start.
     */
    public static final int TRUE_MIN_QTY_OFFSET = 222;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 226;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 234;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView leiCustomerAccountView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView leiAlgorithmIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView customerLeiView = new TextView(52, (byte) '\u0000', false, true);

    private final TextView brokerLeiView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifiedCaEquitiesV() {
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
     * Time of the transaction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Client order identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Identifies the broker
     *
     * @return the value
     */
    public int brokerId() {
        return Codec.getShortLE(buffer, offset + BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * OrderID supplied by Cboe Canada on the order acknowledgement
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Reflected back on Execution Reports associated with this order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Time in force for the order
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in force for the order
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Portion of OrderQty to display, used for iceberg orders
     *
     * @return the value
     */
    public long maxFloor() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Specifies the date on which a GTD order will expire
     *
     * @return the value
     */
    public long expireDate() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identify the type of customer sending the order
     *
     * @return the value, or null when the protocol declares none for {@link #leiOrderOriginRaw()}
     */
    public LeiOrderOrigin leiOrderOrigin() {
        return LeiOrderOrigin.get(leiOrderOriginRaw());
    }

    /**
     * Identify the type of customer sending the order
     *
     * @return the value as it was sent
     */
    public short leiOrderOriginRaw() {
        return (short) (buffer.getByte(offset + LEI_ORDER_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Routing arrangement is in place
     *
     * @return the value, or null when the protocol declares none for {@link #leiRoutingArrangementIndicatorRaw()}
     */
    public LeiRoutingArrangementIndicator leiRoutingArrangementIndicator() {
        return LeiRoutingArrangementIndicator.get(leiRoutingArrangementIndicatorRaw());
    }

    /**
     * Routing arrangement is in place
     *
     * @return the value as it was sent
     */
    public char leiRoutingArrangementIndicatorRaw() {
        return (char) (buffer.getByte(offset + LEI_ROUTING_ARRANGEMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The capacity for the order
     *
     * @return the value, or null when the protocol declares none for {@link #umirAccountTypeRaw()}
     */
    public UmirAccountType umirAccountType() {
        return UmirAccountType.get(umirAccountTypeRaw());
    }

    /**
     * The capacity for the order
     *
     * @return the value as it was sent
     */
    public char umirAccountTypeRaw() {
        return (char) (buffer.getByte(offset + UMIR_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Account number for clients not eligible to obtain an LEI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leiCustomerAccount() {
        return leiCustomerAccountView.wrap(buffer, offset + LEI_CUSTOMER_ACCOUNT_OFFSET);
    }

    /**
     * Unique identifier for the end-client orders automatically generated on a predetermined basis
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leiAlgorithmId() {
        return leiAlgorithmIdView.wrap(buffer, offset + LEI_ALGORITHM_ID_OFFSET);
    }

    /**
     * LEI for clients eligible to obtain an LEI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView customerLei() {
        return customerLeiView.wrap(buffer, offset + CUSTOMER_LEI_OFFSET);
    }

    /**
     * Non-PO IIROC Dealer Member (Correspondent Broker)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerLei() {
        return brokerLeiView.wrap(buffer, offset + BROKER_LEI_OFFSET);
    }

    /**
     * Number of shares for order
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ClOrdID of the order being cancelled or replaced
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClOrdId() {
        return origClOrdIdView.wrap(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Quantity of shares still open for further execution
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The trigger price for Stop and Stop Limit orders
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * All fills must be at least of size TrueMinQty
     *
     * @return the value
     */
    public long trueMinQty() {
        return Codec.getIntLE(buffer, offset + TRUE_MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Populated on a Self-Trade Prevention triggered cancel/restatement
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
    }

    /**
     * Specifies the UTC Date/Time timestamp that the order expires
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", account=").append(account());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", maxFloor=").append(maxFloor());
        builder.append(", expireDate=").append(expireDate());
        LeiOrderOrigin leiOrderOrigin = leiOrderOrigin();
        if (leiOrderOrigin == null) {
            builder.append(", leiOrderOrigin=").append(leiOrderOriginRaw());
        }
        else {
            builder.append(", leiOrderOrigin=").append(leiOrderOrigin.name());
        }
        LeiRoutingArrangementIndicator leiRoutingArrangementIndicator = leiRoutingArrangementIndicator();
        if (leiRoutingArrangementIndicator == null) {
            builder.append(", leiRoutingArrangementIndicator=").append(leiRoutingArrangementIndicatorRaw());
        }
        else {
            builder.append(", leiRoutingArrangementIndicator=").append(leiRoutingArrangementIndicator.name());
        }
        UmirAccountType umirAccountType = umirAccountType();
        if (umirAccountType == null) {
            builder.append(", umirAccountType=").append(umirAccountTypeRaw());
        }
        else {
            builder.append(", umirAccountType=").append(umirAccountType.name());
        }
        builder.append(", leiCustomerAccount=").append(leiCustomerAccount());
        builder.append(", leiAlgorithmId=").append(leiAlgorithmId());
        builder.append(", customerLei=").append(customerLei());
        builder.append(", brokerLei=").append(brokerLei());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", origClOrdId=").append(origClOrdId());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", price=").append(price());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", trueMinQty=").append(trueMinQty());
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", expireTime=").append(expireTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
