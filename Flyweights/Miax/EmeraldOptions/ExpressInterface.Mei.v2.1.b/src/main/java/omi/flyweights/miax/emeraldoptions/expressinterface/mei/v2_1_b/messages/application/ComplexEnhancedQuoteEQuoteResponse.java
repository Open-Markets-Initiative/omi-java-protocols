package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.messages.application;

import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums.EQuoteRequestStatus;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Codec;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Message;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.TextView;

/**
 * Represents the ComplexEnhancedQuoteEQuoteResponse message from the ExpressInterface protocol.
 *
 * <p>
 * This message indicates if the complex eQuote was accepted or rejected. Note that this message does not report executions. For executions, please refer to the Execution notification. For the handling of any unexecuted portion that was canceled, please refer to the Cancel notification.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexEnhancedQuoteEQuoteResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Enhanced Quote E Quote Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #eQuoteId()} starts, from the message's start.
     */
    public static final int E_QUOTE_ID_OFFSET = 8;

    /**
     * Where {@link #eQuoteRequestStatus()} starts, from the message's start.
     */
    public static final int E_QUOTE_REQUEST_STATUS_OFFSET = 16;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexEnhancedQuoteEQuoteResponse() {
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
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Emerald assigned ID of the Market Maker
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
     * Emerald assigned ID for eQuote if accepted; Zero if eQuote was rejected. Replaced eQuote will have the same eQuote ID as original.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eQuoteId() {
        return Codec.getLongLE(buffer, offset + E_QUOTE_ID_OFFSET);
    }

    /**
     * eQuote Request Status
     *
     * @return the value, or null when the protocol declares none for {@link #eQuoteRequestStatusRaw()}
     */
    public EQuoteRequestStatus eQuoteRequestStatus() {
        return EQuoteRequestStatus.get(eQuoteRequestStatusRaw());
    }

    /**
     * eQuote Request Status
     *
     * @return the value as it was sent
     */
    public char eQuoteRequestStatusRaw() {
        return (char) (buffer.getByte(offset + E_QUOTE_REQUEST_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        builder.append(", eQuoteId=").append(Long.toUnsignedString(eQuoteId()));
        EQuoteRequestStatus eQuoteRequestStatus = eQuoteRequestStatus();
        if (eQuoteRequestStatus == null) {
            builder.append(", eQuoteRequestStatus=").append(eQuoteRequestStatusRaw());
        }
        else {
            builder.append(", eQuoteRequestStatus=").append(eQuoteRequestStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
