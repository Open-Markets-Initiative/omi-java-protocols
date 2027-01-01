package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.CancelRejectReason;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.Capacity;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.CtiCode;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.CustOrderHandlingInst;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.OpenClose;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.OrdType;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.Side;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.TimeInForce;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.TextView;

/**
 * Represents the CancelRejectedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Cancel Rejected Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Rejected Message";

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
     * Where {@link #cancelRejectReason()} starts, from the message's start.
     */
    public static final int CANCEL_REJECT_REASON_OFFSET = 28;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 29;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 90;

    /**
     * Where {@link #cancelRejectedReturnBitfield1()} starts, from the message's start.
     */
    public static final int CANCEL_REJECTED_RETURN_BITFIELD_1_OFFSET = 91;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView oeoidView = new TextView(18, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelRejectedMessage() {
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
        if (hasCancelRejectedReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSide()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrdType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTimeInForce()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMinQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbolLong()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCapacity()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMaturityDate()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOpenClose()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExpireTime()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStopPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCmtaNumber()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCtiCode()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasManualOrderIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOeoid()) {
            length += 18;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCustOrderHandlingInst()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the CFE Matching Engine (not the time the message was sent).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to ClOrdID (11) in CFE FIX. Unique ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe. A leading tilde (~) cannot be sent on any ClOrdId and will result in a reject. These are reserved for internal use by CFE and could be received as a result of a system-generated ClOrdId. If the ClOrdID matches a live order, the order will be rejected as duplicate. Sent to the OCC in the Order ID field. Note: CFE only enforces uniqueness of ClOrdID values among currently live orders, which includes long-lived GTC and GTD orders. However, we strongly recommend that you keep your ClOrdID values unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * See ‘Section 8 – Reason Codes’ for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #cancelRejectReasonRaw()}
     */
    public CancelRejectReason cancelRejectReason() {
        return CancelRejectReason.get(cancelRejectReasonRaw());
    }

    /**
     * See ‘Section 8 – Reason Codes’ for a list of possible reasons.
     *
     * @return the value as it was sent
     */
    public char cancelRejectReasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_REJECT_REASON_OFFSET) & 0xFF);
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
     * Gets whether {@link #cancelRejectedReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet CancelRejected byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield1()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield1() {
        if (!hasCancelRejectedReturnBitfield1()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + CANCEL_REJECTED_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Cancel Rejected Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield1()}
     */
    public boolean cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1Side() {
        return (cancelRejectedReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield1()}
     */
    public boolean cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1PegDifference() {
        return ((cancelRejectedReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield1()}
     */
    public boolean cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1Price() {
        return ((cancelRejectedReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield1()}
     */
    public boolean cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1ExecInst() {
        return ((cancelRejectedReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield1()}
     */
    public boolean cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1OrdType() {
        return ((cancelRejectedReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield1()}
     */
    public boolean cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1TimeInForce() {
        return ((cancelRejectedReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield1()}
     */
    public boolean cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1MinQty() {
        return ((cancelRejectedReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield1()}
     */
    public boolean cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1MaxRemovePct() {
        return ((cancelRejectedReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet CancelRejected byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield2()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield2() {
        if (!hasCancelRejectedReturnBitfield2()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield2());
    }

    /**
     * Cancel Rejected Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield2()}
     */
    public boolean cancelRejectedReturnBitfield2CancelRejectedReturnBitfield2Symbol() {
        return (cancelRejectedReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield2()}
     */
    public boolean cancelRejectedReturnBitfield2CancelRejectedReturnBitfield2SymbolSfx() {
        return ((cancelRejectedReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield2()}
     */
    public boolean cancelRejectedReturnBitfield2CancelRejectedReturnBitfield2Currency() {
        return ((cancelRejectedReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield2()}
     */
    public boolean cancelRejectedReturnBitfield2CancelRejectedReturnBitfield2IdSource() {
        return ((cancelRejectedReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield2()}
     */
    public boolean cancelRejectedReturnBitfield2CancelRejectedReturnBitfield2SecurityId() {
        return ((cancelRejectedReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield2()}
     */
    public boolean cancelRejectedReturnBitfield2CancelRejectedReturnBitfield2SecurityExchange() {
        return ((cancelRejectedReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield2()}
     */
    public boolean cancelRejectedReturnBitfield2CancelRejectedReturnBitfield2Capacity() {
        return ((cancelRejectedReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 2 Reserved
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield2()}
     */
    public boolean cancelRejectedReturnBitfield2CancelRejectedReturnBitfield2Reserved() {
        return ((cancelRejectedReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield2() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet CancelRejected byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield3()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield3() {
        if (!hasCancelRejectedReturnBitfield3()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield3());
    }

    /**
     * Cancel Rejected Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield3()}
     */
    public boolean cancelRejectedReturnBitfield3CancelRejectedReturnBitfield3Account() {
        return (cancelRejectedReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield3()}
     */
    public boolean cancelRejectedReturnBitfield3CancelRejectedReturnBitfield3ClearingFirm() {
        return ((cancelRejectedReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield3()}
     */
    public boolean cancelRejectedReturnBitfield3CancelRejectedReturnBitfield3ClearingAccount() {
        return ((cancelRejectedReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield3()}
     */
    public boolean cancelRejectedReturnBitfield3CancelRejectedReturnBitfield3DisplayIndicator() {
        return ((cancelRejectedReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield3()}
     */
    public boolean cancelRejectedReturnBitfield3CancelRejectedReturnBitfield3MaxFloor() {
        return ((cancelRejectedReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield3()}
     */
    public boolean cancelRejectedReturnBitfield3CancelRejectedReturnBitfield3DiscretionAmount() {
        return ((cancelRejectedReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield3()}
     */
    public boolean cancelRejectedReturnBitfield3CancelRejectedReturnBitfield3OrderQty() {
        return ((cancelRejectedReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield3()}
     */
    public boolean cancelRejectedReturnBitfield3CancelRejectedReturnBitfield3PreventMatch() {
        return ((cancelRejectedReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield3() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet CancelRejected byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield4()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield4() {
        if (!hasCancelRejectedReturnBitfield4()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield4());
    }

    /**
     * Cancel Rejected Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield4()}
     */
    public boolean cancelRejectedReturnBitfield4CancelRejectedReturnBitfield4MaturityDate() {
        return (cancelRejectedReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield4()}
     */
    public boolean cancelRejectedReturnBitfield4CancelRejectedReturnBitfield4StrikePrice() {
        return ((cancelRejectedReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield4()}
     */
    public boolean cancelRejectedReturnBitfield4CancelRejectedReturnBitfield4PutOrCall() {
        return ((cancelRejectedReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield4()}
     */
    public boolean cancelRejectedReturnBitfield4CancelRejectedReturnBitfield4OpenClose() {
        return ((cancelRejectedReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield4()}
     */
    public boolean cancelRejectedReturnBitfield4CancelRejectedReturnBitfield4ClOrdIdBatch() {
        return ((cancelRejectedReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield4()}
     */
    public boolean cancelRejectedReturnBitfield4CancelRejectedReturnBitfield4CorrectedSize() {
        return ((cancelRejectedReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield4()}
     */
    public boolean cancelRejectedReturnBitfield4CancelRejectedReturnBitfield4PartyId() {
        return ((cancelRejectedReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield4()}
     */
    public boolean cancelRejectedReturnBitfield4CancelRejectedReturnBitfield4AccessFee() {
        return ((cancelRejectedReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield4() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet CancelRejected byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield5()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield5() {
        if (!hasCancelRejectedReturnBitfield5()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield5());
    }

    /**
     * Cancel Rejected Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield5()}
     */
    public boolean cancelRejectedReturnBitfield5CancelRejectedReturnBitfield5OrigClOrdId() {
        return (cancelRejectedReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield5()}
     */
    public boolean cancelRejectedReturnBitfield5CancelRejectedReturnBitfield5LeavesQty() {
        return ((cancelRejectedReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield5()}
     */
    public boolean cancelRejectedReturnBitfield5CancelRejectedReturnBitfield5LastShares() {
        return ((cancelRejectedReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield5()}
     */
    public boolean cancelRejectedReturnBitfield5CancelRejectedReturnBitfield5LastPx() {
        return ((cancelRejectedReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield5()}
     */
    public boolean cancelRejectedReturnBitfield5CancelRejectedReturnBitfield5DisplayPrice() {
        return ((cancelRejectedReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield5()}
     */
    public boolean cancelRejectedReturnBitfield5CancelRejectedReturnBitfield5WorkingPrice() {
        return ((cancelRejectedReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield5()}
     */
    public boolean cancelRejectedReturnBitfield5CancelRejectedReturnBitfield5BaseLiquidityIndicator() {
        return ((cancelRejectedReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield5()}
     */
    public boolean cancelRejectedReturnBitfield5CancelRejectedReturnBitfield5ExpireTime() {
        return ((cancelRejectedReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield5() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet CancelRejected byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield6()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield6() {
        if (!hasCancelRejectedReturnBitfield6()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield6());
    }

    /**
     * Cancel Rejected Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield6()}
     */
    public boolean cancelRejectedReturnBitfield6CancelRejectedReturnBitfield6SecondaryOrderId() {
        return (cancelRejectedReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield6()}
     */
    public boolean cancelRejectedReturnBitfield6CancelRejectedReturnBitfield6Ccp() {
        return ((cancelRejectedReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield6()}
     */
    public boolean cancelRejectedReturnBitfield6CancelRejectedReturnBitfield6ContraCapacity() {
        return ((cancelRejectedReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 6 Attributed Order
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield6()}
     */
    public boolean cancelRejectedReturnBitfield6CancelRejectedReturnBitfield6AttributedOrder() {
        return ((cancelRejectedReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield6()}
     */
    public boolean cancelRejectedReturnBitfield6CancelRejectedReturnBitfield6ExtExecInst() {
        return ((cancelRejectedReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield6()}
     */
    public boolean cancelRejectedReturnBitfield6CancelRejectedReturnBitfield6BulkOrderIds() {
        return ((cancelRejectedReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield6()}
     */
    public boolean cancelRejectedReturnBitfield6CancelRejectedReturnBitfield6BulkRejectReasons() {
        return ((cancelRejectedReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield6()}
     */
    public boolean cancelRejectedReturnBitfield6CancelRejectedReturnBitfield6PartyRole() {
        return ((cancelRejectedReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield6() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet CancelRejected byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield7()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield7() {
        if (!hasCancelRejectedReturnBitfield7()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield7());
    }

    /**
     * Cancel Rejected Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield7()}
     */
    public boolean cancelRejectedReturnBitfield7CancelRejectedReturnBitfield7SubLiquidityIndicator() {
        return (cancelRejectedReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield7()}
     */
    public boolean cancelRejectedReturnBitfield7CancelRejectedReturnBitfield7TradeReportTypeReturn() {
        return ((cancelRejectedReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield7()}
     */
    public boolean cancelRejectedReturnBitfield7CancelRejectedReturnBitfield7TradePublishIndReturn() {
        return ((cancelRejectedReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield7()}
     */
    public boolean cancelRejectedReturnBitfield7CancelRejectedReturnBitfield7Text() {
        return ((cancelRejectedReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield7()}
     */
    public boolean cancelRejectedReturnBitfield7CancelRejectedReturnBitfield7Bid() {
        return ((cancelRejectedReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield7()}
     */
    public boolean cancelRejectedReturnBitfield7CancelRejectedReturnBitfield7Offer() {
        return ((cancelRejectedReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield7()}
     */
    public boolean cancelRejectedReturnBitfield7CancelRejectedReturnBitfield7LargeSize() {
        return ((cancelRejectedReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield7()}
     */
    public boolean cancelRejectedReturnBitfield7CancelRejectedReturnBitfield7LastMkt() {
        return ((cancelRejectedReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield7() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet CancelRejected byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield8()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield8() {
        if (!hasCancelRejectedReturnBitfield8()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield8());
    }

    /**
     * Cancel Rejected Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield8()}
     */
    public boolean cancelRejectedReturnBitfield8CancelRejectedReturnBitfield8FeeCode() {
        return (cancelRejectedReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield8()}
     */
    public boolean cancelRejectedReturnBitfield8CancelRejectedReturnBitfield8EchoText() {
        return ((cancelRejectedReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield8()}
     */
    public boolean cancelRejectedReturnBitfield8CancelRejectedReturnBitfield8StopPx() {
        return ((cancelRejectedReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield8()}
     */
    public boolean cancelRejectedReturnBitfield8CancelRejectedReturnBitfield8RoutingInst() {
        return ((cancelRejectedReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield8()}
     */
    public boolean cancelRejectedReturnBitfield8CancelRejectedReturnBitfield8RoutStrategy() {
        return ((cancelRejectedReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield8()}
     */
    public boolean cancelRejectedReturnBitfield8CancelRejectedReturnBitfield8RouteDeliveryMethod() {
        return ((cancelRejectedReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield8()}
     */
    public boolean cancelRejectedReturnBitfield8CancelRejectedReturnBitfield8ExDestination() {
        return ((cancelRejectedReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield8()}
     */
    public boolean cancelRejectedReturnBitfield8CancelRejectedReturnBitfield8TradeReportRefId() {
        return ((cancelRejectedReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield8() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet CancelRejected byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield9()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield9() {
        if (!hasCancelRejectedReturnBitfield9()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield9());
    }

    /**
     * Cancel Rejected Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield9()}
     */
    public boolean cancelRejectedReturnBitfield9CancelRejectedReturnBitfield9MarketingFeeCode() {
        return (cancelRejectedReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield9()}
     */
    public boolean cancelRejectedReturnBitfield9CancelRejectedReturnBitfield9TargetPartyId() {
        return ((cancelRejectedReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield9()}
     */
    public boolean cancelRejectedReturnBitfield9CancelRejectedReturnBitfield9AuctionId() {
        return ((cancelRejectedReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield9()}
     */
    public boolean cancelRejectedReturnBitfield9CancelRejectedReturnBitfield9OrderCategory() {
        return ((cancelRejectedReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield9()}
     */
    public boolean cancelRejectedReturnBitfield9CancelRejectedReturnBitfield9LiquidityProvision() {
        return ((cancelRejectedReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield9()}
     */
    public boolean cancelRejectedReturnBitfield9CancelRejectedReturnBitfield9CmtaNumber() {
        return ((cancelRejectedReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield9()}
     */
    public boolean cancelRejectedReturnBitfield9CancelRejectedReturnBitfield9CrossType() {
        return ((cancelRejectedReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield9()}
     */
    public boolean cancelRejectedReturnBitfield9CancelRejectedReturnBitfield9CrossPrioritization() {
        return ((cancelRejectedReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield9() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet CancelRejected byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield10()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield10() {
        if (!hasCancelRejectedReturnBitfield10()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield10());
    }

    /**
     * Cancel Rejected Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield10()}
     */
    public boolean cancelRejectedReturnBitfield10CancelRejectedReturnBitfield10CrossId() {
        return (cancelRejectedReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield10()}
     */
    public boolean cancelRejectedReturnBitfield10CancelRejectedReturnBitfield10AllocQty() {
        return ((cancelRejectedReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield10()}
     */
    public boolean cancelRejectedReturnBitfield10CancelRejectedReturnBitfield10GiveUpFirmId() {
        return ((cancelRejectedReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 10 Routing F Irm Id
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield10()}
     */
    public boolean cancelRejectedReturnBitfield10CancelRejectedReturnBitfield10RoutingFIrmId() {
        return ((cancelRejectedReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield10()}
     */
    public boolean cancelRejectedReturnBitfield10CancelRejectedReturnBitfield10WaiverType() {
        return ((cancelRejectedReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield10()}
     */
    public boolean cancelRejectedReturnBitfield10CancelRejectedReturnBitfield10CrossExclusionIndicator() {
        return ((cancelRejectedReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield10()}
     */
    public boolean cancelRejectedReturnBitfield10CancelRejectedReturnBitfield10PriceFormation() {
        return ((cancelRejectedReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield10()}
     */
    public boolean cancelRejectedReturnBitfield10CancelRejectedReturnBitfield10ClientQualifiedRole() {
        return ((cancelRejectedReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield10() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet CancelRejected byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield11()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield11() {
        if (!hasCancelRejectedReturnBitfield11()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield11());
    }

    /**
     * Cancel Rejected Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield11()}
     */
    public boolean cancelRejectedReturnBitfield11CancelRejectedReturnBitfield11ClientId() {
        return (cancelRejectedReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield11()}
     */
    public boolean cancelRejectedReturnBitfield11CancelRejectedReturnBitfield11InvestorId() {
        return ((cancelRejectedReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield11()}
     */
    public boolean cancelRejectedReturnBitfield11CancelRejectedReturnBitfield11ExecutorId() {
        return ((cancelRejectedReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield11()}
     */
    public boolean cancelRejectedReturnBitfield11CancelRejectedReturnBitfield11OrderOrigination() {
        return ((cancelRejectedReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield11()}
     */
    public boolean cancelRejectedReturnBitfield11CancelRejectedReturnBitfield11Algo() {
        return ((cancelRejectedReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield11()}
     */
    public boolean cancelRejectedReturnBitfield11CancelRejectedReturnBitfield11DeferralReason() {
        return ((cancelRejectedReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield11()}
     */
    public boolean cancelRejectedReturnBitfield11CancelRejectedReturnBitfield11InvestorQualifiedRole() {
        return ((cancelRejectedReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield11()}
     */
    public boolean cancelRejectedReturnBitfield11CancelRejectedReturnBitfield11ExecutorQualifiedRole() {
        return ((cancelRejectedReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield11() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet CancelRejected byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield12()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield12() {
        if (!hasCancelRejectedReturnBitfield12()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield12());
    }

    /**
     * Cancel Rejected Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield12()}
     */
    public boolean cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12CtiCode() {
        return (cancelRejectedReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield12()}
     */
    public boolean cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12ManualOrderIndicator() {
        return ((cancelRejectedReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 12 Oeoid
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield12()}
     */
    public boolean cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12Oeoid() {
        return ((cancelRejectedReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield12()}
     */
    public boolean cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12TradeDate() {
        return ((cancelRejectedReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield12()}
     */
    public boolean cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12ClearingPrice() {
        return ((cancelRejectedReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield12()}
     */
    public boolean cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12ClearingSize() {
        return ((cancelRejectedReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield12()}
     */
    public boolean cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12ClearingSymbol() {
        return ((cancelRejectedReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 12 Reserved
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield12()}
     */
    public boolean cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12Reserved() {
        return ((cancelRejectedReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield12() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet CancelRejected byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield13()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield13() {
        if (!hasCancelRejectedReturnBitfield13()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield13());
    }

    /**
     * Cancel Rejected Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield13()}
     */
    public boolean cancelRejectedReturnBitfield13CancelRejectedReturnBitfield13CumQty() {
        return (cancelRejectedReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield13()}
     */
    public boolean cancelRejectedReturnBitfield13CancelRejectedReturnBitfield13DayOrderQty() {
        return ((cancelRejectedReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield13()}
     */
    public boolean cancelRejectedReturnBitfield13CancelRejectedReturnBitfield13DayCumQty() {
        return ((cancelRejectedReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield13()}
     */
    public boolean cancelRejectedReturnBitfield13CancelRejectedReturnBitfield13AvgPx() {
        return ((cancelRejectedReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield13()}
     */
    public boolean cancelRejectedReturnBitfield13CancelRejectedReturnBitfield13DayAvgPx() {
        return ((cancelRejectedReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield13()}
     */
    public boolean cancelRejectedReturnBitfield13CancelRejectedReturnBitfield13PendingStatus() {
        return ((cancelRejectedReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield13()}
     */
    public boolean cancelRejectedReturnBitfield13CancelRejectedReturnBitfield13DrillThruProtection() {
        return ((cancelRejectedReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield13()}
     */
    public boolean cancelRejectedReturnBitfield13CancelRejectedReturnBitfield13MultilegReportingType() {
        return ((cancelRejectedReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield13() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet CancelRejected byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield14()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield14() {
        if (!hasCancelRejectedReturnBitfield14()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield14());
    }

    /**
     * Cancel Rejected Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield14()}
     */
    public boolean cancelRejectedReturnBitfield14CancelRejectedReturnBitfield14LegCfiCode() {
        return (cancelRejectedReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield14()}
     */
    public boolean cancelRejectedReturnBitfield14CancelRejectedReturnBitfield14LegMaturityDate() {
        return ((cancelRejectedReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield14()}
     */
    public boolean cancelRejectedReturnBitfield14CancelRejectedReturnBitfield14LegStrikePrice() {
        return ((cancelRejectedReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield14()}
     */
    public boolean cancelRejectedReturnBitfield14CancelRejectedReturnBitfield14RoomId() {
        return ((cancelRejectedReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield14()}
     */
    public boolean cancelRejectedReturnBitfield14CancelRejectedReturnBitfield14SecondaryExecId() {
        return ((cancelRejectedReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield14()}
     */
    public boolean cancelRejectedReturnBitfield14CancelRejectedReturnBitfield14UserRequestId() {
        return ((cancelRejectedReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield14()}
     */
    public boolean cancelRejectedReturnBitfield14CancelRejectedReturnBitfield14SisUsername() {
        return ((cancelRejectedReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield14()}
     */
    public boolean cancelRejectedReturnBitfield14CancelRejectedReturnBitfield14UserStatus() {
        return ((cancelRejectedReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield14() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet CancelRejected byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield15()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield15() {
        if (!hasCancelRejectedReturnBitfield15()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield15());
    }

    /**
     * Cancel Rejected Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield15()}
     */
    public boolean cancelRejectedReturnBitfield15CancelRejectedReturnBitfield15TradeReportingIndicator() {
        return (cancelRejectedReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield15()}
     */
    public boolean cancelRejectedReturnBitfield15CancelRejectedReturnBitfield15EquityPartyId() {
        return ((cancelRejectedReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield15()}
     */
    public boolean cancelRejectedReturnBitfield15CancelRejectedReturnBitfield15EquityNbboProtect() {
        return ((cancelRejectedReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield15()}
     */
    public boolean cancelRejectedReturnBitfield15CancelRejectedReturnBitfield15MassCancelId() {
        return ((cancelRejectedReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield15()}
     */
    public boolean cancelRejectedReturnBitfield15CancelRejectedReturnBitfield15TradePublishInd() {
        return ((cancelRejectedReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield15()}
     */
    public boolean cancelRejectedReturnBitfield15CancelRejectedReturnBitfield15ReportTime() {
        return ((cancelRejectedReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield15()}
     */
    public boolean cancelRejectedReturnBitfield15CancelRejectedReturnBitfield15LegSymbolSfx() {
        return ((cancelRejectedReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield15()}
     */
    public boolean cancelRejectedReturnBitfield15CancelRejectedReturnBitfield15ClientIdAttr() {
        return ((cancelRejectedReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield15() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet CancelRejected byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield16()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield16() {
        if (!hasCancelRejectedReturnBitfield16()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield16());
    }

    /**
     * Cancel Rejected Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield16()}
     */
    public boolean cancelRejectedReturnBitfield16CancelRejectedReturnBitfield16FrequentTraderId() {
        return (cancelRejectedReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield16()}
     */
    public boolean cancelRejectedReturnBitfield16CancelRejectedReturnBitfield16SessionEligibility() {
        return ((cancelRejectedReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield16()}
     */
    public boolean cancelRejectedReturnBitfield16CancelRejectedReturnBitfield16ComboOrder() {
        return ((cancelRejectedReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield16()}
     */
    public boolean cancelRejectedReturnBitfield16CancelRejectedReturnBitfield16Compression() {
        return ((cancelRejectedReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield16()}
     */
    public boolean cancelRejectedReturnBitfield16CancelRejectedReturnBitfield16FloorDestination() {
        return ((cancelRejectedReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield16()}
     */
    public boolean cancelRejectedReturnBitfield16CancelRejectedReturnBitfield16FloorRoutingInst() {
        return ((cancelRejectedReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield16()}
     */
    public boolean cancelRejectedReturnBitfield16CancelRejectedReturnBitfield16MultiClassSprd() {
        return ((cancelRejectedReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield16()}
     */
    public boolean cancelRejectedReturnBitfield16CancelRejectedReturnBitfield16OrderOrigin() {
        return ((cancelRejectedReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield16() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet CancelRejected byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield17()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield17() {
        if (!hasCancelRejectedReturnBitfield17()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield17());
    }

    /**
     * Cancel Rejected Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield17()}
     */
    public boolean cancelRejectedReturnBitfield17CancelRejectedReturnBitfield17PriceType() {
        return (cancelRejectedReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield17()}
     */
    public boolean cancelRejectedReturnBitfield17CancelRejectedReturnBitfield17StrategyId() {
        return ((cancelRejectedReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield17()}
     */
    public boolean cancelRejectedReturnBitfield17CancelRejectedReturnBitfield17TradingSessionId() {
        return ((cancelRejectedReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield17()}
     */
    public boolean cancelRejectedReturnBitfield17CancelRejectedReturnBitfield17TradeThroughAlertType() {
        return ((cancelRejectedReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield17()}
     */
    public boolean cancelRejectedReturnBitfield17CancelRejectedReturnBitfield17SenderLocationId() {
        return ((cancelRejectedReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield17()}
     */
    public boolean cancelRejectedReturnBitfield17CancelRejectedReturnBitfield17FloorTraderAcronym() {
        return ((cancelRejectedReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield17()}
     */
    public boolean cancelRejectedReturnBitfield17CancelRejectedReturnBitfield17ExecLegCfiCode() {
        return ((cancelRejectedReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield17()}
     */
    public boolean cancelRejectedReturnBitfield17CancelRejectedReturnBitfield17CustOrderHandlingInst() {
        return ((cancelRejectedReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield17() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet CancelRejected byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedReturnBitfield18()} says it is not on the wire
     */
    public byte cancelRejectedReturnBitfield18() {
        if (!hasCancelRejectedReturnBitfield18()) {
            throw new IllegalStateException("Cancel Rejected Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedReturnBitfield18());
    }

    /**
     * Cancel Rejected Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #cancelRejectedReturnBitfield18()}
     */
    public boolean cancelRejectedReturnBitfield18CancelRejectedReturnBitfield18Reserved1() {
        return (cancelRejectedReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #cancelRejectedReturnBitfield18()}
     */
    public boolean cancelRejectedReturnBitfield18CancelRejectedReturnBitfield18CrossInitiator() {
        return ((cancelRejectedReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #cancelRejectedReturnBitfield18()}
     */
    public boolean cancelRejectedReturnBitfield18CancelRejectedReturnBitfield18Subreason() {
        return ((cancelRejectedReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 18 Reserved 8
     *
     * @return bit 3 of {@link #cancelRejectedReturnBitfield18()}
     */
    public boolean cancelRejectedReturnBitfield18CancelRejectedReturnBitfield18Reserved8() {
        return ((cancelRejectedReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #cancelRejectedReturnBitfield18()}
     */
    public boolean cancelRejectedReturnBitfield18CancelRejectedReturnBitfield18Reserved16() {
        return ((cancelRejectedReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 18 Reserved 32
     *
     * @return bit 5 of {@link #cancelRejectedReturnBitfield18()}
     */
    public boolean cancelRejectedReturnBitfield18CancelRejectedReturnBitfield18Reserved32() {
        return ((cancelRejectedReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 18 Reserved 64
     *
     * @return bit 6 of {@link #cancelRejectedReturnBitfield18()}
     */
    public boolean cancelRejectedReturnBitfield18CancelRejectedReturnBitfield18Reserved64() {
        return ((cancelRejectedReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #cancelRejectedReturnBitfield18()}
     */
    public boolean cancelRejectedReturnBitfield18CancelRejectedReturnBitfield18Reserved128() {
        return ((cancelRejectedReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedReturnBitfield18() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedReturnBitfield1() && cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1Side());
    }

    /**
     * Corresponds to Side (54) in CFE FIX. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in CFE FIX. 1 = Buy 2 = Sell
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public char sideRaw() {
        if (!hasSide()) {
            throw new IllegalStateException("Side is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSide()) & 0xFF);
    }

    private int offsetOfSide() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedReturnBitfield1() && cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1Price());
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasPrice()} says it is not on the wire
     */
    public long price() {
        if (!hasPrice()) {
            throw new IllegalStateException("Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfPrice());
    }

    private int offsetOfPrice() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedReturnBitfield1() && cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1OrdType());
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     * @throws IllegalStateException when {@link #hasOrdType()} says it is not on the wire
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrdType()} says it is not on the wire
     */
    public char ordTypeRaw() {
        if (!hasOrdType()) {
            throw new IllegalStateException("Ord Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOrdType()) & 0xFF);
    }

    private int offsetOfOrdType() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedReturnBitfield1() && cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1TimeInForce());
    }

    /**
     * Time In Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     * @throws IllegalStateException when {@link #hasTimeInForce()} says it is not on the wire
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time In Force
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTimeInForce()} says it is not on the wire
     */
    public char timeInForceRaw() {
        if (!hasTimeInForce()) {
            throw new IllegalStateException("Time In Force is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfTimeInForce()) & 0xFF);
    }

    private int offsetOfTimeInForce() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedReturnBitfield1() && cancelRejectedReturnBitfield1CancelRejectedReturnBitfield1MinQty());
    }

    /**
     * Min Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMinQty()} says it is not on the wire
     */
    public long minQty() {
        if (!hasMinQty()) {
            throw new IllegalStateException("Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMinQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfMinQty() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasCancelRejectedReturnBitfield2() && cancelRejectedReturnBitfield2CancelRejectedReturnBitfield2Symbol());
    }

    /**
     * Symbol Long
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public TextView symbolLong() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return symbolLongView.wrap(buffer, offset + offsetOfSymbolLong());
    }

    /**
     * Symbol Long
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public long symbolLongRaw() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbolLong());
    }

    private int offsetOfSymbolLong() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasCancelRejectedReturnBitfield2() && cancelRejectedReturnBitfield2CancelRejectedReturnBitfield2Capacity());
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public char capacityRaw() {
        if (!hasCapacity()) {
            throw new IllegalStateException("Capacity is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCapacity()) & 0xFF);
    }

    private int offsetOfCapacity() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfReturnBitfields() >= 4L) && (hasCancelRejectedReturnBitfield4() && cancelRejectedReturnBitfield4CancelRejectedReturnBitfield4MaturityDate());
    }

    /**
     * Maturity Date
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMaturityDate()} says it is not on the wire
     */
    public long maturityDate() {
        if (!hasMaturityDate()) {
            throw new IllegalStateException("Maturity Date is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMaturityDate()) & 0xFFFFFFFFL;
    }

    private int offsetOfMaturityDate() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasCancelRejectedReturnBitfield4() && cancelRejectedReturnBitfield4CancelRejectedReturnBitfield4OpenClose());
    }

    /**
     * Open Close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Open Close
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public char openCloseRaw() {
        if (!hasOpenClose()) {
            throw new IllegalStateException("Open Close is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOpenClose()) & 0xFF);
    }

    private int offsetOfOpenClose() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfReturnBitfields() >= 5L) && (hasCancelRejectedReturnBitfield5() && cancelRejectedReturnBitfield5CancelRejectedReturnBitfield5ExpireTime());
    }

    /**
     * Expire Time
     *
     * @return nanoseconds since the Unix epoch
     * @throws IllegalStateException when {@link #hasExpireTime()} says it is not on the wire
     */
    public long expireTime() {
        if (!hasExpireTime()) {
            throw new IllegalStateException("Expire Time is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfExpireTime());
    }

    private int offsetOfExpireTime() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasCancelRejectedReturnBitfield8() && cancelRejectedReturnBitfield8CancelRejectedReturnBitfield8StopPx());
    }

    /**
     * Stop Px
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasStopPx()} says it is not on the wire
     */
    public long stopPx() {
        if (!hasStopPx()) {
            throw new IllegalStateException("Stop Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfStopPx());
    }

    private int offsetOfStopPx() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfReturnBitfields() >= 9L) && (hasCancelRejectedReturnBitfield9() && cancelRejectedReturnBitfield9CancelRejectedReturnBitfield9CmtaNumber());
    }

    /**
     * Cmta Number
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCmtaNumber()} says it is not on the wire
     */
    public long cmtaNumber() {
        if (!hasCmtaNumber()) {
            throw new IllegalStateException("Cmta Number is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCmtaNumber()) & 0xFFFFFFFFL;
    }

    private int offsetOfCmtaNumber() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ctiCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCtiCode() {
        return (numberOfReturnBitfields() >= 12L) && (hasCancelRejectedReturnBitfield12() && cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12CtiCode());
    }

    /**
     * Cti Code
     *
     * @return the value, or null when the protocol declares none for {@link #ctiCodeRaw()}
     * @throws IllegalStateException when {@link #hasCtiCode()} says it is not on the wire
     */
    public CtiCode ctiCode() {
        return CtiCode.get(ctiCodeRaw());
    }

    /**
     * Cti Code
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCtiCode()} says it is not on the wire
     */
    public char ctiCodeRaw() {
        if (!hasCtiCode()) {
            throw new IllegalStateException("Cti Code is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCtiCode()) & 0xFF);
    }

    private int offsetOfCtiCode() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #manualOrderIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasManualOrderIndicator() {
        return (numberOfReturnBitfields() >= 12L) && (hasCancelRejectedReturnBitfield12() && cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12ManualOrderIndicator());
    }

    /**
     * Manual Order Indicator
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasManualOrderIndicator()} says it is not on the wire
     */
    public char manualOrderIndicator() {
        if (!hasManualOrderIndicator()) {
            throw new IllegalStateException("Manual Order Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfManualOrderIndicator()) & 0xFF);
    }

    private int offsetOfManualOrderIndicator() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0);
    }

    /**
     * Gets whether {@link #oeoid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOeoid() {
        return (numberOfReturnBitfields() >= 12L) && (hasCancelRejectedReturnBitfield12() && cancelRejectedReturnBitfield12CancelRejectedReturnBitfield12Oeoid());
    }

    /**
     * Oeoid
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasOeoid()} says it is not on the wire
     */
    public TextView oeoid() {
        if (!hasOeoid()) {
            throw new IllegalStateException("Oeoid is not on the wire");
        }
        return oeoidView.wrap(buffer, offset + offsetOfOeoid());
    }

    private int offsetOfOeoid() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #custOrderHandlingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustOrderHandlingInst() {
        return (numberOfReturnBitfields() >= 17L) && (hasCancelRejectedReturnBitfield17() && cancelRejectedReturnBitfield17CancelRejectedReturnBitfield17CustOrderHandlingInst());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderHandlingInstRaw()}
     * @throws IllegalStateException when {@link #hasCustOrderHandlingInst()} says it is not on the wire
     */
    public CustOrderHandlingInst custOrderHandlingInst() {
        return CustOrderHandlingInst.get(custOrderHandlingInstRaw());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCustOrderHandlingInst()} says it is not on the wire
     */
    public char custOrderHandlingInstRaw() {
        if (!hasCustOrderHandlingInst()) {
            throw new IllegalStateException("Cust Order Handling Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCustOrderHandlingInst()) & 0xFF);
    }

    private int offsetOfCustOrderHandlingInst() {
        return 91 + (hasCancelRejectedReturnBitfield1() ? 1 : 0) + (hasCancelRejectedReturnBitfield2() ? 1 : 0) + (hasCancelRejectedReturnBitfield3() ? 1 : 0) + (hasCancelRejectedReturnBitfield4() ? 1 : 0) + (hasCancelRejectedReturnBitfield5() ? 1 : 0) + (hasCancelRejectedReturnBitfield6() ? 1 : 0) + (hasCancelRejectedReturnBitfield7() ? 1 : 0) + (hasCancelRejectedReturnBitfield8() ? 1 : 0) + (hasCancelRejectedReturnBitfield9() ? 1 : 0) + (hasCancelRejectedReturnBitfield10() ? 1 : 0) + (hasCancelRejectedReturnBitfield11() ? 1 : 0) + (hasCancelRejectedReturnBitfield12() ? 1 : 0) + (hasCancelRejectedReturnBitfield13() ? 1 : 0) + (hasCancelRejectedReturnBitfield14() ? 1 : 0) + (hasCancelRejectedReturnBitfield15() ? 1 : 0) + (hasCancelRejectedReturnBitfield16() ? 1 : 0) + (hasCancelRejectedReturnBitfield17() ? 1 : 0) + (hasCancelRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        CancelRejectReason cancelRejectReason = cancelRejectReason();
        if (cancelRejectReason == null) {
            builder.append(", cancelRejectReason=").append(cancelRejectReasonRaw());
        }
        else {
            builder.append(", cancelRejectReason=").append(cancelRejectReason.name());
        }
        builder.append(", text=").append(text());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasCancelRejectedReturnBitfield1()) {
            builder.append(", cancelRejectedReturnBitfield1=").append(cancelRejectedReturnBitfield1());
        }
        if (hasCancelRejectedReturnBitfield2()) {
            builder.append(", cancelRejectedReturnBitfield2=").append(cancelRejectedReturnBitfield2());
        }
        if (hasCancelRejectedReturnBitfield3()) {
            builder.append(", cancelRejectedReturnBitfield3=").append(cancelRejectedReturnBitfield3());
        }
        if (hasCancelRejectedReturnBitfield4()) {
            builder.append(", cancelRejectedReturnBitfield4=").append(cancelRejectedReturnBitfield4());
        }
        if (hasCancelRejectedReturnBitfield5()) {
            builder.append(", cancelRejectedReturnBitfield5=").append(cancelRejectedReturnBitfield5());
        }
        if (hasCancelRejectedReturnBitfield6()) {
            builder.append(", cancelRejectedReturnBitfield6=").append(cancelRejectedReturnBitfield6());
        }
        if (hasCancelRejectedReturnBitfield7()) {
            builder.append(", cancelRejectedReturnBitfield7=").append(cancelRejectedReturnBitfield7());
        }
        if (hasCancelRejectedReturnBitfield8()) {
            builder.append(", cancelRejectedReturnBitfield8=").append(cancelRejectedReturnBitfield8());
        }
        if (hasCancelRejectedReturnBitfield9()) {
            builder.append(", cancelRejectedReturnBitfield9=").append(cancelRejectedReturnBitfield9());
        }
        if (hasCancelRejectedReturnBitfield10()) {
            builder.append(", cancelRejectedReturnBitfield10=").append(cancelRejectedReturnBitfield10());
        }
        if (hasCancelRejectedReturnBitfield11()) {
            builder.append(", cancelRejectedReturnBitfield11=").append(cancelRejectedReturnBitfield11());
        }
        if (hasCancelRejectedReturnBitfield12()) {
            builder.append(", cancelRejectedReturnBitfield12=").append(cancelRejectedReturnBitfield12());
        }
        if (hasCancelRejectedReturnBitfield13()) {
            builder.append(", cancelRejectedReturnBitfield13=").append(cancelRejectedReturnBitfield13());
        }
        if (hasCancelRejectedReturnBitfield14()) {
            builder.append(", cancelRejectedReturnBitfield14=").append(cancelRejectedReturnBitfield14());
        }
        if (hasCancelRejectedReturnBitfield15()) {
            builder.append(", cancelRejectedReturnBitfield15=").append(cancelRejectedReturnBitfield15());
        }
        if (hasCancelRejectedReturnBitfield16()) {
            builder.append(", cancelRejectedReturnBitfield16=").append(cancelRejectedReturnBitfield16());
        }
        if (hasCancelRejectedReturnBitfield17()) {
            builder.append(", cancelRejectedReturnBitfield17=").append(cancelRejectedReturnBitfield17());
        }
        if (hasCancelRejectedReturnBitfield18()) {
            builder.append(", cancelRejectedReturnBitfield18=").append(cancelRejectedReturnBitfield18());
        }
        if (hasSide()) {
            Side side = side();
            if (side == null) {
                builder.append(", side=").append(sideRaw());
            }
            else {
                builder.append(", side=").append(side.name());
            }
        }
        if (hasPrice()) {
            builder.append(", price=").append(price());
        }
        if (hasOrdType()) {
            OrdType ordType = ordType();
            if (ordType == null) {
                builder.append(", ordType=").append(ordTypeRaw());
            }
            else {
                builder.append(", ordType=").append(ordType.name());
            }
        }
        if (hasTimeInForce()) {
            TimeInForce timeInForce = timeInForce();
            if (timeInForce == null) {
                builder.append(", timeInForce=").append(timeInForceRaw());
            }
            else {
                builder.append(", timeInForce=").append(timeInForce.name());
            }
        }
        if (hasMinQty()) {
            builder.append(", minQty=").append(minQty());
        }
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
        }
        if (hasCapacity()) {
            Capacity capacity = capacity();
            if (capacity == null) {
                builder.append(", capacity=").append(capacityRaw());
            }
            else {
                builder.append(", capacity=").append(capacity.name());
            }
        }
        if (hasMaturityDate()) {
            builder.append(", maturityDate=").append(maturityDate());
        }
        if (hasOpenClose()) {
            OpenClose openClose = openClose();
            if (openClose == null) {
                builder.append(", openClose=").append(openCloseRaw());
            }
            else {
                builder.append(", openClose=").append(openClose.name());
            }
        }
        if (hasExpireTime()) {
            builder.append(", expireTime=").append(expireTime());
        }
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasCmtaNumber()) {
            builder.append(", cmtaNumber=").append(cmtaNumber());
        }
        if (hasCtiCode()) {
            CtiCode ctiCode = ctiCode();
            if (ctiCode == null) {
                builder.append(", ctiCode=").append(ctiCodeRaw());
            }
            else {
                builder.append(", ctiCode=").append(ctiCode.name());
            }
        }
        if (hasManualOrderIndicator()) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator());
        }
        if (hasOeoid()) {
            builder.append(", oeoid=").append(oeoid());
        }
        if (hasCustOrderHandlingInst()) {
            CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
            if (custOrderHandlingInst == null) {
                builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
            }
            else {
                builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
