package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.TextView;

/**
 * Represents the OrderExecutedMessage message from the TotalView protocol.
 *
 * <p>
 * This message is sent whenever an order on the book is executed in whole or in part. The execution price is always the limit price of the order already on the book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #executedShares()} starts, from the message's start.
     */
    public static final int EXECUTED_SHARES_OFFSET = 9;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 18;

    /**
     * Where {@link #contraBrokerCode()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_CODE_OFFSET = 27;

    private final TextView contraBrokerCodeView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedMessage() {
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
     * The unique reference number assigned to this new order. Increasing, but not necessarily sequential.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderReferenceNumber() {
        return Codec.getDigits(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET, 9);
    }

    /**
     * The number of shares executed.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executedShares() {
        return Codec.getDigits(buffer, offset + EXECUTED_SHARES_OFFSET, 9);
    }

    /**
     * Indicates the NASDAQ generated session-unique Match Number of this execution. The match number is also referenced in the Trade Break Message.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long matchNumber() {
        return Codec.getDigits(buffer, offset + MATCH_NUMBER_OFFSET, 9);
    }

    /**
     * The four-letter symbol of the firm that executed this order if the executing order was not entered directly on NASDAQ. Blank filled if an NASDAQ subscriber entered the executing order directly on NASDAQ.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraBrokerCode() {
        return contraBrokerCodeView.wrap(buffer, offset + CONTRA_BROKER_CODE_OFFSET);
    }

    /**
     * The four-letter symbol of the firm that executed this order if the executing order was not entered directly on NASDAQ. Blank filled if an NASDAQ subscriber entered the executing order directly on NASDAQ.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraBrokerCodeRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_BROKER_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderReferenceNumber=");
        Codec.appendText(builder, buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET, 9);
        builder.append(", executedShares=");
        Codec.appendText(builder, buffer, offset + EXECUTED_SHARES_OFFSET, 9);
        builder.append(", matchNumber=");
        Codec.appendText(builder, buffer, offset + MATCH_NUMBER_OFFSET, 9);
        builder.append(", contraBrokerCode=").append(contraBrokerCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
