package omi.flyweights.memx.memxequities.memo.sbe.v1_12.messages.application;

import omi.flyweights.memx.memxequities.memo.sbe.v1_12.enums.OrdType;
import omi.flyweights.memx.memxequities.memo.sbe.v1_12.enums.Side;
import omi.flyweights.memx.memxequities.memo.sbe.v1_12.types.Codec;
import omi.flyweights.memx.memxequities.memo.sbe.v1_12.types.Flyweight;
import omi.flyweights.memx.memxequities.memo.sbe.v1_12.types.Message;
import omi.flyweights.memx.memxequities.memo.sbe.v1_12.types.TextView;

/**
 * Represents the OrderCancelReplaceRequestMessage message from the Memo protocol.
 *
 * <p>
 * OrderCancelReplaceRequestMessage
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
    public static final int BYTE_LENGTH = 71;

    /**
     * Where {@link #origclordid()} starts, from the message's start.
     */
    public static final int ORIGCLORDID_OFFSET = 0;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 16;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 32;

    /**
     * Where {@link #symbolSfx()} starts, from the message's start.
     */
    public static final int SYMBOL_SFX_OFFSET = 38;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 44;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 45;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 49;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 50;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 58;

    /**
     * Where {@link #locateReqd()} starts, from the message's start.
     */
    public static final int LOCATE_REQD_OFFSET = 62;

    /**
     * Where {@link #linkIdOptional()} starts, from the message's start.
     */
    public static final int LINK_ID_OPTIONAL_OFFSET = 63;

    /**
     * Where {@link #locateBrokerOptional()} starts, from the message's start.
     */
    public static final int LOCATE_BROKER_OPTIONAL_OFFSET = 67;

    private final TextView origclordidView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clordidView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView symbolSfxView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView linkIdOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView locateBrokerOptionalView = new TextView(4, (byte) '\u0000', false, true);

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
     * ClOrdID (11) of the previous order (NOT the initial order of the day) .
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origclordid() {
        return origclordidView.wrap(buffer, offset + ORIGCLORDID_OFFSET);
    }

    /**
     * ClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * CMS symbol tradable instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * CMS symbol tradable instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * CMS symbol suffix. Additional information about the security (e.g. preferred, warrants, etc.).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolSfx() {
        return symbolSfxView.wrap(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * CMS symbol suffix. Additional information about the security (e.g. preferred, warrants, etc.).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolSfxRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * Side of order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of order.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Quantity ordered. This represents the number of shares. Number of shares may not exceed 1MM. The notional value of an order may not exceed $30MM.
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntBE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Type of the order.
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price per unit of quantity (e.g. per share).
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity of the order to be displayed.
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntBE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Required on Short Sell and Short Sell Exempt orders only. Only acceptable value is 'N' which indicates the member has secured the required locate.
     *
     * @return the character
     */
    public char locateReqd() {
        return (char) (buffer.getByte(offset + LOCATE_REQD_OFFSET) & 0xFF);
    }

    /**
     * LnkId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView linkIdOptional() {
        return linkIdOptionalView.wrap(buffer, offset + LINK_ID_OPTIONAL_OFFSET);
    }

    /**
     * LnkId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long linkIdOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + LINK_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * For a short sell order, the broker (MPID) that the member shall borrow shares from. Customer ports can be configured to require this field to be set on short sale orders, otherwise it is optional.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView locateBrokerOptional() {
        return locateBrokerOptionalView.wrap(buffer, offset + LOCATE_BROKER_OPTIONAL_OFFSET);
    }

    /**
     * For a short sell order, the broker (MPID) that the member shall borrow shares from. Customer ports can be configured to require this field to be set on short sale orders, otherwise it is optional.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locateBrokerOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + LOCATE_BROKER_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origclordid=").append(origclordid());
        builder.append(", clordid=").append(clordid());
        builder.append(", symbol=").append(symbol());
        builder.append(", symbolSfx=").append(symbolSfx());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQty=").append(orderQty());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", locateReqd=").append(locateReqd());
        builder.append(", linkIdOptional=").append(linkIdOptional());
        builder.append(", locateBrokerOptional=").append(locateBrokerOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
