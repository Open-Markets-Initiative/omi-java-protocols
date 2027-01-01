package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.messages.application;

import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.AlgorithmicIndicator;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.ClientId;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.ClientQualifiedRole;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.DeferralReason;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.ExecutorId;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.ExecutorQualifiedRole;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.InvestorQualifiedRole;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.ModifyRejectReason;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.OrderOrigination;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.PriceFormation;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums.WaiverType;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.types.Codec;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.types.Flyweight;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.types.Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_33.types.TextView;

/**
 * Represents the UserModifyRejectedV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * User Modify Rejected V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserModifyRejectedV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Modify Rejected V 2 Message";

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
     * Where {@link #userModifyRejectedV2ReturnBitfield1()} starts, from the message's start.
     */
    public static final int USER_MODIFY_REJECTED_V2_RETURN_BITFIELD_1_OFFSET = 91;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserModifyRejectedV2Message() {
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
        if (hasUserModifyRejectedV2ReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasUserModifyRejectedV2ReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasWaiverType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPriceFormation()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClientQualifiedRole()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClientId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasInvestorId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecutorId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderOrigination()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAlgorithmicIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDeferralReason()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasInvestorQualifiedRole()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecutorQualifiedRole()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the Bats match- ing engine (not the time the message was sent).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to ClOrdID (11) in Bats FIX. Day-unique ID chosen by the client. Characters in the ASCII range 33–126 are allowed, except for comma, semicolon, and pipe. If the ClOrdID matches a live order, the order will be rejected as duplicate. Note: Bats only enforces uniqueness of ClOrdID values among currently live orders. However, we strongly recommend that you keep your ClOrdID values day-unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Reason for a modify rejection. See Reason Codes (§ 8, p. 102) for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #modifyRejectReasonRaw()}
     */
    public ModifyRejectReason modifyRejectReason() {
        return ModifyRejectReason.get(modifyRejectReasonRaw());
    }

    /**
     * Reason for a modify rejection. See Reason Codes (§ 8, p. 102) for a list of possible reasons.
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
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield1()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield1() {
        if (!hasUserModifyRejectedV2ReturnBitfield1()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + USER_MODIFY_REJECTED_V2_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield1()}
     */
    public boolean userModifyRejectedV2ReturnBitfield1UserModifyRejectedV2ReturnBitfield1Side() {
        return (userModifyRejectedV2ReturnBitfield1() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield1()}
     */
    public boolean userModifyRejectedV2ReturnBitfield1UserModifyRejectedV2ReturnBitfield1PegDifference() {
        return ((userModifyRejectedV2ReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield1()}
     */
    public boolean userModifyRejectedV2ReturnBitfield1UserModifyRejectedV2ReturnBitfield1Price() {
        return ((userModifyRejectedV2ReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield1()}
     */
    public boolean userModifyRejectedV2ReturnBitfield1UserModifyRejectedV2ReturnBitfield1ExecInst() {
        return ((userModifyRejectedV2ReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield1()}
     */
    public boolean userModifyRejectedV2ReturnBitfield1UserModifyRejectedV2ReturnBitfield1OrdType() {
        return ((userModifyRejectedV2ReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield1()}
     */
    public boolean userModifyRejectedV2ReturnBitfield1UserModifyRejectedV2ReturnBitfield1TimeInForce() {
        return ((userModifyRejectedV2ReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield1()}
     */
    public boolean userModifyRejectedV2ReturnBitfield1UserModifyRejectedV2ReturnBitfield1MinQty() {
        return ((userModifyRejectedV2ReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield1()}
     */
    public boolean userModifyRejectedV2ReturnBitfield1UserModifyRejectedV2ReturnBitfield1MaxRemovePct() {
        return ((userModifyRejectedV2ReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield2()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield2() {
        if (!hasUserModifyRejectedV2ReturnBitfield2()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield2());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield2()}
     */
    public boolean userModifyRejectedV2ReturnBitfield2UserModifyRejectedV2ReturnBitfield2Symbol() {
        return (userModifyRejectedV2ReturnBitfield2() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield2()}
     */
    public boolean userModifyRejectedV2ReturnBitfield2UserModifyRejectedV2ReturnBitfield2SymbolSfx() {
        return ((userModifyRejectedV2ReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield2()}
     */
    public boolean userModifyRejectedV2ReturnBitfield2UserModifyRejectedV2ReturnBitfield2Currency() {
        return ((userModifyRejectedV2ReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield2()}
     */
    public boolean userModifyRejectedV2ReturnBitfield2UserModifyRejectedV2ReturnBitfield2IdSource() {
        return ((userModifyRejectedV2ReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield2()}
     */
    public boolean userModifyRejectedV2ReturnBitfield2UserModifyRejectedV2ReturnBitfield2SecurityId() {
        return ((userModifyRejectedV2ReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield2()}
     */
    public boolean userModifyRejectedV2ReturnBitfield2UserModifyRejectedV2ReturnBitfield2SecurityExchange() {
        return ((userModifyRejectedV2ReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield2()}
     */
    public boolean userModifyRejectedV2ReturnBitfield2UserModifyRejectedV2ReturnBitfield2Capacity() {
        return ((userModifyRejectedV2ReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 2 Reserved
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield2()}
     */
    public boolean userModifyRejectedV2ReturnBitfield2UserModifyRejectedV2ReturnBitfield2Reserved() {
        return ((userModifyRejectedV2ReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield2() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield3()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield3() {
        if (!hasUserModifyRejectedV2ReturnBitfield3()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield3());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield3()}
     */
    public boolean userModifyRejectedV2ReturnBitfield3UserModifyRejectedV2ReturnBitfield3Account() {
        return (userModifyRejectedV2ReturnBitfield3() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield3()}
     */
    public boolean userModifyRejectedV2ReturnBitfield3UserModifyRejectedV2ReturnBitfield3ClearingFirm() {
        return ((userModifyRejectedV2ReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield3()}
     */
    public boolean userModifyRejectedV2ReturnBitfield3UserModifyRejectedV2ReturnBitfield3ClearingAccount() {
        return ((userModifyRejectedV2ReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield3()}
     */
    public boolean userModifyRejectedV2ReturnBitfield3UserModifyRejectedV2ReturnBitfield3DisplayIndicator() {
        return ((userModifyRejectedV2ReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield3()}
     */
    public boolean userModifyRejectedV2ReturnBitfield3UserModifyRejectedV2ReturnBitfield3MaxFloor() {
        return ((userModifyRejectedV2ReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield3()}
     */
    public boolean userModifyRejectedV2ReturnBitfield3UserModifyRejectedV2ReturnBitfield3DiscretionAmount() {
        return ((userModifyRejectedV2ReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield3()}
     */
    public boolean userModifyRejectedV2ReturnBitfield3UserModifyRejectedV2ReturnBitfield3OrderQty() {
        return ((userModifyRejectedV2ReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 3 Prevent Participant Match
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield3()}
     */
    public boolean userModifyRejectedV2ReturnBitfield3UserModifyRejectedV2ReturnBitfield3PreventParticipantMatch() {
        return ((userModifyRejectedV2ReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield3() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield4()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield4() {
        if (!hasUserModifyRejectedV2ReturnBitfield4()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield4());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield4()}
     */
    public boolean userModifyRejectedV2ReturnBitfield4UserModifyRejectedV2ReturnBitfield4MaturityDate() {
        return (userModifyRejectedV2ReturnBitfield4() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield4()}
     */
    public boolean userModifyRejectedV2ReturnBitfield4UserModifyRejectedV2ReturnBitfield4StrikePrice() {
        return ((userModifyRejectedV2ReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield4()}
     */
    public boolean userModifyRejectedV2ReturnBitfield4UserModifyRejectedV2ReturnBitfield4PutOrCall() {
        return ((userModifyRejectedV2ReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield4()}
     */
    public boolean userModifyRejectedV2ReturnBitfield4UserModifyRejectedV2ReturnBitfield4OpenClose() {
        return ((userModifyRejectedV2ReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield4()}
     */
    public boolean userModifyRejectedV2ReturnBitfield4UserModifyRejectedV2ReturnBitfield4ClOrdIdBatch() {
        return ((userModifyRejectedV2ReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield4()}
     */
    public boolean userModifyRejectedV2ReturnBitfield4UserModifyRejectedV2ReturnBitfield4CorrectedSize() {
        return ((userModifyRejectedV2ReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield4()}
     */
    public boolean userModifyRejectedV2ReturnBitfield4UserModifyRejectedV2ReturnBitfield4PartyId() {
        return ((userModifyRejectedV2ReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield4()}
     */
    public boolean userModifyRejectedV2ReturnBitfield4UserModifyRejectedV2ReturnBitfield4AccessFee() {
        return ((userModifyRejectedV2ReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield4() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield5()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield5() {
        if (!hasUserModifyRejectedV2ReturnBitfield5()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield5());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield5()}
     */
    public boolean userModifyRejectedV2ReturnBitfield5UserModifyRejectedV2ReturnBitfield5OrigClOrdId() {
        return (userModifyRejectedV2ReturnBitfield5() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield5()}
     */
    public boolean userModifyRejectedV2ReturnBitfield5UserModifyRejectedV2ReturnBitfield5LeavesQty() {
        return ((userModifyRejectedV2ReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield5()}
     */
    public boolean userModifyRejectedV2ReturnBitfield5UserModifyRejectedV2ReturnBitfield5LastShares() {
        return ((userModifyRejectedV2ReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 5 Last Price
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield5()}
     */
    public boolean userModifyRejectedV2ReturnBitfield5UserModifyRejectedV2ReturnBitfield5LastPrice() {
        return ((userModifyRejectedV2ReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield5()}
     */
    public boolean userModifyRejectedV2ReturnBitfield5UserModifyRejectedV2ReturnBitfield5DisplayPrice() {
        return ((userModifyRejectedV2ReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield5()}
     */
    public boolean userModifyRejectedV2ReturnBitfield5UserModifyRejectedV2ReturnBitfield5WorkingPrice() {
        return ((userModifyRejectedV2ReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield5()}
     */
    public boolean userModifyRejectedV2ReturnBitfield5UserModifyRejectedV2ReturnBitfield5BaseLiquidityIndicator() {
        return ((userModifyRejectedV2ReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield5()}
     */
    public boolean userModifyRejectedV2ReturnBitfield5UserModifyRejectedV2ReturnBitfield5ExpireTime() {
        return ((userModifyRejectedV2ReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield5() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield6()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield6() {
        if (!hasUserModifyRejectedV2ReturnBitfield6()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield6());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield6()}
     */
    public boolean userModifyRejectedV2ReturnBitfield6UserModifyRejectedV2ReturnBitfield6SecondaryOrderId() {
        return (userModifyRejectedV2ReturnBitfield6() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield6()}
     */
    public boolean userModifyRejectedV2ReturnBitfield6UserModifyRejectedV2ReturnBitfield6Ccp() {
        return ((userModifyRejectedV2ReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield6()}
     */
    public boolean userModifyRejectedV2ReturnBitfield6UserModifyRejectedV2ReturnBitfield6ContraCapacity() {
        return ((userModifyRejectedV2ReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield6()}
     */
    public boolean userModifyRejectedV2ReturnBitfield6UserModifyRejectedV2ReturnBitfield6AttributedQuote() {
        return ((userModifyRejectedV2ReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield6()}
     */
    public boolean userModifyRejectedV2ReturnBitfield6UserModifyRejectedV2ReturnBitfield6ExtExecInst() {
        return ((userModifyRejectedV2ReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield6()}
     */
    public boolean userModifyRejectedV2ReturnBitfield6UserModifyRejectedV2ReturnBitfield6BulkOrderIds() {
        return ((userModifyRejectedV2ReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield6()}
     */
    public boolean userModifyRejectedV2ReturnBitfield6UserModifyRejectedV2ReturnBitfield6BulkRejectReasons() {
        return ((userModifyRejectedV2ReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield6()}
     */
    public boolean userModifyRejectedV2ReturnBitfield6UserModifyRejectedV2ReturnBitfield6PartyRole() {
        return ((userModifyRejectedV2ReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield6() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield7()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield7() {
        if (!hasUserModifyRejectedV2ReturnBitfield7()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield7());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield7()}
     */
    public boolean userModifyRejectedV2ReturnBitfield7UserModifyRejectedV2ReturnBitfield7SubLiquidityIndicator() {
        return (userModifyRejectedV2ReturnBitfield7() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield7()}
     */
    public boolean userModifyRejectedV2ReturnBitfield7UserModifyRejectedV2ReturnBitfield7TradeReportTypeReturn() {
        return ((userModifyRejectedV2ReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield7()}
     */
    public boolean userModifyRejectedV2ReturnBitfield7UserModifyRejectedV2ReturnBitfield7TradePublishIndReturn() {
        return ((userModifyRejectedV2ReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield7()}
     */
    public boolean userModifyRejectedV2ReturnBitfield7UserModifyRejectedV2ReturnBitfield7Text() {
        return ((userModifyRejectedV2ReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield7()}
     */
    public boolean userModifyRejectedV2ReturnBitfield7UserModifyRejectedV2ReturnBitfield7Bid() {
        return ((userModifyRejectedV2ReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield7()}
     */
    public boolean userModifyRejectedV2ReturnBitfield7UserModifyRejectedV2ReturnBitfield7Offer() {
        return ((userModifyRejectedV2ReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield7()}
     */
    public boolean userModifyRejectedV2ReturnBitfield7UserModifyRejectedV2ReturnBitfield7LargeSize() {
        return ((userModifyRejectedV2ReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield7()}
     */
    public boolean userModifyRejectedV2ReturnBitfield7UserModifyRejectedV2ReturnBitfield7LastMkt() {
        return ((userModifyRejectedV2ReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield7() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield8()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield8() {
        if (!hasUserModifyRejectedV2ReturnBitfield8()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield8());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield8()}
     */
    public boolean userModifyRejectedV2ReturnBitfield8UserModifyRejectedV2ReturnBitfield8FeeCode() {
        return (userModifyRejectedV2ReturnBitfield8() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield8()}
     */
    public boolean userModifyRejectedV2ReturnBitfield8UserModifyRejectedV2ReturnBitfield8EchoText() {
        return ((userModifyRejectedV2ReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield8()}
     */
    public boolean userModifyRejectedV2ReturnBitfield8UserModifyRejectedV2ReturnBitfield8StopPx() {
        return ((userModifyRejectedV2ReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield8()}
     */
    public boolean userModifyRejectedV2ReturnBitfield8UserModifyRejectedV2ReturnBitfield8RoutingInst() {
        return ((userModifyRejectedV2ReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield8()}
     */
    public boolean userModifyRejectedV2ReturnBitfield8UserModifyRejectedV2ReturnBitfield8RoutStrategy() {
        return ((userModifyRejectedV2ReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield8()}
     */
    public boolean userModifyRejectedV2ReturnBitfield8UserModifyRejectedV2ReturnBitfield8RouteDeliveryMethod() {
        return ((userModifyRejectedV2ReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield8()}
     */
    public boolean userModifyRejectedV2ReturnBitfield8UserModifyRejectedV2ReturnBitfield8ExDestination() {
        return ((userModifyRejectedV2ReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield8()}
     */
    public boolean userModifyRejectedV2ReturnBitfield8UserModifyRejectedV2ReturnBitfield8TradeReportRefId() {
        return ((userModifyRejectedV2ReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield8() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield9()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield9() {
        if (!hasUserModifyRejectedV2ReturnBitfield9()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield9());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield9()}
     */
    public boolean userModifyRejectedV2ReturnBitfield9UserModifyRejectedV2ReturnBitfield9MarketingFeeCode() {
        return (userModifyRejectedV2ReturnBitfield9() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield9()}
     */
    public boolean userModifyRejectedV2ReturnBitfield9UserModifyRejectedV2ReturnBitfield9TargetPartyId() {
        return ((userModifyRejectedV2ReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield9()}
     */
    public boolean userModifyRejectedV2ReturnBitfield9UserModifyRejectedV2ReturnBitfield9AuctionId() {
        return ((userModifyRejectedV2ReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield9()}
     */
    public boolean userModifyRejectedV2ReturnBitfield9UserModifyRejectedV2ReturnBitfield9OrderCategory() {
        return ((userModifyRejectedV2ReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield9()}
     */
    public boolean userModifyRejectedV2ReturnBitfield9UserModifyRejectedV2ReturnBitfield9LiquidityProvision() {
        return ((userModifyRejectedV2ReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield9()}
     */
    public boolean userModifyRejectedV2ReturnBitfield9UserModifyRejectedV2ReturnBitfield9CmtaNumber() {
        return ((userModifyRejectedV2ReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield9()}
     */
    public boolean userModifyRejectedV2ReturnBitfield9UserModifyRejectedV2ReturnBitfield9CrossType() {
        return ((userModifyRejectedV2ReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield9()}
     */
    public boolean userModifyRejectedV2ReturnBitfield9UserModifyRejectedV2ReturnBitfield9CrossPrioritization() {
        return ((userModifyRejectedV2ReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield9() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield10()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield10() {
        if (!hasUserModifyRejectedV2ReturnBitfield10()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield10());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield10()}
     */
    public boolean userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10CrossId() {
        return (userModifyRejectedV2ReturnBitfield10() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield10()}
     */
    public boolean userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10AllocQty() {
        return ((userModifyRejectedV2ReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield10()}
     */
    public boolean userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10GiveUpFirmId() {
        return ((userModifyRejectedV2ReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield10()}
     */
    public boolean userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10RoutingFirmId() {
        return ((userModifyRejectedV2ReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield10()}
     */
    public boolean userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10WaiverType() {
        return ((userModifyRejectedV2ReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield10()}
     */
    public boolean userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10CrossExclusionIndicator() {
        return ((userModifyRejectedV2ReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield10()}
     */
    public boolean userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10PriceFormation() {
        return ((userModifyRejectedV2ReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield10()}
     */
    public boolean userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10ClientQualifiedRole() {
        return ((userModifyRejectedV2ReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield10() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield11()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield11() {
        if (!hasUserModifyRejectedV2ReturnBitfield11()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield11());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield11()}
     */
    public boolean userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11ClientId() {
        return (userModifyRejectedV2ReturnBitfield11() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield11()}
     */
    public boolean userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11InvestorId() {
        return ((userModifyRejectedV2ReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield11()}
     */
    public boolean userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11ExecutorId() {
        return ((userModifyRejectedV2ReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield11()}
     */
    public boolean userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11OrderOrigination() {
        return ((userModifyRejectedV2ReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 11 Algorithmic Indicator
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield11()}
     */
    public boolean userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11AlgorithmicIndicator() {
        return ((userModifyRejectedV2ReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield11()}
     */
    public boolean userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11DeferralReason() {
        return ((userModifyRejectedV2ReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield11()}
     */
    public boolean userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11InvestorQualifiedRole() {
        return ((userModifyRejectedV2ReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield11()}
     */
    public boolean userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11ExecutorQualifiedRole() {
        return ((userModifyRejectedV2ReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield11() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield12()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield12() {
        if (!hasUserModifyRejectedV2ReturnBitfield12()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield12());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield12()}
     */
    public boolean userModifyRejectedV2ReturnBitfield12UserModifyRejectedV2ReturnBitfield12CtiCode() {
        return (userModifyRejectedV2ReturnBitfield12() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield12()}
     */
    public boolean userModifyRejectedV2ReturnBitfield12UserModifyRejectedV2ReturnBitfield12ManualOrderIndicator() {
        return ((userModifyRejectedV2ReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield12()}
     */
    public boolean userModifyRejectedV2ReturnBitfield12UserModifyRejectedV2ReturnBitfield12OperatorId() {
        return ((userModifyRejectedV2ReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield12()}
     */
    public boolean userModifyRejectedV2ReturnBitfield12UserModifyRejectedV2ReturnBitfield12TradeDate() {
        return ((userModifyRejectedV2ReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 12 Variance Price
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield12()}
     */
    public boolean userModifyRejectedV2ReturnBitfield12UserModifyRejectedV2ReturnBitfield12VariancePrice() {
        return ((userModifyRejectedV2ReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 12 Variance Size
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield12()}
     */
    public boolean userModifyRejectedV2ReturnBitfield12UserModifyRejectedV2ReturnBitfield12VarianceSize() {
        return ((userModifyRejectedV2ReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 12 Orig Symbol Id
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield12()}
     */
    public boolean userModifyRejectedV2ReturnBitfield12UserModifyRejectedV2ReturnBitfield12OrigSymbolId() {
        return ((userModifyRejectedV2ReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 12 Orig Tas Price
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield12()}
     */
    public boolean userModifyRejectedV2ReturnBitfield12UserModifyRejectedV2ReturnBitfield12OrigTasPrice() {
        return ((userModifyRejectedV2ReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield12() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield13()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield13() {
        if (!hasUserModifyRejectedV2ReturnBitfield13()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield13());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield13()}
     */
    public boolean userModifyRejectedV2ReturnBitfield13UserModifyRejectedV2ReturnBitfield13CumQty() {
        return (userModifyRejectedV2ReturnBitfield13() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield13()}
     */
    public boolean userModifyRejectedV2ReturnBitfield13UserModifyRejectedV2ReturnBitfield13DayOrderQty() {
        return ((userModifyRejectedV2ReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield13()}
     */
    public boolean userModifyRejectedV2ReturnBitfield13UserModifyRejectedV2ReturnBitfield13DayCumQty() {
        return ((userModifyRejectedV2ReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield13()}
     */
    public boolean userModifyRejectedV2ReturnBitfield13UserModifyRejectedV2ReturnBitfield13AvgPx() {
        return ((userModifyRejectedV2ReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield13()}
     */
    public boolean userModifyRejectedV2ReturnBitfield13UserModifyRejectedV2ReturnBitfield13DayAvgPx() {
        return ((userModifyRejectedV2ReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield13()}
     */
    public boolean userModifyRejectedV2ReturnBitfield13UserModifyRejectedV2ReturnBitfield13PendingStatus() {
        return ((userModifyRejectedV2ReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield13()}
     */
    public boolean userModifyRejectedV2ReturnBitfield13UserModifyRejectedV2ReturnBitfield13DrillThruProtection() {
        return ((userModifyRejectedV2ReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield13()}
     */
    public boolean userModifyRejectedV2ReturnBitfield13UserModifyRejectedV2ReturnBitfield13MultilegReportingType() {
        return ((userModifyRejectedV2ReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield13() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #userModifyRejectedV2ReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasUserModifyRejectedV2ReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet UserModifyRejectedV2 byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasUserModifyRejectedV2ReturnBitfield14()} says it is not on the wire
     */
    public byte userModifyRejectedV2ReturnBitfield14() {
        if (!hasUserModifyRejectedV2ReturnBitfield14()) {
            throw new IllegalStateException("User Modify Rejected V 2 Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfUserModifyRejectedV2ReturnBitfield14());
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #userModifyRejectedV2ReturnBitfield14()}
     */
    public boolean userModifyRejectedV2ReturnBitfield14UserModifyRejectedV2ReturnBitfield14LegCfiCode() {
        return (userModifyRejectedV2ReturnBitfield14() & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #userModifyRejectedV2ReturnBitfield14()}
     */
    public boolean userModifyRejectedV2ReturnBitfield14UserModifyRejectedV2ReturnBitfield14LegMaturityDate() {
        return ((userModifyRejectedV2ReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #userModifyRejectedV2ReturnBitfield14()}
     */
    public boolean userModifyRejectedV2ReturnBitfield14UserModifyRejectedV2ReturnBitfield14LegStrikePrice() {
        return ((userModifyRejectedV2ReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 14 Reserved 8
     *
     * @return bit 3 of {@link #userModifyRejectedV2ReturnBitfield14()}
     */
    public boolean userModifyRejectedV2ReturnBitfield14UserModifyRejectedV2ReturnBitfield14Reserved8() {
        return ((userModifyRejectedV2ReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #userModifyRejectedV2ReturnBitfield14()}
     */
    public boolean userModifyRejectedV2ReturnBitfield14UserModifyRejectedV2ReturnBitfield14SecondaryExecId() {
        return ((userModifyRejectedV2ReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 14 Reserved 32
     *
     * @return bit 5 of {@link #userModifyRejectedV2ReturnBitfield14()}
     */
    public boolean userModifyRejectedV2ReturnBitfield14UserModifyRejectedV2ReturnBitfield14Reserved32() {
        return ((userModifyRejectedV2ReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 14 Reserved 64
     *
     * @return bit 6 of {@link #userModifyRejectedV2ReturnBitfield14()}
     */
    public boolean userModifyRejectedV2ReturnBitfield14UserModifyRejectedV2ReturnBitfield14Reserved64() {
        return ((userModifyRejectedV2ReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * User Modify Rejected V 2 Return Bitfield 14 Reserved 128
     *
     * @return bit 7 of {@link #userModifyRejectedV2ReturnBitfield14()}
     */
    public boolean userModifyRejectedV2ReturnBitfield14UserModifyRejectedV2ReturnBitfield14Reserved128() {
        return ((userModifyRejectedV2ReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfUserModifyRejectedV2ReturnBitfield14() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #waiverType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasWaiverType() {
        return (numberOfReturnBitfields() >= 10L) && (hasUserModifyRejectedV2ReturnBitfield10() && userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10WaiverType());
    }

    /**
     * Waiver Type
     *
     * @return the value, or null when the protocol declares none for {@link #waiverTypeRaw()}
     * @throws IllegalStateException when {@link #hasWaiverType()} says it is not on the wire
     */
    public WaiverType waiverType() {
        return WaiverType.get(waiverTypeRaw());
    }

    /**
     * Waiver Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasWaiverType()} says it is not on the wire
     */
    public char waiverTypeRaw() {
        if (!hasWaiverType()) {
            throw new IllegalStateException("Waiver Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfWaiverType()) & 0xFF);
    }

    private int offsetOfWaiverType() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceFormation()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceFormation() {
        return (numberOfReturnBitfields() >= 10L) && (hasUserModifyRejectedV2ReturnBitfield10() && userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10PriceFormation());
    }

    /**
     * Price Formation
     *
     * @return the value, or null when the protocol declares none for {@link #priceFormationRaw()}
     * @throws IllegalStateException when {@link #hasPriceFormation()} says it is not on the wire
     */
    public PriceFormation priceFormation() {
        return PriceFormation.get(priceFormationRaw());
    }

    /**
     * Price Formation
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasPriceFormation()} says it is not on the wire
     */
    public char priceFormationRaw() {
        if (!hasPriceFormation()) {
            throw new IllegalStateException("Price Formation is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfPriceFormation()) & 0xFF);
    }

    private int offsetOfPriceFormation() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0) + (hasWaiverType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clientQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientQualifiedRole() {
        return (numberOfReturnBitfields() >= 10L) && (hasUserModifyRejectedV2ReturnBitfield10() && userModifyRejectedV2ReturnBitfield10UserModifyRejectedV2ReturnBitfield10ClientQualifiedRole());
    }

    /**
     * Client Qualified Role
     *
     * @return the value, or null when the protocol declares none for {@link #clientQualifiedRoleRaw()}
     * @throws IllegalStateException when {@link #hasClientQualifiedRole()} says it is not on the wire
     */
    public ClientQualifiedRole clientQualifiedRole() {
        return ClientQualifiedRole.get(clientQualifiedRoleRaw());
    }

    /**
     * Client Qualified Role
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasClientQualifiedRole()} says it is not on the wire
     */
    public short clientQualifiedRoleRaw() {
        if (!hasClientQualifiedRole()) {
            throw new IllegalStateException("Client Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfClientQualifiedRole()) & 0xFF);
    }

    private int offsetOfClientQualifiedRole() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasPriceFormation() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clientId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientId() {
        return (numberOfReturnBitfields() >= 11L) && (hasUserModifyRejectedV2ReturnBitfield11() && userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11ClientId());
    }

    /**
     * Client Id
     *
     * @return the value, or null when the protocol declares none for {@link #clientIdRaw()}
     * @throws IllegalStateException when {@link #hasClientId()} says it is not on the wire
     */
    public ClientId clientId() {
        return ClientId.get(clientIdRaw());
    }

    /**
     * Client Id
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasClientId()} says it is not on the wire
     */
    public long clientIdRaw() {
        if (!hasClientId()) {
            throw new IllegalStateException("Client Id is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfClientId()) & 0xFFFFFFFFL;
    }

    private int offsetOfClientId() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorId() {
        return (numberOfReturnBitfields() >= 11L) && (hasUserModifyRejectedV2ReturnBitfield11() && userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11InvestorId());
    }

    /**
     * Investor Id
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasInvestorId()} says it is not on the wire
     */
    public long investorId() {
        if (!hasInvestorId()) {
            throw new IllegalStateException("Investor Id is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfInvestorId()) & 0xFFFFFFFFL;
    }

    private int offsetOfInvestorId() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #executorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorId() {
        return (numberOfReturnBitfields() >= 11L) && (hasUserModifyRejectedV2ReturnBitfield11() && userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11ExecutorId());
    }

    /**
     * Executor Id
     *
     * @return the value, or null when the protocol declares none for {@link #executorIdRaw()}
     * @throws IllegalStateException when {@link #hasExecutorId()} says it is not on the wire
     */
    public ExecutorId executorId() {
        return ExecutorId.get(executorIdRaw());
    }

    /**
     * Executor Id
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExecutorId()} says it is not on the wire
     */
    public long executorIdRaw() {
        if (!hasExecutorId()) {
            throw new IllegalStateException("Executor Id is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfExecutorId()) & 0xFFFFFFFFL;
    }

    private int offsetOfExecutorId() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderOrigination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigination() {
        return (numberOfReturnBitfields() >= 11L) && (hasUserModifyRejectedV2ReturnBitfield11() && userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11OrderOrigination());
    }

    /**
     * Order Origination
     *
     * @return the value, or null when the protocol declares none for {@link #orderOriginationRaw()}
     * @throws IllegalStateException when {@link #hasOrderOrigination()} says it is not on the wire
     */
    public OrderOrigination orderOrigination() {
        return OrderOrigination.get(orderOriginationRaw());
    }

    /**
     * Order Origination
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrderOrigination()} says it is not on the wire
     */
    public char orderOriginationRaw() {
        if (!hasOrderOrigination()) {
            throw new IllegalStateException("Order Origination is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOrderOrigination()) & 0xFF);
    }

    private int offsetOfOrderOrigination() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #algorithmicIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAlgorithmicIndicator() {
        return (numberOfReturnBitfields() >= 11L) && (hasUserModifyRejectedV2ReturnBitfield11() && userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11AlgorithmicIndicator());
    }

    /**
     * Algorithmic Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasAlgorithmicIndicator()} says it is not on the wire
     */
    public AlgorithmicIndicator algorithmicIndicator() {
        return AlgorithmicIndicator.get(algorithmicIndicatorRaw());
    }

    /**
     * Algorithmic Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAlgorithmicIndicator()} says it is not on the wire
     */
    public char algorithmicIndicatorRaw() {
        if (!hasAlgorithmicIndicator()) {
            throw new IllegalStateException("Algorithmic Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAlgorithmicIndicator()) & 0xFF);
    }

    private int offsetOfAlgorithmicIndicator() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #deferralReason()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDeferralReason() {
        return (numberOfReturnBitfields() >= 11L) && (hasUserModifyRejectedV2ReturnBitfield11() && userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11DeferralReason());
    }

    /**
     * Deferral Reason
     *
     * @return the value, or null when the protocol declares none for {@link #deferralReasonRaw()}
     * @throws IllegalStateException when {@link #hasDeferralReason()} says it is not on the wire
     */
    public DeferralReason deferralReason() {
        return DeferralReason.get(deferralReasonRaw());
    }

    /**
     * Deferral Reason
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasDeferralReason()} says it is not on the wire
     */
    public char deferralReasonRaw() {
        if (!hasDeferralReason()) {
            throw new IllegalStateException("Deferral Reason is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfDeferralReason()) & 0xFF);
    }

    private int offsetOfDeferralReason() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorQualifiedRole() {
        return (numberOfReturnBitfields() >= 11L) && (hasUserModifyRejectedV2ReturnBitfield11() && userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11InvestorQualifiedRole());
    }

    /**
     * Investor Qualified Role
     *
     * @return the value, or null when the protocol declares none for {@link #investorQualifiedRoleRaw()}
     * @throws IllegalStateException when {@link #hasInvestorQualifiedRole()} says it is not on the wire
     */
    public InvestorQualifiedRole investorQualifiedRole() {
        return InvestorQualifiedRole.get(investorQualifiedRoleRaw());
    }

    /**
     * Investor Qualified Role
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasInvestorQualifiedRole()} says it is not on the wire
     */
    public short investorQualifiedRoleRaw() {
        if (!hasInvestorQualifiedRole()) {
            throw new IllegalStateException("Investor Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfInvestorQualifiedRole()) & 0xFF);
    }

    private int offsetOfInvestorQualifiedRole() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasDeferralReason() ? 1 : 0);
    }

    /**
     * Gets whether {@link #executorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorQualifiedRole() {
        return (numberOfReturnBitfields() >= 11L) && (hasUserModifyRejectedV2ReturnBitfield11() && userModifyRejectedV2ReturnBitfield11UserModifyRejectedV2ReturnBitfield11ExecutorQualifiedRole());
    }

    /**
     * Executor Qualified Role
     *
     * @return the value, or null when the protocol declares none for {@link #executorQualifiedRoleRaw()}
     * @throws IllegalStateException when {@link #hasExecutorQualifiedRole()} says it is not on the wire
     */
    public ExecutorQualifiedRole executorQualifiedRole() {
        return ExecutorQualifiedRole.get(executorQualifiedRoleRaw());
    }

    /**
     * Executor Qualified Role
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExecutorQualifiedRole()} says it is not on the wire
     */
    public short executorQualifiedRoleRaw() {
        if (!hasExecutorQualifiedRole()) {
            throw new IllegalStateException("Executor Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfExecutorQualifiedRole()) & 0xFF);
    }

    private int offsetOfExecutorQualifiedRole() {
        return 91 + (hasUserModifyRejectedV2ReturnBitfield1() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield2() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield3() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield4() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield5() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield6() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield7() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield8() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield9() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield10() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield11() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield12() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield13() ? 1 : 0) + (hasUserModifyRejectedV2ReturnBitfield14() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasDeferralReason() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0);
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
        if (hasUserModifyRejectedV2ReturnBitfield1()) {
            builder.append(", userModifyRejectedV2ReturnBitfield1=").append(userModifyRejectedV2ReturnBitfield1());
        }
        if (hasUserModifyRejectedV2ReturnBitfield2()) {
            builder.append(", userModifyRejectedV2ReturnBitfield2=").append(userModifyRejectedV2ReturnBitfield2());
        }
        if (hasUserModifyRejectedV2ReturnBitfield3()) {
            builder.append(", userModifyRejectedV2ReturnBitfield3=").append(userModifyRejectedV2ReturnBitfield3());
        }
        if (hasUserModifyRejectedV2ReturnBitfield4()) {
            builder.append(", userModifyRejectedV2ReturnBitfield4=").append(userModifyRejectedV2ReturnBitfield4());
        }
        if (hasUserModifyRejectedV2ReturnBitfield5()) {
            builder.append(", userModifyRejectedV2ReturnBitfield5=").append(userModifyRejectedV2ReturnBitfield5());
        }
        if (hasUserModifyRejectedV2ReturnBitfield6()) {
            builder.append(", userModifyRejectedV2ReturnBitfield6=").append(userModifyRejectedV2ReturnBitfield6());
        }
        if (hasUserModifyRejectedV2ReturnBitfield7()) {
            builder.append(", userModifyRejectedV2ReturnBitfield7=").append(userModifyRejectedV2ReturnBitfield7());
        }
        if (hasUserModifyRejectedV2ReturnBitfield8()) {
            builder.append(", userModifyRejectedV2ReturnBitfield8=").append(userModifyRejectedV2ReturnBitfield8());
        }
        if (hasUserModifyRejectedV2ReturnBitfield9()) {
            builder.append(", userModifyRejectedV2ReturnBitfield9=").append(userModifyRejectedV2ReturnBitfield9());
        }
        if (hasUserModifyRejectedV2ReturnBitfield10()) {
            builder.append(", userModifyRejectedV2ReturnBitfield10=").append(userModifyRejectedV2ReturnBitfield10());
        }
        if (hasUserModifyRejectedV2ReturnBitfield11()) {
            builder.append(", userModifyRejectedV2ReturnBitfield11=").append(userModifyRejectedV2ReturnBitfield11());
        }
        if (hasUserModifyRejectedV2ReturnBitfield12()) {
            builder.append(", userModifyRejectedV2ReturnBitfield12=").append(userModifyRejectedV2ReturnBitfield12());
        }
        if (hasUserModifyRejectedV2ReturnBitfield13()) {
            builder.append(", userModifyRejectedV2ReturnBitfield13=").append(userModifyRejectedV2ReturnBitfield13());
        }
        if (hasUserModifyRejectedV2ReturnBitfield14()) {
            builder.append(", userModifyRejectedV2ReturnBitfield14=").append(userModifyRejectedV2ReturnBitfield14());
        }
        if (hasWaiverType()) {
            WaiverType waiverType = waiverType();
            if (waiverType == null) {
                builder.append(", waiverType=").append(waiverTypeRaw());
            }
            else {
                builder.append(", waiverType=").append(waiverType.name());
            }
        }
        if (hasPriceFormation()) {
            PriceFormation priceFormation = priceFormation();
            if (priceFormation == null) {
                builder.append(", priceFormation=").append(priceFormationRaw());
            }
            else {
                builder.append(", priceFormation=").append(priceFormation.name());
            }
        }
        if (hasClientQualifiedRole()) {
            ClientQualifiedRole clientQualifiedRole = clientQualifiedRole();
            if (clientQualifiedRole == null) {
                builder.append(", clientQualifiedRole=").append(clientQualifiedRoleRaw());
            }
            else {
                builder.append(", clientQualifiedRole=").append(clientQualifiedRole.name());
            }
        }
        if (hasClientId()) {
            ClientId clientId = clientId();
            if (clientId == null) {
                builder.append(", clientId=").append(clientIdRaw());
            }
            else {
                builder.append(", clientId=").append(clientId.name());
            }
        }
        if (hasInvestorId()) {
            builder.append(", investorId=").append(investorId());
        }
        if (hasExecutorId()) {
            ExecutorId executorId = executorId();
            if (executorId == null) {
                builder.append(", executorId=").append(executorIdRaw());
            }
            else {
                builder.append(", executorId=").append(executorId.name());
            }
        }
        if (hasOrderOrigination()) {
            OrderOrigination orderOrigination = orderOrigination();
            if (orderOrigination == null) {
                builder.append(", orderOrigination=").append(orderOriginationRaw());
            }
            else {
                builder.append(", orderOrigination=").append(orderOrigination.name());
            }
        }
        if (hasAlgorithmicIndicator()) {
            AlgorithmicIndicator algorithmicIndicator = algorithmicIndicator();
            if (algorithmicIndicator == null) {
                builder.append(", algorithmicIndicator=").append(algorithmicIndicatorRaw());
            }
            else {
                builder.append(", algorithmicIndicator=").append(algorithmicIndicator.name());
            }
        }
        if (hasDeferralReason()) {
            DeferralReason deferralReason = deferralReason();
            if (deferralReason == null) {
                builder.append(", deferralReason=").append(deferralReasonRaw());
            }
            else {
                builder.append(", deferralReason=").append(deferralReason.name());
            }
        }
        if (hasInvestorQualifiedRole()) {
            InvestorQualifiedRole investorQualifiedRole = investorQualifiedRole();
            if (investorQualifiedRole == null) {
                builder.append(", investorQualifiedRole=").append(investorQualifiedRoleRaw());
            }
            else {
                builder.append(", investorQualifiedRole=").append(investorQualifiedRole.name());
            }
        }
        if (hasExecutorQualifiedRole()) {
            ExecutorQualifiedRole executorQualifiedRole = executorQualifiedRole();
            if (executorQualifiedRole == null) {
                builder.append(", executorQualifiedRole=").append(executorQualifiedRoleRaw());
            }
            else {
                builder.append(", executorQualifiedRole=").append(executorQualifiedRole.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
