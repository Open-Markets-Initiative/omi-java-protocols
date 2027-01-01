package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.messages.application;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.CancelReason;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.CancelSubreason;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.Side;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Codec;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.TextView;

/**
 * Represents the QuoteCancelledMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Quote Cancelled Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteCancelledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Cancelled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 24;

    /**
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 32;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 38;

    /**
     * Where {@link #cancelReason()} starts, from the message's start.
     */
    public static final int CANCEL_REASON_OFFSET = 39;

    /**
     * Where {@link #cancelSubreason()} starts, from the message's start.
     */
    public static final int CANCEL_SUBREASON_OFFSET = 40;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView symbolShortView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteCancelledMessage() {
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
     * The time the event occurred in the Cboe match- ing engine (not the time the message was sent). Nanosecond precision.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33–126 are allowed, except for comma, semicolon, and pipe, the ’at’ symbol and double quotes. Responses, both to the Quote Update and any Quote Executions, Quote Cancellations, and Quote Modification messages will include this identifier. Note: Cboe only enforces uniqueness of QuoteUpdateID values among those not yet acknowledged by the matching en- gine. However, we strongly recommend that you keep your QuoteUpdateID values day- unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * Corresponds to OrderID (37) in Cboe FIX. Order identifier supplied by Cboe. This identi- fier corresponds to the identifiers used in Cboe market data products.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Populate with Symbol for resets at the Product- Code level. Leave empty for resets at the Trading Firm level
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Populate with Symbol for resets at the Product- Code level. Leave empty for resets at the Trading Firm level
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Reason for the order cancellation. See Reason Codes (§ 7.1, p. 196) for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #cancelReasonRaw()}
     */
    public CancelReason cancelReason() {
        return CancelReason.get(cancelReasonRaw());
    }

    /**
     * Reason for the order cancellation. See Reason Codes (§ 7.1, p. 196) for a list of possible reasons.
     *
     * @return the value as it was sent
     */
    public char cancelReasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_REASON_OFFSET) & 0xFF);
    }

    /**
     * Additional detail for a quote cancellation. See Subreason Codes (§ 7.3, p. 198) for a list of possible subreasons.
     *
     * @return the value, or null when the protocol declares none for {@link #cancelSubreasonRaw()}
     */
    public CancelSubreason cancelSubreason() {
        return CancelSubreason.get(cancelSubreasonRaw());
    }

    /**
     * Additional detail for a quote cancellation. See Subreason Codes (§ 7.3, p. 198) for a list of possible subreasons.
     *
     * @return the value as it was sent
     */
    public char cancelSubreasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_SUBREASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", quoteUpdateId=").append(quoteUpdateId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", symbolShort=").append(symbolShort());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        CancelReason cancelReason = cancelReason();
        if (cancelReason == null) {
            builder.append(", cancelReason=").append(cancelReasonRaw());
        }
        else {
            builder.append(", cancelReason=").append(cancelReason.name());
        }
        CancelSubreason cancelSubreason = cancelSubreason();
        if (cancelSubreason == null) {
            builder.append(", cancelSubreason=").append(cancelSubreasonRaw());
        }
        else {
            builder.append(", cancelSubreason=").append(cancelSubreason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
