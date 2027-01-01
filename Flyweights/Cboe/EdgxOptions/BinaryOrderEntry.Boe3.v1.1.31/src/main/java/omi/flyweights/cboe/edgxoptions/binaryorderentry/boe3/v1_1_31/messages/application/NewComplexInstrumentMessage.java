package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.groups.ComplexLegEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.groups.ComplexLegList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.TextView;

/**
 * Represents the NewComplexInstrumentMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A New Complex Instrument message is used to request that the system create a complex strategy.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewComplexInstrumentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Complex Instrument Message";

    /**
     * The least length of the message in bytes, with no Complex Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 27;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 20;

    /**
     * Where {@link #scratchPad()} starts, from the message's start.
     */
    public static final int SCRATCH_PAD_OFFSET = 24;

    /**
     * Where {@link #legCnt()} starts, from the message's start.
     */
    public static final int LEG_CNT_OFFSET = 26;

    /**
     * Where {@link #complexLeg()} starts, from the message's start.
     */
    public static final int COMPLEX_LEG_OFFSET = 27;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final ComplexLegList complexLegList = new ComplexLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewComplexInstrumentMessage() {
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
     * Field ignored by Cboe (any value is accepted)
     *
     * @return the value
     */
    public int scratchPad() {
        return Codec.getShortLE(buffer, offset + SCRATCH_PAD_OFFSET) & 0xFFFF;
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
        builder.append("clOrdId=").append(clOrdId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", scratchPad=").append(scratchPad());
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
