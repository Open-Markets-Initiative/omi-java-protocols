package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.messages.application;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.QuoteRejectReason;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Codec;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.TextView;

/**
 * Represents the QuoteUpdateRejectedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Quote Update Rejected Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteUpdateRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Update Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 8;

    /**
     * Where {@link #quoteRejectReason()} starts, from the message's start.
     */
    public static final int QUOTE_REJECT_REASON_OFFSET = 24;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteUpdateRejectedMessage() {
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
     * Reason for rejection of an entire Quote Up- date message by the matching engine. If an error is indicated, then no quotes were entered or updated. QuoteCnt will be 0. &lt;space&gt; = Success See Quote Reason Codes (§ 7.2, p. 197) for a list of possible quote reject codes. Additional reasons may be added in the future without warning.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteRejectReasonRaw()}
     */
    public QuoteRejectReason quoteRejectReason() {
        return QuoteRejectReason.get(quoteRejectReasonRaw());
    }

    /**
     * Reason for rejection of an entire Quote Up- date message by the matching engine. If an error is indicated, then no quotes were entered or updated. QuoteCnt will be 0. &lt;space&gt; = Success See Quote Reason Codes (§ 7.2, p. 197) for a list of possible quote reject codes. Additional reasons may be added in the future without warning.
     *
     * @return the value as it was sent
     */
    public char quoteRejectReasonRaw() {
        return (char) (buffer.getByte(offset + QUOTE_REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", quoteUpdateId=").append(quoteUpdateId());
        QuoteRejectReason quoteRejectReason = quoteRejectReason();
        if (quoteRejectReason == null) {
            builder.append(", quoteRejectReason=").append(quoteRejectReasonRaw());
        }
        else {
            builder.append(", quoteRejectReason=").append(quoteRejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
