package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.MassCancelLockOut;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the PurgeNotificationMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Purge Notification Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PurgeNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Purge Notification Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 47;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 8;

    /**
     * Where {@link #cancelledOrderCount()} starts, from the message's start.
     */
    public static final int CANCELLED_ORDER_COUNT_OFFSET = 28;

    /**
     * Where {@link #sourceMatchingUnit()} starts, from the message's start.
     */
    public static final int SOURCE_MATCHING_UNIT_OFFSET = 32;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 33;

    /**
     * Where {@link #riskRoot()} starts, from the message's start.
     */
    public static final int RISK_ROOT_OFFSET = 37;

    /**
     * Where {@link #massCancelLockOut()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_LOCK_OUT_OFFSET = 43;

    /**
     * Where {@link #numberOfReturnBitf()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITF_OFFSET = 45;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 46;

    /**
     * Where {@link #purgeNotificationReturnBitfield1()} starts, from the message's start.
     */
    public static final int PURGE_NOTIFICATION_RETURN_BITFIELD_1_OFFSET = 47;

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView riskRootView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PurgeNotificationMessage() {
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
        if (hasPurgeNotificationReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeNotificationReturnBitfield19()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Report send time (for audit).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Mass Cancel Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView massCancelId() {
        return massCancelIdView.wrap(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * Number of orders cancelled. This field corresponds to CancelledOrderCount (7696) in Cboe FIX.
     *
     * @return the value
     */
    public long cancelledOrderCount() {
        return Codec.getIntLE(buffer, offset + CANCELLED_ORDER_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Matching unit number on which orders were cancelled by Purge Orders. The default value of this field is '0' unless MassCancelInst, 2nd character = ‘I'. This field corresponds to MatchingUnit (25017) in Cboe FIX.
     *
     * @return the value
     */
    public short sourceMatchingUnit() {
        return (short) (buffer.getByte(offset + SOURCE_MATCHING_UNIT_OFFSET) & 0xFF);
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing Firm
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
     * Risk Root
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskRoot() {
        return riskRootView.wrap(buffer, offset + RISK_ROOT_OFFSET);
    }

    /**
     * Risk Root
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long riskRootRaw() {
        return Codec.getUnsigned6BE(buffer, offset + RISK_ROOT_OFFSET);
    }

    /**
     * Reported back with the following possible values. Y = Lockout N = No Lockout This field corresponds to Lockout (7697) in Cboe FIX.
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelLockOutRaw()}
     */
    public MassCancelLockOut massCancelLockOut() {
        return MassCancelLockOut.get(massCancelLockOutRaw());
    }

    /**
     * Reported back with the following possible values. Y = Lockout N = No Lockout This field corresponds to Lockout (7697) in Cboe FIX.
     *
     * @return the value as it was sent
     */
    public char massCancelLockOutRaw() {
        return (char) (buffer.getByte(offset + MASS_CANCEL_LOCK_OUT_OFFSET) & 0xFF);
    }

    /**
     * Number of bitfields to follow.
     *
     * @return the value
     */
    public short numberOfReturnBitf() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITF_OFFSET) & 0xFF);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfReturnBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet PurgeNotification byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield1()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield1() {
        if (!hasPurgeNotificationReturnBitfield1()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + PURGE_NOTIFICATION_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Purge Notification Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield1()}
     */
    public boolean purgeNotificationReturnBitfield1PurgeNotificationReturnBitfield1Side() {
        return (purgeNotificationReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield1()}
     */
    public boolean purgeNotificationReturnBitfield1PurgeNotificationReturnBitfield1PegDifference() {
        return ((purgeNotificationReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield1()}
     */
    public boolean purgeNotificationReturnBitfield1PurgeNotificationReturnBitfield1Price() {
        return ((purgeNotificationReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield1()}
     */
    public boolean purgeNotificationReturnBitfield1PurgeNotificationReturnBitfield1ExecInst() {
        return ((purgeNotificationReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield1()}
     */
    public boolean purgeNotificationReturnBitfield1PurgeNotificationReturnBitfield1OrdType() {
        return ((purgeNotificationReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield1()}
     */
    public boolean purgeNotificationReturnBitfield1PurgeNotificationReturnBitfield1TimeInForce() {
        return ((purgeNotificationReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield1()}
     */
    public boolean purgeNotificationReturnBitfield1PurgeNotificationReturnBitfield1MinQty() {
        return ((purgeNotificationReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield1()}
     */
    public boolean purgeNotificationReturnBitfield1PurgeNotificationReturnBitfield1Reserved() {
        return ((purgeNotificationReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet PurgeNotification byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield2()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield2() {
        if (!hasPurgeNotificationReturnBitfield2()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield2());
    }

    /**
     * Purge Notification Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield2()}
     */
    public boolean purgeNotificationReturnBitfield2PurgeNotificationReturnBitfield2Symbol() {
        return (purgeNotificationReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield2()}
     */
    public boolean purgeNotificationReturnBitfield2PurgeNotificationReturnBitfield2SymbolSfx() {
        return ((purgeNotificationReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield2()}
     */
    public boolean purgeNotificationReturnBitfield2PurgeNotificationReturnBitfield2Currency() {
        return ((purgeNotificationReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield2()}
     */
    public boolean purgeNotificationReturnBitfield2PurgeNotificationReturnBitfield2IdSource() {
        return ((purgeNotificationReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield2()}
     */
    public boolean purgeNotificationReturnBitfield2PurgeNotificationReturnBitfield2SecurityId() {
        return ((purgeNotificationReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield2()}
     */
    public boolean purgeNotificationReturnBitfield2PurgeNotificationReturnBitfield2SecurityExchange() {
        return ((purgeNotificationReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield2()}
     */
    public boolean purgeNotificationReturnBitfield2PurgeNotificationReturnBitfield2Capacity() {
        return ((purgeNotificationReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield2()}
     */
    public boolean purgeNotificationReturnBitfield2PurgeNotificationReturnBitfield2ContraTrader() {
        return ((purgeNotificationReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield2() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet PurgeNotification byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield3()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield3() {
        if (!hasPurgeNotificationReturnBitfield3()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield3());
    }

    /**
     * Purge Notification Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield3()}
     */
    public boolean purgeNotificationReturnBitfield3PurgeNotificationReturnBitfield3Account() {
        return (purgeNotificationReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield3()}
     */
    public boolean purgeNotificationReturnBitfield3PurgeNotificationReturnBitfield3ClearingFirm() {
        return ((purgeNotificationReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield3()}
     */
    public boolean purgeNotificationReturnBitfield3PurgeNotificationReturnBitfield3ClearingAccount() {
        return ((purgeNotificationReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield3()}
     */
    public boolean purgeNotificationReturnBitfield3PurgeNotificationReturnBitfield3DisplayIndicator() {
        return ((purgeNotificationReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield3()}
     */
    public boolean purgeNotificationReturnBitfield3PurgeNotificationReturnBitfield3MaxFloor() {
        return ((purgeNotificationReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield3()}
     */
    public boolean purgeNotificationReturnBitfield3PurgeNotificationReturnBitfield3DiscretionAmount() {
        return ((purgeNotificationReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield3()}
     */
    public boolean purgeNotificationReturnBitfield3PurgeNotificationReturnBitfield3OrderQty() {
        return ((purgeNotificationReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield3()}
     */
    public boolean purgeNotificationReturnBitfield3PurgeNotificationReturnBitfield3PreventMatch() {
        return ((purgeNotificationReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield3() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet PurgeNotification byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield4()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield4() {
        if (!hasPurgeNotificationReturnBitfield4()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield4());
    }

    /**
     * Purge Notification Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield4()}
     */
    public boolean purgeNotificationReturnBitfield4PurgeNotificationReturnBitfield4MaturityDate() {
        return (purgeNotificationReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield4()}
     */
    public boolean purgeNotificationReturnBitfield4PurgeNotificationReturnBitfield4StrikePrice() {
        return ((purgeNotificationReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield4()}
     */
    public boolean purgeNotificationReturnBitfield4PurgeNotificationReturnBitfield4PutOrCall() {
        return ((purgeNotificationReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield4()}
     */
    public boolean purgeNotificationReturnBitfield4PurgeNotificationReturnBitfield4OpenClose() {
        return ((purgeNotificationReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield4()}
     */
    public boolean purgeNotificationReturnBitfield4PurgeNotificationReturnBitfield4ClOrdIdBatch() {
        return ((purgeNotificationReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield4()}
     */
    public boolean purgeNotificationReturnBitfield4PurgeNotificationReturnBitfield4CorrectedSize() {
        return ((purgeNotificationReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield4()}
     */
    public boolean purgeNotificationReturnBitfield4PurgeNotificationReturnBitfield4PartyId() {
        return ((purgeNotificationReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield4()}
     */
    public boolean purgeNotificationReturnBitfield4PurgeNotificationReturnBitfield4AccessFee() {
        return ((purgeNotificationReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield4() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet PurgeNotification byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield5()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield5() {
        if (!hasPurgeNotificationReturnBitfield5()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield5());
    }

    /**
     * Purge Notification Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield5()}
     */
    public boolean purgeNotificationReturnBitfield5PurgeNotificationReturnBitfield5OrigClOrdId() {
        return (purgeNotificationReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield5()}
     */
    public boolean purgeNotificationReturnBitfield5PurgeNotificationReturnBitfield5LeavesQty() {
        return ((purgeNotificationReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield5()}
     */
    public boolean purgeNotificationReturnBitfield5PurgeNotificationReturnBitfield5LastShares() {
        return ((purgeNotificationReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield5()}
     */
    public boolean purgeNotificationReturnBitfield5PurgeNotificationReturnBitfield5LastPx() {
        return ((purgeNotificationReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield5()}
     */
    public boolean purgeNotificationReturnBitfield5PurgeNotificationReturnBitfield5DisplayPrice() {
        return ((purgeNotificationReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield5()}
     */
    public boolean purgeNotificationReturnBitfield5PurgeNotificationReturnBitfield5WorkingPrice() {
        return ((purgeNotificationReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield5()}
     */
    public boolean purgeNotificationReturnBitfield5PurgeNotificationReturnBitfield5BaseLiquidityIndicator() {
        return ((purgeNotificationReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield5()}
     */
    public boolean purgeNotificationReturnBitfield5PurgeNotificationReturnBitfield5ExpireTime() {
        return ((purgeNotificationReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield5() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet PurgeNotification byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield6()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield6() {
        if (!hasPurgeNotificationReturnBitfield6()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield6());
    }

    /**
     * Purge Notification Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield6()}
     */
    public boolean purgeNotificationReturnBitfield6PurgeNotificationReturnBitfield6SecondaryOrderId() {
        return (purgeNotificationReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield6()}
     */
    public boolean purgeNotificationReturnBitfield6PurgeNotificationReturnBitfield6Ccp() {
        return ((purgeNotificationReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield6()}
     */
    public boolean purgeNotificationReturnBitfield6PurgeNotificationReturnBitfield6ContraCapacity() {
        return ((purgeNotificationReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield6()}
     */
    public boolean purgeNotificationReturnBitfield6PurgeNotificationReturnBitfield6AttributedQuote() {
        return ((purgeNotificationReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield6()}
     */
    public boolean purgeNotificationReturnBitfield6PurgeNotificationReturnBitfield6ExtExecInst() {
        return ((purgeNotificationReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield6()}
     */
    public boolean purgeNotificationReturnBitfield6PurgeNotificationReturnBitfield6BulkOrderIds() {
        return ((purgeNotificationReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield6()}
     */
    public boolean purgeNotificationReturnBitfield6PurgeNotificationReturnBitfield6BulkRejectReasons() {
        return ((purgeNotificationReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield6()}
     */
    public boolean purgeNotificationReturnBitfield6PurgeNotificationReturnBitfield6PartyRole() {
        return ((purgeNotificationReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield6() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet PurgeNotification byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield7()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield7() {
        if (!hasPurgeNotificationReturnBitfield7()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield7());
    }

    /**
     * Purge Notification Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield7()}
     */
    public boolean purgeNotificationReturnBitfield7PurgeNotificationReturnBitfield7SubLiquidityIndicator() {
        return (purgeNotificationReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield7()}
     */
    public boolean purgeNotificationReturnBitfield7PurgeNotificationReturnBitfield7TradeReportTypeReturn() {
        return ((purgeNotificationReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield7()}
     */
    public boolean purgeNotificationReturnBitfield7PurgeNotificationReturnBitfield7TradePublishIndReturn() {
        return ((purgeNotificationReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield7()}
     */
    public boolean purgeNotificationReturnBitfield7PurgeNotificationReturnBitfield7Text() {
        return ((purgeNotificationReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield7()}
     */
    public boolean purgeNotificationReturnBitfield7PurgeNotificationReturnBitfield7Bid() {
        return ((purgeNotificationReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield7()}
     */
    public boolean purgeNotificationReturnBitfield7PurgeNotificationReturnBitfield7Offer() {
        return ((purgeNotificationReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield7()}
     */
    public boolean purgeNotificationReturnBitfield7PurgeNotificationReturnBitfield7LargeSize() {
        return ((purgeNotificationReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield7()}
     */
    public boolean purgeNotificationReturnBitfield7PurgeNotificationReturnBitfield7LastMkt() {
        return ((purgeNotificationReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield7() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet PurgeNotification byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield8()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield8() {
        if (!hasPurgeNotificationReturnBitfield8()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield8());
    }

    /**
     * Purge Notification Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield8()}
     */
    public boolean purgeNotificationReturnBitfield8PurgeNotificationReturnBitfield8FeeCode() {
        return (purgeNotificationReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield8()}
     */
    public boolean purgeNotificationReturnBitfield8PurgeNotificationReturnBitfield8EchoText() {
        return ((purgeNotificationReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield8()}
     */
    public boolean purgeNotificationReturnBitfield8PurgeNotificationReturnBitfield8StopPx() {
        return ((purgeNotificationReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield8()}
     */
    public boolean purgeNotificationReturnBitfield8PurgeNotificationReturnBitfield8RoutingInst() {
        return ((purgeNotificationReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield8()}
     */
    public boolean purgeNotificationReturnBitfield8PurgeNotificationReturnBitfield8RoutStrategy() {
        return ((purgeNotificationReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield8()}
     */
    public boolean purgeNotificationReturnBitfield8PurgeNotificationReturnBitfield8RouteDeliveryMethod() {
        return ((purgeNotificationReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield8()}
     */
    public boolean purgeNotificationReturnBitfield8PurgeNotificationReturnBitfield8ExDestination() {
        return ((purgeNotificationReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield8()}
     */
    public boolean purgeNotificationReturnBitfield8PurgeNotificationReturnBitfield8TradeReportRefId() {
        return ((purgeNotificationReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield8() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet PurgeNotification byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield9()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield9() {
        if (!hasPurgeNotificationReturnBitfield9()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield9());
    }

    /**
     * Purge Notification Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield9()}
     */
    public boolean purgeNotificationReturnBitfield9PurgeNotificationReturnBitfield9MarketingFeeCode() {
        return (purgeNotificationReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield9()}
     */
    public boolean purgeNotificationReturnBitfield9PurgeNotificationReturnBitfield9TargetPartyId() {
        return ((purgeNotificationReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield9()}
     */
    public boolean purgeNotificationReturnBitfield9PurgeNotificationReturnBitfield9AuctionId() {
        return ((purgeNotificationReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield9()}
     */
    public boolean purgeNotificationReturnBitfield9PurgeNotificationReturnBitfield9OrderCategory() {
        return ((purgeNotificationReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield9()}
     */
    public boolean purgeNotificationReturnBitfield9PurgeNotificationReturnBitfield9LiquidityProvision() {
        return ((purgeNotificationReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield9()}
     */
    public boolean purgeNotificationReturnBitfield9PurgeNotificationReturnBitfield9CmtaNumber() {
        return ((purgeNotificationReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield9()}
     */
    public boolean purgeNotificationReturnBitfield9PurgeNotificationReturnBitfield9CrossType() {
        return ((purgeNotificationReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield9()}
     */
    public boolean purgeNotificationReturnBitfield9PurgeNotificationReturnBitfield9CrossPrioritization() {
        return ((purgeNotificationReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield9() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet PurgeNotification byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield10()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield10() {
        if (!hasPurgeNotificationReturnBitfield10()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield10());
    }

    /**
     * Purge Notification Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield10()}
     */
    public boolean purgeNotificationReturnBitfield10PurgeNotificationReturnBitfield10CrossId() {
        return (purgeNotificationReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield10()}
     */
    public boolean purgeNotificationReturnBitfield10PurgeNotificationReturnBitfield10AllocQty() {
        return ((purgeNotificationReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield10()}
     */
    public boolean purgeNotificationReturnBitfield10PurgeNotificationReturnBitfield10GiveUpFirmId() {
        return ((purgeNotificationReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield10()}
     */
    public boolean purgeNotificationReturnBitfield10PurgeNotificationReturnBitfield10RoutingFirmId() {
        return ((purgeNotificationReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield10()}
     */
    public boolean purgeNotificationReturnBitfield10PurgeNotificationReturnBitfield10WaiverType() {
        return ((purgeNotificationReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield10()}
     */
    public boolean purgeNotificationReturnBitfield10PurgeNotificationReturnBitfield10CrossExclusionIndicator() {
        return ((purgeNotificationReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield10()}
     */
    public boolean purgeNotificationReturnBitfield10PurgeNotificationReturnBitfield10PriceFormation() {
        return ((purgeNotificationReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield10()}
     */
    public boolean purgeNotificationReturnBitfield10PurgeNotificationReturnBitfield10ClientQualifiedRole() {
        return ((purgeNotificationReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield10() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0) + (hasPurgeNotificationReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet PurgeNotification byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield11()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield11() {
        if (!hasPurgeNotificationReturnBitfield11()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield11());
    }

    /**
     * Purge Notification Return Bitfield 11 Client Id Attr
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield11()}
     */
    public boolean purgeNotificationReturnBitfield11PurgeNotificationReturnBitfield11ClientIdAttr() {
        return (purgeNotificationReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield11()}
     */
    public boolean purgeNotificationReturnBitfield11PurgeNotificationReturnBitfield11InvestorId() {
        return ((purgeNotificationReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield11()}
     */
    public boolean purgeNotificationReturnBitfield11PurgeNotificationReturnBitfield11ExecutorId() {
        return ((purgeNotificationReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield11()}
     */
    public boolean purgeNotificationReturnBitfield11PurgeNotificationReturnBitfield11OrderOrigination() {
        return ((purgeNotificationReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield11()}
     */
    public boolean purgeNotificationReturnBitfield11PurgeNotificationReturnBitfield11Algo() {
        return ((purgeNotificationReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield11()}
     */
    public boolean purgeNotificationReturnBitfield11PurgeNotificationReturnBitfield11DeferralReason() {
        return ((purgeNotificationReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield11()}
     */
    public boolean purgeNotificationReturnBitfield11PurgeNotificationReturnBitfield11InvestorQualifiedRole() {
        return ((purgeNotificationReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield11()}
     */
    public boolean purgeNotificationReturnBitfield11PurgeNotificationReturnBitfield11ExecutorQualifiedRole() {
        return ((purgeNotificationReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield11() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0) + (hasPurgeNotificationReturnBitfield9() ? 1 : 0) + (hasPurgeNotificationReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet PurgeNotification byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield12()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield12() {
        if (!hasPurgeNotificationReturnBitfield12()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield12());
    }

    /**
     * Purge Notification Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield12()}
     */
    public boolean purgeNotificationReturnBitfield12PurgeNotificationReturnBitfield12CtiCode() {
        return (purgeNotificationReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield12()}
     */
    public boolean purgeNotificationReturnBitfield12PurgeNotificationReturnBitfield12ManualOrderIndicator() {
        return ((purgeNotificationReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield12()}
     */
    public boolean purgeNotificationReturnBitfield12PurgeNotificationReturnBitfield12OperatorId() {
        return ((purgeNotificationReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield12()}
     */
    public boolean purgeNotificationReturnBitfield12PurgeNotificationReturnBitfield12TradeDate() {
        return ((purgeNotificationReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield12()}
     */
    public boolean purgeNotificationReturnBitfield12PurgeNotificationReturnBitfield12ClearingPrice() {
        return ((purgeNotificationReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield12()}
     */
    public boolean purgeNotificationReturnBitfield12PurgeNotificationReturnBitfield12ClearingSize() {
        return ((purgeNotificationReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield12()}
     */
    public boolean purgeNotificationReturnBitfield12PurgeNotificationReturnBitfield12ClearingSymbol() {
        return ((purgeNotificationReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield12()}
     */
    public boolean purgeNotificationReturnBitfield12PurgeNotificationReturnBitfield12ClearingOptionalData() {
        return ((purgeNotificationReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield12() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0) + (hasPurgeNotificationReturnBitfield9() ? 1 : 0) + (hasPurgeNotificationReturnBitfield10() ? 1 : 0) + (hasPurgeNotificationReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet PurgeNotification byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield13()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield13() {
        if (!hasPurgeNotificationReturnBitfield13()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield13());
    }

    /**
     * Purge Notification Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield13()}
     */
    public boolean purgeNotificationReturnBitfield13PurgeNotificationReturnBitfield13CumQty() {
        return (purgeNotificationReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield13()}
     */
    public boolean purgeNotificationReturnBitfield13PurgeNotificationReturnBitfield13DayOrderQty() {
        return ((purgeNotificationReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield13()}
     */
    public boolean purgeNotificationReturnBitfield13PurgeNotificationReturnBitfield13DayCumQty() {
        return ((purgeNotificationReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield13()}
     */
    public boolean purgeNotificationReturnBitfield13PurgeNotificationReturnBitfield13AvgPx() {
        return ((purgeNotificationReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield13()}
     */
    public boolean purgeNotificationReturnBitfield13PurgeNotificationReturnBitfield13DayAvgPx() {
        return ((purgeNotificationReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield13()}
     */
    public boolean purgeNotificationReturnBitfield13PurgeNotificationReturnBitfield13PendingStatus() {
        return ((purgeNotificationReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield13()}
     */
    public boolean purgeNotificationReturnBitfield13PurgeNotificationReturnBitfield13DrillThruProtection() {
        return ((purgeNotificationReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield13()}
     */
    public boolean purgeNotificationReturnBitfield13PurgeNotificationReturnBitfield13MultilegReportingType() {
        return ((purgeNotificationReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield13() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0) + (hasPurgeNotificationReturnBitfield9() ? 1 : 0) + (hasPurgeNotificationReturnBitfield10() ? 1 : 0) + (hasPurgeNotificationReturnBitfield11() ? 1 : 0) + (hasPurgeNotificationReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet PurgeNotification byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield14()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield14() {
        if (!hasPurgeNotificationReturnBitfield14()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield14());
    }

    /**
     * Purge Notification Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield14()}
     */
    public boolean purgeNotificationReturnBitfield14PurgeNotificationReturnBitfield14LegCfiCode() {
        return (purgeNotificationReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield14()}
     */
    public boolean purgeNotificationReturnBitfield14PurgeNotificationReturnBitfield14LegMaturityDate() {
        return ((purgeNotificationReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield14()}
     */
    public boolean purgeNotificationReturnBitfield14PurgeNotificationReturnBitfield14LegStrikePrice() {
        return ((purgeNotificationReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield14()}
     */
    public boolean purgeNotificationReturnBitfield14PurgeNotificationReturnBitfield14RoomId() {
        return ((purgeNotificationReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield14()}
     */
    public boolean purgeNotificationReturnBitfield14PurgeNotificationReturnBitfield14SecondaryExecId() {
        return ((purgeNotificationReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield14()}
     */
    public boolean purgeNotificationReturnBitfield14PurgeNotificationReturnBitfield14UserRequestId() {
        return ((purgeNotificationReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield14()}
     */
    public boolean purgeNotificationReturnBitfield14PurgeNotificationReturnBitfield14SisUsername() {
        return ((purgeNotificationReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield14()}
     */
    public boolean purgeNotificationReturnBitfield14PurgeNotificationReturnBitfield14UserStatus() {
        return ((purgeNotificationReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield14() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0) + (hasPurgeNotificationReturnBitfield9() ? 1 : 0) + (hasPurgeNotificationReturnBitfield10() ? 1 : 0) + (hasPurgeNotificationReturnBitfield11() ? 1 : 0) + (hasPurgeNotificationReturnBitfield12() ? 1 : 0) + (hasPurgeNotificationReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet PurgeNotification byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield15()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield15() {
        if (!hasPurgeNotificationReturnBitfield15()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield15());
    }

    /**
     * Purge Notification Return Bitfield 15 Trade Reporting Indicato
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield15()}
     */
    public boolean purgeNotificationReturnBitfield15PurgeNotificationReturnBitfield15TradeReportingIndicato() {
        return (purgeNotificationReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield15()}
     */
    public boolean purgeNotificationReturnBitfield15PurgeNotificationReturnBitfield15EquityPartyId() {
        return ((purgeNotificationReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield15()}
     */
    public boolean purgeNotificationReturnBitfield15PurgeNotificationReturnBitfield15EquityNbboProtect() {
        return ((purgeNotificationReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield15()}
     */
    public boolean purgeNotificationReturnBitfield15PurgeNotificationReturnBitfield15MassCancelId() {
        return ((purgeNotificationReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield15()}
     */
    public boolean purgeNotificationReturnBitfield15PurgeNotificationReturnBitfield15TradePublishInd() {
        return ((purgeNotificationReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield15()}
     */
    public boolean purgeNotificationReturnBitfield15PurgeNotificationReturnBitfield15ReportTime() {
        return ((purgeNotificationReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield15()}
     */
    public boolean purgeNotificationReturnBitfield15PurgeNotificationReturnBitfield15LegSymbolSfx() {
        return ((purgeNotificationReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield15()}
     */
    public boolean purgeNotificationReturnBitfield15PurgeNotificationReturnBitfield15ClientIdAttr() {
        return ((purgeNotificationReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield15() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0) + (hasPurgeNotificationReturnBitfield9() ? 1 : 0) + (hasPurgeNotificationReturnBitfield10() ? 1 : 0) + (hasPurgeNotificationReturnBitfield11() ? 1 : 0) + (hasPurgeNotificationReturnBitfield12() ? 1 : 0) + (hasPurgeNotificationReturnBitfield13() ? 1 : 0) + (hasPurgeNotificationReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet PurgeNotification byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield16()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield16() {
        if (!hasPurgeNotificationReturnBitfield16()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield16());
    }

    /**
     * Purge Notification Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield16()}
     */
    public boolean purgeNotificationReturnBitfield16PurgeNotificationReturnBitfield16FrequentTraderId() {
        return (purgeNotificationReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield16()}
     */
    public boolean purgeNotificationReturnBitfield16PurgeNotificationReturnBitfield16SessionEligibility() {
        return ((purgeNotificationReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield16()}
     */
    public boolean purgeNotificationReturnBitfield16PurgeNotificationReturnBitfield16ComboOrder() {
        return ((purgeNotificationReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield16()}
     */
    public boolean purgeNotificationReturnBitfield16PurgeNotificationReturnBitfield16Compression() {
        return ((purgeNotificationReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield16()}
     */
    public boolean purgeNotificationReturnBitfield16PurgeNotificationReturnBitfield16FloorDestination() {
        return ((purgeNotificationReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield16()}
     */
    public boolean purgeNotificationReturnBitfield16PurgeNotificationReturnBitfield16FloorRoutingInst() {
        return ((purgeNotificationReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield16()}
     */
    public boolean purgeNotificationReturnBitfield16PurgeNotificationReturnBitfield16MultiClassSprd() {
        return ((purgeNotificationReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield16()}
     */
    public boolean purgeNotificationReturnBitfield16PurgeNotificationReturnBitfield16OrderOrigin() {
        return ((purgeNotificationReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield16() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0) + (hasPurgeNotificationReturnBitfield9() ? 1 : 0) + (hasPurgeNotificationReturnBitfield10() ? 1 : 0) + (hasPurgeNotificationReturnBitfield11() ? 1 : 0) + (hasPurgeNotificationReturnBitfield12() ? 1 : 0) + (hasPurgeNotificationReturnBitfield13() ? 1 : 0) + (hasPurgeNotificationReturnBitfield14() ? 1 : 0) + (hasPurgeNotificationReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet PurgeNotification byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield17()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield17() {
        if (!hasPurgeNotificationReturnBitfield17()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield17());
    }

    /**
     * Purge Notification Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield17()}
     */
    public boolean purgeNotificationReturnBitfield17PurgeNotificationReturnBitfield17PriceType() {
        return (purgeNotificationReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield17()}
     */
    public boolean purgeNotificationReturnBitfield17PurgeNotificationReturnBitfield17StrategyId() {
        return ((purgeNotificationReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield17()}
     */
    public boolean purgeNotificationReturnBitfield17PurgeNotificationReturnBitfield17TradingSessionId() {
        return ((purgeNotificationReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield17()}
     */
    public boolean purgeNotificationReturnBitfield17PurgeNotificationReturnBitfield17TradeThroughAlertType() {
        return ((purgeNotificationReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield17()}
     */
    public boolean purgeNotificationReturnBitfield17PurgeNotificationReturnBitfield17SenderLocationId() {
        return ((purgeNotificationReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield17()}
     */
    public boolean purgeNotificationReturnBitfield17PurgeNotificationReturnBitfield17FloorTraderAcronym() {
        return ((purgeNotificationReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield17()}
     */
    public boolean purgeNotificationReturnBitfield17PurgeNotificationReturnBitfield17ExecLegCfiCode() {
        return ((purgeNotificationReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield17()}
     */
    public boolean purgeNotificationReturnBitfield17PurgeNotificationReturnBitfield17CustOrderHandlingInst() {
        return ((purgeNotificationReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield17() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0) + (hasPurgeNotificationReturnBitfield9() ? 1 : 0) + (hasPurgeNotificationReturnBitfield10() ? 1 : 0) + (hasPurgeNotificationReturnBitfield11() ? 1 : 0) + (hasPurgeNotificationReturnBitfield12() ? 1 : 0) + (hasPurgeNotificationReturnBitfield13() ? 1 : 0) + (hasPurgeNotificationReturnBitfield14() ? 1 : 0) + (hasPurgeNotificationReturnBitfield15() ? 1 : 0) + (hasPurgeNotificationReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet PurgeNotification byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield18()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield18() {
        if (!hasPurgeNotificationReturnBitfield18()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield18());
    }

    /**
     * Purge Notification Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield18()}
     */
    public boolean purgeNotificationReturnBitfield18PurgeNotificationReturnBitfield18Reserved1() {
        return (purgeNotificationReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield18()}
     */
    public boolean purgeNotificationReturnBitfield18PurgeNotificationReturnBitfield18CrossInitiator() {
        return ((purgeNotificationReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield18()}
     */
    public boolean purgeNotificationReturnBitfield18PurgeNotificationReturnBitfield18Subreason() {
        return ((purgeNotificationReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield18()}
     */
    public boolean purgeNotificationReturnBitfield18PurgeNotificationReturnBitfield18CrossTradeFlag() {
        return ((purgeNotificationReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield18()}
     */
    public boolean purgeNotificationReturnBitfield18PurgeNotificationReturnBitfield18Reserved16() {
        return ((purgeNotificationReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield18()}
     */
    public boolean purgeNotificationReturnBitfield18PurgeNotificationReturnBitfield18Held() {
        return ((purgeNotificationReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield18()}
     */
    public boolean purgeNotificationReturnBitfield18PurgeNotificationReturnBitfield18LocateBroker() {
        return ((purgeNotificationReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield18()}
     */
    public boolean purgeNotificationReturnBitfield18PurgeNotificationReturnBitfield18Reserved128() {
        return ((purgeNotificationReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield18() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0) + (hasPurgeNotificationReturnBitfield9() ? 1 : 0) + (hasPurgeNotificationReturnBitfield10() ? 1 : 0) + (hasPurgeNotificationReturnBitfield11() ? 1 : 0) + (hasPurgeNotificationReturnBitfield12() ? 1 : 0) + (hasPurgeNotificationReturnBitfield13() ? 1 : 0) + (hasPurgeNotificationReturnBitfield14() ? 1 : 0) + (hasPurgeNotificationReturnBitfield15() ? 1 : 0) + (hasPurgeNotificationReturnBitfield16() ? 1 : 0) + (hasPurgeNotificationReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeNotificationReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeNotificationReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet PurgeNotification byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeNotificationReturnBitfield19()} says it is not on the wire
     */
    public byte purgeNotificationReturnBitfield19() {
        if (!hasPurgeNotificationReturnBitfield19()) {
            throw new IllegalStateException("Purge Notification Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeNotificationReturnBitfield19());
    }

    /**
     * Purge Notification Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #purgeNotificationReturnBitfield19()}
     */
    public boolean purgeNotificationReturnBitfield19PurgeNotificationReturnBitfield19FloorTradeTime() {
        return (purgeNotificationReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #purgeNotificationReturnBitfield19()}
     */
    public boolean purgeNotificationReturnBitfield19PurgeNotificationReturnBitfield19EquityExDestination() {
        return ((purgeNotificationReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #purgeNotificationReturnBitfield19()}
     */
    public boolean purgeNotificationReturnBitfield19PurgeNotificationReturnBitfield19CrossOnBehalfOfId() {
        return ((purgeNotificationReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #purgeNotificationReturnBitfield19()}
     */
    public boolean purgeNotificationReturnBitfield19PurgeNotificationReturnBitfield19CmcSessions() {
        return ((purgeNotificationReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #purgeNotificationReturnBitfield19()}
     */
    public boolean purgeNotificationReturnBitfield19PurgeNotificationReturnBitfield19IntraFirmTradeInd() {
        return ((purgeNotificationReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #purgeNotificationReturnBitfield19()}
     */
    public boolean purgeNotificationReturnBitfield19PurgeNotificationReturnBitfield19CmcMatchQty() {
        return ((purgeNotificationReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 19 Stop Px Type
     *
     * @return bit 6 of {@link #purgeNotificationReturnBitfield19()}
     */
    public boolean purgeNotificationReturnBitfield19PurgeNotificationReturnBitfield19StopPxType() {
        return ((purgeNotificationReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Notification Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #purgeNotificationReturnBitfield19()}
     */
    public boolean purgeNotificationReturnBitfield19PurgeNotificationReturnBitfield19Reserved() {
        return ((purgeNotificationReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeNotificationReturnBitfield19() {
        return 47 + (hasPurgeNotificationReturnBitfield1() ? 1 : 0) + (hasPurgeNotificationReturnBitfield2() ? 1 : 0) + (hasPurgeNotificationReturnBitfield3() ? 1 : 0) + (hasPurgeNotificationReturnBitfield4() ? 1 : 0) + (hasPurgeNotificationReturnBitfield5() ? 1 : 0) + (hasPurgeNotificationReturnBitfield6() ? 1 : 0) + (hasPurgeNotificationReturnBitfield7() ? 1 : 0) + (hasPurgeNotificationReturnBitfield8() ? 1 : 0) + (hasPurgeNotificationReturnBitfield9() ? 1 : 0) + (hasPurgeNotificationReturnBitfield10() ? 1 : 0) + (hasPurgeNotificationReturnBitfield11() ? 1 : 0) + (hasPurgeNotificationReturnBitfield12() ? 1 : 0) + (hasPurgeNotificationReturnBitfield13() ? 1 : 0) + (hasPurgeNotificationReturnBitfield14() ? 1 : 0) + (hasPurgeNotificationReturnBitfield15() ? 1 : 0) + (hasPurgeNotificationReturnBitfield16() ? 1 : 0) + (hasPurgeNotificationReturnBitfield17() ? 1 : 0) + (hasPurgeNotificationReturnBitfield18() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", massCancelId=").append(massCancelId());
        builder.append(", cancelledOrderCount=").append(cancelledOrderCount());
        builder.append(", sourceMatchingUnit=").append(sourceMatchingUnit());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", riskRoot=").append(riskRoot());
        MassCancelLockOut massCancelLockOut = massCancelLockOut();
        if (massCancelLockOut == null) {
            builder.append(", massCancelLockOut=").append(massCancelLockOutRaw());
        }
        else {
            builder.append(", massCancelLockOut=").append(massCancelLockOut.name());
        }
        builder.append(", numberOfReturnBitf=").append(numberOfReturnBitf());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasPurgeNotificationReturnBitfield1()) {
            builder.append(", purgeNotificationReturnBitfield1=").append(purgeNotificationReturnBitfield1());
        }
        if (hasPurgeNotificationReturnBitfield2()) {
            builder.append(", purgeNotificationReturnBitfield2=").append(purgeNotificationReturnBitfield2());
        }
        if (hasPurgeNotificationReturnBitfield3()) {
            builder.append(", purgeNotificationReturnBitfield3=").append(purgeNotificationReturnBitfield3());
        }
        if (hasPurgeNotificationReturnBitfield4()) {
            builder.append(", purgeNotificationReturnBitfield4=").append(purgeNotificationReturnBitfield4());
        }
        if (hasPurgeNotificationReturnBitfield5()) {
            builder.append(", purgeNotificationReturnBitfield5=").append(purgeNotificationReturnBitfield5());
        }
        if (hasPurgeNotificationReturnBitfield6()) {
            builder.append(", purgeNotificationReturnBitfield6=").append(purgeNotificationReturnBitfield6());
        }
        if (hasPurgeNotificationReturnBitfield7()) {
            builder.append(", purgeNotificationReturnBitfield7=").append(purgeNotificationReturnBitfield7());
        }
        if (hasPurgeNotificationReturnBitfield8()) {
            builder.append(", purgeNotificationReturnBitfield8=").append(purgeNotificationReturnBitfield8());
        }
        if (hasPurgeNotificationReturnBitfield9()) {
            builder.append(", purgeNotificationReturnBitfield9=").append(purgeNotificationReturnBitfield9());
        }
        if (hasPurgeNotificationReturnBitfield10()) {
            builder.append(", purgeNotificationReturnBitfield10=").append(purgeNotificationReturnBitfield10());
        }
        if (hasPurgeNotificationReturnBitfield11()) {
            builder.append(", purgeNotificationReturnBitfield11=").append(purgeNotificationReturnBitfield11());
        }
        if (hasPurgeNotificationReturnBitfield12()) {
            builder.append(", purgeNotificationReturnBitfield12=").append(purgeNotificationReturnBitfield12());
        }
        if (hasPurgeNotificationReturnBitfield13()) {
            builder.append(", purgeNotificationReturnBitfield13=").append(purgeNotificationReturnBitfield13());
        }
        if (hasPurgeNotificationReturnBitfield14()) {
            builder.append(", purgeNotificationReturnBitfield14=").append(purgeNotificationReturnBitfield14());
        }
        if (hasPurgeNotificationReturnBitfield15()) {
            builder.append(", purgeNotificationReturnBitfield15=").append(purgeNotificationReturnBitfield15());
        }
        if (hasPurgeNotificationReturnBitfield16()) {
            builder.append(", purgeNotificationReturnBitfield16=").append(purgeNotificationReturnBitfield16());
        }
        if (hasPurgeNotificationReturnBitfield17()) {
            builder.append(", purgeNotificationReturnBitfield17=").append(purgeNotificationReturnBitfield17());
        }
        if (hasPurgeNotificationReturnBitfield18()) {
            builder.append(", purgeNotificationReturnBitfield18=").append(purgeNotificationReturnBitfield18());
        }
        if (hasPurgeNotificationReturnBitfield19()) {
            builder.append(", purgeNotificationReturnBitfield19=").append(purgeNotificationReturnBitfield19());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
