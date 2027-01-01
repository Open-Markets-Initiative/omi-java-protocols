package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.groups.OptionLegEntry;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.groups.OptionLegList;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.TextView;

/**
 * Represents the NewComplexInstrumentAcceptedOption message from the BinaryOrderEntry protocol.
 *
 * <p>
 * The New Complex Instrument Acceptedmessage indicates acceptance of a complex strategy
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewComplexInstrumentAcceptedOption extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Complex Instrument Accepted Option";

    /**
     * The least length of the message in bytes, with no Option Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 41;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 28;

    /**
     * Where {@link #noOfComplexInstruments()} starts, from the message's start.
     */
    public static final int NO_OF_COMPLEX_INSTRUMENTS_OFFSET = 36;

    /**
     * Where {@link #legCnt()} starts, from the message's start.
     */
    public static final int LEG_CNT_OFFSET = 40;

    /**
     * Where {@link #optionLeg()} starts, from the message's start.
     */
    public static final int OPTION_LEG_OFFSET = 41;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final OptionLegList optionLegList = new OptionLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewComplexInstrumentAcceptedOption() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Option Leg entries as {@link #legCnt()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = OPTION_LEG_OFFSET + (long) legCnt() * OptionLegEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Simple Instruments can be specified by providing the mapped symbol format in the Symbol field or by providing the product name (e
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Simple Instruments can be specified by providing the mapped symbol format in the Symbol field or by providing the product name (e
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
     * Number of complex instruments
     *
     * @return the value
     */
    public long noOfComplexInstruments() {
        return Codec.getIntLE(buffer, offset + NO_OF_COMPLEX_INSTRUMENTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For complex orders, the number of legs of the complex instrument specified in the Symbol field
     *
     * @return the value
     */
    public short legCnt() {
        return (short) (buffer.getByte(offset + LEG_CNT_OFFSET) & 0xFF);
    }

    /**
     * Option Leg
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legCnt()} counts
     */
    public OptionLegList optionLeg() {
        return optionLegList.wrap(buffer, offset + OPTION_LEG_OFFSET, (int) legCnt());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", symbol=").append(symbol());
        builder.append(", noOfComplexInstruments=").append(noOfComplexInstruments());
        builder.append(", legCnt=").append(legCnt());
        builder.append(", optionLeg=[");
        OptionLegList entries = optionLeg();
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
