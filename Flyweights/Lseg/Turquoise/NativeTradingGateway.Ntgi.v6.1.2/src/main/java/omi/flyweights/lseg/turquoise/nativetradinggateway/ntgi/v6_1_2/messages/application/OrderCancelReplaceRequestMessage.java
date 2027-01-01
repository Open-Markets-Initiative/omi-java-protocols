package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.ExecInstruction;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.PassiveOnlyOrder;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.Side;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.TargetBook;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Codec;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.TextView;

/**
 * Represents the OrderCancelReplaceRequestMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Allows the Participant to cancel/replace a live order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelReplaceRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Replace Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 110;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #originalClientOrderId()} starts, from the message's start.
     */
    public static final int ORIGINAL_CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 40;

    /**
     * Where {@link #commonSymbol()} starts, from the message's start.
     */
    public static final int COMMON_SYMBOL_OFFSET = 52;

    /**
     * Where {@link #expireDateTime()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_TIME_OFFSET = 60;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 64;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 68;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 72;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 80;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 91;

    /**
     * Where {@link #targetBook()} starts, from the message's start.
     */
    public static final int TARGET_BOOK_OFFSET = 100;

    /**
     * Where {@link #execInstruction()} starts, from the message's start.
     */
    public static final int EXEC_INSTRUCTION_OFFSET = 101;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 102;

    /**
     * Where {@link #passiveOnlyOrder()} starts, from the message's start.
     */
    public static final int PASSIVE_ONLY_ORDER_OFFSET = 106;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView originalClientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView orderIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView commonSymbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelReplaceRequestMessage() {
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
     * Participant specified identifier of the rejected message if it is available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Participant Order ID of the order being amended.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalClientOrderId() {
        return originalClientOrderIdView.wrap(buffer, offset + ORIGINAL_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order assigned by the matching system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView commonSymbol() {
        return commonSymbolView.wrap(buffer, offset + COMMON_SYMBOL_OFFSET);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long commonSymbolRaw() {
        return Codec.getLongBE(buffer, offset + COMMON_SYMBOL_OFFSET);
    }

    /**
     * Time the order expires on, in Unix (Posix) time: seconds since midnight 1 January 1970 UTC, not counting leap seconds. Ignored if the TIF is not GTT.
     *
     * @return the value
     */
    public long expireDateTime() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total order quantity.
     *
     * @return the value
     */
    public int orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Maximum quantity that may be displayed.
     *
     * @return the value
     */
    public int displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * Limit Price. Required if OrderType is Limit. Else this field will be ignored.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public long limitPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_PRICE_OFFSET);
    }

    /**
     * Optional reference of the desk the order is submitted for.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * Indicates the target book for the order.
     *
     * @return the value, or null when the protocol declares none for {@link #targetBookRaw()}
     */
    public TargetBook targetBook() {
        return TargetBook.get(targetBookRaw());
    }

    /**
     * Indicates the target book for the order.
     *
     * @return the value as it was sent
     */
    public short targetBookRaw() {
        return (short) (buffer.getByte(offset + TARGET_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the order should participate only in Turquoise Dark Uncross events, or in continuous trading as well.
     *
     * @return the value, or null when the protocol declares none for {@link #execInstructionRaw()}
     */
    public ExecInstruction execInstruction() {
        return ExecInstruction.get(execInstructionRaw());
    }

    /**
     * Indicates if the order should participate only in Turquoise Dark Uncross events, or in continuous trading as well.
     *
     * @return the value as it was sent
     */
    public byte execInstructionRaw() {
        return buffer.getByte(offset + EXEC_INSTRUCTION_OFFSET);
    }

    /**
     * Minimum Fill size. Set to zero if there is no minimum fill size.
     *
     * @return the value
     */
    public int minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET);
    }

    /**
     * Whether an order will rest prior to execution, and for a BI whether it matches with CBIs.
     *
     * @return the value, or null when the protocol declares none for {@link #passiveOnlyOrderRaw()}
     */
    public PassiveOnlyOrder passiveOnlyOrder() {
        return PassiveOnlyOrder.get(passiveOnlyOrderRaw());
    }

    /**
     * Whether an order will rest prior to execution, and for a BI whether it matches with CBIs.
     *
     * @return the value as it was sent
     */
    public byte passiveOnlyOrderRaw() {
        return buffer.getByte(offset + PASSIVE_ONLY_ORDER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", originalClientOrderId=").append(originalClientOrderId());
        builder.append(", orderId=").append(orderId());
        builder.append(", commonSymbol=").append(commonSymbol());
        builder.append(", expireDateTime=").append(expireDateTime());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", limitPrice=").append(limitPrice());
        builder.append(", account=").append(account());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TargetBook targetBook = targetBook();
        if (targetBook == null) {
            builder.append(", targetBook=").append(targetBookRaw());
        }
        else {
            builder.append(", targetBook=").append(targetBook.name());
        }
        ExecInstruction execInstruction = execInstruction();
        if (execInstruction == null) {
            builder.append(", execInstruction=").append(execInstructionRaw());
        }
        else {
            builder.append(", execInstruction=").append(execInstruction.name());
        }
        builder.append(", minQty=").append(minQty());
        PassiveOnlyOrder passiveOnlyOrder = passiveOnlyOrder();
        if (passiveOnlyOrder == null) {
            builder.append(", passiveOnlyOrder=").append(passiveOnlyOrderRaw());
        }
        else {
            builder.append(", passiveOnlyOrder=").append(passiveOnlyOrder.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
