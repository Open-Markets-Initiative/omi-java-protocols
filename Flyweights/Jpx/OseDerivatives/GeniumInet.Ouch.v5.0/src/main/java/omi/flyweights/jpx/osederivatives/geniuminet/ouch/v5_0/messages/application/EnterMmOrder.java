package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums.Side;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Message;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.TextView;

/**
 * Represents the EnterMmOrder message from the GeniumInet protocol.
 *
 * <p>
 * Client-generated enter market maker order request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EnterMmOrder extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Enter Mm Order";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 79;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 14;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 18;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 19;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 27;

    /**
     * Where {@link #clientAccount()} starts, from the message's start.
     */
    public static final int CLIENT_ACCOUNT_OFFSET = 31;

    /**
     * Where {@link #exchangeInfo()} starts, from the message's start.
     */
    public static final int EXCHANGE_INFO_OFFSET = 47;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    private final TextView clientAccountView = new TextView(16, (byte) ' ', false, true);

    private final TextView exchangeInfoView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EnterMmOrder() {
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
     * Client-generated unique order identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * Order book identifier. The Order Book ID can be obtained via ITCH.
     *
     * @return the value
     */
    public int orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET);
    }

    /**
     * Order side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Order side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order quantity.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Signed integer price.
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Pass-through client/account field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientAccount() {
        return clientAccountView.wrap(buffer, offset + CLIENT_ACCOUNT_OFFSET);
    }

    /**
     * The Exchange info field is formatted and validated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeInfo() {
        return exchangeInfoView.wrap(buffer, offset + EXCHANGE_INFO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderToken=").append(orderToken());
        builder.append(", orderBookId=").append(orderBookId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", price=").append(price());
        builder.append(", clientAccount=").append(clientAccount());
        builder.append(", exchangeInfo=").append(exchangeInfo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
