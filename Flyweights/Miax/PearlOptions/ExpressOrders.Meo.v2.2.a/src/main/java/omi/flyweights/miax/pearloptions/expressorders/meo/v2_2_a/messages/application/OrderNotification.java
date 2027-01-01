package omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.messages.application;

import omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.enums.CoveredUncovered;
import omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.enums.OpenClose;
import omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.enums.OrderInstruction;
import omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.enums.Origin;
import omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.enums.Side;
import omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.enums.TimeInForceTif;
import omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.types.Codec;
import omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.types.Flyweight;
import omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.types.Message;
import omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.types.TextView;

/**
 * Represents the OrderNotification message from the ExpressOrders protocol.
 *
 * <p>
 * This is the message format that will be used to notify firms about orders sent by firms. Note that this is sent for new orders only (including replaces) and it is meant to provide a copy of the order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Notification";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #notificationTime()} starts, from the message's start.
     */
    public static final int NOTIFICATION_TIME_OFFSET = 0;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 12;

    /**
     * Where {@link #bulkOrderIndex()} starts, from the message's start.
     */
    public static final int BULK_ORDER_INDEX_OFFSET = 16;

    /**
     * Where {@link #targetClientOrderId()} starts, from the message's start.
     */
    public static final int TARGET_CLIENT_ORDER_ID_OFFSET = 17;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 21;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 25;

    /**
     * Where {@link #timeInForceTif()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_TIF_OFFSET = 29;

    /**
     * Where {@link #orderInstruction()} starts, from the message's start.
     */
    public static final int ORDER_INSTRUCTION_OFFSET = 30;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 31;

    /**
     * Where {@link #mvp()} starts, from the message's start.
     */
    public static final int MVP_OFFSET = 32;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 37;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 41;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 42;

    /**
     * Where {@link #coveredUncovered()} starts, from the message's start.
     */
    public static final int COVERED_UNCOVERED_OFFSET = 43;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 44;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 49;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 53;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView clearingAccountView = new TextView(5, (byte) ' ', false, true);

    private final TextView accountView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderNotification() {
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
     * Time at which this was generated by Pearl system
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long notificationTime() {
        return Codec.getLongLE(buffer, offset + NOTIFICATION_TIME_OFFSET);
    }

    /**
     * Client order ID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getIntLE(buffer, offset + CLIENT_ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bulk Liquidity Index assigned by Pearl to each Order in bulk Liquidity (order position in the bulk liquidity)
     *
     * @return the value
     */
    public short bulkOrderIndex() {
        return (short) (buffer.getByte(offset + BULK_ORDER_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Target Client Order of the order that was replaced
     *
     * @return the value
     */
    public long targetClientOrderId() {
        return Codec.getIntLE(buffer, offset + TARGET_CLIENT_ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Pearl assigned ID of the Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Pearl assigned ID of the Member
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
     * Pearl Product ID mapped to a given option. It is assigned per trading session and is valid for that session
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time in force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceTifRaw()}
     */
    public TimeInForceTif timeInForceTif() {
        return TimeInForceTif.get(timeInForceTifRaw());
    }

    /**
     * Time in force
     *
     * @return the value as it was sent
     */
    public char timeInForceTifRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_TIF_OFFSET) & 0xFF);
    }

    /**
     * Order instruction
     *
     * @return the value, or null when the protocol declares none for {@link #orderInstructionRaw()}
     */
    public OrderInstruction orderInstruction() {
        return OrderInstruction.get(orderInstructionRaw());
    }

    /**
     * Order instruction
     *
     * @return the value as it was sent
     */
    public char orderInstructionRaw() {
        return (char) (buffer.getByte(offset + ORDER_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Specifies the order origin type
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * Specifies the order origin type
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Number or price levels up to which the order will trade from the initial market price at time of arrival. Negative value indicates MEO to use Exchange default value
     *
     * @return the value
     */
    public byte mvp() {
        return buffer.getByte(offset + MVP_OFFSET);
    }

    /**
     * Price that was sent in the Order. 0 for market orders
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The side of Product ID to reset
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The side of Product ID to reset
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Open or close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Open or close
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Covered or uncovered
     *
     * @return the value, or null when the protocol declares none for {@link #coveredUncoveredRaw()}
     */
    public CoveredUncovered coveredUncovered() {
        return CoveredUncovered.get(coveredUncoveredRaw());
    }

    /**
     * Covered or uncovered
     *
     * @return the value as it was sent
     */
    public char coveredUncoveredRaw() {
        return (char) (buffer.getByte(offset + COVERED_UNCOVERED_OFFSET) & 0xFF);
    }

    /**
     * OCC Sub account (Multi-account) for non-MM orders or MM MPID for EEMs sending MM orders (in which case MPID field above becomes Executing MPID)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * OCC Sub account (Multi-account) for non-MM orders or MM MPID for EEMs sending MM orders (in which case MPID field above becomes Executing MPID)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return Codec.getUnsigned5BE(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * CMTA sent in the order
     *
     * @return the value
     */
    public long cmta() {
        return Codec.getIntLE(buffer, offset + CMTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer ID defined by the firms
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("notificationTime=").append(Long.toUnsignedString(notificationTime()));
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", clientMessageId=").append(clientMessageId());
        builder.append(", bulkOrderIndex=").append(bulkOrderIndex());
        builder.append(", targetClientOrderId=").append(targetClientOrderId());
        builder.append(", mpid=").append(mpid());
        builder.append(", productId=").append(productId());
        TimeInForceTif timeInForceTif = timeInForceTif();
        if (timeInForceTif == null) {
            builder.append(", timeInForceTif=").append(timeInForceTifRaw());
        }
        else {
            builder.append(", timeInForceTif=").append(timeInForceTif.name());
        }
        OrderInstruction orderInstruction = orderInstruction();
        if (orderInstruction == null) {
            builder.append(", orderInstruction=").append(orderInstructionRaw());
        }
        else {
            builder.append(", orderInstruction=").append(orderInstruction.name());
        }
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", mvp=").append(mvp());
        builder.append(", price=").append(price());
        builder.append(", size=").append(size());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        CoveredUncovered coveredUncovered = coveredUncovered();
        if (coveredUncovered == null) {
            builder.append(", coveredUncovered=").append(coveredUncoveredRaw());
        }
        else {
            builder.append(", coveredUncovered=").append(coveredUncovered.name());
        }
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", cmta=").append(cmta());
        builder.append(", account=").append(account());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
