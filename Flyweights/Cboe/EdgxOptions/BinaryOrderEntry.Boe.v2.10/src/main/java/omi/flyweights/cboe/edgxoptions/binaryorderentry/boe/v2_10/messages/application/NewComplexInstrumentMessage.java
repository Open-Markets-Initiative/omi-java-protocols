package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.TextView;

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
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 21;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #numberOfNewComplexInstrumentBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_NEW_COMPLEX_INSTRUMENT_BITFIELDS_OFFSET = 20;

    /**
     * Where {@link #newComplexInstrumentBitfield()} starts, from the message's start.
     */
    public static final int NEW_COMPLEX_INSTRUMENT_BITFIELD_OFFSET = 21;

    /**
     * The decimal places of {@link #legStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_STRIKE_PRICE_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView legCfiCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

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
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewComplexInstrumentBitfield()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLegCfiCode()) {
            length += 6;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLegMaturityDate()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLegStrikePrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingFirm()) {
            length += 4;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended to the message.
     *
     * @return the value
     */
    public short numberOfNewComplexInstrumentBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_NEW_COMPLEX_INSTRUMENT_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #newComplexInstrumentBitfield()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewComplexInstrumentBitfield() {
        return numberOfNewComplexInstrumentBitfields() >= 1L;
    }

    /**
     * BitSet NewComplexInstrument byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewComplexInstrumentBitfield()} says it is not on the wire
     */
    public byte newComplexInstrumentBitfield() {
        if (!hasNewComplexInstrumentBitfield()) {
            throw new IllegalStateException("New Complex Instrument Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + NEW_COMPLEX_INSTRUMENT_BITFIELD_OFFSET);
    }

    /**
     * New Complex Instrument Bitfield 1 Leg Cfi Code
     *
     * @return bit 0 of {@link #newComplexInstrumentBitfield()}
     */
    public boolean newComplexInstrumentBitfieldNewComplexInstrumentBitfield1LegCfiCode() {
        return (newComplexInstrumentBitfield() & 1L) != 0L;
    }

    /**
     * New Complex Instrument Bitfield 1 Leg Maturity Date
     *
     * @return bit 1 of {@link #newComplexInstrumentBitfield()}
     */
    public boolean newComplexInstrumentBitfieldNewComplexInstrumentBitfield1LegMaturityDate() {
        return ((newComplexInstrumentBitfield() >>> 1) & 1L) != 0L;
    }

    /**
     * New Complex Instrument Bitfield 1 Leg Strike Price
     *
     * @return bit 2 of {@link #newComplexInstrumentBitfield()}
     */
    public boolean newComplexInstrumentBitfieldNewComplexInstrumentBitfield1LegStrikePrice() {
        return ((newComplexInstrumentBitfield() >>> 2) & 1L) != 0L;
    }

    /**
     * New Complex Instrument Bitfield 1 Clearing Firm
     *
     * @return bit 3 of {@link #newComplexInstrumentBitfield()}
     */
    public boolean newComplexInstrumentBitfieldNewComplexInstrumentBitfield1ClearingFirm() {
        return ((newComplexInstrumentBitfield() >>> 3) & 1L) != 0L;
    }

    /**
     * New Complex Instrument Bitfield 1 Reserved 16
     *
     * @return bit 4 of {@link #newComplexInstrumentBitfield()}
     */
    public boolean newComplexInstrumentBitfieldNewComplexInstrumentBitfield1Reserved16() {
        return ((newComplexInstrumentBitfield() >>> 4) & 1L) != 0L;
    }

    /**
     * New Complex Instrument Bitfield 1 Reserved 32
     *
     * @return bit 5 of {@link #newComplexInstrumentBitfield()}
     */
    public boolean newComplexInstrumentBitfieldNewComplexInstrumentBitfield1Reserved32() {
        return ((newComplexInstrumentBitfield() >>> 5) & 1L) != 0L;
    }

    /**
     * New Complex Instrument Bitfield 1 Reserved 64
     *
     * @return bit 6 of {@link #newComplexInstrumentBitfield()}
     */
    public boolean newComplexInstrumentBitfieldNewComplexInstrumentBitfield1Reserved64() {
        return ((newComplexInstrumentBitfield() >>> 6) & 1L) != 0L;
    }

    /**
     * New Complex Instrument Bitfield 1 Reserved 128
     *
     * @return bit 7 of {@link #newComplexInstrumentBitfield()}
     */
    public boolean newComplexInstrumentBitfieldNewComplexInstrumentBitfield1Reserved128() {
        return ((newComplexInstrumentBitfield() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #legCfiCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLegCfiCode() {
        return (numberOfNewComplexInstrumentBitfields() >= 1L) && (hasNewComplexInstrumentBitfield() && newComplexInstrumentBitfieldNewComplexInstrumentBitfield1LegCfiCode());
    }

    /**
     * Leg Cfi Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLegCfiCode()} says it is not on the wire
     */
    public TextView legCfiCode() {
        if (!hasLegCfiCode()) {
            throw new IllegalStateException("Leg Cfi Code is not on the wire");
        }
        return legCfiCodeView.wrap(buffer, offset + offsetOfLegCfiCode());
    }

    /**
     * Leg Cfi Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLegCfiCode()} says it is not on the wire
     */
    public long legCfiCodeRaw() {
        if (!hasLegCfiCode()) {
            throw new IllegalStateException("Leg Cfi Code is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfLegCfiCode());
    }

    private int offsetOfLegCfiCode() {
        return 21 + (hasNewComplexInstrumentBitfield() ? 1 : 0);
    }

    /**
     * Gets whether {@link #legMaturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLegMaturityDate() {
        return (numberOfNewComplexInstrumentBitfields() >= 1L) && (hasNewComplexInstrumentBitfield() && newComplexInstrumentBitfieldNewComplexInstrumentBitfield1LegMaturityDate());
    }

    /**
     * Leg Maturity Date
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLegMaturityDate()} says it is not on the wire
     */
    public long legMaturityDate() {
        if (!hasLegMaturityDate()) {
            throw new IllegalStateException("Leg Maturity Date is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLegMaturityDate()) & 0xFFFFFFFFL;
    }

    private int offsetOfLegMaturityDate() {
        return 21 + (hasNewComplexInstrumentBitfield() ? 1 : 0) + (hasLegCfiCode() ? 6 : 0);
    }

    /**
     * Gets whether {@link #legStrikePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLegStrikePrice() {
        return (numberOfNewComplexInstrumentBitfields() >= 1L) && (hasNewComplexInstrumentBitfield() && newComplexInstrumentBitfieldNewComplexInstrumentBitfield1LegStrikePrice());
    }

    /**
     * Leg Strike Price
     *
     * @return the raw integer, the value times ten to the power of LEG_STRIKE_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasLegStrikePrice()} says it is not on the wire
     */
    public long legStrikePrice() {
        if (!hasLegStrikePrice()) {
            throw new IllegalStateException("Leg Strike Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLegStrikePrice());
    }

    private int offsetOfLegStrikePrice() {
        return 21 + (hasNewComplexInstrumentBitfield() ? 1 : 0) + (hasLegCfiCode() ? 6 : 0) + (hasLegMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfNewComplexInstrumentBitfields() >= 1L) && (hasNewComplexInstrumentBitfield() && newComplexInstrumentBitfieldNewComplexInstrumentBitfield1ClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public TextView clearingFirm() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return clearingFirmView.wrap(buffer, offset + offsetOfClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public long clearingFirmRaw() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingFirm()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingFirm() {
        return 21 + (hasNewComplexInstrumentBitfield() ? 1 : 0) + (hasLegCfiCode() ? 6 : 0) + (hasLegMaturityDate() ? 4 : 0) + (hasLegStrikePrice() ? 8 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(clOrdId());
        builder.append(", numberOfNewComplexInstrumentBitfields=").append(numberOfNewComplexInstrumentBitfields());
        if (hasNewComplexInstrumentBitfield()) {
            builder.append(", newComplexInstrumentBitfield=").append(newComplexInstrumentBitfield());
        }
        if (hasLegCfiCode()) {
            builder.append(", legCfiCode=").append(legCfiCode());
        }
        if (hasLegMaturityDate()) {
            builder.append(", legMaturityDate=").append(legMaturityDate());
        }
        if (hasLegStrikePrice()) {
            builder.append(", legStrikePrice=").append(legStrikePrice());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
