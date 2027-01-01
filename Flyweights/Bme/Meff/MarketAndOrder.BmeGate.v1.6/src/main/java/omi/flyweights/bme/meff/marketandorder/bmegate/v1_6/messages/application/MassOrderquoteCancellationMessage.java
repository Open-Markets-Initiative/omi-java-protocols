package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.OrderOrQuoteCancel;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.ProductType;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.Side;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the MassOrderquoteCancellationMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the client to request the cancellation of multiple orders and or quotes, based on the specified selection criteria
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassOrderquoteCancellationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Orderquote Cancellation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 0;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 4;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 9;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 11;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 15;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #orderOrQuoteCancel()} starts, from the message's start.
     */
    public static final int ORDER_OR_QUOTE_CANCEL_OFFSET = 17;

    private final TextView accountView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassOrderquoteCancellationMessage() {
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
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long accountRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Underlying code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Underlying code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Derivative type
     *
     * @return the value, or null when the protocol declares none for {@link #productTypeRaw()}
     */
    public ProductType productType() {
        return ProductType.get(productTypeRaw());
    }

    /**
     * Derivative type
     *
     * @return the value as it was sent
     */
    public char productTypeRaw() {
        return (char) (buffer.getByte(offset + PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Cancellation of orders and/or quotes indicator
     *
     * @return the value, or null when the protocol declares none for {@link #orderOrQuoteCancelRaw()}
     */
    public OrderOrQuoteCancel orderOrQuoteCancel() {
        return OrderOrQuoteCancel.get(orderOrQuoteCancelRaw());
    }

    /**
     * Cancellation of orders and/or quotes indicator
     *
     * @return the value as it was sent
     */
    public char orderOrQuoteCancelRaw() {
        return (char) (buffer.getByte(offset + ORDER_OR_QUOTE_CANCEL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestId=").append(requestId());
        builder.append(", account=").append(account());
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", securityCode=").append(securityCode());
        ProductType productType = productType();
        if (productType == null) {
            builder.append(", productType=").append(productTypeRaw());
        }
        else {
            builder.append(", productType=").append(productType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrderOrQuoteCancel orderOrQuoteCancel = orderOrQuoteCancel();
        if (orderOrQuoteCancel == null) {
            builder.append(", orderOrQuoteCancel=").append(orderOrQuoteCancelRaw());
        }
        else {
            builder.append(", orderOrQuoteCancel=").append(orderOrQuoteCancel.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
