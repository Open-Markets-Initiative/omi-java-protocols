package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.types.TextView;

/**
 * Represents the NewComplexInstrumentRejectedOption message from the BinaryOrderEntry protocol.
 *
 * <p>
 * The New Complex Instrument Rejected indicates that a requested complex strategy has been rejected
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewComplexInstrumentRejectedOption extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Complex Instrument Rejected Option";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 93;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 28;

    /**
     * Where {@link #complexInstrumentRejectReason()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_REJECT_REASON_OFFSET = 32;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 33;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewComplexInstrumentRejectedOption() {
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
     * The time the event occurred in the CFE Matching Engine (not the time the message was sent)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Unique Id chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Complex Instrument reject reason
     *
     * @return the character
     */
    public char complexInstrumentRejectReason() {
        return (char) (buffer.getByte(offset + COMPLEX_INSTRUMENT_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Human readable text with more information
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", complexInstrumentRejectReason=").append(complexInstrumentRejectReason());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
