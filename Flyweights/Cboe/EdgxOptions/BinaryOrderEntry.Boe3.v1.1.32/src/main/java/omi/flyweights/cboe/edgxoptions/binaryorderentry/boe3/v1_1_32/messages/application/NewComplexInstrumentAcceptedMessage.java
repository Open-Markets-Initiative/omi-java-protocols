package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.groups.ComplexLegEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.groups.ComplexLegList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.types.TextView;

/**
 * Represents the NewComplexInstrumentAcceptedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * The New Complex Instrument Accepted message is used to indicate acceptance of a complex strategy
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewComplexInstrumentAcceptedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Complex Instrument Accepted Message";

    /**
     * The least length of the message in bytes, with no Complex Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 43;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 30;

    /**
     * Where {@link #noOfSecurities()} starts, from the message's start.
     */
    public static final int NO_OF_SECURITIES_OFFSET = 38;

    /**
     * Where {@link #legCnt()} starts, from the message's start.
     */
    public static final int LEG_CNT_OFFSET = 42;

    /**
     * Where {@link #complexLeg()} starts, from the message's start.
     */
    public static final int COMPLEX_LEG_OFFSET = 43;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final ComplexLegList complexLegList = new ComplexLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewComplexInstrumentAcceptedMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Complex Leg entries as {@link #legCnt()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = COMPLEX_LEG_OFFSET + (long) legCnt() * ComplexLegEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Total number of messages "in-flight" from the port
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The exchange timestamp of the transaction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Entire Cboe format symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Entire Cboe format symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Indicates the number of securities created by the member in this trading session
     *
     * @return the value
     */
    public long noOfSecurities() {
        return Codec.getIntLE(buffer, offset + NO_OF_SECURITIES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of leg repeating groups in the message
     *
     * @return the value
     */
    public short legCnt() {
        return (short) (buffer.getByte(offset + LEG_CNT_OFFSET) & 0xFF);
    }

    /**
     * Complex Leg
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legCnt()} counts
     */
    public ComplexLegList complexLeg() {
        return complexLegList.wrap(buffer, offset + COMPLEX_LEG_OFFSET, (int) legCnt());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", symbol=").append(symbol());
        builder.append(", noOfSecurities=").append(noOfSecurities());
        builder.append(", legCnt=").append(legCnt());
        builder.append(", complexLeg=[");
        ComplexLegList entries = complexLeg();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
