package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.messages.application;

import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.groups.ComplexInstrumentLegsEntry;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.groups.ComplexInstrumentLegsList;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Message;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.TextView;

/**
 * Represents the AddComplexInstrumentMessage message from the Otto protocol.
 *
 * <p>
 * This is a variable length message where length is controlled by the number of legs in the instrument. Results in Add Complex Instrument Response and Complex Instrument Directory messages, or a Reject.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddComplexInstrumentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Complex Instrument Message";

    /**
     * The least length of the message in bytes, with no Complex Instrument Legs entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 36;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 0;

    /**
     * Where {@link #clRequestId()} starts, from the message's start.
     */
    public static final int CL_REQUEST_ID_OFFSET = 4;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 20;

    /**
     * Where {@link #productName()} starts, from the message's start.
     */
    public static final int PRODUCT_NAME_OFFSET = 22;

    /**
     * Where {@link #numLegs()} starts, from the message's start.
     */
    public static final int NUM_LEGS_OFFSET = 35;

    /**
     * Where {@link #complexInstrumentLegs()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_LEGS_OFFSET = 36;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clRequestIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView productNameView = new TextView(13, (byte) ' ', false, true);

    private final ComplexInstrumentLegsList complexInstrumentLegsList = new ComplexInstrumentLegsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddComplexInstrumentMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Complex Instrument Legs entries as {@link #numLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = COMPLEX_INSTRUMENT_LEGS_OFFSET + (long) numLegs() * ComplexInstrumentLegsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client identifier of the request. It is echoed back with either Mass Cancel Response or Reject
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clRequestId() {
        return clRequestIdView.wrap(buffer, offset + CL_REQUEST_ID_OFFSET);
    }

    /**
     * Product (Underlying) ID, as specified by Option Directory notifications. Must be populated if Scope=P and UnderlyingSymbol not populated.
     *
     * @return the value
     */
    public int productId() {
        return Codec.getShortBE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Product (Underlying) name; must be provided if ProductID = 0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productName() {
        return productNameView.wrap(buffer, offset + PRODUCT_NAME_OFFSET);
    }

    /**
     * Number of legs (2-10)
     *
     * @return the value
     */
    public short numLegs() {
        return (short) (buffer.getByte(offset + NUM_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Leg Definitions (2-10) of Add Complex Instrument
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numLegs()} counts
     */
    public ComplexInstrumentLegsList complexInstrumentLegs() {
        return complexInstrumentLegsList.wrap(buffer, offset + COMPLEX_INSTRUMENT_LEGS_OFFSET, (int) numLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("firmId=").append(firmId());
        builder.append(", clRequestId=").append(clRequestId());
        builder.append(", productId=").append(productId());
        builder.append(", productName=").append(productName());
        builder.append(", numLegs=").append(numLegs());
        builder.append(", complexInstrumentLegs=[");
        ComplexInstrumentLegsList entries = complexInstrumentLegs();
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
