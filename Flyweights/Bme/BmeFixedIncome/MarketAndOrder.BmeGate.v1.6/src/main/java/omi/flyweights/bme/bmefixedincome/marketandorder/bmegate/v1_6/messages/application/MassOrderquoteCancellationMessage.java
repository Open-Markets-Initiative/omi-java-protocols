package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.CancellationType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.OrderOrQuoteCancel;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.Side;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.TextView;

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
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 0;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 4;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 9;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 13;

    /**
     * Where {@link #cancellationType()} starts, from the message's start.
     */
    public static final int CANCELLATION_TYPE_OFFSET = 14;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 15;

    /**
     * Where {@link #accountBolsa()} starts, from the message's start.
     */
    public static final int ACCOUNT_BOLSA_OFFSET = 27;

    /**
     * Where {@link #accountMember()} starts, from the message's start.
     */
    public static final int ACCOUNT_MEMBER_OFFSET = 43;

    /**
     * Where {@link #orderOrQuoteCancel()} starts, from the message's start.
     */
    public static final int ORDER_OR_QUOTE_CANCEL_OFFSET = 47;

    private final TextView accountView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView issuerView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView accountBolsaView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView accountMemberView = new TextView(4, (byte) '\u0000', false, true);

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
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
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
     * Cancellation mode
     *
     * @return the value, or null when the protocol declares none for {@link #cancellationTypeRaw()}
     */
    public CancellationType cancellationType() {
        return CancellationType.get(cancellationTypeRaw());
    }

    /**
     * Cancellation mode
     *
     * @return the value as it was sent
     */
    public char cancellationTypeRaw() {
        return (char) (buffer.getByte(offset + CANCELLATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Issuer
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Client code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountBolsa() {
        return accountBolsaView.wrap(buffer, offset + ACCOUNT_BOLSA_OFFSET);
    }

    /**
     * Account Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountMember() {
        return accountMemberView.wrap(buffer, offset + ACCOUNT_MEMBER_OFFSET);
    }

    /**
     * Account Member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long accountMemberRaw() {
        return (Codec.getIntBE(buffer, offset + ACCOUNT_MEMBER_OFFSET) & 0xFFFFFFFFL);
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
        builder.append(", securityCode=").append(securityCode());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        CancellationType cancellationType = cancellationType();
        if (cancellationType == null) {
            builder.append(", cancellationType=").append(cancellationTypeRaw());
        }
        else {
            builder.append(", cancellationType=").append(cancellationType.name());
        }
        builder.append(", issuer=").append(issuer());
        builder.append(", accountBolsa=").append(accountBolsa());
        builder.append(", accountMember=").append(accountMember());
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
