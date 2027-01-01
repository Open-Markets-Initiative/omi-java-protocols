package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.messages.application;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Codec;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.TextView;

/**
 * Represents the CancelOrderV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Cancel Order V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelOrderV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Order V 2 Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 21;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #numberOfCancelOrderV2Bitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_CANCEL_ORDER_V2_BITFIELDS_OFFSET = 20;

    /**
     * Where {@link #cancelOrderV2Bitfield1()} starts, from the message's start.
     */
    public static final int CANCEL_ORDER_V2_BITFIELD_1_OFFSET = 21;

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView productCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView massCancelInstView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelOrderV2Message() {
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
        if (hasCancelOrderV2Bitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelOrderV2Bitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingFirm()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasProductCode()) {
            length += 6;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelId()) {
            length += 20;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelInst()) {
            length += 16;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Corresponds to OrigClOrdID (41) in Cboe FIX. ClOrdID of the order to cancel.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClOrdId() {
        return origClOrdIdView.wrap(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfCancelOrderV2Bitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_CANCEL_ORDER_V2_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #cancelOrderV2Bitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelOrderV2Bitfield1() {
        return numberOfCancelOrderV2Bitfields() >= 1L;
    }

    /**
     * BitSet CancelOrderV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelOrderV2Bitfield1()} says it is not on the wire
     */
    public byte cancelOrderV2Bitfield1() {
        if (!hasCancelOrderV2Bitfield1()) {
            throw new IllegalStateException("Cancel Order V 2 Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + CANCEL_ORDER_V2_BITFIELD_1_OFFSET);
    }

    /**
     * Cancel Order V 2 Bitfield 1 Clearing Firm
     *
     * @return bit 0 of {@link #cancelOrderV2Bitfield1()}
     */
    public boolean cancelOrderV2Bitfield1CancelOrderV2Bitfield1ClearingFirm() {
        return (cancelOrderV2Bitfield1() & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Mass Cancel Lockout
     *
     * @return bit 1 of {@link #cancelOrderV2Bitfield1()}
     */
    public boolean cancelOrderV2Bitfield1CancelOrderV2Bitfield1MassCancelLockout() {
        return ((cancelOrderV2Bitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Mass Cancel
     *
     * @return bit 2 of {@link #cancelOrderV2Bitfield1()}
     */
    public boolean cancelOrderV2Bitfield1CancelOrderV2Bitfield1MassCancel() {
        return ((cancelOrderV2Bitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Product Code
     *
     * @return bit 3 of {@link #cancelOrderV2Bitfield1()}
     */
    public boolean cancelOrderV2Bitfield1CancelOrderV2Bitfield1ProductCode() {
        return ((cancelOrderV2Bitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Mass Cancel Id
     *
     * @return bit 4 of {@link #cancelOrderV2Bitfield1()}
     */
    public boolean cancelOrderV2Bitfield1CancelOrderV2Bitfield1MassCancelId() {
        return ((cancelOrderV2Bitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Routing Firm Id
     *
     * @return bit 5 of {@link #cancelOrderV2Bitfield1()}
     */
    public boolean cancelOrderV2Bitfield1CancelOrderV2Bitfield1RoutingFirmId() {
        return ((cancelOrderV2Bitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Manual Order Indicator
     *
     * @return bit 6 of {@link #cancelOrderV2Bitfield1()}
     */
    public boolean cancelOrderV2Bitfield1CancelOrderV2Bitfield1ManualOrderIndicator() {
        return ((cancelOrderV2Bitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Operator Id
     *
     * @return bit 7 of {@link #cancelOrderV2Bitfield1()}
     */
    public boolean cancelOrderV2Bitfield1CancelOrderV2Bitfield1OperatorId() {
        return ((cancelOrderV2Bitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #cancelOrderV2Bitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelOrderV2Bitfield2() {
        return numberOfCancelOrderV2Bitfields() >= 2L;
    }

    /**
     * BitSet CancelOrderV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelOrderV2Bitfield2()} says it is not on the wire
     */
    public byte cancelOrderV2Bitfield2() {
        if (!hasCancelOrderV2Bitfield2()) {
            throw new IllegalStateException("Cancel Order V 2 Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelOrderV2Bitfield2());
    }

    /**
     * Cancel Order V 2 Bitfield 2 Mass Cancel Inst
     *
     * @return bit 0 of {@link #cancelOrderV2Bitfield2()}
     */
    public boolean cancelOrderV2Bitfield2CancelOrderV2Bitfield2MassCancelInst() {
        return (cancelOrderV2Bitfield2() & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 2 Reserved 2
     *
     * @return bit 1 of {@link #cancelOrderV2Bitfield2()}
     */
    public boolean cancelOrderV2Bitfield2CancelOrderV2Bitfield2Reserved2() {
        return ((cancelOrderV2Bitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 2 Reserved 4
     *
     * @return bit 2 of {@link #cancelOrderV2Bitfield2()}
     */
    public boolean cancelOrderV2Bitfield2CancelOrderV2Bitfield2Reserved4() {
        return ((cancelOrderV2Bitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 2 Reserved 8
     *
     * @return bit 3 of {@link #cancelOrderV2Bitfield2()}
     */
    public boolean cancelOrderV2Bitfield2CancelOrderV2Bitfield2Reserved8() {
        return ((cancelOrderV2Bitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 2 Reserved 16
     *
     * @return bit 4 of {@link #cancelOrderV2Bitfield2()}
     */
    public boolean cancelOrderV2Bitfield2CancelOrderV2Bitfield2Reserved16() {
        return ((cancelOrderV2Bitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 2 Reserved 32
     *
     * @return bit 5 of {@link #cancelOrderV2Bitfield2()}
     */
    public boolean cancelOrderV2Bitfield2CancelOrderV2Bitfield2Reserved32() {
        return ((cancelOrderV2Bitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 2 Reserved 64
     *
     * @return bit 6 of {@link #cancelOrderV2Bitfield2()}
     */
    public boolean cancelOrderV2Bitfield2CancelOrderV2Bitfield2Reserved64() {
        return ((cancelOrderV2Bitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 2 Reserved 128
     *
     * @return bit 7 of {@link #cancelOrderV2Bitfield2()}
     */
    public boolean cancelOrderV2Bitfield2CancelOrderV2Bitfield2Reserved128() {
        return ((cancelOrderV2Bitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelOrderV2Bitfield2() {
        return 21 + (hasCancelOrderV2Bitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfCancelOrderV2Bitfields() >= 1L) && (hasCancelOrderV2Bitfield1() && cancelOrderV2Bitfield1CancelOrderV2Bitfield1ClearingFirm());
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
        return 21 + (hasCancelOrderV2Bitfield1() ? 1 : 0) + (hasCancelOrderV2Bitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #productCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasProductCode() {
        return (numberOfCancelOrderV2Bitfields() >= 1L) && (hasCancelOrderV2Bitfield1() && cancelOrderV2Bitfield1CancelOrderV2Bitfield1ProductCode());
    }

    /**
     * Product Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasProductCode()} says it is not on the wire
     */
    public TextView productCode() {
        if (!hasProductCode()) {
            throw new IllegalStateException("Product Code is not on the wire");
        }
        return productCodeView.wrap(buffer, offset + offsetOfProductCode());
    }

    /**
     * Product Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasProductCode()} says it is not on the wire
     */
    public long productCodeRaw() {
        if (!hasProductCode()) {
            throw new IllegalStateException("Product Code is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfProductCode());
    }

    private int offsetOfProductCode() {
        return 21 + (hasCancelOrderV2Bitfield1() ? 1 : 0) + (hasCancelOrderV2Bitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #massCancelId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelId() {
        return (numberOfCancelOrderV2Bitfields() >= 1L) && (hasCancelOrderV2Bitfield1() && cancelOrderV2Bitfield1CancelOrderV2Bitfield1MassCancelId());
    }

    /**
     * Mass Cancel Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelId()} says it is not on the wire
     */
    public TextView massCancelId() {
        if (!hasMassCancelId()) {
            throw new IllegalStateException("Mass Cancel Id is not on the wire");
        }
        return massCancelIdView.wrap(buffer, offset + offsetOfMassCancelId());
    }

    private int offsetOfMassCancelId() {
        return 21 + (hasCancelOrderV2Bitfield1() ? 1 : 0) + (hasCancelOrderV2Bitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasProductCode() ? 6 : 0);
    }

    /**
     * Gets whether {@link #massCancelInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelInst() {
        return (numberOfCancelOrderV2Bitfields() >= 2L) && (hasCancelOrderV2Bitfield2() && cancelOrderV2Bitfield2CancelOrderV2Bitfield2MassCancelInst());
    }

    /**
     * Mass Cancel Inst
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMassCancelInst()} says it is not on the wire
     */
    public TextView massCancelInst() {
        if (!hasMassCancelInst()) {
            throw new IllegalStateException("Mass Cancel Inst is not on the wire");
        }
        return massCancelInstView.wrap(buffer, offset + offsetOfMassCancelInst());
    }

    private int offsetOfMassCancelInst() {
        return 21 + (hasCancelOrderV2Bitfield1() ? 1 : 0) + (hasCancelOrderV2Bitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasProductCode() ? 6 : 0) + (hasMassCancelId() ? 20 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origClOrdId=").append(origClOrdId());
        builder.append(", numberOfCancelOrderV2Bitfields=").append(numberOfCancelOrderV2Bitfields());
        if (hasCancelOrderV2Bitfield1()) {
            builder.append(", cancelOrderV2Bitfield1=").append(cancelOrderV2Bitfield1());
        }
        if (hasCancelOrderV2Bitfield2()) {
            builder.append(", cancelOrderV2Bitfield2=").append(cancelOrderV2Bitfield2());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        if (hasProductCode()) {
            builder.append(", productCode=").append(productCode());
        }
        if (hasMassCancelId()) {
            builder.append(", massCancelId=").append(massCancelId());
        }
        if (hasMassCancelInst()) {
            builder.append(", massCancelInst=").append(massCancelInst());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
