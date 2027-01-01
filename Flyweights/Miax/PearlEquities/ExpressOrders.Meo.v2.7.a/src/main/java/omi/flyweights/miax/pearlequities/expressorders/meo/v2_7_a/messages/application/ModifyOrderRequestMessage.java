package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.messages.application;

import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.enums.TimeInForce;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.types.Codec;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.types.Flyweight;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.types.Message;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.types.TextView;

/**
 * Represents the ModifyOrderRequestMessage message from the ExpressOrders protocol.
 *
 * <p>
 * Firms can use this format to send a request to modify a resting order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 109;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 8;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #originalClientOrderId()} starts, from the message's start.
     */
    public static final int ORIGINAL_CLIENT_ORDER_ID_OFFSET = 32;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 52;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 56;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 64;

    /**
     * Where {@link #modifyOrderInstructions()} starts, from the message's start.
     */
    public static final int MODIFY_ORDER_INSTRUCTIONS_OFFSET = 68;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 69;

    /**
     * Where {@link #maxFloorQty()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_QTY_OFFSET = 73;

    /**
     * Where {@link #locateAccount()} starts, from the message's start.
     */
    public static final int LOCATE_ACCOUNT_OFFSET = 77;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 81;

    /**
     * Where {@link #orderExpiryTime()} starts, from the message's start.
     */
    public static final int ORDER_EXPIRY_TIME_OFFSET = 82;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView originalClientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locateAccountView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderRequestMessage() {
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
     * Four character NSCC MPID of the Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Four character NSCC MPID of the Firm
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
     * Firm specified unique order Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Target Client Order ID that is being modified
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalClientOrderId() {
        return originalClientOrderIdView.wrap(buffer, offset + ORIGINAL_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Symbol ID mapped to a given symbol
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of shares to buy/sell
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Modify Order Instructions
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte modifyOrderInstructions() {
        return buffer.getByte(offset + MODIFY_ORDER_INSTRUCTIONS_OFFSET);
    }

    /**
     * Short Sale Indicator
     *
     * @return bits 0 through 1 of {@link #modifyOrderInstructions()}
     */
    public int modifyOrderInstructionsShortSaleIndicator() {
        return (int) (modifyOrderInstructions() & 0x3L);
    }

    /**
     * Locate Required
     *
     * @return bit 2 of {@link #modifyOrderInstructions()}
     */
    public boolean modifyOrderInstructionsLocateRequired() {
        return ((modifyOrderInstructions() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 3 through 7 of {@link #modifyOrderInstructions()}
     */
    public int modifyOrderInstructionsUnused() {
        return (int) ((modifyOrderInstructions() >>> 3) & 0x1FL);
    }

    /**
     * Minimum fill quantity
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares of the order to display
     *
     * @return the value
     */
    public long maxFloorQty() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional information provided by Firm for Sell
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView locateAccount() {
        return locateAccountView.wrap(buffer, offset + LOCATE_ACCOUNT_OFFSET);
    }

    /**
     * Optional information provided by Firm for Sell
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locateAccountRaw() {
        return (Codec.getIntBE(buffer, offset + LOCATE_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Time in Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in Force
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Expiration time of order with a TIF of GTT
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderExpiryTime() {
        return Codec.getLongLE(buffer, offset + ORDER_EXPIRY_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mpid=").append(mpid());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", originalClientOrderId=").append(originalClientOrderId());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", size=").append(size());
        builder.append(", modifyOrderInstructions=").append(modifyOrderInstructions());
        builder.append(", minQty=").append(minQty());
        builder.append(", maxFloorQty=").append(maxFloorQty());
        builder.append(", locateAccount=").append(locateAccount());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", orderExpiryTime=").append(Long.toUnsignedString(orderExpiryTime()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
