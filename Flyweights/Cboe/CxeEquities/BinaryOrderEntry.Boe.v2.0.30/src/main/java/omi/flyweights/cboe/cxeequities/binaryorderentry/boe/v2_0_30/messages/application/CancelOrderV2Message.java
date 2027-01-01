package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_30.messages.application;

import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_30.types.Codec;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_30.types.Flyweight;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_30.types.Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_30.types.TextView;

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
     * Where {@link #cancelOrderV2Bitfield()} starts, from the message's start.
     */
    public static final int CANCEL_ORDER_V2_BITFIELD_OFFSET = 21;

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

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
        if (hasCancelOrderV2Bitfield()) {
            length += 1;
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
     * Corresponds to OrigClOrdID (41) in Bats FIX. ClOrdID of the order to cancel.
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
     * Gets whether {@link #cancelOrderV2Bitfield()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelOrderV2Bitfield() {
        return numberOfCancelOrderV2Bitfields() >= 1L;
    }

    /**
     * BitSet CancelOrderV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelOrderV2Bitfield()} says it is not on the wire
     */
    public byte cancelOrderV2Bitfield() {
        if (!hasCancelOrderV2Bitfield()) {
            throw new IllegalStateException("Cancel Order V 2 Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + CANCEL_ORDER_V2_BITFIELD_OFFSET);
    }

    /**
     * Cancel Order V 2 Bitfield 1 Clearing Firm
     *
     * @return bit 0 of {@link #cancelOrderV2Bitfield()}
     */
    public boolean cancelOrderV2BitfieldCancelOrderV2Bitfield1ClearingFirm() {
        return (cancelOrderV2Bitfield() & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Mass Cancel Lockout
     *
     * @return bit 1 of {@link #cancelOrderV2Bitfield()}
     */
    public boolean cancelOrderV2BitfieldCancelOrderV2Bitfield1MassCancelLockout() {
        return ((cancelOrderV2Bitfield() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Mass Cancel
     *
     * @return bit 2 of {@link #cancelOrderV2Bitfield()}
     */
    public boolean cancelOrderV2BitfieldCancelOrderV2Bitfield1MassCancel() {
        return ((cancelOrderV2Bitfield() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Osi Root
     *
     * @return bit 3 of {@link #cancelOrderV2Bitfield()}
     */
    public boolean cancelOrderV2BitfieldCancelOrderV2Bitfield1OsiRoot() {
        return ((cancelOrderV2Bitfield() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Mass Cancel Id
     *
     * @return bit 4 of {@link #cancelOrderV2Bitfield()}
     */
    public boolean cancelOrderV2BitfieldCancelOrderV2Bitfield1MassCancelId() {
        return ((cancelOrderV2Bitfield() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Routing Firm Id
     *
     * @return bit 5 of {@link #cancelOrderV2Bitfield()}
     */
    public boolean cancelOrderV2BitfieldCancelOrderV2Bitfield1RoutingFirmId() {
        return ((cancelOrderV2Bitfield() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Reserved 64
     *
     * @return bit 6 of {@link #cancelOrderV2Bitfield()}
     */
    public boolean cancelOrderV2BitfieldCancelOrderV2Bitfield1Reserved64() {
        return ((cancelOrderV2Bitfield() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Order V 2 Bitfield 1 Reserved 128
     *
     * @return bit 7 of {@link #cancelOrderV2Bitfield()}
     */
    public boolean cancelOrderV2BitfieldCancelOrderV2Bitfield1Reserved128() {
        return ((cancelOrderV2Bitfield() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfCancelOrderV2Bitfields() >= 1L) && (hasCancelOrderV2Bitfield() && cancelOrderV2BitfieldCancelOrderV2Bitfield1ClearingFirm());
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
        return 21 + (hasCancelOrderV2Bitfield() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origClOrdId=").append(origClOrdId());
        builder.append(", numberOfCancelOrderV2Bitfields=").append(numberOfCancelOrderV2Bitfields());
        if (hasCancelOrderV2Bitfield()) {
            builder.append(", cancelOrderV2Bitfield=").append(cancelOrderV2Bitfield());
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
