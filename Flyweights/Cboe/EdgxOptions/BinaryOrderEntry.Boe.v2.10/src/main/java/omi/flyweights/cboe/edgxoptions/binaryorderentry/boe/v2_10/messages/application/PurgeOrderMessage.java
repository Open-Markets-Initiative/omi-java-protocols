package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.MassCancelLockout;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the PurgeOrderMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Request to cancel a group of orders across all the firm’s sessions.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PurgeOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Purge Order Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 2;

    /**
     * Where {@link #massCancel()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_OFFSET = 0;

    /**
     * Where {@link #numberOfPurgeOrderBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_PURGE_ORDER_BITFIELDS_OFFSET = 1;

    /**
     * Where {@link #purgeOrderBitfield1()} starts, from the message's start.
     */
    public static final int PURGE_ORDER_BITFIELD_1_OFFSET = 2;

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView massCancelInstView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView riskRootView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PurgeOrderMessage() {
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
        if (hasPurgeOrderBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeOrderBitfield2()) {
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
        if (hasMassCancelInst()) {
            length += 16;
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
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Mass Cancel
     *
     * @return the character
     */
    public char massCancel() {
        return (char) (buffer.getByte(offset + MASS_CANCEL_OFFSET) & 0xFF);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended to the message.
     *
     * @return the value
     */
    public short numberOfPurgeOrderBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_PURGE_ORDER_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #purgeOrderBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeOrderBitfield1() {
        return numberOfPurgeOrderBitfields() >= 1L;
    }

    /**
     * BitSet PurgeOrder byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeOrderBitfield1()} says it is not on the wire
     */
    public byte purgeOrderBitfield1() {
        if (!hasPurgeOrderBitfield1()) {
            throw new IllegalStateException("Purge Order Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + PURGE_ORDER_BITFIELD_1_OFFSET);
    }

    /**
     * Purge Order Bitfield 1 Clearing Firm
     *
     * @return bit 0 of {@link #purgeOrderBitfield1()}
     */
    public boolean purgeOrderBitfield1PurgeOrderBitfield1ClearingFirm() {
        return (purgeOrderBitfield1() & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 1 Mass Cancel Lockout
     *
     * @return bit 1 of {@link #purgeOrderBitfield1()}
     */
    public boolean purgeOrderBitfield1PurgeOrderBitfield1MassCancelLockout() {
        return ((purgeOrderBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 1 Mass Cancel Inst
     *
     * @return bit 2 of {@link #purgeOrderBitfield1()}
     */
    public boolean purgeOrderBitfield1PurgeOrderBitfield1MassCancelInst() {
        return ((purgeOrderBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 1 Risk Root
     *
     * @return bit 3 of {@link #purgeOrderBitfield1()}
     */
    public boolean purgeOrderBitfield1PurgeOrderBitfield1RiskRoot() {
        return ((purgeOrderBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 1 Mass Cancel Id
     *
     * @return bit 4 of {@link #purgeOrderBitfield1()}
     */
    public boolean purgeOrderBitfield1PurgeOrderBitfield1MassCancelId() {
        return ((purgeOrderBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 1 Routing Firm Id
     *
     * @return bit 5 of {@link #purgeOrderBitfield1()}
     */
    public boolean purgeOrderBitfield1PurgeOrderBitfield1RoutingFirmId() {
        return ((purgeOrderBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 1 Reserved 64
     *
     * @return bit 6 of {@link #purgeOrderBitfield1()}
     */
    public boolean purgeOrderBitfield1PurgeOrderBitfield1Reserved64() {
        return ((purgeOrderBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 1 Reserved 128
     *
     * @return bit 7 of {@link #purgeOrderBitfield1()}
     */
    public boolean purgeOrderBitfield1PurgeOrderBitfield1Reserved128() {
        return ((purgeOrderBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #purgeOrderBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeOrderBitfield2() {
        return numberOfPurgeOrderBitfields() >= 2L;
    }

    /**
     * BitSet PurgeOrder byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeOrderBitfield2()} says it is not on the wire
     */
    public byte purgeOrderBitfield2() {
        if (!hasPurgeOrderBitfield2()) {
            throw new IllegalStateException("Purge Order Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeOrderBitfield2());
    }

    /**
     * Purge Order Bitfield 2 Reserved 1
     *
     * @return bit 0 of {@link #purgeOrderBitfield2()}
     */
    public boolean purgeOrderBitfield2PurgeOrderBitfield2Reserved1() {
        return (purgeOrderBitfield2() & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 2 Reserved 2
     *
     * @return bit 1 of {@link #purgeOrderBitfield2()}
     */
    public boolean purgeOrderBitfield2PurgeOrderBitfield2Reserved2() {
        return ((purgeOrderBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 2 Reserved 4
     *
     * @return bit 2 of {@link #purgeOrderBitfield2()}
     */
    public boolean purgeOrderBitfield2PurgeOrderBitfield2Reserved4() {
        return ((purgeOrderBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 2 Reserved 8
     *
     * @return bit 3 of {@link #purgeOrderBitfield2()}
     */
    public boolean purgeOrderBitfield2PurgeOrderBitfield2Reserved8() {
        return ((purgeOrderBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 2 Reserved 16
     *
     * @return bit 4 of {@link #purgeOrderBitfield2()}
     */
    public boolean purgeOrderBitfield2PurgeOrderBitfield2Reserved16() {
        return ((purgeOrderBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 2 Reserved 32
     *
     * @return bit 5 of {@link #purgeOrderBitfield2()}
     */
    public boolean purgeOrderBitfield2PurgeOrderBitfield2Reserved32() {
        return ((purgeOrderBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 2 Reserved 64
     *
     * @return bit 6 of {@link #purgeOrderBitfield2()}
     */
    public boolean purgeOrderBitfield2PurgeOrderBitfield2Reserved64() {
        return ((purgeOrderBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Order Bitfield 2 Reserved 128
     *
     * @return bit 7 of {@link #purgeOrderBitfield2()}
     */
    public boolean purgeOrderBitfield2PurgeOrderBitfield2Reserved128() {
        return ((purgeOrderBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeOrderBitfield2() {
        return 2 + (hasPurgeOrderBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfPurgeOrderBitfields() >= 1L) && (hasPurgeOrderBitfield1() && purgeOrderBitfield1PurgeOrderBitfield1ClearingFirm());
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
        return 2 + (hasPurgeOrderBitfield1() ? 1 : 0) + (hasPurgeOrderBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #massCancelLockout()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelLockout() {
        return (numberOfPurgeOrderBitfields() >= 1L) && (hasPurgeOrderBitfield1() && purgeOrderBitfield1PurgeOrderBitfield1MassCancelLockout());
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
        return 2 + (hasPurgeOrderBitfield1() ? 1 : 0) + (hasPurgeOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #massCancelInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelInst() {
        return (numberOfPurgeOrderBitfields() >= 1L) && (hasPurgeOrderBitfield1() && purgeOrderBitfield1PurgeOrderBitfield1MassCancelInst());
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
        return 2 + (hasPurgeOrderBitfield1() ? 1 : 0) + (hasPurgeOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasMassCancelLockout() ? 1 : 0);
    }

    /**
     * Gets whether {@link #riskRoot()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRiskRoot() {
        return (numberOfPurgeOrderBitfields() >= 1L) && (hasPurgeOrderBitfield1() && purgeOrderBitfield1PurgeOrderBitfield1RiskRoot());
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
        return 2 + (hasPurgeOrderBitfield1() ? 1 : 0) + (hasPurgeOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasMassCancelLockout() ? 1 : 0) + (hasMassCancelInst() ? 16 : 0);
    }

    /**
     * Gets whether {@link #massCancelId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelId() {
        return (numberOfPurgeOrderBitfields() >= 1L) && (hasPurgeOrderBitfield1() && purgeOrderBitfield1PurgeOrderBitfield1MassCancelId());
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
        return 2 + (hasPurgeOrderBitfield1() ? 1 : 0) + (hasPurgeOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasMassCancelLockout() ? 1 : 0) + (hasMassCancelInst() ? 16 : 0) + (hasRiskRoot() ? 6 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfPurgeOrderBitfields() >= 1L) && (hasPurgeOrderBitfield1() && purgeOrderBitfield1PurgeOrderBitfield1RoutingFirmId());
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
        return 2 + (hasPurgeOrderBitfield1() ? 1 : 0) + (hasPurgeOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasMassCancelLockout() ? 1 : 0) + (hasMassCancelInst() ? 16 : 0) + (hasRiskRoot() ? 6 : 0) + (hasMassCancelId() ? 20 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("massCancel=").append(massCancel());
        builder.append(", numberOfPurgeOrderBitfields=").append(numberOfPurgeOrderBitfields());
        if (hasPurgeOrderBitfield1()) {
            builder.append(", purgeOrderBitfield1=").append(purgeOrderBitfield1());
        }
        if (hasPurgeOrderBitfield2()) {
            builder.append(", purgeOrderBitfield2=").append(purgeOrderBitfield2());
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
        if (hasMassCancelInst()) {
            builder.append(", massCancelInst=").append(massCancelInst());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
