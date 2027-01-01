package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PurgeRejectReason;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the PurgeRejectedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Purge Rejected Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PurgeRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Purge Rejected Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 71;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #purgeRejectReason()} starts, from the message's start.
     */
    public static final int PURGE_REJECT_REASON_OFFSET = 8;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 9;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 70;

    /**
     * Where {@link #purgeRejectedReturnBitfield1()} starts, from the message's start.
     */
    public static final int PURGE_REJECTED_RETURN_BITFIELD_1_OFFSET = 71;

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PurgeRejectedMessage() {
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
        if (hasPurgeRejectedReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPurgeRejectedReturnBitfield21()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMassCancelId()) {
            length += 20;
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
     * Reason for a purge rejection. See Order Reason Codes for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #purgeRejectReasonRaw()}
     */
    public PurgeRejectReason purgeRejectReason() {
        return PurgeRejectReason.get(purgeRejectReasonRaw());
    }

    /**
     * Reason for a purge rejection. See Order Reason Codes for a list of possible reasons.
     *
     * @return the value as it was sent
     */
    public char purgeRejectReasonRaw() {
        return (char) (buffer.getByte(offset + PURGE_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Human readable text with more information about the reject reason.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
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
     * Gets whether {@link #purgeRejectedReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet PurgeRejected byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield1()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield1() {
        if (!hasPurgeRejectedReturnBitfield1()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + PURGE_REJECTED_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Purge Rejected Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield1()}
     */
    public boolean purgeRejectedReturnBitfield1PurgeRejectedReturnBitfield1Side() {
        return (purgeRejectedReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield1()}
     */
    public boolean purgeRejectedReturnBitfield1PurgeRejectedReturnBitfield1PegDifference() {
        return ((purgeRejectedReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield1()}
     */
    public boolean purgeRejectedReturnBitfield1PurgeRejectedReturnBitfield1Price() {
        return ((purgeRejectedReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield1()}
     */
    public boolean purgeRejectedReturnBitfield1PurgeRejectedReturnBitfield1ExecInst() {
        return ((purgeRejectedReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield1()}
     */
    public boolean purgeRejectedReturnBitfield1PurgeRejectedReturnBitfield1OrdType() {
        return ((purgeRejectedReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield1()}
     */
    public boolean purgeRejectedReturnBitfield1PurgeRejectedReturnBitfield1TimeInForce() {
        return ((purgeRejectedReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield1()}
     */
    public boolean purgeRejectedReturnBitfield1PurgeRejectedReturnBitfield1MinQty() {
        return ((purgeRejectedReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield1()}
     */
    public boolean purgeRejectedReturnBitfield1PurgeRejectedReturnBitfield1Reserved() {
        return ((purgeRejectedReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet PurgeRejected byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield2()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield2() {
        if (!hasPurgeRejectedReturnBitfield2()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield2());
    }

    /**
     * Purge Rejected Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield2()}
     */
    public boolean purgeRejectedReturnBitfield2PurgeRejectedReturnBitfield2Symbol() {
        return (purgeRejectedReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield2()}
     */
    public boolean purgeRejectedReturnBitfield2PurgeRejectedReturnBitfield2SymbolSfx() {
        return ((purgeRejectedReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield2()}
     */
    public boolean purgeRejectedReturnBitfield2PurgeRejectedReturnBitfield2Currency() {
        return ((purgeRejectedReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield2()}
     */
    public boolean purgeRejectedReturnBitfield2PurgeRejectedReturnBitfield2IdSource() {
        return ((purgeRejectedReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield2()}
     */
    public boolean purgeRejectedReturnBitfield2PurgeRejectedReturnBitfield2SecurityId() {
        return ((purgeRejectedReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield2()}
     */
    public boolean purgeRejectedReturnBitfield2PurgeRejectedReturnBitfield2SecurityExchange() {
        return ((purgeRejectedReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield2()}
     */
    public boolean purgeRejectedReturnBitfield2PurgeRejectedReturnBitfield2Capacity() {
        return ((purgeRejectedReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield2()}
     */
    public boolean purgeRejectedReturnBitfield2PurgeRejectedReturnBitfield2ContraTrader() {
        return ((purgeRejectedReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield2() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet PurgeRejected byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield3()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield3() {
        if (!hasPurgeRejectedReturnBitfield3()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield3());
    }

    /**
     * Purge Rejected Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield3()}
     */
    public boolean purgeRejectedReturnBitfield3PurgeRejectedReturnBitfield3Account() {
        return (purgeRejectedReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield3()}
     */
    public boolean purgeRejectedReturnBitfield3PurgeRejectedReturnBitfield3ClearingFirm() {
        return ((purgeRejectedReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield3()}
     */
    public boolean purgeRejectedReturnBitfield3PurgeRejectedReturnBitfield3ClearingAccount() {
        return ((purgeRejectedReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield3()}
     */
    public boolean purgeRejectedReturnBitfield3PurgeRejectedReturnBitfield3DisplayIndicator() {
        return ((purgeRejectedReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield3()}
     */
    public boolean purgeRejectedReturnBitfield3PurgeRejectedReturnBitfield3MaxFloor() {
        return ((purgeRejectedReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield3()}
     */
    public boolean purgeRejectedReturnBitfield3PurgeRejectedReturnBitfield3DiscretionAmount() {
        return ((purgeRejectedReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield3()}
     */
    public boolean purgeRejectedReturnBitfield3PurgeRejectedReturnBitfield3OrderQty() {
        return ((purgeRejectedReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield3()}
     */
    public boolean purgeRejectedReturnBitfield3PurgeRejectedReturnBitfield3PreventMatch() {
        return ((purgeRejectedReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield3() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet PurgeRejected byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield4()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield4() {
        if (!hasPurgeRejectedReturnBitfield4()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield4());
    }

    /**
     * Purge Rejected Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield4()}
     */
    public boolean purgeRejectedReturnBitfield4PurgeRejectedReturnBitfield4MaturityDate() {
        return (purgeRejectedReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield4()}
     */
    public boolean purgeRejectedReturnBitfield4PurgeRejectedReturnBitfield4StrikePrice() {
        return ((purgeRejectedReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield4()}
     */
    public boolean purgeRejectedReturnBitfield4PurgeRejectedReturnBitfield4PutOrCall() {
        return ((purgeRejectedReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield4()}
     */
    public boolean purgeRejectedReturnBitfield4PurgeRejectedReturnBitfield4OpenClose() {
        return ((purgeRejectedReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield4()}
     */
    public boolean purgeRejectedReturnBitfield4PurgeRejectedReturnBitfield4ClOrdIdBatch() {
        return ((purgeRejectedReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield4()}
     */
    public boolean purgeRejectedReturnBitfield4PurgeRejectedReturnBitfield4CorrectedSize() {
        return ((purgeRejectedReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield4()}
     */
    public boolean purgeRejectedReturnBitfield4PurgeRejectedReturnBitfield4PartyId() {
        return ((purgeRejectedReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield4()}
     */
    public boolean purgeRejectedReturnBitfield4PurgeRejectedReturnBitfield4AccessFee() {
        return ((purgeRejectedReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield4() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet PurgeRejected byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield5()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield5() {
        if (!hasPurgeRejectedReturnBitfield5()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield5());
    }

    /**
     * Purge Rejected Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield5()}
     */
    public boolean purgeRejectedReturnBitfield5PurgeRejectedReturnBitfield5OrigClOrdId() {
        return (purgeRejectedReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield5()}
     */
    public boolean purgeRejectedReturnBitfield5PurgeRejectedReturnBitfield5LeavesQty() {
        return ((purgeRejectedReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield5()}
     */
    public boolean purgeRejectedReturnBitfield5PurgeRejectedReturnBitfield5LastShares() {
        return ((purgeRejectedReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield5()}
     */
    public boolean purgeRejectedReturnBitfield5PurgeRejectedReturnBitfield5LastPx() {
        return ((purgeRejectedReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield5()}
     */
    public boolean purgeRejectedReturnBitfield5PurgeRejectedReturnBitfield5DisplayPrice() {
        return ((purgeRejectedReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield5()}
     */
    public boolean purgeRejectedReturnBitfield5PurgeRejectedReturnBitfield5WorkingPrice() {
        return ((purgeRejectedReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield5()}
     */
    public boolean purgeRejectedReturnBitfield5PurgeRejectedReturnBitfield5BaseLiquidityIndicator() {
        return ((purgeRejectedReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield5()}
     */
    public boolean purgeRejectedReturnBitfield5PurgeRejectedReturnBitfield5ExpireTime() {
        return ((purgeRejectedReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield5() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet PurgeRejected byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield6()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield6() {
        if (!hasPurgeRejectedReturnBitfield6()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield6());
    }

    /**
     * Purge Rejected Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield6()}
     */
    public boolean purgeRejectedReturnBitfield6PurgeRejectedReturnBitfield6SecondaryOrderId() {
        return (purgeRejectedReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield6()}
     */
    public boolean purgeRejectedReturnBitfield6PurgeRejectedReturnBitfield6Ccp() {
        return ((purgeRejectedReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield6()}
     */
    public boolean purgeRejectedReturnBitfield6PurgeRejectedReturnBitfield6ContraCapacity() {
        return ((purgeRejectedReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield6()}
     */
    public boolean purgeRejectedReturnBitfield6PurgeRejectedReturnBitfield6AttributedQuote() {
        return ((purgeRejectedReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield6()}
     */
    public boolean purgeRejectedReturnBitfield6PurgeRejectedReturnBitfield6ExtExecInst() {
        return ((purgeRejectedReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield6()}
     */
    public boolean purgeRejectedReturnBitfield6PurgeRejectedReturnBitfield6BulkOrderIds() {
        return ((purgeRejectedReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield6()}
     */
    public boolean purgeRejectedReturnBitfield6PurgeRejectedReturnBitfield6BulkRejectReasons() {
        return ((purgeRejectedReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield6()}
     */
    public boolean purgeRejectedReturnBitfield6PurgeRejectedReturnBitfield6PartyRole() {
        return ((purgeRejectedReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield6() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet PurgeRejected byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield7()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield7() {
        if (!hasPurgeRejectedReturnBitfield7()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield7());
    }

    /**
     * Purge Rejected Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield7()}
     */
    public boolean purgeRejectedReturnBitfield7PurgeRejectedReturnBitfield7SubLiquidityIndicator() {
        return (purgeRejectedReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield7()}
     */
    public boolean purgeRejectedReturnBitfield7PurgeRejectedReturnBitfield7TradeReportTypeReturn() {
        return ((purgeRejectedReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield7()}
     */
    public boolean purgeRejectedReturnBitfield7PurgeRejectedReturnBitfield7TradePublishIndReturn() {
        return ((purgeRejectedReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield7()}
     */
    public boolean purgeRejectedReturnBitfield7PurgeRejectedReturnBitfield7Text() {
        return ((purgeRejectedReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield7()}
     */
    public boolean purgeRejectedReturnBitfield7PurgeRejectedReturnBitfield7Bid() {
        return ((purgeRejectedReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield7()}
     */
    public boolean purgeRejectedReturnBitfield7PurgeRejectedReturnBitfield7Offer() {
        return ((purgeRejectedReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield7()}
     */
    public boolean purgeRejectedReturnBitfield7PurgeRejectedReturnBitfield7LargeSize() {
        return ((purgeRejectedReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield7()}
     */
    public boolean purgeRejectedReturnBitfield7PurgeRejectedReturnBitfield7LastMkt() {
        return ((purgeRejectedReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield7() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet PurgeRejected byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield8()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield8() {
        if (!hasPurgeRejectedReturnBitfield8()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield8());
    }

    /**
     * Purge Rejected Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield8()}
     */
    public boolean purgeRejectedReturnBitfield8PurgeRejectedReturnBitfield8FeeCode() {
        return (purgeRejectedReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield8()}
     */
    public boolean purgeRejectedReturnBitfield8PurgeRejectedReturnBitfield8EchoText() {
        return ((purgeRejectedReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield8()}
     */
    public boolean purgeRejectedReturnBitfield8PurgeRejectedReturnBitfield8StopPx() {
        return ((purgeRejectedReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield8()}
     */
    public boolean purgeRejectedReturnBitfield8PurgeRejectedReturnBitfield8RoutingInst() {
        return ((purgeRejectedReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield8()}
     */
    public boolean purgeRejectedReturnBitfield8PurgeRejectedReturnBitfield8RoutStrategy() {
        return ((purgeRejectedReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield8()}
     */
    public boolean purgeRejectedReturnBitfield8PurgeRejectedReturnBitfield8RouteDeliveryMethod() {
        return ((purgeRejectedReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield8()}
     */
    public boolean purgeRejectedReturnBitfield8PurgeRejectedReturnBitfield8ExDestination() {
        return ((purgeRejectedReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield8()}
     */
    public boolean purgeRejectedReturnBitfield8PurgeRejectedReturnBitfield8TradeReportRefId() {
        return ((purgeRejectedReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield8() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet PurgeRejected byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield9()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield9() {
        if (!hasPurgeRejectedReturnBitfield9()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield9());
    }

    /**
     * Purge Rejected Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield9()}
     */
    public boolean purgeRejectedReturnBitfield9PurgeRejectedReturnBitfield9MarketingFeeCode() {
        return (purgeRejectedReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield9()}
     */
    public boolean purgeRejectedReturnBitfield9PurgeRejectedReturnBitfield9TargetPartyId() {
        return ((purgeRejectedReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield9()}
     */
    public boolean purgeRejectedReturnBitfield9PurgeRejectedReturnBitfield9AuctionId() {
        return ((purgeRejectedReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield9()}
     */
    public boolean purgeRejectedReturnBitfield9PurgeRejectedReturnBitfield9OrderCategory() {
        return ((purgeRejectedReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield9()}
     */
    public boolean purgeRejectedReturnBitfield9PurgeRejectedReturnBitfield9LiquidityProvision() {
        return ((purgeRejectedReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield9()}
     */
    public boolean purgeRejectedReturnBitfield9PurgeRejectedReturnBitfield9CmtaNumber() {
        return ((purgeRejectedReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield9()}
     */
    public boolean purgeRejectedReturnBitfield9PurgeRejectedReturnBitfield9CrossType() {
        return ((purgeRejectedReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield9()}
     */
    public boolean purgeRejectedReturnBitfield9PurgeRejectedReturnBitfield9CrossPrioritization() {
        return ((purgeRejectedReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield9() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet PurgeRejected byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield10()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield10() {
        if (!hasPurgeRejectedReturnBitfield10()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield10());
    }

    /**
     * Purge Rejected Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield10()}
     */
    public boolean purgeRejectedReturnBitfield10PurgeRejectedReturnBitfield10CrossId() {
        return (purgeRejectedReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield10()}
     */
    public boolean purgeRejectedReturnBitfield10PurgeRejectedReturnBitfield10AllocQty() {
        return ((purgeRejectedReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield10()}
     */
    public boolean purgeRejectedReturnBitfield10PurgeRejectedReturnBitfield10GiveUpFirmId() {
        return ((purgeRejectedReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield10()}
     */
    public boolean purgeRejectedReturnBitfield10PurgeRejectedReturnBitfield10RoutingFirmId() {
        return ((purgeRejectedReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield10()}
     */
    public boolean purgeRejectedReturnBitfield10PurgeRejectedReturnBitfield10WaiverType() {
        return ((purgeRejectedReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield10()}
     */
    public boolean purgeRejectedReturnBitfield10PurgeRejectedReturnBitfield10CrossExclusionIndicator() {
        return ((purgeRejectedReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield10()}
     */
    public boolean purgeRejectedReturnBitfield10PurgeRejectedReturnBitfield10PriceFormation() {
        return ((purgeRejectedReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield10()}
     */
    public boolean purgeRejectedReturnBitfield10PurgeRejectedReturnBitfield10ClientQualifiedRole() {
        return ((purgeRejectedReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield10() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet PurgeRejected byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield11()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield11() {
        if (!hasPurgeRejectedReturnBitfield11()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield11());
    }

    /**
     * Purge Rejected Return Bitfield 11 Client Id Attr
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield11()}
     */
    public boolean purgeRejectedReturnBitfield11PurgeRejectedReturnBitfield11ClientIdAttr() {
        return (purgeRejectedReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield11()}
     */
    public boolean purgeRejectedReturnBitfield11PurgeRejectedReturnBitfield11InvestorId() {
        return ((purgeRejectedReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield11()}
     */
    public boolean purgeRejectedReturnBitfield11PurgeRejectedReturnBitfield11ExecutorId() {
        return ((purgeRejectedReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield11()}
     */
    public boolean purgeRejectedReturnBitfield11PurgeRejectedReturnBitfield11OrderOrigination() {
        return ((purgeRejectedReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield11()}
     */
    public boolean purgeRejectedReturnBitfield11PurgeRejectedReturnBitfield11Algo() {
        return ((purgeRejectedReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield11()}
     */
    public boolean purgeRejectedReturnBitfield11PurgeRejectedReturnBitfield11DeferralReason() {
        return ((purgeRejectedReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield11()}
     */
    public boolean purgeRejectedReturnBitfield11PurgeRejectedReturnBitfield11InvestorQualifiedRole() {
        return ((purgeRejectedReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield11()}
     */
    public boolean purgeRejectedReturnBitfield11PurgeRejectedReturnBitfield11ExecutorQualifiedRole() {
        return ((purgeRejectedReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield11() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet PurgeRejected byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield12()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield12() {
        if (!hasPurgeRejectedReturnBitfield12()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield12());
    }

    /**
     * Purge Rejected Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield12()}
     */
    public boolean purgeRejectedReturnBitfield12PurgeRejectedReturnBitfield12CtiCode() {
        return (purgeRejectedReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield12()}
     */
    public boolean purgeRejectedReturnBitfield12PurgeRejectedReturnBitfield12ManualOrderIndicator() {
        return ((purgeRejectedReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield12()}
     */
    public boolean purgeRejectedReturnBitfield12PurgeRejectedReturnBitfield12OperatorId() {
        return ((purgeRejectedReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield12()}
     */
    public boolean purgeRejectedReturnBitfield12PurgeRejectedReturnBitfield12TradeDate() {
        return ((purgeRejectedReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield12()}
     */
    public boolean purgeRejectedReturnBitfield12PurgeRejectedReturnBitfield12ClearingPrice() {
        return ((purgeRejectedReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield12()}
     */
    public boolean purgeRejectedReturnBitfield12PurgeRejectedReturnBitfield12ClearingSize() {
        return ((purgeRejectedReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield12()}
     */
    public boolean purgeRejectedReturnBitfield12PurgeRejectedReturnBitfield12ClearingSymbol() {
        return ((purgeRejectedReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield12()}
     */
    public boolean purgeRejectedReturnBitfield12PurgeRejectedReturnBitfield12ClearingOptionalData() {
        return ((purgeRejectedReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield12() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet PurgeRejected byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield13()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield13() {
        if (!hasPurgeRejectedReturnBitfield13()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield13());
    }

    /**
     * Purge Rejected Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield13()}
     */
    public boolean purgeRejectedReturnBitfield13PurgeRejectedReturnBitfield13CumQty() {
        return (purgeRejectedReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield13()}
     */
    public boolean purgeRejectedReturnBitfield13PurgeRejectedReturnBitfield13DayOrderQty() {
        return ((purgeRejectedReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield13()}
     */
    public boolean purgeRejectedReturnBitfield13PurgeRejectedReturnBitfield13DayCumQty() {
        return ((purgeRejectedReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield13()}
     */
    public boolean purgeRejectedReturnBitfield13PurgeRejectedReturnBitfield13AvgPx() {
        return ((purgeRejectedReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield13()}
     */
    public boolean purgeRejectedReturnBitfield13PurgeRejectedReturnBitfield13DayAvgPx() {
        return ((purgeRejectedReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield13()}
     */
    public boolean purgeRejectedReturnBitfield13PurgeRejectedReturnBitfield13PendingStatus() {
        return ((purgeRejectedReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield13()}
     */
    public boolean purgeRejectedReturnBitfield13PurgeRejectedReturnBitfield13DrillThruProtection() {
        return ((purgeRejectedReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield13()}
     */
    public boolean purgeRejectedReturnBitfield13PurgeRejectedReturnBitfield13MultilegReportingType() {
        return ((purgeRejectedReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield13() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0) + (hasPurgeRejectedReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet PurgeRejected byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield14()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield14() {
        if (!hasPurgeRejectedReturnBitfield14()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield14());
    }

    /**
     * Purge Rejected Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield14()}
     */
    public boolean purgeRejectedReturnBitfield14PurgeRejectedReturnBitfield14LegCfiCode() {
        return (purgeRejectedReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield14()}
     */
    public boolean purgeRejectedReturnBitfield14PurgeRejectedReturnBitfield14LegMaturityDate() {
        return ((purgeRejectedReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield14()}
     */
    public boolean purgeRejectedReturnBitfield14PurgeRejectedReturnBitfield14LegStrikePrice() {
        return ((purgeRejectedReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield14()}
     */
    public boolean purgeRejectedReturnBitfield14PurgeRejectedReturnBitfield14RoomId() {
        return ((purgeRejectedReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield14()}
     */
    public boolean purgeRejectedReturnBitfield14PurgeRejectedReturnBitfield14SecondaryExecId() {
        return ((purgeRejectedReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield14()}
     */
    public boolean purgeRejectedReturnBitfield14PurgeRejectedReturnBitfield14UserRequestId() {
        return ((purgeRejectedReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield14()}
     */
    public boolean purgeRejectedReturnBitfield14PurgeRejectedReturnBitfield14SisUsername() {
        return ((purgeRejectedReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield14()}
     */
    public boolean purgeRejectedReturnBitfield14PurgeRejectedReturnBitfield14UserStatus() {
        return ((purgeRejectedReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield14() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0) + (hasPurgeRejectedReturnBitfield12() ? 1 : 0) + (hasPurgeRejectedReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet PurgeRejected byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield15()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield15() {
        if (!hasPurgeRejectedReturnBitfield15()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield15());
    }

    /**
     * Purge Rejected Return Bitfield 15 Trade Reporting Indicato
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield15()}
     */
    public boolean purgeRejectedReturnBitfield15PurgeRejectedReturnBitfield15TradeReportingIndicato() {
        return (purgeRejectedReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield15()}
     */
    public boolean purgeRejectedReturnBitfield15PurgeRejectedReturnBitfield15EquityPartyId() {
        return ((purgeRejectedReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield15()}
     */
    public boolean purgeRejectedReturnBitfield15PurgeRejectedReturnBitfield15EquityNbboProtect() {
        return ((purgeRejectedReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield15()}
     */
    public boolean purgeRejectedReturnBitfield15PurgeRejectedReturnBitfield15MassCancelId() {
        return ((purgeRejectedReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield15()}
     */
    public boolean purgeRejectedReturnBitfield15PurgeRejectedReturnBitfield15TradePublishInd() {
        return ((purgeRejectedReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield15()}
     */
    public boolean purgeRejectedReturnBitfield15PurgeRejectedReturnBitfield15ReportTime() {
        return ((purgeRejectedReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield15()}
     */
    public boolean purgeRejectedReturnBitfield15PurgeRejectedReturnBitfield15LegSymbolSfx() {
        return ((purgeRejectedReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield15()}
     */
    public boolean purgeRejectedReturnBitfield15PurgeRejectedReturnBitfield15ClientIdAttr() {
        return ((purgeRejectedReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield15() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0) + (hasPurgeRejectedReturnBitfield12() ? 1 : 0) + (hasPurgeRejectedReturnBitfield13() ? 1 : 0) + (hasPurgeRejectedReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet PurgeRejected byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield16()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield16() {
        if (!hasPurgeRejectedReturnBitfield16()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield16());
    }

    /**
     * Purge Rejected Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield16()}
     */
    public boolean purgeRejectedReturnBitfield16PurgeRejectedReturnBitfield16FrequentTraderId() {
        return (purgeRejectedReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield16()}
     */
    public boolean purgeRejectedReturnBitfield16PurgeRejectedReturnBitfield16SessionEligibility() {
        return ((purgeRejectedReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield16()}
     */
    public boolean purgeRejectedReturnBitfield16PurgeRejectedReturnBitfield16ComboOrder() {
        return ((purgeRejectedReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield16()}
     */
    public boolean purgeRejectedReturnBitfield16PurgeRejectedReturnBitfield16Compression() {
        return ((purgeRejectedReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield16()}
     */
    public boolean purgeRejectedReturnBitfield16PurgeRejectedReturnBitfield16FloorDestination() {
        return ((purgeRejectedReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield16()}
     */
    public boolean purgeRejectedReturnBitfield16PurgeRejectedReturnBitfield16FloorRoutingInst() {
        return ((purgeRejectedReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield16()}
     */
    public boolean purgeRejectedReturnBitfield16PurgeRejectedReturnBitfield16MultiClassSprd() {
        return ((purgeRejectedReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield16()}
     */
    public boolean purgeRejectedReturnBitfield16PurgeRejectedReturnBitfield16OrderOrigin() {
        return ((purgeRejectedReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield16() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0) + (hasPurgeRejectedReturnBitfield12() ? 1 : 0) + (hasPurgeRejectedReturnBitfield13() ? 1 : 0) + (hasPurgeRejectedReturnBitfield14() ? 1 : 0) + (hasPurgeRejectedReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet PurgeRejected byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield17()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield17() {
        if (!hasPurgeRejectedReturnBitfield17()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield17());
    }

    /**
     * Purge Rejected Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield17()}
     */
    public boolean purgeRejectedReturnBitfield17PurgeRejectedReturnBitfield17PriceType() {
        return (purgeRejectedReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield17()}
     */
    public boolean purgeRejectedReturnBitfield17PurgeRejectedReturnBitfield17StrategyId() {
        return ((purgeRejectedReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield17()}
     */
    public boolean purgeRejectedReturnBitfield17PurgeRejectedReturnBitfield17TradingSessionId() {
        return ((purgeRejectedReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield17()}
     */
    public boolean purgeRejectedReturnBitfield17PurgeRejectedReturnBitfield17TradeThroughAlertType() {
        return ((purgeRejectedReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield17()}
     */
    public boolean purgeRejectedReturnBitfield17PurgeRejectedReturnBitfield17SenderLocationId() {
        return ((purgeRejectedReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield17()}
     */
    public boolean purgeRejectedReturnBitfield17PurgeRejectedReturnBitfield17FloorTraderAcronym() {
        return ((purgeRejectedReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield17()}
     */
    public boolean purgeRejectedReturnBitfield17PurgeRejectedReturnBitfield17ExecLegCfiCode() {
        return ((purgeRejectedReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield17()}
     */
    public boolean purgeRejectedReturnBitfield17PurgeRejectedReturnBitfield17CustOrderHandlingInst() {
        return ((purgeRejectedReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield17() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0) + (hasPurgeRejectedReturnBitfield12() ? 1 : 0) + (hasPurgeRejectedReturnBitfield13() ? 1 : 0) + (hasPurgeRejectedReturnBitfield14() ? 1 : 0) + (hasPurgeRejectedReturnBitfield15() ? 1 : 0) + (hasPurgeRejectedReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet PurgeRejected byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield18()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield18() {
        if (!hasPurgeRejectedReturnBitfield18()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield18());
    }

    /**
     * Purge Rejected Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield18()}
     */
    public boolean purgeRejectedReturnBitfield18PurgeRejectedReturnBitfield18Reserved1() {
        return (purgeRejectedReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield18()}
     */
    public boolean purgeRejectedReturnBitfield18PurgeRejectedReturnBitfield18CrossInitiator() {
        return ((purgeRejectedReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield18()}
     */
    public boolean purgeRejectedReturnBitfield18PurgeRejectedReturnBitfield18Subreason() {
        return ((purgeRejectedReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield18()}
     */
    public boolean purgeRejectedReturnBitfield18PurgeRejectedReturnBitfield18CrossTradeFlag() {
        return ((purgeRejectedReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield18()}
     */
    public boolean purgeRejectedReturnBitfield18PurgeRejectedReturnBitfield18Reserved16() {
        return ((purgeRejectedReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield18()}
     */
    public boolean purgeRejectedReturnBitfield18PurgeRejectedReturnBitfield18Held() {
        return ((purgeRejectedReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield18()}
     */
    public boolean purgeRejectedReturnBitfield18PurgeRejectedReturnBitfield18LocateBroker() {
        return ((purgeRejectedReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield18()}
     */
    public boolean purgeRejectedReturnBitfield18PurgeRejectedReturnBitfield18Reserved128() {
        return ((purgeRejectedReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield18() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0) + (hasPurgeRejectedReturnBitfield12() ? 1 : 0) + (hasPurgeRejectedReturnBitfield13() ? 1 : 0) + (hasPurgeRejectedReturnBitfield14() ? 1 : 0) + (hasPurgeRejectedReturnBitfield15() ? 1 : 0) + (hasPurgeRejectedReturnBitfield16() ? 1 : 0) + (hasPurgeRejectedReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet PurgeRejected byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield19()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield19() {
        if (!hasPurgeRejectedReturnBitfield19()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield19());
    }

    /**
     * Purge Rejected Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield19()}
     */
    public boolean purgeRejectedReturnBitfield19PurgeRejectedReturnBitfield19FloorTradeTime() {
        return (purgeRejectedReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield19()}
     */
    public boolean purgeRejectedReturnBitfield19PurgeRejectedReturnBitfield19EquityExDestination() {
        return ((purgeRejectedReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield19()}
     */
    public boolean purgeRejectedReturnBitfield19PurgeRejectedReturnBitfield19CrossOnBehalfOfId() {
        return ((purgeRejectedReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield19()}
     */
    public boolean purgeRejectedReturnBitfield19PurgeRejectedReturnBitfield19CmcSessions() {
        return ((purgeRejectedReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield19()}
     */
    public boolean purgeRejectedReturnBitfield19PurgeRejectedReturnBitfield19IntraFirmTradeInd() {
        return ((purgeRejectedReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield19()}
     */
    public boolean purgeRejectedReturnBitfield19PurgeRejectedReturnBitfield19CmcMatchQty() {
        return ((purgeRejectedReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 19 Stop Px Type
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield19()}
     */
    public boolean purgeRejectedReturnBitfield19PurgeRejectedReturnBitfield19StopPxType() {
        return ((purgeRejectedReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield19()}
     */
    public boolean purgeRejectedReturnBitfield19PurgeRejectedReturnBitfield19Reserved() {
        return ((purgeRejectedReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield19() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0) + (hasPurgeRejectedReturnBitfield12() ? 1 : 0) + (hasPurgeRejectedReturnBitfield13() ? 1 : 0) + (hasPurgeRejectedReturnBitfield14() ? 1 : 0) + (hasPurgeRejectedReturnBitfield15() ? 1 : 0) + (hasPurgeRejectedReturnBitfield16() ? 1 : 0) + (hasPurgeRejectedReturnBitfield17() ? 1 : 0) + (hasPurgeRejectedReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet PurgeRejected byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield20()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield20() {
        if (!hasPurgeRejectedReturnBitfield20()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield20());
    }

    /**
     * Purge Rejected Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield20()}
     */
    public boolean purgeRejectedReturnBitfield20PurgeRejectedReturnBitfield20Reserved1() {
        return (purgeRejectedReturnBitfield20() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield20()}
     */
    public boolean purgeRejectedReturnBitfield20PurgeRejectedReturnBitfield20Reserved2() {
        return ((purgeRejectedReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield20()}
     */
    public boolean purgeRejectedReturnBitfield20PurgeRejectedReturnBitfield20Reserved4() {
        return ((purgeRejectedReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield20()}
     */
    public boolean purgeRejectedReturnBitfield20PurgeRejectedReturnBitfield20Reserved8() {
        return ((purgeRejectedReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield20()}
     */
    public boolean purgeRejectedReturnBitfield20PurgeRejectedReturnBitfield20Reserved16() {
        return ((purgeRejectedReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield20()}
     */
    public boolean purgeRejectedReturnBitfield20PurgeRejectedReturnBitfield20Reserved32() {
        return ((purgeRejectedReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield20()}
     */
    public boolean purgeRejectedReturnBitfield20PurgeRejectedReturnBitfield20Reserved64() {
        return ((purgeRejectedReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield20()}
     */
    public boolean purgeRejectedReturnBitfield20PurgeRejectedReturnBitfield20Reserved128() {
        return ((purgeRejectedReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield20() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0) + (hasPurgeRejectedReturnBitfield12() ? 1 : 0) + (hasPurgeRejectedReturnBitfield13() ? 1 : 0) + (hasPurgeRejectedReturnBitfield14() ? 1 : 0) + (hasPurgeRejectedReturnBitfield15() ? 1 : 0) + (hasPurgeRejectedReturnBitfield16() ? 1 : 0) + (hasPurgeRejectedReturnBitfield17() ? 1 : 0) + (hasPurgeRejectedReturnBitfield18() ? 1 : 0) + (hasPurgeRejectedReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #purgeRejectedReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPurgeRejectedReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet PurgeRejected byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasPurgeRejectedReturnBitfield21()} says it is not on the wire
     */
    public byte purgeRejectedReturnBitfield21() {
        if (!hasPurgeRejectedReturnBitfield21()) {
            throw new IllegalStateException("Purge Rejected Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfPurgeRejectedReturnBitfield21());
    }

    /**
     * Purge Rejected Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #purgeRejectedReturnBitfield21()}
     */
    public boolean purgeRejectedReturnBitfield21PurgeRejectedReturnBitfield21Reserved1() {
        return (purgeRejectedReturnBitfield21() & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #purgeRejectedReturnBitfield21()}
     */
    public boolean purgeRejectedReturnBitfield21PurgeRejectedReturnBitfield21Reserved2() {
        return ((purgeRejectedReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #purgeRejectedReturnBitfield21()}
     */
    public boolean purgeRejectedReturnBitfield21PurgeRejectedReturnBitfield21Reserved4() {
        return ((purgeRejectedReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #purgeRejectedReturnBitfield21()}
     */
    public boolean purgeRejectedReturnBitfield21PurgeRejectedReturnBitfield21Reserved8() {
        return ((purgeRejectedReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #purgeRejectedReturnBitfield21()}
     */
    public boolean purgeRejectedReturnBitfield21PurgeRejectedReturnBitfield21Reserved16() {
        return ((purgeRejectedReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #purgeRejectedReturnBitfield21()}
     */
    public boolean purgeRejectedReturnBitfield21PurgeRejectedReturnBitfield21Reserved32() {
        return ((purgeRejectedReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #purgeRejectedReturnBitfield21()}
     */
    public boolean purgeRejectedReturnBitfield21PurgeRejectedReturnBitfield21Reserved64() {
        return ((purgeRejectedReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * Purge Rejected Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #purgeRejectedReturnBitfield21()}
     */
    public boolean purgeRejectedReturnBitfield21PurgeRejectedReturnBitfield21Reserved128() {
        return ((purgeRejectedReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfPurgeRejectedReturnBitfield21() {
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0) + (hasPurgeRejectedReturnBitfield12() ? 1 : 0) + (hasPurgeRejectedReturnBitfield13() ? 1 : 0) + (hasPurgeRejectedReturnBitfield14() ? 1 : 0) + (hasPurgeRejectedReturnBitfield15() ? 1 : 0) + (hasPurgeRejectedReturnBitfield16() ? 1 : 0) + (hasPurgeRejectedReturnBitfield17() ? 1 : 0) + (hasPurgeRejectedReturnBitfield18() ? 1 : 0) + (hasPurgeRejectedReturnBitfield19() ? 1 : 0) + (hasPurgeRejectedReturnBitfield20() ? 1 : 0);
    }

    /**
     * Gets whether {@link #massCancelId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMassCancelId() {
        return (numberOfReturnBitfields() >= 15L) && (hasPurgeRejectedReturnBitfield15() && purgeRejectedReturnBitfield15PurgeRejectedReturnBitfield15MassCancelId());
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
        return 71 + (hasPurgeRejectedReturnBitfield1() ? 1 : 0) + (hasPurgeRejectedReturnBitfield2() ? 1 : 0) + (hasPurgeRejectedReturnBitfield3() ? 1 : 0) + (hasPurgeRejectedReturnBitfield4() ? 1 : 0) + (hasPurgeRejectedReturnBitfield5() ? 1 : 0) + (hasPurgeRejectedReturnBitfield6() ? 1 : 0) + (hasPurgeRejectedReturnBitfield7() ? 1 : 0) + (hasPurgeRejectedReturnBitfield8() ? 1 : 0) + (hasPurgeRejectedReturnBitfield9() ? 1 : 0) + (hasPurgeRejectedReturnBitfield10() ? 1 : 0) + (hasPurgeRejectedReturnBitfield11() ? 1 : 0) + (hasPurgeRejectedReturnBitfield12() ? 1 : 0) + (hasPurgeRejectedReturnBitfield13() ? 1 : 0) + (hasPurgeRejectedReturnBitfield14() ? 1 : 0) + (hasPurgeRejectedReturnBitfield15() ? 1 : 0) + (hasPurgeRejectedReturnBitfield16() ? 1 : 0) + (hasPurgeRejectedReturnBitfield17() ? 1 : 0) + (hasPurgeRejectedReturnBitfield18() ? 1 : 0) + (hasPurgeRejectedReturnBitfield19() ? 1 : 0) + (hasPurgeRejectedReturnBitfield20() ? 1 : 0) + (hasPurgeRejectedReturnBitfield21() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        PurgeRejectReason purgeRejectReason = purgeRejectReason();
        if (purgeRejectReason == null) {
            builder.append(", purgeRejectReason=").append(purgeRejectReasonRaw());
        }
        else {
            builder.append(", purgeRejectReason=").append(purgeRejectReason.name());
        }
        builder.append(", text=").append(text());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasPurgeRejectedReturnBitfield1()) {
            builder.append(", purgeRejectedReturnBitfield1=").append(purgeRejectedReturnBitfield1());
        }
        if (hasPurgeRejectedReturnBitfield2()) {
            builder.append(", purgeRejectedReturnBitfield2=").append(purgeRejectedReturnBitfield2());
        }
        if (hasPurgeRejectedReturnBitfield3()) {
            builder.append(", purgeRejectedReturnBitfield3=").append(purgeRejectedReturnBitfield3());
        }
        if (hasPurgeRejectedReturnBitfield4()) {
            builder.append(", purgeRejectedReturnBitfield4=").append(purgeRejectedReturnBitfield4());
        }
        if (hasPurgeRejectedReturnBitfield5()) {
            builder.append(", purgeRejectedReturnBitfield5=").append(purgeRejectedReturnBitfield5());
        }
        if (hasPurgeRejectedReturnBitfield6()) {
            builder.append(", purgeRejectedReturnBitfield6=").append(purgeRejectedReturnBitfield6());
        }
        if (hasPurgeRejectedReturnBitfield7()) {
            builder.append(", purgeRejectedReturnBitfield7=").append(purgeRejectedReturnBitfield7());
        }
        if (hasPurgeRejectedReturnBitfield8()) {
            builder.append(", purgeRejectedReturnBitfield8=").append(purgeRejectedReturnBitfield8());
        }
        if (hasPurgeRejectedReturnBitfield9()) {
            builder.append(", purgeRejectedReturnBitfield9=").append(purgeRejectedReturnBitfield9());
        }
        if (hasPurgeRejectedReturnBitfield10()) {
            builder.append(", purgeRejectedReturnBitfield10=").append(purgeRejectedReturnBitfield10());
        }
        if (hasPurgeRejectedReturnBitfield11()) {
            builder.append(", purgeRejectedReturnBitfield11=").append(purgeRejectedReturnBitfield11());
        }
        if (hasPurgeRejectedReturnBitfield12()) {
            builder.append(", purgeRejectedReturnBitfield12=").append(purgeRejectedReturnBitfield12());
        }
        if (hasPurgeRejectedReturnBitfield13()) {
            builder.append(", purgeRejectedReturnBitfield13=").append(purgeRejectedReturnBitfield13());
        }
        if (hasPurgeRejectedReturnBitfield14()) {
            builder.append(", purgeRejectedReturnBitfield14=").append(purgeRejectedReturnBitfield14());
        }
        if (hasPurgeRejectedReturnBitfield15()) {
            builder.append(", purgeRejectedReturnBitfield15=").append(purgeRejectedReturnBitfield15());
        }
        if (hasPurgeRejectedReturnBitfield16()) {
            builder.append(", purgeRejectedReturnBitfield16=").append(purgeRejectedReturnBitfield16());
        }
        if (hasPurgeRejectedReturnBitfield17()) {
            builder.append(", purgeRejectedReturnBitfield17=").append(purgeRejectedReturnBitfield17());
        }
        if (hasPurgeRejectedReturnBitfield18()) {
            builder.append(", purgeRejectedReturnBitfield18=").append(purgeRejectedReturnBitfield18());
        }
        if (hasPurgeRejectedReturnBitfield19()) {
            builder.append(", purgeRejectedReturnBitfield19=").append(purgeRejectedReturnBitfield19());
        }
        if (hasPurgeRejectedReturnBitfield20()) {
            builder.append(", purgeRejectedReturnBitfield20=").append(purgeRejectedReturnBitfield20());
        }
        if (hasPurgeRejectedReturnBitfield21()) {
            builder.append(", purgeRejectedReturnBitfield21=").append(purgeRejectedReturnBitfield21());
        }
        if (hasMassCancelId()) {
            builder.append(", massCancelId=").append(massCancelId());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
