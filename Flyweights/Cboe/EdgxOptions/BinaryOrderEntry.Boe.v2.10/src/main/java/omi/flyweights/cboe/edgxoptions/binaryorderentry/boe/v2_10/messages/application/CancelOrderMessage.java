package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.MassCancelLockout;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the CancelOrderMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Request to cancel either a single order or mass cancellation of a group of orders.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Order Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 21;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #numberOfCancelOrderBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_CANCEL_ORDER_BITFIELDS_OFFSET = 20;

    /**
     * Where {@link #cancelOrderBitfield1()} starts, from the message's start.
     */
    public static final int CANCEL_ORDER_BITFIELD_1_OFFSET = 21;

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView riskRootView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView massCancelInstView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelOrderMessage() {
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
        if (hasCancelOrderBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelOrderBitfield2()) {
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
        if (hasMassCancelLockout()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancel()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRiskRoot()) {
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
        if (hasRoutingFirmId()) {
            length += 4;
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
     * Corresponds to OrigClOrdID (41) in Cboe FIX. ClOrdID of the order to cancel. For mass cancel requests, must be empty (all zeroes).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClOrdId() {
        return origClOrdIdView.wrap(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended to the message.
     *
     * @return the value
     */
    public short numberOfCancelOrderBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_CANCEL_ORDER_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #cancelOrderBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelOrderBitfield1() {
        return numberOfCancelOrderBitfields() >= 1L;
    }

    /**
     * BitSet CancelOrder byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelOrderBitfield1()} says it is not on the wire
     */
    public byte cancelOrderBitfield1() {
        if (!hasCancelOrderBitfield1()) {
            throw new IllegalStateException("Cancel Order Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + CANCEL_ORDER_BITFIELD_1_OFFSET);
    }

    /**
     * Cancel Order Bitfield 1 Clearing Firm
     *
     * @return bit 0 of {@link #cancelOrderBitfield1()}
     */
    public boolean cancelOrderBitfield1CancelOrderBitfield1ClearingFirm() {
        return (cancelOrderBitfield1() & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 1 Mass Cancel Lockout
     *
     * @return bit 1 of {@link #cancelOrderBitfield1()}
     */
    public boolean cancelOrderBitfield1CancelOrderBitfield1MassCancelLockout() {
        return ((cancelOrderBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 1 Mass Cancel
     *
     * @return bit 2 of {@link #cancelOrderBitfield1()}
     */
    public boolean cancelOrderBitfield1CancelOrderBitfield1MassCancel() {
        return ((cancelOrderBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 1 Risk Root
     *
     * @return bit 3 of {@link #cancelOrderBitfield1()}
     */
    public boolean cancelOrderBitfield1CancelOrderBitfield1RiskRoot() {
        return ((cancelOrderBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 1 Mass Cancel Id
     *
     * @return bit 4 of {@link #cancelOrderBitfield1()}
     */
    public boolean cancelOrderBitfield1CancelOrderBitfield1MassCancelId() {
        return ((cancelOrderBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 1 Routing Firm Id
     *
     * @return bit 5 of {@link #cancelOrderBitfield1()}
     */
    public boolean cancelOrderBitfield1CancelOrderBitfield1RoutingFirmId() {
        return ((cancelOrderBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 1 Reserved 64
     *
     * @return bit 6 of {@link #cancelOrderBitfield1()}
     */
    public boolean cancelOrderBitfield1CancelOrderBitfield1Reserved64() {
        return ((cancelOrderBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 1 Reserved 128
     *
     * @return bit 7 of {@link #cancelOrderBitfield1()}
     */
    public boolean cancelOrderBitfield1CancelOrderBitfield1Reserved128() {
        return ((cancelOrderBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #cancelOrderBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelOrderBitfield2() {
        return numberOfCancelOrderBitfields() >= 2L;
    }

    /**
     * BitSet CancelOrder byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelOrderBitfield2()} says it is not on the wire
     */
    public byte cancelOrderBitfield2() {
        if (!hasCancelOrderBitfield2()) {
            throw new IllegalStateException("Cancel Order Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelOrderBitfield2());
    }

    /**
     * Cancel Order Bitfield 2 Mass Cancel Inst
     *
     * @return bit 0 of {@link #cancelOrderBitfield2()}
     */
    public boolean cancelOrderBitfield2CancelOrderBitfield2MassCancelInst() {
        return (cancelOrderBitfield2() & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 2 Reserved 2
     *
     * @return bit 1 of {@link #cancelOrderBitfield2()}
     */
    public boolean cancelOrderBitfield2CancelOrderBitfield2Reserved2() {
        return ((cancelOrderBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 2 Reserved 4
     *
     * @return bit 2 of {@link #cancelOrderBitfield2()}
     */
    public boolean cancelOrderBitfield2CancelOrderBitfield2Reserved4() {
        return ((cancelOrderBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 2 Reserved 8
     *
     * @return bit 3 of {@link #cancelOrderBitfield2()}
     */
    public boolean cancelOrderBitfield2CancelOrderBitfield2Reserved8() {
        return ((cancelOrderBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 2 Reserved 16
     *
     * @return bit 4 of {@link #cancelOrderBitfield2()}
     */
    public boolean cancelOrderBitfield2CancelOrderBitfield2Reserved16() {
        return ((cancelOrderBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 2 Reserved 32
     *
     * @return bit 5 of {@link #cancelOrderBitfield2()}
     */
    public boolean cancelOrderBitfield2CancelOrderBitfield2Reserved32() {
        return ((cancelOrderBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 2 Reserved 64
     *
     * @return bit 6 of {@link #cancelOrderBitfield2()}
     */
    public boolean cancelOrderBitfield2CancelOrderBitfield2Reserved64() {
        return ((cancelOrderBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Order Bitfield 2 Reserved 128
     *
     * @return bit 7 of {@link #cancelOrderBitfield2()}
     */
    public boolean cancelOrderBitfield2CancelOrderBitfield2Reserved128() {
        return ((cancelOrderBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelOrderBitfield2() {
        return 21 + (hasCancelOrderBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfCancelOrderBitfields() >= 1L) && (hasCancelOrderBitfield1() && cancelOrderBitfield1CancelOrderBitfield1ClearingFirm());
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
        return 21 + (hasCancelOrderBitfield1() ? 1 : 0) + (hasCancelOrderBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #massCancelLockout()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelLockout() {
        return (numberOfCancelOrderBitfields() >= 1L) && (hasCancelOrderBitfield1() && cancelOrderBitfield1CancelOrderBitfield1MassCancelLockout());
    }

    /**
     * Mass Cancel Lockout
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelLockoutRaw()}
     * @throws IllegalStateException when {@link #hasMassCancelLockout()} says it is not on the wire
     */
    public MassCancelLockout massCancelLockout() {
        return MassCancelLockout.get(massCancelLockoutRaw());
    }

    /**
     * Mass Cancel Lockout
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMassCancelLockout()} says it is not on the wire
     */
    public char massCancelLockoutRaw() {
        if (!hasMassCancelLockout()) {
            throw new IllegalStateException("Mass Cancel Lockout is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfMassCancelLockout()) & 0xFF);
    }

    private int offsetOfMassCancelLockout() {
        return 21 + (hasCancelOrderBitfield1() ? 1 : 0) + (hasCancelOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #massCancel()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancel() {
        return (numberOfCancelOrderBitfields() >= 1L) && (hasCancelOrderBitfield1() && cancelOrderBitfield1CancelOrderBitfield1MassCancel());
    }

    /**
     * Mass Cancel
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasMassCancel()} says it is not on the wire
     */
    public char massCancel() {
        if (!hasMassCancel()) {
            throw new IllegalStateException("Mass Cancel is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfMassCancel()) & 0xFF);
    }

    private int offsetOfMassCancel() {
        return 21 + (hasCancelOrderBitfield1() ? 1 : 0) + (hasCancelOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasMassCancelLockout() ? 1 : 0);
    }

    /**
     * Gets whether {@link #riskRoot()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRiskRoot() {
        return (numberOfCancelOrderBitfields() >= 1L) && (hasCancelOrderBitfield1() && cancelOrderBitfield1CancelOrderBitfield1RiskRoot());
    }

    /**
     * Risk Root
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRiskRoot()} says it is not on the wire
     */
    public TextView riskRoot() {
        if (!hasRiskRoot()) {
            throw new IllegalStateException("Risk Root is not on the wire");
        }
        return riskRootView.wrap(buffer, offset + offsetOfRiskRoot());
    }

    /**
     * Risk Root
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRiskRoot()} says it is not on the wire
     */
    public long riskRootRaw() {
        if (!hasRiskRoot()) {
            throw new IllegalStateException("Risk Root is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfRiskRoot());
    }

    private int offsetOfRiskRoot() {
        return 21 + (hasCancelOrderBitfield1() ? 1 : 0) + (hasCancelOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasMassCancelLockout() ? 1 : 0) + (hasMassCancel() ? 1 : 0);
    }

    /**
     * Gets whether {@link #massCancelId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelId() {
        return (numberOfCancelOrderBitfields() >= 1L) && (hasCancelOrderBitfield1() && cancelOrderBitfield1CancelOrderBitfield1MassCancelId());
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
        return 21 + (hasCancelOrderBitfield1() ? 1 : 0) + (hasCancelOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasMassCancelLockout() ? 1 : 0) + (hasMassCancel() ? 1 : 0) + (hasRiskRoot() ? 6 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfCancelOrderBitfields() >= 1L) && (hasCancelOrderBitfield1() && cancelOrderBitfield1CancelOrderBitfield1RoutingFirmId());
    }

    /**
     * Routing Firm Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutingFirmId()} says it is not on the wire
     */
    public TextView routingFirmId() {
        if (!hasRoutingFirmId()) {
            throw new IllegalStateException("Routing Firm Id is not on the wire");
        }
        return routingFirmIdView.wrap(buffer, offset + offsetOfRoutingFirmId());
    }

    /**
     * Routing Firm Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutingFirmId()} says it is not on the wire
     */
    public long routingFirmIdRaw() {
        if (!hasRoutingFirmId()) {
            throw new IllegalStateException("Routing Firm Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfRoutingFirmId()) & 0xFFFFFFFFL);
    }

    private int offsetOfRoutingFirmId() {
        return 21 + (hasCancelOrderBitfield1() ? 1 : 0) + (hasCancelOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasMassCancelLockout() ? 1 : 0) + (hasMassCancel() ? 1 : 0) + (hasRiskRoot() ? 6 : 0) + (hasMassCancelId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #massCancelInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelInst() {
        return (numberOfCancelOrderBitfields() >= 2L) && (hasCancelOrderBitfield2() && cancelOrderBitfield2CancelOrderBitfield2MassCancelInst());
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
        return 21 + (hasCancelOrderBitfield1() ? 1 : 0) + (hasCancelOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasMassCancelLockout() ? 1 : 0) + (hasMassCancel() ? 1 : 0) + (hasRiskRoot() ? 6 : 0) + (hasMassCancelId() ? 20 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origClOrdId=").append(origClOrdId());
        builder.append(", numberOfCancelOrderBitfields=").append(numberOfCancelOrderBitfields());
        if (hasCancelOrderBitfield1()) {
            builder.append(", cancelOrderBitfield1=").append(cancelOrderBitfield1());
        }
        if (hasCancelOrderBitfield2()) {
            builder.append(", cancelOrderBitfield2=").append(cancelOrderBitfield2());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        if (hasMassCancelLockout()) {
            MassCancelLockout massCancelLockout = massCancelLockout();
            if (massCancelLockout == null) {
                builder.append(", massCancelLockout=").append(massCancelLockoutRaw());
            }
            else {
                builder.append(", massCancelLockout=").append(massCancelLockout.name());
            }
        }
        if (hasMassCancel()) {
            builder.append(", massCancel=").append(massCancel());
        }
        if (hasRiskRoot()) {
            builder.append(", riskRoot=").append(riskRoot());
        }
        if (hasMassCancelId()) {
            builder.append(", massCancelId=").append(massCancelId());
        }
        if (hasRoutingFirmId()) {
            builder.append(", routingFirmId=").append(routingFirmId());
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
