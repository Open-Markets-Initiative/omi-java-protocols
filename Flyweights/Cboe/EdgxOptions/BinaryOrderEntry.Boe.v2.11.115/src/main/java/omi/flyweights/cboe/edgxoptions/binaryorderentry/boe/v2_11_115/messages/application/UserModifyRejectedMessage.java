package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.CrossExclusionIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ModifyRejectReason;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the UserModifyRejectedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * User Modify Rejected Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserModifyRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Modify Rejected Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 91;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #modifyRejectReason()} starts, from the message's start.
     */
    public static final int MODIFY_REJECT_REASON_OFFSET = 28;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 29;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 90;

    /**
     * Where {@link #userModifyRejectedReturnBitfield1()} starts, from the message's start.
     */
    public static final int USER_MODIFY_REJECTED_RETURN_BITFIELD_1_OFFSET = 91;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView giveUpFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserModifyRejectedMessage() {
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
        if (hasUserModifyRejectedReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedReturnBitfield21()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossId()) {
            length += 20;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAllocQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasGiveUpFirmId()) {
            length += 4;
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
        if (hasCrossExclusionIndicator()) {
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
     * Corresponds to ClOrdID (11) in Cboe FIX. ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol (@) and double quotes. If the ClOrdID matches a live order, the order will be rejected as duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live orders, which includes long-lived, persisting GTC/GTD orders. However, we strongly recommend that you keep your ClOrdID values unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Reason for a modify rejection. See Order Reason Codes for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #modifyRejectReasonRaw()}
     */
    public ModifyRejectReason modifyRejectReason() {
        return ModifyRejectReason.get(modifyRejectReasonRaw());
    }

    /**
     * Reason for a modify rejection. See Order Reason Codes for a list of possible reasons.
     *
     * @return the value as it was sent
     */
    public char modifyRejectReasonRaw() {
        return (char) (buffer.getByte(offset + MODIFY_REJECT_REASON_OFFSET) & 0xFF);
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
     * Gets whether {@link #userModifyRejectedReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet UserModifyRejected byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield1()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield1() {
        if (!hasUserModifyRejectedReturnBitfield1()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + USER_MODIFY_REJECTED_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * User Modify Rejected Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield1()}
     */
    public boolean userModifyRejectedReturnBitfield1UserModifyRejectedReturnBitfield1Side() {
        return (userModifyRejectedReturnBitfield1() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield1()}
     */
    public boolean userModifyRejectedReturnBitfield1UserModifyRejectedReturnBitfield1PegDifference() {
        return ((userModifyRejectedReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield1()}
     */
    public boolean userModifyRejectedReturnBitfield1UserModifyRejectedReturnBitfield1Price() {
        return ((userModifyRejectedReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield1()}
     */
    public boolean userModifyRejectedReturnBitfield1UserModifyRejectedReturnBitfield1ExecInst() {
        return ((userModifyRejectedReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield1()}
     */
    public boolean userModifyRejectedReturnBitfield1UserModifyRejectedReturnBitfield1OrdType() {
        return ((userModifyRejectedReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield1()}
     */
    public boolean userModifyRejectedReturnBitfield1UserModifyRejectedReturnBitfield1TimeInForce() {
        return ((userModifyRejectedReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield1()}
     */
    public boolean userModifyRejectedReturnBitfield1UserModifyRejectedReturnBitfield1MinQty() {
        return ((userModifyRejectedReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield1()}
     */
    public boolean userModifyRejectedReturnBitfield1UserModifyRejectedReturnBitfield1Reserved() {
        return ((userModifyRejectedReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet UserModifyRejected byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield2()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield2() {
        if (!hasUserModifyRejectedReturnBitfield2()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield2());
    }

    /**
     * User Modify Rejected Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield2()}
     */
    public boolean userModifyRejectedReturnBitfield2UserModifyRejectedReturnBitfield2Symbol() {
        return (userModifyRejectedReturnBitfield2() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield2()}
     */
    public boolean userModifyRejectedReturnBitfield2UserModifyRejectedReturnBitfield2SymbolSfx() {
        return ((userModifyRejectedReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield2()}
     */
    public boolean userModifyRejectedReturnBitfield2UserModifyRejectedReturnBitfield2Currency() {
        return ((userModifyRejectedReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield2()}
     */
    public boolean userModifyRejectedReturnBitfield2UserModifyRejectedReturnBitfield2IdSource() {
        return ((userModifyRejectedReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield2()}
     */
    public boolean userModifyRejectedReturnBitfield2UserModifyRejectedReturnBitfield2SecurityId() {
        return ((userModifyRejectedReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield2()}
     */
    public boolean userModifyRejectedReturnBitfield2UserModifyRejectedReturnBitfield2SecurityExchange() {
        return ((userModifyRejectedReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield2()}
     */
    public boolean userModifyRejectedReturnBitfield2UserModifyRejectedReturnBitfield2Capacity() {
        return ((userModifyRejectedReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield2()}
     */
    public boolean userModifyRejectedReturnBitfield2UserModifyRejectedReturnBitfield2ContraTrader() {
        return ((userModifyRejectedReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield2() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet UserModifyRejected byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield3()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield3() {
        if (!hasUserModifyRejectedReturnBitfield3()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield3());
    }

    /**
     * User Modify Rejected Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield3()}
     */
    public boolean userModifyRejectedReturnBitfield3UserModifyRejectedReturnBitfield3Account() {
        return (userModifyRejectedReturnBitfield3() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield3()}
     */
    public boolean userModifyRejectedReturnBitfield3UserModifyRejectedReturnBitfield3ClearingFirm() {
        return ((userModifyRejectedReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield3()}
     */
    public boolean userModifyRejectedReturnBitfield3UserModifyRejectedReturnBitfield3ClearingAccount() {
        return ((userModifyRejectedReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield3()}
     */
    public boolean userModifyRejectedReturnBitfield3UserModifyRejectedReturnBitfield3DisplayIndicator() {
        return ((userModifyRejectedReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield3()}
     */
    public boolean userModifyRejectedReturnBitfield3UserModifyRejectedReturnBitfield3MaxFloor() {
        return ((userModifyRejectedReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield3()}
     */
    public boolean userModifyRejectedReturnBitfield3UserModifyRejectedReturnBitfield3DiscretionAmount() {
        return ((userModifyRejectedReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield3()}
     */
    public boolean userModifyRejectedReturnBitfield3UserModifyRejectedReturnBitfield3OrderQty() {
        return ((userModifyRejectedReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield3()}
     */
    public boolean userModifyRejectedReturnBitfield3UserModifyRejectedReturnBitfield3PreventMatch() {
        return ((userModifyRejectedReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield3() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet UserModifyRejected byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield4()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield4() {
        if (!hasUserModifyRejectedReturnBitfield4()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield4());
    }

    /**
     * User Modify Rejected Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield4()}
     */
    public boolean userModifyRejectedReturnBitfield4UserModifyRejectedReturnBitfield4MaturityDate() {
        return (userModifyRejectedReturnBitfield4() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield4()}
     */
    public boolean userModifyRejectedReturnBitfield4UserModifyRejectedReturnBitfield4StrikePrice() {
        return ((userModifyRejectedReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield4()}
     */
    public boolean userModifyRejectedReturnBitfield4UserModifyRejectedReturnBitfield4PutOrCall() {
        return ((userModifyRejectedReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield4()}
     */
    public boolean userModifyRejectedReturnBitfield4UserModifyRejectedReturnBitfield4OpenClose() {
        return ((userModifyRejectedReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield4()}
     */
    public boolean userModifyRejectedReturnBitfield4UserModifyRejectedReturnBitfield4ClOrdIdBatch() {
        return ((userModifyRejectedReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield4()}
     */
    public boolean userModifyRejectedReturnBitfield4UserModifyRejectedReturnBitfield4CorrectedSize() {
        return ((userModifyRejectedReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield4()}
     */
    public boolean userModifyRejectedReturnBitfield4UserModifyRejectedReturnBitfield4PartyId() {
        return ((userModifyRejectedReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield4()}
     */
    public boolean userModifyRejectedReturnBitfield4UserModifyRejectedReturnBitfield4AccessFee() {
        return ((userModifyRejectedReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield4() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet UserModifyRejected byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield5()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield5() {
        if (!hasUserModifyRejectedReturnBitfield5()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield5());
    }

    /**
     * User Modify Rejected Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield5()}
     */
    public boolean userModifyRejectedReturnBitfield5UserModifyRejectedReturnBitfield5OrigClOrdId() {
        return (userModifyRejectedReturnBitfield5() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield5()}
     */
    public boolean userModifyRejectedReturnBitfield5UserModifyRejectedReturnBitfield5LeavesQty() {
        return ((userModifyRejectedReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield5()}
     */
    public boolean userModifyRejectedReturnBitfield5UserModifyRejectedReturnBitfield5LastShares() {
        return ((userModifyRejectedReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield5()}
     */
    public boolean userModifyRejectedReturnBitfield5UserModifyRejectedReturnBitfield5LastPx() {
        return ((userModifyRejectedReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield5()}
     */
    public boolean userModifyRejectedReturnBitfield5UserModifyRejectedReturnBitfield5DisplayPrice() {
        return ((userModifyRejectedReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield5()}
     */
    public boolean userModifyRejectedReturnBitfield5UserModifyRejectedReturnBitfield5WorkingPrice() {
        return ((userModifyRejectedReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield5()}
     */
    public boolean userModifyRejectedReturnBitfield5UserModifyRejectedReturnBitfield5BaseLiquidityIndicator() {
        return ((userModifyRejectedReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield5()}
     */
    public boolean userModifyRejectedReturnBitfield5UserModifyRejectedReturnBitfield5ExpireTime() {
        return ((userModifyRejectedReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield5() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet UserModifyRejected byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield6()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield6() {
        if (!hasUserModifyRejectedReturnBitfield6()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield6());
    }

    /**
     * User Modify Rejected Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield6()}
     */
    public boolean userModifyRejectedReturnBitfield6UserModifyRejectedReturnBitfield6SecondaryOrderId() {
        return (userModifyRejectedReturnBitfield6() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield6()}
     */
    public boolean userModifyRejectedReturnBitfield6UserModifyRejectedReturnBitfield6Ccp() {
        return ((userModifyRejectedReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield6()}
     */
    public boolean userModifyRejectedReturnBitfield6UserModifyRejectedReturnBitfield6ContraCapacity() {
        return ((userModifyRejectedReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield6()}
     */
    public boolean userModifyRejectedReturnBitfield6UserModifyRejectedReturnBitfield6AttributedQuote() {
        return ((userModifyRejectedReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield6()}
     */
    public boolean userModifyRejectedReturnBitfield6UserModifyRejectedReturnBitfield6ExtExecInst() {
        return ((userModifyRejectedReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield6()}
     */
    public boolean userModifyRejectedReturnBitfield6UserModifyRejectedReturnBitfield6BulkOrderIds() {
        return ((userModifyRejectedReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield6()}
     */
    public boolean userModifyRejectedReturnBitfield6UserModifyRejectedReturnBitfield6BulkRejectReasons() {
        return ((userModifyRejectedReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield6()}
     */
    public boolean userModifyRejectedReturnBitfield6UserModifyRejectedReturnBitfield6PartyRole() {
        return ((userModifyRejectedReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield6() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet UserModifyRejected byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield7()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield7() {
        if (!hasUserModifyRejectedReturnBitfield7()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield7());
    }

    /**
     * User Modify Rejected Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield7()}
     */
    public boolean userModifyRejectedReturnBitfield7UserModifyRejectedReturnBitfield7SubLiquidityIndicator() {
        return (userModifyRejectedReturnBitfield7() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield7()}
     */
    public boolean userModifyRejectedReturnBitfield7UserModifyRejectedReturnBitfield7TradeReportTypeReturn() {
        return ((userModifyRejectedReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield7()}
     */
    public boolean userModifyRejectedReturnBitfield7UserModifyRejectedReturnBitfield7TradePublishIndReturn() {
        return ((userModifyRejectedReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield7()}
     */
    public boolean userModifyRejectedReturnBitfield7UserModifyRejectedReturnBitfield7Text() {
        return ((userModifyRejectedReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield7()}
     */
    public boolean userModifyRejectedReturnBitfield7UserModifyRejectedReturnBitfield7Bid() {
        return ((userModifyRejectedReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield7()}
     */
    public boolean userModifyRejectedReturnBitfield7UserModifyRejectedReturnBitfield7Offer() {
        return ((userModifyRejectedReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield7()}
     */
    public boolean userModifyRejectedReturnBitfield7UserModifyRejectedReturnBitfield7LargeSize() {
        return ((userModifyRejectedReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield7()}
     */
    public boolean userModifyRejectedReturnBitfield7UserModifyRejectedReturnBitfield7LastMkt() {
        return ((userModifyRejectedReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield7() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet UserModifyRejected byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield8()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield8() {
        if (!hasUserModifyRejectedReturnBitfield8()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield8());
    }

    /**
     * User Modify Rejected Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield8()}
     */
    public boolean userModifyRejectedReturnBitfield8UserModifyRejectedReturnBitfield8FeeCode() {
        return (userModifyRejectedReturnBitfield8() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield8()}
     */
    public boolean userModifyRejectedReturnBitfield8UserModifyRejectedReturnBitfield8EchoText() {
        return ((userModifyRejectedReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield8()}
     */
    public boolean userModifyRejectedReturnBitfield8UserModifyRejectedReturnBitfield8StopPx() {
        return ((userModifyRejectedReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield8()}
     */
    public boolean userModifyRejectedReturnBitfield8UserModifyRejectedReturnBitfield8RoutingInst() {
        return ((userModifyRejectedReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield8()}
     */
    public boolean userModifyRejectedReturnBitfield8UserModifyRejectedReturnBitfield8RoutStrategy() {
        return ((userModifyRejectedReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield8()}
     */
    public boolean userModifyRejectedReturnBitfield8UserModifyRejectedReturnBitfield8RouteDeliveryMethod() {
        return ((userModifyRejectedReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield8()}
     */
    public boolean userModifyRejectedReturnBitfield8UserModifyRejectedReturnBitfield8ExDestination() {
        return ((userModifyRejectedReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield8()}
     */
    public boolean userModifyRejectedReturnBitfield8UserModifyRejectedReturnBitfield8TradeReportRefId() {
        return ((userModifyRejectedReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield8() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet UserModifyRejected byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield9()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield9() {
        if (!hasUserModifyRejectedReturnBitfield9()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield9());
    }

    /**
     * User Modify Rejected Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield9()}
     */
    public boolean userModifyRejectedReturnBitfield9UserModifyRejectedReturnBitfield9MarketingFeeCode() {
        return (userModifyRejectedReturnBitfield9() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield9()}
     */
    public boolean userModifyRejectedReturnBitfield9UserModifyRejectedReturnBitfield9TargetPartyId() {
        return ((userModifyRejectedReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield9()}
     */
    public boolean userModifyRejectedReturnBitfield9UserModifyRejectedReturnBitfield9AuctionId() {
        return ((userModifyRejectedReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield9()}
     */
    public boolean userModifyRejectedReturnBitfield9UserModifyRejectedReturnBitfield9OrderCategory() {
        return ((userModifyRejectedReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield9()}
     */
    public boolean userModifyRejectedReturnBitfield9UserModifyRejectedReturnBitfield9LiquidityProvision() {
        return ((userModifyRejectedReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield9()}
     */
    public boolean userModifyRejectedReturnBitfield9UserModifyRejectedReturnBitfield9CmtaNumber() {
        return ((userModifyRejectedReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield9()}
     */
    public boolean userModifyRejectedReturnBitfield9UserModifyRejectedReturnBitfield9CrossType() {
        return ((userModifyRejectedReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield9()}
     */
    public boolean userModifyRejectedReturnBitfield9UserModifyRejectedReturnBitfield9CrossPrioritization() {
        return ((userModifyRejectedReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield9() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet UserModifyRejected byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield10()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield10() {
        if (!hasUserModifyRejectedReturnBitfield10()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield10());
    }

    /**
     * User Modify Rejected Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield10()}
     */
    public boolean userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10CrossId() {
        return (userModifyRejectedReturnBitfield10() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield10()}
     */
    public boolean userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10AllocQty() {
        return ((userModifyRejectedReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield10()}
     */
    public boolean userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10GiveUpFirmId() {
        return ((userModifyRejectedReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield10()}
     */
    public boolean userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10RoutingFirmId() {
        return ((userModifyRejectedReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield10()}
     */
    public boolean userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10WaiverType() {
        return ((userModifyRejectedReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield10()}
     */
    public boolean userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10CrossExclusionIndicator() {
        return ((userModifyRejectedReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield10()}
     */
    public boolean userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10PriceFormation() {
        return ((userModifyRejectedReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield10()}
     */
    public boolean userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10ClientQualifiedRole() {
        return ((userModifyRejectedReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield10() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet UserModifyRejected byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield11()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield11() {
        if (!hasUserModifyRejectedReturnBitfield11()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield11());
    }

    /**
     * User Modify Rejected Return Bitfield 11 Client Id Attr
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield11()}
     */
    public boolean userModifyRejectedReturnBitfield11UserModifyRejectedReturnBitfield11ClientIdAttr() {
        return (userModifyRejectedReturnBitfield11() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield11()}
     */
    public boolean userModifyRejectedReturnBitfield11UserModifyRejectedReturnBitfield11InvestorId() {
        return ((userModifyRejectedReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield11()}
     */
    public boolean userModifyRejectedReturnBitfield11UserModifyRejectedReturnBitfield11ExecutorId() {
        return ((userModifyRejectedReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield11()}
     */
    public boolean userModifyRejectedReturnBitfield11UserModifyRejectedReturnBitfield11OrderOrigination() {
        return ((userModifyRejectedReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield11()}
     */
    public boolean userModifyRejectedReturnBitfield11UserModifyRejectedReturnBitfield11Algo() {
        return ((userModifyRejectedReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield11()}
     */
    public boolean userModifyRejectedReturnBitfield11UserModifyRejectedReturnBitfield11DeferralReason() {
        return ((userModifyRejectedReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield11()}
     */
    public boolean userModifyRejectedReturnBitfield11UserModifyRejectedReturnBitfield11InvestorQualifiedRole() {
        return ((userModifyRejectedReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield11()}
     */
    public boolean userModifyRejectedReturnBitfield11UserModifyRejectedReturnBitfield11ExecutorQualifiedRole() {
        return ((userModifyRejectedReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield11() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet UserModifyRejected byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield12()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield12() {
        if (!hasUserModifyRejectedReturnBitfield12()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield12());
    }

    /**
     * User Modify Rejected Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield12()}
     */
    public boolean userModifyRejectedReturnBitfield12UserModifyRejectedReturnBitfield12CtiCode() {
        return (userModifyRejectedReturnBitfield12() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield12()}
     */
    public boolean userModifyRejectedReturnBitfield12UserModifyRejectedReturnBitfield12ManualOrderIndicator() {
        return ((userModifyRejectedReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield12()}
     */
    public boolean userModifyRejectedReturnBitfield12UserModifyRejectedReturnBitfield12OperatorId() {
        return ((userModifyRejectedReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield12()}
     */
    public boolean userModifyRejectedReturnBitfield12UserModifyRejectedReturnBitfield12TradeDate() {
        return ((userModifyRejectedReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield12()}
     */
    public boolean userModifyRejectedReturnBitfield12UserModifyRejectedReturnBitfield12ClearingPrice() {
        return ((userModifyRejectedReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield12()}
     */
    public boolean userModifyRejectedReturnBitfield12UserModifyRejectedReturnBitfield12ClearingSize() {
        return ((userModifyRejectedReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield12()}
     */
    public boolean userModifyRejectedReturnBitfield12UserModifyRejectedReturnBitfield12ClearingSymbol() {
        return ((userModifyRejectedReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield12()}
     */
    public boolean userModifyRejectedReturnBitfield12UserModifyRejectedReturnBitfield12ClearingOptionalData() {
        return ((userModifyRejectedReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield12() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet UserModifyRejected byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield13()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield13() {
        if (!hasUserModifyRejectedReturnBitfield13()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield13());
    }

    /**
     * User Modify Rejected Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield13()}
     */
    public boolean userModifyRejectedReturnBitfield13UserModifyRejectedReturnBitfield13CumQty() {
        return (userModifyRejectedReturnBitfield13() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield13()}
     */
    public boolean userModifyRejectedReturnBitfield13UserModifyRejectedReturnBitfield13DayOrderQty() {
        return ((userModifyRejectedReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield13()}
     */
    public boolean userModifyRejectedReturnBitfield13UserModifyRejectedReturnBitfield13DayCumQty() {
        return ((userModifyRejectedReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield13()}
     */
    public boolean userModifyRejectedReturnBitfield13UserModifyRejectedReturnBitfield13AvgPx() {
        return ((userModifyRejectedReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield13()}
     */
    public boolean userModifyRejectedReturnBitfield13UserModifyRejectedReturnBitfield13DayAvgPx() {
        return ((userModifyRejectedReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield13()}
     */
    public boolean userModifyRejectedReturnBitfield13UserModifyRejectedReturnBitfield13PendingStatus() {
        return ((userModifyRejectedReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield13()}
     */
    public boolean userModifyRejectedReturnBitfield13UserModifyRejectedReturnBitfield13DrillThruProtection() {
        return ((userModifyRejectedReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield13()}
     */
    public boolean userModifyRejectedReturnBitfield13UserModifyRejectedReturnBitfield13MultilegReportingType() {
        return ((userModifyRejectedReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield13() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet UserModifyRejected byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield14()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield14() {
        if (!hasUserModifyRejectedReturnBitfield14()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield14());
    }

    /**
     * User Modify Rejected Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield14()}
     */
    public boolean userModifyRejectedReturnBitfield14UserModifyRejectedReturnBitfield14LegCfiCode() {
        return (userModifyRejectedReturnBitfield14() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield14()}
     */
    public boolean userModifyRejectedReturnBitfield14UserModifyRejectedReturnBitfield14LegMaturityDate() {
        return ((userModifyRejectedReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield14()}
     */
    public boolean userModifyRejectedReturnBitfield14UserModifyRejectedReturnBitfield14LegStrikePrice() {
        return ((userModifyRejectedReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield14()}
     */
    public boolean userModifyRejectedReturnBitfield14UserModifyRejectedReturnBitfield14RoomId() {
        return ((userModifyRejectedReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield14()}
     */
    public boolean userModifyRejectedReturnBitfield14UserModifyRejectedReturnBitfield14SecondaryExecId() {
        return ((userModifyRejectedReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield14()}
     */
    public boolean userModifyRejectedReturnBitfield14UserModifyRejectedReturnBitfield14UserRequestId() {
        return ((userModifyRejectedReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield14()}
     */
    public boolean userModifyRejectedReturnBitfield14UserModifyRejectedReturnBitfield14SisUsername() {
        return ((userModifyRejectedReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield14()}
     */
    public boolean userModifyRejectedReturnBitfield14UserModifyRejectedReturnBitfield14UserStatus() {
        return ((userModifyRejectedReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield14() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet UserModifyRejected byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield15()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield15() {
        if (!hasUserModifyRejectedReturnBitfield15()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield15());
    }

    /**
     * User Modify Rejected Return Bitfield 15 Trade Reporting Indicato
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield15()}
     */
    public boolean userModifyRejectedReturnBitfield15UserModifyRejectedReturnBitfield15TradeReportingIndicato() {
        return (userModifyRejectedReturnBitfield15() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield15()}
     */
    public boolean userModifyRejectedReturnBitfield15UserModifyRejectedReturnBitfield15EquityPartyId() {
        return ((userModifyRejectedReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield15()}
     */
    public boolean userModifyRejectedReturnBitfield15UserModifyRejectedReturnBitfield15EquityNbboProtect() {
        return ((userModifyRejectedReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield15()}
     */
    public boolean userModifyRejectedReturnBitfield15UserModifyRejectedReturnBitfield15MassCancelId() {
        return ((userModifyRejectedReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield15()}
     */
    public boolean userModifyRejectedReturnBitfield15UserModifyRejectedReturnBitfield15TradePublishInd() {
        return ((userModifyRejectedReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield15()}
     */
    public boolean userModifyRejectedReturnBitfield15UserModifyRejectedReturnBitfield15ReportTime() {
        return ((userModifyRejectedReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield15()}
     */
    public boolean userModifyRejectedReturnBitfield15UserModifyRejectedReturnBitfield15LegSymbolSfx() {
        return ((userModifyRejectedReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield15()}
     */
    public boolean userModifyRejectedReturnBitfield15UserModifyRejectedReturnBitfield15ClientIdAttr() {
        return ((userModifyRejectedReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield15() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet UserModifyRejected byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield16()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield16() {
        if (!hasUserModifyRejectedReturnBitfield16()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield16());
    }

    /**
     * User Modify Rejected Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield16()}
     */
    public boolean userModifyRejectedReturnBitfield16UserModifyRejectedReturnBitfield16FrequentTraderId() {
        return (userModifyRejectedReturnBitfield16() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield16()}
     */
    public boolean userModifyRejectedReturnBitfield16UserModifyRejectedReturnBitfield16SessionEligibility() {
        return ((userModifyRejectedReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield16()}
     */
    public boolean userModifyRejectedReturnBitfield16UserModifyRejectedReturnBitfield16ComboOrder() {
        return ((userModifyRejectedReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield16()}
     */
    public boolean userModifyRejectedReturnBitfield16UserModifyRejectedReturnBitfield16Compression() {
        return ((userModifyRejectedReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield16()}
     */
    public boolean userModifyRejectedReturnBitfield16UserModifyRejectedReturnBitfield16FloorDestination() {
        return ((userModifyRejectedReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield16()}
     */
    public boolean userModifyRejectedReturnBitfield16UserModifyRejectedReturnBitfield16FloorRoutingInst() {
        return ((userModifyRejectedReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield16()}
     */
    public boolean userModifyRejectedReturnBitfield16UserModifyRejectedReturnBitfield16MultiClassSprd() {
        return ((userModifyRejectedReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield16()}
     */
    public boolean userModifyRejectedReturnBitfield16UserModifyRejectedReturnBitfield16OrderOrigin() {
        return ((userModifyRejectedReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield16() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet UserModifyRejected byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield17()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield17() {
        if (!hasUserModifyRejectedReturnBitfield17()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield17());
    }

    /**
     * User Modify Rejected Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield17()}
     */
    public boolean userModifyRejectedReturnBitfield17UserModifyRejectedReturnBitfield17PriceType() {
        return (userModifyRejectedReturnBitfield17() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield17()}
     */
    public boolean userModifyRejectedReturnBitfield17UserModifyRejectedReturnBitfield17StrategyId() {
        return ((userModifyRejectedReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield17()}
     */
    public boolean userModifyRejectedReturnBitfield17UserModifyRejectedReturnBitfield17TradingSessionId() {
        return ((userModifyRejectedReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield17()}
     */
    public boolean userModifyRejectedReturnBitfield17UserModifyRejectedReturnBitfield17TradeThroughAlertType() {
        return ((userModifyRejectedReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield17()}
     */
    public boolean userModifyRejectedReturnBitfield17UserModifyRejectedReturnBitfield17SenderLocationId() {
        return ((userModifyRejectedReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield17()}
     */
    public boolean userModifyRejectedReturnBitfield17UserModifyRejectedReturnBitfield17FloorTraderAcronym() {
        return ((userModifyRejectedReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield17()}
     */
    public boolean userModifyRejectedReturnBitfield17UserModifyRejectedReturnBitfield17ExecLegCfiCode() {
        return ((userModifyRejectedReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield17()}
     */
    public boolean userModifyRejectedReturnBitfield17UserModifyRejectedReturnBitfield17CustOrderHandlingInst() {
        return ((userModifyRejectedReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield17() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet UserModifyRejected byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield18()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield18() {
        if (!hasUserModifyRejectedReturnBitfield18()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield18());
    }

    /**
     * User Modify Rejected Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield18()}
     */
    public boolean userModifyRejectedReturnBitfield18UserModifyRejectedReturnBitfield18Reserved1() {
        return (userModifyRejectedReturnBitfield18() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield18()}
     */
    public boolean userModifyRejectedReturnBitfield18UserModifyRejectedReturnBitfield18CrossInitiator() {
        return ((userModifyRejectedReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield18()}
     */
    public boolean userModifyRejectedReturnBitfield18UserModifyRejectedReturnBitfield18Subreason() {
        return ((userModifyRejectedReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield18()}
     */
    public boolean userModifyRejectedReturnBitfield18UserModifyRejectedReturnBitfield18CrossTradeFlag() {
        return ((userModifyRejectedReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield18()}
     */
    public boolean userModifyRejectedReturnBitfield18UserModifyRejectedReturnBitfield18Reserved16() {
        return ((userModifyRejectedReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield18()}
     */
    public boolean userModifyRejectedReturnBitfield18UserModifyRejectedReturnBitfield18Held() {
        return ((userModifyRejectedReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield18()}
     */
    public boolean userModifyRejectedReturnBitfield18UserModifyRejectedReturnBitfield18LocateBroker() {
        return ((userModifyRejectedReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield18()}
     */
    public boolean userModifyRejectedReturnBitfield18UserModifyRejectedReturnBitfield18Reserved128() {
        return ((userModifyRejectedReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield18() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield16() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet UserModifyRejected byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield19()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield19() {
        if (!hasUserModifyRejectedReturnBitfield19()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield19());
    }

    /**
     * User Modify Rejected Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield19()}
     */
    public boolean userModifyRejectedReturnBitfield19UserModifyRejectedReturnBitfield19FloorTradeTime() {
        return (userModifyRejectedReturnBitfield19() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield19()}
     */
    public boolean userModifyRejectedReturnBitfield19UserModifyRejectedReturnBitfield19EquityExDestination() {
        return ((userModifyRejectedReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield19()}
     */
    public boolean userModifyRejectedReturnBitfield19UserModifyRejectedReturnBitfield19CrossOnBehalfOfId() {
        return ((userModifyRejectedReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield19()}
     */
    public boolean userModifyRejectedReturnBitfield19UserModifyRejectedReturnBitfield19CmcSessions() {
        return ((userModifyRejectedReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield19()}
     */
    public boolean userModifyRejectedReturnBitfield19UserModifyRejectedReturnBitfield19IntraFirmTradeInd() {
        return ((userModifyRejectedReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield19()}
     */
    public boolean userModifyRejectedReturnBitfield19UserModifyRejectedReturnBitfield19CmcMatchQty() {
        return ((userModifyRejectedReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 19 Stop Px Type
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield19()}
     */
    public boolean userModifyRejectedReturnBitfield19UserModifyRejectedReturnBitfield19StopPxType() {
        return ((userModifyRejectedReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield19()}
     */
    public boolean userModifyRejectedReturnBitfield19UserModifyRejectedReturnBitfield19Reserved() {
        return ((userModifyRejectedReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield19() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield16() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield17() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet UserModifyRejected byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield20()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield20() {
        if (!hasUserModifyRejectedReturnBitfield20()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield20());
    }

    /**
     * User Modify Rejected Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield20()}
     */
    public boolean userModifyRejectedReturnBitfield20UserModifyRejectedReturnBitfield20Reserved1() {
        return (userModifyRejectedReturnBitfield20() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield20()}
     */
    public boolean userModifyRejectedReturnBitfield20UserModifyRejectedReturnBitfield20Reserved2() {
        return ((userModifyRejectedReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield20()}
     */
    public boolean userModifyRejectedReturnBitfield20UserModifyRejectedReturnBitfield20Reserved4() {
        return ((userModifyRejectedReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield20()}
     */
    public boolean userModifyRejectedReturnBitfield20UserModifyRejectedReturnBitfield20Reserved8() {
        return ((userModifyRejectedReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield20()}
     */
    public boolean userModifyRejectedReturnBitfield20UserModifyRejectedReturnBitfield20Reserved16() {
        return ((userModifyRejectedReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield20()}
     */
    public boolean userModifyRejectedReturnBitfield20UserModifyRejectedReturnBitfield20Reserved32() {
        return ((userModifyRejectedReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield20()}
     */
    public boolean userModifyRejectedReturnBitfield20UserModifyRejectedReturnBitfield20Reserved64() {
        return ((userModifyRejectedReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield20()}
     */
    public boolean userModifyRejectedReturnBitfield20UserModifyRejectedReturnBitfield20Reserved128() {
        return ((userModifyRejectedReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield20() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield16() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield17() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield18() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet UserModifyRejected byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedReturnBitfield21()} says it is not on the wire
     */
    public byte userModifyRejectedReturnBitfield21() {
        if (!hasUserModifyRejectedReturnBitfield21()) {
            throw new IllegalStateException("User Modify Rejected Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedReturnBitfield21());
    }

    /**
     * User Modify Rejected Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #userModifyRejectedReturnBitfield21()}
     */
    public boolean userModifyRejectedReturnBitfield21UserModifyRejectedReturnBitfield21Reserved1() {
        return (userModifyRejectedReturnBitfield21() & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #userModifyRejectedReturnBitfield21()}
     */
    public boolean userModifyRejectedReturnBitfield21UserModifyRejectedReturnBitfield21Reserved2() {
        return ((userModifyRejectedReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #userModifyRejectedReturnBitfield21()}
     */
    public boolean userModifyRejectedReturnBitfield21UserModifyRejectedReturnBitfield21Reserved4() {
        return ((userModifyRejectedReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #userModifyRejectedReturnBitfield21()}
     */
    public boolean userModifyRejectedReturnBitfield21UserModifyRejectedReturnBitfield21Reserved8() {
        return ((userModifyRejectedReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #userModifyRejectedReturnBitfield21()}
     */
    public boolean userModifyRejectedReturnBitfield21UserModifyRejectedReturnBitfield21Reserved16() {
        return ((userModifyRejectedReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #userModifyRejectedReturnBitfield21()}
     */
    public boolean userModifyRejectedReturnBitfield21UserModifyRejectedReturnBitfield21Reserved32() {
        return ((userModifyRejectedReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #userModifyRejectedReturnBitfield21()}
     */
    public boolean userModifyRejectedReturnBitfield21UserModifyRejectedReturnBitfield21Reserved64() {
        return ((userModifyRejectedReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #userModifyRejectedReturnBitfield21()}
     */
    public boolean userModifyRejectedReturnBitfield21UserModifyRejectedReturnBitfield21Reserved128() {
        return ((userModifyRejectedReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedReturnBitfield21() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield16() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield17() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield18() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield19() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield20() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossId() {
        return (numberOfReturnBitfields() >= 10L) && (hasUserModifyRejectedReturnBitfield10() && userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10CrossId());
    }

    /**
     * Corresponds to CrossID (548) in Cboe FIX. Day-unique identifier for the cross order chosen by the client. Characters in the ASCII range 33- 126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol and double quotes.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCrossId()} says it is not on the wire
     */
    public TextView crossId() {
        if (!hasCrossId()) {
            throw new IllegalStateException("Cross Id is not on the wire");
        }
        return crossIdView.wrap(buffer, offset + offsetOfCrossId());
    }

    private int offsetOfCrossId() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield16() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield17() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield18() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield19() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield20() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield21() ? 1 : 0);
    }

    /**
     * Gets whether {@link #allocQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAllocQty() {
        return (numberOfReturnBitfields() >= 10L) && (hasUserModifyRejectedReturnBitfield10() && userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10AllocQty());
    }

    /**
     * Alloc Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasAllocQty()} says it is not on the wire
     */
    public long allocQty() {
        if (!hasAllocQty()) {
            throw new IllegalStateException("Alloc Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfAllocQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfAllocQty() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield16() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield17() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield18() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield19() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield20() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield21() ? 1 : 0) + (hasCrossId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #giveUpFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasGiveUpFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasUserModifyRejectedReturnBitfield10() && userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10GiveUpFirmId());
    }

    /**
     * Give Up Firm Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasGiveUpFirmId()} says it is not on the wire
     */
    public TextView giveUpFirmId() {
        if (!hasGiveUpFirmId()) {
            throw new IllegalStateException("Give Up Firm Id is not on the wire");
        }
        return giveUpFirmIdView.wrap(buffer, offset + offsetOfGiveUpFirmId());
    }

    /**
     * Give Up Firm Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasGiveUpFirmId()} says it is not on the wire
     */
    public long giveUpFirmIdRaw() {
        if (!hasGiveUpFirmId()) {
            throw new IllegalStateException("Give Up Firm Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfGiveUpFirmId()) & 0xFFFFFFFFL);
    }

    private int offsetOfGiveUpFirmId() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield16() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield17() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield18() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield19() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield20() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield21() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasUserModifyRejectedReturnBitfield10() && userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10RoutingFirmId());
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
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield16() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield17() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield18() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield19() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield20() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield21() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossExclusionIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossExclusionIndicator() {
        return (numberOfReturnBitfields() >= 10L) && (hasUserModifyRejectedReturnBitfield10() && userModifyRejectedReturnBitfield10UserModifyRejectedReturnBitfield10CrossExclusionIndicator());
    }

    /**
     * Cross Exclusion Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #crossExclusionIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasCrossExclusionIndicator()} says it is not on the wire
     */
    public CrossExclusionIndicator crossExclusionIndicator() {
        return CrossExclusionIndicator.get(crossExclusionIndicatorRaw());
    }

    /**
     * Cross Exclusion Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCrossExclusionIndicator()} says it is not on the wire
     */
    public char crossExclusionIndicatorRaw() {
        if (!hasCrossExclusionIndicator()) {
            throw new IllegalStateException("Cross Exclusion Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCrossExclusionIndicator()) & 0xFF);
    }

    private int offsetOfCrossExclusionIndicator() {
        return 91 + (hasUserModifyRejectedReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield14() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield15() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield16() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield17() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield18() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield19() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield20() ? 1 : 0) + (hasUserModifyRejectedReturnBitfield21() ? 1 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        ModifyRejectReason modifyRejectReason = modifyRejectReason();
        if (modifyRejectReason == null) {
            builder.append(", modifyRejectReason=").append(modifyRejectReasonRaw());
        }
        else {
            builder.append(", modifyRejectReason=").append(modifyRejectReason.name());
        }
        builder.append(", text=").append(text());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasUserModifyRejectedReturnBitfield1()) {
            builder.append(", userModifyRejectedReturnBitfield1=").append(userModifyRejectedReturnBitfield1());
        }
        if (hasUserModifyRejectedReturnBitfield2()) {
            builder.append(", userModifyRejectedReturnBitfield2=").append(userModifyRejectedReturnBitfield2());
        }
        if (hasUserModifyRejectedReturnBitfield3()) {
            builder.append(", userModifyRejectedReturnBitfield3=").append(userModifyRejectedReturnBitfield3());
        }
        if (hasUserModifyRejectedReturnBitfield4()) {
            builder.append(", userModifyRejectedReturnBitfield4=").append(userModifyRejectedReturnBitfield4());
        }
        if (hasUserModifyRejectedReturnBitfield5()) {
            builder.append(", userModifyRejectedReturnBitfield5=").append(userModifyRejectedReturnBitfield5());
        }
        if (hasUserModifyRejectedReturnBitfield6()) {
            builder.append(", userModifyRejectedReturnBitfield6=").append(userModifyRejectedReturnBitfield6());
        }
        if (hasUserModifyRejectedReturnBitfield7()) {
            builder.append(", userModifyRejectedReturnBitfield7=").append(userModifyRejectedReturnBitfield7());
        }
        if (hasUserModifyRejectedReturnBitfield8()) {
            builder.append(", userModifyRejectedReturnBitfield8=").append(userModifyRejectedReturnBitfield8());
        }
        if (hasUserModifyRejectedReturnBitfield9()) {
            builder.append(", userModifyRejectedReturnBitfield9=").append(userModifyRejectedReturnBitfield9());
        }
        if (hasUserModifyRejectedReturnBitfield10()) {
            builder.append(", userModifyRejectedReturnBitfield10=").append(userModifyRejectedReturnBitfield10());
        }
        if (hasUserModifyRejectedReturnBitfield11()) {
            builder.append(", userModifyRejectedReturnBitfield11=").append(userModifyRejectedReturnBitfield11());
        }
        if (hasUserModifyRejectedReturnBitfield12()) {
            builder.append(", userModifyRejectedReturnBitfield12=").append(userModifyRejectedReturnBitfield12());
        }
        if (hasUserModifyRejectedReturnBitfield13()) {
            builder.append(", userModifyRejectedReturnBitfield13=").append(userModifyRejectedReturnBitfield13());
        }
        if (hasUserModifyRejectedReturnBitfield14()) {
            builder.append(", userModifyRejectedReturnBitfield14=").append(userModifyRejectedReturnBitfield14());
        }
        if (hasUserModifyRejectedReturnBitfield15()) {
            builder.append(", userModifyRejectedReturnBitfield15=").append(userModifyRejectedReturnBitfield15());
        }
        if (hasUserModifyRejectedReturnBitfield16()) {
            builder.append(", userModifyRejectedReturnBitfield16=").append(userModifyRejectedReturnBitfield16());
        }
        if (hasUserModifyRejectedReturnBitfield17()) {
            builder.append(", userModifyRejectedReturnBitfield17=").append(userModifyRejectedReturnBitfield17());
        }
        if (hasUserModifyRejectedReturnBitfield18()) {
            builder.append(", userModifyRejectedReturnBitfield18=").append(userModifyRejectedReturnBitfield18());
        }
        if (hasUserModifyRejectedReturnBitfield19()) {
            builder.append(", userModifyRejectedReturnBitfield19=").append(userModifyRejectedReturnBitfield19());
        }
        if (hasUserModifyRejectedReturnBitfield20()) {
            builder.append(", userModifyRejectedReturnBitfield20=").append(userModifyRejectedReturnBitfield20());
        }
        if (hasUserModifyRejectedReturnBitfield21()) {
            builder.append(", userModifyRejectedReturnBitfield21=").append(userModifyRejectedReturnBitfield21());
        }
        if (hasCrossId()) {
            builder.append(", crossId=").append(crossId());
        }
        if (hasAllocQty()) {
            builder.append(", allocQty=").append(allocQty());
        }
        if (hasGiveUpFirmId()) {
            builder.append(", giveUpFirmId=").append(giveUpFirmId());
        }
        if (hasRoutingFirmId()) {
            builder.append(", routingFirmId=").append(routingFirmId());
        }
        if (hasCrossExclusionIndicator()) {
            CrossExclusionIndicator crossExclusionIndicator = crossExclusionIndicator();
            if (crossExclusionIndicator == null) {
                builder.append(", crossExclusionIndicator=").append(crossExclusionIndicatorRaw());
            }
            else {
                builder.append(", crossExclusionIndicator=").append(crossExclusionIndicator.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
