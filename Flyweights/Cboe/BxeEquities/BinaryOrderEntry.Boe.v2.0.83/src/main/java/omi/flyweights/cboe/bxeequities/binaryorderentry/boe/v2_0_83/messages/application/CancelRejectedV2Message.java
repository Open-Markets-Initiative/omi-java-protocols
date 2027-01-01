package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.messages.application;

import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.AlgorithmicIndicator;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.CancelRejectReason;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.Capacity;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.ClientId;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.ClientQualifiedRole;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.ExecInst;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.ExecutorId;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.ExecutorQualifiedRole;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.ExtExecInst;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.IdSource;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.InvestorQualifiedRole;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.LiquidityProvision;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.OrdType;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.OrderOrigination;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.Side;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.TimeInForce;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.WaiverType;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.types.Codec;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.types.Flyweight;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.types.Message;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.types.TextView;

/**
 * Represents the CancelRejectedV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Cancel Rejected V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelRejectedV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Rejected V 2 Message";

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
     * Where {@link #cancelRejectedV2ReturnBitfield1()} starts, from the message's start.
     */
    public static final int CANCEL_REJECTED_V2_RETURN_BITFIELD_1_OFFSET = 91;

    /**
     * The decimal places of {@link #pegDifference()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_DIFFERENCE_DECIMALS = 4;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView securityExchangeView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelRejectedV2Message() {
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
        if (hasCancelRejectedV2ReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCancelRejectedV2ReturnBitfield19()) {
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
        if (hasPegDifference()) {
            length += 8;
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
        if (hasExecInst()) {
            length += 1;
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
        if (hasSymbol()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCurrency()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasIdSource()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityId()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityExchange()) {
            length += 4;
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
        if (hasExtExecInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLiquidityProvision()) {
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
     * The time the event occurred in the Cboe match- ing engine (not the time the message was sent). Nanosecond precision.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to ClOrdID (11) in Cboe FIX. Day-unique ID chosen by the client. Characters in the ASCII range 33–126 are allowed, except for comma, semicolon, and pipe (—). A leading tilde (˜) cannot be sent on any ClOrdID and will result in a reject. These are reserved for internal use by Cboe and could be received as a result of a system-generated ClOrdID. If the ClOrdID matches a live order, the order will be rejected as a duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live or- ders, which includes long-lived persisting GTC/GTD orders. However, we strongly recommend that you keep your ClOrdID val- ues at least day-unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Reason for a cancel rejection. See Reason Codes (§ 8, p. 128) for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #cancelRejectReasonRaw()}
     */
    public CancelRejectReason cancelRejectReason() {
        return CancelRejectReason.get(cancelRejectReasonRaw());
    }

    /**
     * Reason for a cancel rejection. See Reason Codes (§ 8, p. 128) for a list of possible reasons.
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
     * Gets whether {@link #cancelRejectedV2ReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet CancelRejectedV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield1()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield1() {
        if (!hasCancelRejectedV2ReturnBitfield1()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + CANCEL_REJECTED_V2_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield1()}
     */
    public boolean cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1Side() {
        return (cancelRejectedV2ReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield1()}
     */
    public boolean cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1PegDifference() {
        return ((cancelRejectedV2ReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield1()}
     */
    public boolean cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1Price() {
        return ((cancelRejectedV2ReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield1()}
     */
    public boolean cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1ExecInst() {
        return ((cancelRejectedV2ReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield1()}
     */
    public boolean cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1OrdType() {
        return ((cancelRejectedV2ReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield1()}
     */
    public boolean cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1TimeInForce() {
        return ((cancelRejectedV2ReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield1()}
     */
    public boolean cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1MinQty() {
        return ((cancelRejectedV2ReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield1()}
     */
    public boolean cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1MaxRemovePct() {
        return ((cancelRejectedV2ReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet CancelRejectedV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield2()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield2() {
        if (!hasCancelRejectedV2ReturnBitfield2()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield2());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield2()}
     */
    public boolean cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2Symbol() {
        return (cancelRejectedV2ReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield2()}
     */
    public boolean cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2SymbolSfx() {
        return ((cancelRejectedV2ReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield2()}
     */
    public boolean cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2Currency() {
        return ((cancelRejectedV2ReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield2()}
     */
    public boolean cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2IdSource() {
        return ((cancelRejectedV2ReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield2()}
     */
    public boolean cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2SecurityId() {
        return ((cancelRejectedV2ReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield2()}
     */
    public boolean cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2SecurityExchange() {
        return ((cancelRejectedV2ReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield2()}
     */
    public boolean cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2Capacity() {
        return ((cancelRejectedV2ReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield2()}
     */
    public boolean cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2ContraTrader() {
        return ((cancelRejectedV2ReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield2() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet CancelRejectedV2 byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield3()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield3() {
        if (!hasCancelRejectedV2ReturnBitfield3()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield3());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield3()}
     */
    public boolean cancelRejectedV2ReturnBitfield3CancelRejectedV2ReturnBitfield3Account() {
        return (cancelRejectedV2ReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield3()}
     */
    public boolean cancelRejectedV2ReturnBitfield3CancelRejectedV2ReturnBitfield3ClearingFirm() {
        return ((cancelRejectedV2ReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield3()}
     */
    public boolean cancelRejectedV2ReturnBitfield3CancelRejectedV2ReturnBitfield3ClearingAccount() {
        return ((cancelRejectedV2ReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield3()}
     */
    public boolean cancelRejectedV2ReturnBitfield3CancelRejectedV2ReturnBitfield3DisplayIndicator() {
        return ((cancelRejectedV2ReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield3()}
     */
    public boolean cancelRejectedV2ReturnBitfield3CancelRejectedV2ReturnBitfield3MaxFloor() {
        return ((cancelRejectedV2ReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield3()}
     */
    public boolean cancelRejectedV2ReturnBitfield3CancelRejectedV2ReturnBitfield3DiscretionAmount() {
        return ((cancelRejectedV2ReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield3()}
     */
    public boolean cancelRejectedV2ReturnBitfield3CancelRejectedV2ReturnBitfield3OrderQty() {
        return ((cancelRejectedV2ReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield3()}
     */
    public boolean cancelRejectedV2ReturnBitfield3CancelRejectedV2ReturnBitfield3PreventMatch() {
        return ((cancelRejectedV2ReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield3() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet CancelRejectedV2 byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield4()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield4() {
        if (!hasCancelRejectedV2ReturnBitfield4()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield4());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield4()}
     */
    public boolean cancelRejectedV2ReturnBitfield4CancelRejectedV2ReturnBitfield4MaturityDate() {
        return (cancelRejectedV2ReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield4()}
     */
    public boolean cancelRejectedV2ReturnBitfield4CancelRejectedV2ReturnBitfield4StrikePrice() {
        return ((cancelRejectedV2ReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield4()}
     */
    public boolean cancelRejectedV2ReturnBitfield4CancelRejectedV2ReturnBitfield4PutOrCall() {
        return ((cancelRejectedV2ReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield4()}
     */
    public boolean cancelRejectedV2ReturnBitfield4CancelRejectedV2ReturnBitfield4OpenClose() {
        return ((cancelRejectedV2ReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield4()}
     */
    public boolean cancelRejectedV2ReturnBitfield4CancelRejectedV2ReturnBitfield4ClOrdIdBatch() {
        return ((cancelRejectedV2ReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield4()}
     */
    public boolean cancelRejectedV2ReturnBitfield4CancelRejectedV2ReturnBitfield4CorrectedSize() {
        return ((cancelRejectedV2ReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield4()}
     */
    public boolean cancelRejectedV2ReturnBitfield4CancelRejectedV2ReturnBitfield4PartyId() {
        return ((cancelRejectedV2ReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield4()}
     */
    public boolean cancelRejectedV2ReturnBitfield4CancelRejectedV2ReturnBitfield4AccessFee() {
        return ((cancelRejectedV2ReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield4() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet CancelRejectedV2 byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield5()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield5() {
        if (!hasCancelRejectedV2ReturnBitfield5()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield5());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield5()}
     */
    public boolean cancelRejectedV2ReturnBitfield5CancelRejectedV2ReturnBitfield5OrigClOrdId() {
        return (cancelRejectedV2ReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield5()}
     */
    public boolean cancelRejectedV2ReturnBitfield5CancelRejectedV2ReturnBitfield5LeavesQty() {
        return ((cancelRejectedV2ReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield5()}
     */
    public boolean cancelRejectedV2ReturnBitfield5CancelRejectedV2ReturnBitfield5LastShares() {
        return ((cancelRejectedV2ReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 5 Last Price
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield5()}
     */
    public boolean cancelRejectedV2ReturnBitfield5CancelRejectedV2ReturnBitfield5LastPrice() {
        return ((cancelRejectedV2ReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield5()}
     */
    public boolean cancelRejectedV2ReturnBitfield5CancelRejectedV2ReturnBitfield5DisplayPrice() {
        return ((cancelRejectedV2ReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield5()}
     */
    public boolean cancelRejectedV2ReturnBitfield5CancelRejectedV2ReturnBitfield5WorkingPrice() {
        return ((cancelRejectedV2ReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield5()}
     */
    public boolean cancelRejectedV2ReturnBitfield5CancelRejectedV2ReturnBitfield5BaseLiquidityIndicator() {
        return ((cancelRejectedV2ReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield5()}
     */
    public boolean cancelRejectedV2ReturnBitfield5CancelRejectedV2ReturnBitfield5ExpireTime() {
        return ((cancelRejectedV2ReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield5() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet CancelRejectedV2 byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield6()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield6() {
        if (!hasCancelRejectedV2ReturnBitfield6()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield6());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield6()}
     */
    public boolean cancelRejectedV2ReturnBitfield6CancelRejectedV2ReturnBitfield6SecondaryOrderId() {
        return (cancelRejectedV2ReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield6()}
     */
    public boolean cancelRejectedV2ReturnBitfield6CancelRejectedV2ReturnBitfield6Ccp() {
        return ((cancelRejectedV2ReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield6()}
     */
    public boolean cancelRejectedV2ReturnBitfield6CancelRejectedV2ReturnBitfield6ContraCapacity() {
        return ((cancelRejectedV2ReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield6()}
     */
    public boolean cancelRejectedV2ReturnBitfield6CancelRejectedV2ReturnBitfield6AttributedQuote() {
        return ((cancelRejectedV2ReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield6()}
     */
    public boolean cancelRejectedV2ReturnBitfield6CancelRejectedV2ReturnBitfield6ExtExecInst() {
        return ((cancelRejectedV2ReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield6()}
     */
    public boolean cancelRejectedV2ReturnBitfield6CancelRejectedV2ReturnBitfield6BulkOrderIds() {
        return ((cancelRejectedV2ReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield6()}
     */
    public boolean cancelRejectedV2ReturnBitfield6CancelRejectedV2ReturnBitfield6BulkRejectReasons() {
        return ((cancelRejectedV2ReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield6()}
     */
    public boolean cancelRejectedV2ReturnBitfield6CancelRejectedV2ReturnBitfield6PartyRole() {
        return ((cancelRejectedV2ReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield6() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet CancelRejectedV2 byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield7()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield7() {
        if (!hasCancelRejectedV2ReturnBitfield7()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield7());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield7()}
     */
    public boolean cancelRejectedV2ReturnBitfield7CancelRejectedV2ReturnBitfield7SubLiquidityIndicator() {
        return (cancelRejectedV2ReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield7()}
     */
    public boolean cancelRejectedV2ReturnBitfield7CancelRejectedV2ReturnBitfield7TradeReportTypeReturn() {
        return ((cancelRejectedV2ReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield7()}
     */
    public boolean cancelRejectedV2ReturnBitfield7CancelRejectedV2ReturnBitfield7TradePublishIndReturn() {
        return ((cancelRejectedV2ReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield7()}
     */
    public boolean cancelRejectedV2ReturnBitfield7CancelRejectedV2ReturnBitfield7Text() {
        return ((cancelRejectedV2ReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield7()}
     */
    public boolean cancelRejectedV2ReturnBitfield7CancelRejectedV2ReturnBitfield7Bid() {
        return ((cancelRejectedV2ReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield7()}
     */
    public boolean cancelRejectedV2ReturnBitfield7CancelRejectedV2ReturnBitfield7Offer() {
        return ((cancelRejectedV2ReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield7()}
     */
    public boolean cancelRejectedV2ReturnBitfield7CancelRejectedV2ReturnBitfield7LargeSize() {
        return ((cancelRejectedV2ReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield7()}
     */
    public boolean cancelRejectedV2ReturnBitfield7CancelRejectedV2ReturnBitfield7LastMkt() {
        return ((cancelRejectedV2ReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield7() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet CancelRejectedV2 byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield8()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield8() {
        if (!hasCancelRejectedV2ReturnBitfield8()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield8());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield8()}
     */
    public boolean cancelRejectedV2ReturnBitfield8CancelRejectedV2ReturnBitfield8FeeCode() {
        return (cancelRejectedV2ReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield8()}
     */
    public boolean cancelRejectedV2ReturnBitfield8CancelRejectedV2ReturnBitfield8EchoText() {
        return ((cancelRejectedV2ReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield8()}
     */
    public boolean cancelRejectedV2ReturnBitfield8CancelRejectedV2ReturnBitfield8StopPx() {
        return ((cancelRejectedV2ReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield8()}
     */
    public boolean cancelRejectedV2ReturnBitfield8CancelRejectedV2ReturnBitfield8RoutingInst() {
        return ((cancelRejectedV2ReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield8()}
     */
    public boolean cancelRejectedV2ReturnBitfield8CancelRejectedV2ReturnBitfield8RoutStrategy() {
        return ((cancelRejectedV2ReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield8()}
     */
    public boolean cancelRejectedV2ReturnBitfield8CancelRejectedV2ReturnBitfield8RouteDeliveryMethod() {
        return ((cancelRejectedV2ReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield8()}
     */
    public boolean cancelRejectedV2ReturnBitfield8CancelRejectedV2ReturnBitfield8ExDestination() {
        return ((cancelRejectedV2ReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield8()}
     */
    public boolean cancelRejectedV2ReturnBitfield8CancelRejectedV2ReturnBitfield8TradeReportRefId() {
        return ((cancelRejectedV2ReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield8() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet CancelRejectedV2 byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield9()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield9() {
        if (!hasCancelRejectedV2ReturnBitfield9()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield9());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield9()}
     */
    public boolean cancelRejectedV2ReturnBitfield9CancelRejectedV2ReturnBitfield9MarketingFeeCode() {
        return (cancelRejectedV2ReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield9()}
     */
    public boolean cancelRejectedV2ReturnBitfield9CancelRejectedV2ReturnBitfield9TargetPartyId() {
        return ((cancelRejectedV2ReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield9()}
     */
    public boolean cancelRejectedV2ReturnBitfield9CancelRejectedV2ReturnBitfield9AuctionId() {
        return ((cancelRejectedV2ReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield9()}
     */
    public boolean cancelRejectedV2ReturnBitfield9CancelRejectedV2ReturnBitfield9OrderCategory() {
        return ((cancelRejectedV2ReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield9()}
     */
    public boolean cancelRejectedV2ReturnBitfield9CancelRejectedV2ReturnBitfield9LiquidityProvision() {
        return ((cancelRejectedV2ReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield9()}
     */
    public boolean cancelRejectedV2ReturnBitfield9CancelRejectedV2ReturnBitfield9CmtaNumber() {
        return ((cancelRejectedV2ReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield9()}
     */
    public boolean cancelRejectedV2ReturnBitfield9CancelRejectedV2ReturnBitfield9CrossType() {
        return ((cancelRejectedV2ReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield9()}
     */
    public boolean cancelRejectedV2ReturnBitfield9CancelRejectedV2ReturnBitfield9CrossPrioritization() {
        return ((cancelRejectedV2ReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield9() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet CancelRejectedV2 byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield10()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield10() {
        if (!hasCancelRejectedV2ReturnBitfield10()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield10());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield10()}
     */
    public boolean cancelRejectedV2ReturnBitfield10CancelRejectedV2ReturnBitfield10CrossId() {
        return (cancelRejectedV2ReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield10()}
     */
    public boolean cancelRejectedV2ReturnBitfield10CancelRejectedV2ReturnBitfield10AllocQty() {
        return ((cancelRejectedV2ReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield10()}
     */
    public boolean cancelRejectedV2ReturnBitfield10CancelRejectedV2ReturnBitfield10GiveUpFirmId() {
        return ((cancelRejectedV2ReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield10()}
     */
    public boolean cancelRejectedV2ReturnBitfield10CancelRejectedV2ReturnBitfield10RoutingFirmId() {
        return ((cancelRejectedV2ReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield10()}
     */
    public boolean cancelRejectedV2ReturnBitfield10CancelRejectedV2ReturnBitfield10WaiverType() {
        return ((cancelRejectedV2ReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield10()}
     */
    public boolean cancelRejectedV2ReturnBitfield10CancelRejectedV2ReturnBitfield10CrossExclusionIndicator() {
        return ((cancelRejectedV2ReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield10()}
     */
    public boolean cancelRejectedV2ReturnBitfield10CancelRejectedV2ReturnBitfield10PriceFormation() {
        return ((cancelRejectedV2ReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield10()}
     */
    public boolean cancelRejectedV2ReturnBitfield10CancelRejectedV2ReturnBitfield10ClientQualifiedRole() {
        return ((cancelRejectedV2ReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield10() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet CancelRejectedV2 byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield11()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield11() {
        if (!hasCancelRejectedV2ReturnBitfield11()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield11());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield11()}
     */
    public boolean cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11ClientId() {
        return (cancelRejectedV2ReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield11()}
     */
    public boolean cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11InvestorId() {
        return ((cancelRejectedV2ReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield11()}
     */
    public boolean cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11ExecutorId() {
        return ((cancelRejectedV2ReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield11()}
     */
    public boolean cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11OrderOrigination() {
        return ((cancelRejectedV2ReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 11 Algorithmic Indicator
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield11()}
     */
    public boolean cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11AlgorithmicIndicator() {
        return ((cancelRejectedV2ReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield11()}
     */
    public boolean cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11DeferralReason() {
        return ((cancelRejectedV2ReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield11()}
     */
    public boolean cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11InvestorQualifiedRole() {
        return ((cancelRejectedV2ReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield11()}
     */
    public boolean cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11ExecutorQualifiedRole() {
        return ((cancelRejectedV2ReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield11() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet CancelRejectedV2 byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield12()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield12() {
        if (!hasCancelRejectedV2ReturnBitfield12()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield12());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield12()}
     */
    public boolean cancelRejectedV2ReturnBitfield12CancelRejectedV2ReturnBitfield12CtiCode() {
        return (cancelRejectedV2ReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield12()}
     */
    public boolean cancelRejectedV2ReturnBitfield12CancelRejectedV2ReturnBitfield12ManualOrderIndicator() {
        return ((cancelRejectedV2ReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield12()}
     */
    public boolean cancelRejectedV2ReturnBitfield12CancelRejectedV2ReturnBitfield12OperatorId() {
        return ((cancelRejectedV2ReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield12()}
     */
    public boolean cancelRejectedV2ReturnBitfield12CancelRejectedV2ReturnBitfield12TradeDate() {
        return ((cancelRejectedV2ReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield12()}
     */
    public boolean cancelRejectedV2ReturnBitfield12CancelRejectedV2ReturnBitfield12ClearingPrice() {
        return ((cancelRejectedV2ReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield12()}
     */
    public boolean cancelRejectedV2ReturnBitfield12CancelRejectedV2ReturnBitfield12ClearingSize() {
        return ((cancelRejectedV2ReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield12()}
     */
    public boolean cancelRejectedV2ReturnBitfield12CancelRejectedV2ReturnBitfield12ClearingSymbol() {
        return ((cancelRejectedV2ReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield12()}
     */
    public boolean cancelRejectedV2ReturnBitfield12CancelRejectedV2ReturnBitfield12ClearingOptionalData() {
        return ((cancelRejectedV2ReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield12() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet CancelRejectedV2 byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield13()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield13() {
        if (!hasCancelRejectedV2ReturnBitfield13()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield13());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield13()}
     */
    public boolean cancelRejectedV2ReturnBitfield13CancelRejectedV2ReturnBitfield13CumQty() {
        return (cancelRejectedV2ReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield13()}
     */
    public boolean cancelRejectedV2ReturnBitfield13CancelRejectedV2ReturnBitfield13DayOrderQty() {
        return ((cancelRejectedV2ReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield13()}
     */
    public boolean cancelRejectedV2ReturnBitfield13CancelRejectedV2ReturnBitfield13DayCumQty() {
        return ((cancelRejectedV2ReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield13()}
     */
    public boolean cancelRejectedV2ReturnBitfield13CancelRejectedV2ReturnBitfield13AvgPx() {
        return ((cancelRejectedV2ReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield13()}
     */
    public boolean cancelRejectedV2ReturnBitfield13CancelRejectedV2ReturnBitfield13DayAvgPx() {
        return ((cancelRejectedV2ReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield13()}
     */
    public boolean cancelRejectedV2ReturnBitfield13CancelRejectedV2ReturnBitfield13PendingStatus() {
        return ((cancelRejectedV2ReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield13()}
     */
    public boolean cancelRejectedV2ReturnBitfield13CancelRejectedV2ReturnBitfield13DrillThruProtection() {
        return ((cancelRejectedV2ReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield13()}
     */
    public boolean cancelRejectedV2ReturnBitfield13CancelRejectedV2ReturnBitfield13MultilegReportingType() {
        return ((cancelRejectedV2ReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield13() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet CancelRejectedV2 byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield14()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield14() {
        if (!hasCancelRejectedV2ReturnBitfield14()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield14());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield14()}
     */
    public boolean cancelRejectedV2ReturnBitfield14CancelRejectedV2ReturnBitfield14LegCfiCode() {
        return (cancelRejectedV2ReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield14()}
     */
    public boolean cancelRejectedV2ReturnBitfield14CancelRejectedV2ReturnBitfield14LegMaturityDate() {
        return ((cancelRejectedV2ReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield14()}
     */
    public boolean cancelRejectedV2ReturnBitfield14CancelRejectedV2ReturnBitfield14LegStrikePrice() {
        return ((cancelRejectedV2ReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 14 Quote Room Id
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield14()}
     */
    public boolean cancelRejectedV2ReturnBitfield14CancelRejectedV2ReturnBitfield14QuoteRoomId() {
        return ((cancelRejectedV2ReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield14()}
     */
    public boolean cancelRejectedV2ReturnBitfield14CancelRejectedV2ReturnBitfield14SecondaryExecId() {
        return ((cancelRejectedV2ReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield14()}
     */
    public boolean cancelRejectedV2ReturnBitfield14CancelRejectedV2ReturnBitfield14UserRequestId() {
        return ((cancelRejectedV2ReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 14 Username
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield14()}
     */
    public boolean cancelRejectedV2ReturnBitfield14CancelRejectedV2ReturnBitfield14Username() {
        return ((cancelRejectedV2ReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield14()}
     */
    public boolean cancelRejectedV2ReturnBitfield14CancelRejectedV2ReturnBitfield14UserStatus() {
        return ((cancelRejectedV2ReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield14() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet CancelRejectedV2 byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield15()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield15() {
        if (!hasCancelRejectedV2ReturnBitfield15()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield15());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield15()}
     */
    public boolean cancelRejectedV2ReturnBitfield15CancelRejectedV2ReturnBitfield15TradeReportingIndicator() {
        return (cancelRejectedV2ReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield15()}
     */
    public boolean cancelRejectedV2ReturnBitfield15CancelRejectedV2ReturnBitfield15EquityPartyId() {
        return ((cancelRejectedV2ReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield15()}
     */
    public boolean cancelRejectedV2ReturnBitfield15CancelRejectedV2ReturnBitfield15EquityNbboProtect() {
        return ((cancelRejectedV2ReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield15()}
     */
    public boolean cancelRejectedV2ReturnBitfield15CancelRejectedV2ReturnBitfield15MassCancelId() {
        return ((cancelRejectedV2ReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield15()}
     */
    public boolean cancelRejectedV2ReturnBitfield15CancelRejectedV2ReturnBitfield15TradePublishInd() {
        return ((cancelRejectedV2ReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield15()}
     */
    public boolean cancelRejectedV2ReturnBitfield15CancelRejectedV2ReturnBitfield15ReportTime() {
        return ((cancelRejectedV2ReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield15()}
     */
    public boolean cancelRejectedV2ReturnBitfield15CancelRejectedV2ReturnBitfield15LegSymbolSfx() {
        return ((cancelRejectedV2ReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield15()}
     */
    public boolean cancelRejectedV2ReturnBitfield15CancelRejectedV2ReturnBitfield15ClientIdAttr() {
        return ((cancelRejectedV2ReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield15() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet CancelRejectedV2 byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield16()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield16() {
        if (!hasCancelRejectedV2ReturnBitfield16()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield16());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield16()}
     */
    public boolean cancelRejectedV2ReturnBitfield16CancelRejectedV2ReturnBitfield16FrequentTraderId() {
        return (cancelRejectedV2ReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield16()}
     */
    public boolean cancelRejectedV2ReturnBitfield16CancelRejectedV2ReturnBitfield16SessionEligibility() {
        return ((cancelRejectedV2ReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield16()}
     */
    public boolean cancelRejectedV2ReturnBitfield16CancelRejectedV2ReturnBitfield16ComboOrder() {
        return ((cancelRejectedV2ReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield16()}
     */
    public boolean cancelRejectedV2ReturnBitfield16CancelRejectedV2ReturnBitfield16Compression() {
        return ((cancelRejectedV2ReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield16()}
     */
    public boolean cancelRejectedV2ReturnBitfield16CancelRejectedV2ReturnBitfield16FloorDestination() {
        return ((cancelRejectedV2ReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield16()}
     */
    public boolean cancelRejectedV2ReturnBitfield16CancelRejectedV2ReturnBitfield16FloorRoutingInst() {
        return ((cancelRejectedV2ReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 16 Multi Class Spread
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield16()}
     */
    public boolean cancelRejectedV2ReturnBitfield16CancelRejectedV2ReturnBitfield16MultiClassSpread() {
        return ((cancelRejectedV2ReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield16()}
     */
    public boolean cancelRejectedV2ReturnBitfield16CancelRejectedV2ReturnBitfield16OrderOrigin() {
        return ((cancelRejectedV2ReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield16() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet CancelRejectedV2 byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield17()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield17() {
        if (!hasCancelRejectedV2ReturnBitfield17()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield17());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield17()}
     */
    public boolean cancelRejectedV2ReturnBitfield17CancelRejectedV2ReturnBitfield17PriceType() {
        return (cancelRejectedV2ReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield17()}
     */
    public boolean cancelRejectedV2ReturnBitfield17CancelRejectedV2ReturnBitfield17StrategyId() {
        return ((cancelRejectedV2ReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield17()}
     */
    public boolean cancelRejectedV2ReturnBitfield17CancelRejectedV2ReturnBitfield17TradingSessionId() {
        return ((cancelRejectedV2ReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield17()}
     */
    public boolean cancelRejectedV2ReturnBitfield17CancelRejectedV2ReturnBitfield17TradeThroughAlertType() {
        return ((cancelRejectedV2ReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield17()}
     */
    public boolean cancelRejectedV2ReturnBitfield17CancelRejectedV2ReturnBitfield17SenderLocationId() {
        return ((cancelRejectedV2ReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield17()}
     */
    public boolean cancelRejectedV2ReturnBitfield17CancelRejectedV2ReturnBitfield17FloorTraderAcronym() {
        return ((cancelRejectedV2ReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield17()}
     */
    public boolean cancelRejectedV2ReturnBitfield17CancelRejectedV2ReturnBitfield17ExecLegCfiCode() {
        return ((cancelRejectedV2ReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield17()}
     */
    public boolean cancelRejectedV2ReturnBitfield17CancelRejectedV2ReturnBitfield17CustOrderHandlingInst() {
        return ((cancelRejectedV2ReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield17() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet CancelRejectedV2 byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield18()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield18() {
        if (!hasCancelRejectedV2ReturnBitfield18()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield18());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 18 Account Type
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield18()}
     */
    public boolean cancelRejectedV2ReturnBitfield18CancelRejectedV2ReturnBitfield18AccountType() {
        return (cancelRejectedV2ReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield18()}
     */
    public boolean cancelRejectedV2ReturnBitfield18CancelRejectedV2ReturnBitfield18CrossInitiator() {
        return ((cancelRejectedV2ReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield18()}
     */
    public boolean cancelRejectedV2ReturnBitfield18CancelRejectedV2ReturnBitfield18Subreason() {
        return ((cancelRejectedV2ReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield18()}
     */
    public boolean cancelRejectedV2ReturnBitfield18CancelRejectedV2ReturnBitfield18CrossTradeFlag() {
        return ((cancelRejectedV2ReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 18 Leg Price
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield18()}
     */
    public boolean cancelRejectedV2ReturnBitfield18CancelRejectedV2ReturnBitfield18LegPrice() {
        return ((cancelRejectedV2ReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 18 Held Indicator
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield18()}
     */
    public boolean cancelRejectedV2ReturnBitfield18CancelRejectedV2ReturnBitfield18HeldIndicator() {
        return ((cancelRejectedV2ReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield18()}
     */
    public boolean cancelRejectedV2ReturnBitfield18CancelRejectedV2ReturnBitfield18LocateBroker() {
        return ((cancelRejectedV2ReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 18 Multi Juris Reporting Ind
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield18()}
     */
    public boolean cancelRejectedV2ReturnBitfield18CancelRejectedV2ReturnBitfield18MultiJurisReportingInd() {
        return ((cancelRejectedV2ReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield18() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cancelRejectedV2ReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelRejectedV2ReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet CancelRejectedV2 byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCancelRejectedV2ReturnBitfield19()} says it is not on the wire
     */
    public byte cancelRejectedV2ReturnBitfield19() {
        if (!hasCancelRejectedV2ReturnBitfield19()) {
            throw new IllegalStateException("Cancel Rejected V 2 Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCancelRejectedV2ReturnBitfield19());
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 19 Reserved 1
     *
     * @return bit 0 of {@link #cancelRejectedV2ReturnBitfield19()}
     */
    public boolean cancelRejectedV2ReturnBitfield19CancelRejectedV2ReturnBitfield19Reserved1() {
        return (cancelRejectedV2ReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 19 Reserved 2
     *
     * @return bit 1 of {@link #cancelRejectedV2ReturnBitfield19()}
     */
    public boolean cancelRejectedV2ReturnBitfield19CancelRejectedV2ReturnBitfield19Reserved2() {
        return ((cancelRejectedV2ReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 19 Reserved 4
     *
     * @return bit 2 of {@link #cancelRejectedV2ReturnBitfield19()}
     */
    public boolean cancelRejectedV2ReturnBitfield19CancelRejectedV2ReturnBitfield19Reserved4() {
        return ((cancelRejectedV2ReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 19 Reserved 8
     *
     * @return bit 3 of {@link #cancelRejectedV2ReturnBitfield19()}
     */
    public boolean cancelRejectedV2ReturnBitfield19CancelRejectedV2ReturnBitfield19Reserved8() {
        return ((cancelRejectedV2ReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #cancelRejectedV2ReturnBitfield19()}
     */
    public boolean cancelRejectedV2ReturnBitfield19CancelRejectedV2ReturnBitfield19IntraFirmTradeInd() {
        return ((cancelRejectedV2ReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 19 Reserved 32
     *
     * @return bit 5 of {@link #cancelRejectedV2ReturnBitfield19()}
     */
    public boolean cancelRejectedV2ReturnBitfield19CancelRejectedV2ReturnBitfield19Reserved32() {
        return ((cancelRejectedV2ReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 19 Reserved 64
     *
     * @return bit 6 of {@link #cancelRejectedV2ReturnBitfield19()}
     */
    public boolean cancelRejectedV2ReturnBitfield19CancelRejectedV2ReturnBitfield19Reserved64() {
        return ((cancelRejectedV2ReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Cancel Rejected V 2 Return Bitfield 19 Reserved 128
     *
     * @return bit 7 of {@link #cancelRejectedV2ReturnBitfield19()}
     */
    public boolean cancelRejectedV2ReturnBitfield19CancelRejectedV2ReturnBitfield19Reserved128() {
        return ((cancelRejectedV2ReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCancelRejectedV2ReturnBitfield19() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedV2ReturnBitfield1() && cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1Side());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell 5 = Sell Short 6 = Sell Short Exempt H = Sell Undisclosed
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell 5 = Sell Short 6 = Sell Short Exempt H = Sell Undisclosed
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #pegDifference()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPegDifference() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedV2ReturnBitfield1() && cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1PegDifference());
    }

    /**
     * Peg Difference
     *
     * @return the raw integer, the value times ten to the power of PEG_DIFFERENCE_DECIMALS
     * @throws IllegalStateException when {@link #hasPegDifference()} says it is not on the wire
     */
    public long pegDifference() {
        if (!hasPegDifference()) {
            throw new IllegalStateException("Peg Difference is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfPegDifference());
    }

    private int offsetOfPegDifference() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedV2ReturnBitfield1() && cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1Price());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedV2ReturnBitfield1() && cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1ExecInst());
    }

    /**
     * Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Exec Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public char execInstRaw() {
        if (!hasExecInst()) {
            throw new IllegalStateException("Exec Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExecInst()) & 0xFF);
    }

    private int offsetOfExecInst() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedV2ReturnBitfield1() && cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1OrdType());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedV2ReturnBitfield1() && cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1TimeInForce());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasCancelRejectedV2ReturnBitfield1() && cancelRejectedV2ReturnBitfield1CancelRejectedV2ReturnBitfield1MinQty());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbol()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbol() {
        return (numberOfReturnBitfields() >= 2L) && (hasCancelRejectedV2ReturnBitfield2() && cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2Symbol());
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbol()} says it is not on the wire
     */
    public TextView symbol() {
        if (!hasSymbol()) {
            throw new IllegalStateException("Symbol is not on the wire");
        }
        return symbolView.wrap(buffer, offset + offsetOfSymbol());
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbol()} says it is not on the wire
     */
    public long symbolRaw() {
        if (!hasSymbol()) {
            throw new IllegalStateException("Symbol is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbol());
    }

    private int offsetOfSymbol() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #currency()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCurrency() {
        return (numberOfReturnBitfields() >= 2L) && (hasCancelRejectedV2ReturnBitfield2() && cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2Currency());
    }

    /**
     * Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCurrency()} says it is not on the wire
     */
    public TextView currency() {
        if (!hasCurrency()) {
            throw new IllegalStateException("Currency is not on the wire");
        }
        return currencyView.wrap(buffer, offset + offsetOfCurrency());
    }

    /**
     * Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCurrency()} says it is not on the wire
     */
    public long currencyRaw() {
        if (!hasCurrency()) {
            throw new IllegalStateException("Currency is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfCurrency());
    }

    private int offsetOfCurrency() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0);
    }

    /**
     * Gets whether {@link #idSource()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasIdSource() {
        return (numberOfReturnBitfields() >= 2L) && (hasCancelRejectedV2ReturnBitfield2() && cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2IdSource());
    }

    /**
     * Id Source
     *
     * @return the value, or null when the protocol declares none for {@link #idSourceRaw()}
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public IdSource idSource() {
        return IdSource.get(idSourceRaw());
    }

    /**
     * Id Source
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public char idSourceRaw() {
        if (!hasIdSource()) {
            throw new IllegalStateException("Id Source is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfIdSource()) & 0xFF);
    }

    private int offsetOfIdSource() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0);
    }

    /**
     * Gets whether {@link #securityId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityId() {
        return (numberOfReturnBitfields() >= 2L) && (hasCancelRejectedV2ReturnBitfield2() && cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2SecurityId());
    }

    /**
     * Security Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityId()} says it is not on the wire
     */
    public TextView securityId() {
        if (!hasSecurityId()) {
            throw new IllegalStateException("Security Id is not on the wire");
        }
        return securityIdView.wrap(buffer, offset + offsetOfSecurityId());
    }

    private int offsetOfSecurityId() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0);
    }

    /**
     * Gets whether {@link #securityExchange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityExchange() {
        return (numberOfReturnBitfields() >= 2L) && (hasCancelRejectedV2ReturnBitfield2() && cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2SecurityExchange());
    }

    /**
     * Security Exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityExchange()} says it is not on the wire
     */
    public TextView securityExchange() {
        if (!hasSecurityExchange()) {
            throw new IllegalStateException("Security Exchange is not on the wire");
        }
        return securityExchangeView.wrap(buffer, offset + offsetOfSecurityExchange());
    }

    /**
     * Security Exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSecurityExchange()} says it is not on the wire
     */
    public long securityExchangeRaw() {
        if (!hasSecurityExchange()) {
            throw new IllegalStateException("Security Exchange is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfSecurityExchange()) & 0xFFFFFFFFL);
    }

    private int offsetOfSecurityExchange() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasCancelRejectedV2ReturnBitfield2() && cancelRejectedV2ReturnBitfield2CancelRejectedV2ReturnBitfield2Capacity());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0);
    }

    /**
     * Gets whether {@link #extExecInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExtExecInst() {
        return (numberOfReturnBitfields() >= 6L) && (hasCancelRejectedV2ReturnBitfield6() && cancelRejectedV2ReturnBitfield6CancelRejectedV2ReturnBitfield6ExtExecInst());
    }

    /**
     * Ext Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #extExecInstRaw()}
     * @throws IllegalStateException when {@link #hasExtExecInst()} says it is not on the wire
     */
    public ExtExecInst extExecInst() {
        return ExtExecInst.get(extExecInstRaw());
    }

    /**
     * Ext Exec Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExtExecInst()} says it is not on the wire
     */
    public char extExecInstRaw() {
        if (!hasExtExecInst()) {
            throw new IllegalStateException("Ext Exec Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExtExecInst()) & 0xFF);
    }

    private int offsetOfExtExecInst() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #liquidityProvision()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLiquidityProvision() {
        return (numberOfReturnBitfields() >= 9L) && (hasCancelRejectedV2ReturnBitfield9() && cancelRejectedV2ReturnBitfield9CancelRejectedV2ReturnBitfield9LiquidityProvision());
    }

    /**
     * Liquidity Provision
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionRaw()}
     * @throws IllegalStateException when {@link #hasLiquidityProvision()} says it is not on the wire
     */
    public LiquidityProvision liquidityProvision() {
        return LiquidityProvision.get(liquidityProvisionRaw());
    }

    /**
     * Liquidity Provision
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLiquidityProvision()} says it is not on the wire
     */
    public char liquidityProvisionRaw() {
        if (!hasLiquidityProvision()) {
            throw new IllegalStateException("Liquidity Provision is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfLiquidityProvision()) & 0xFF);
    }

    private int offsetOfLiquidityProvision() {
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasExtExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #waiverType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasWaiverType() {
        return (numberOfReturnBitfields() >= 10L) && (hasCancelRejectedV2ReturnBitfield10() && cancelRejectedV2ReturnBitfield10CancelRejectedV2ReturnBitfield10WaiverType());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clientQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientQualifiedRole() {
        return (numberOfReturnBitfields() >= 10L) && (hasCancelRejectedV2ReturnBitfield10() && cancelRejectedV2ReturnBitfield10CancelRejectedV2ReturnBitfield10ClientQualifiedRole());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clientId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientId() {
        return (numberOfReturnBitfields() >= 11L) && (hasCancelRejectedV2ReturnBitfield11() && cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11ClientId());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorId() {
        return (numberOfReturnBitfields() >= 11L) && (hasCancelRejectedV2ReturnBitfield11() && cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11InvestorId());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #executorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorId() {
        return (numberOfReturnBitfields() >= 11L) && (hasCancelRejectedV2ReturnBitfield11() && cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11ExecutorId());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderOrigination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigination() {
        return (numberOfReturnBitfields() >= 11L) && (hasCancelRejectedV2ReturnBitfield11() && cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11OrderOrigination());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #algorithmicIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAlgorithmicIndicator() {
        return (numberOfReturnBitfields() >= 11L) && (hasCancelRejectedV2ReturnBitfield11() && cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11AlgorithmicIndicator());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorQualifiedRole() {
        return (numberOfReturnBitfields() >= 11L) && (hasCancelRejectedV2ReturnBitfield11() && cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11InvestorQualifiedRole());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #executorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorQualifiedRole() {
        return (numberOfReturnBitfields() >= 11L) && (hasCancelRejectedV2ReturnBitfield11() && cancelRejectedV2ReturnBitfield11CancelRejectedV2ReturnBitfield11ExecutorQualifiedRole());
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
        return 91 + (hasCancelRejectedV2ReturnBitfield1() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield2() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield3() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield4() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield5() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield6() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield7() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield8() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield9() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield10() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield11() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield12() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield13() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield14() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield15() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield16() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield17() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield18() ? 1 : 0) + (hasCancelRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0);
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
        if (hasCancelRejectedV2ReturnBitfield1()) {
            builder.append(", cancelRejectedV2ReturnBitfield1=").append(cancelRejectedV2ReturnBitfield1());
        }
        if (hasCancelRejectedV2ReturnBitfield2()) {
            builder.append(", cancelRejectedV2ReturnBitfield2=").append(cancelRejectedV2ReturnBitfield2());
        }
        if (hasCancelRejectedV2ReturnBitfield3()) {
            builder.append(", cancelRejectedV2ReturnBitfield3=").append(cancelRejectedV2ReturnBitfield3());
        }
        if (hasCancelRejectedV2ReturnBitfield4()) {
            builder.append(", cancelRejectedV2ReturnBitfield4=").append(cancelRejectedV2ReturnBitfield4());
        }
        if (hasCancelRejectedV2ReturnBitfield5()) {
            builder.append(", cancelRejectedV2ReturnBitfield5=").append(cancelRejectedV2ReturnBitfield5());
        }
        if (hasCancelRejectedV2ReturnBitfield6()) {
            builder.append(", cancelRejectedV2ReturnBitfield6=").append(cancelRejectedV2ReturnBitfield6());
        }
        if (hasCancelRejectedV2ReturnBitfield7()) {
            builder.append(", cancelRejectedV2ReturnBitfield7=").append(cancelRejectedV2ReturnBitfield7());
        }
        if (hasCancelRejectedV2ReturnBitfield8()) {
            builder.append(", cancelRejectedV2ReturnBitfield8=").append(cancelRejectedV2ReturnBitfield8());
        }
        if (hasCancelRejectedV2ReturnBitfield9()) {
            builder.append(", cancelRejectedV2ReturnBitfield9=").append(cancelRejectedV2ReturnBitfield9());
        }
        if (hasCancelRejectedV2ReturnBitfield10()) {
            builder.append(", cancelRejectedV2ReturnBitfield10=").append(cancelRejectedV2ReturnBitfield10());
        }
        if (hasCancelRejectedV2ReturnBitfield11()) {
            builder.append(", cancelRejectedV2ReturnBitfield11=").append(cancelRejectedV2ReturnBitfield11());
        }
        if (hasCancelRejectedV2ReturnBitfield12()) {
            builder.append(", cancelRejectedV2ReturnBitfield12=").append(cancelRejectedV2ReturnBitfield12());
        }
        if (hasCancelRejectedV2ReturnBitfield13()) {
            builder.append(", cancelRejectedV2ReturnBitfield13=").append(cancelRejectedV2ReturnBitfield13());
        }
        if (hasCancelRejectedV2ReturnBitfield14()) {
            builder.append(", cancelRejectedV2ReturnBitfield14=").append(cancelRejectedV2ReturnBitfield14());
        }
        if (hasCancelRejectedV2ReturnBitfield15()) {
            builder.append(", cancelRejectedV2ReturnBitfield15=").append(cancelRejectedV2ReturnBitfield15());
        }
        if (hasCancelRejectedV2ReturnBitfield16()) {
            builder.append(", cancelRejectedV2ReturnBitfield16=").append(cancelRejectedV2ReturnBitfield16());
        }
        if (hasCancelRejectedV2ReturnBitfield17()) {
            builder.append(", cancelRejectedV2ReturnBitfield17=").append(cancelRejectedV2ReturnBitfield17());
        }
        if (hasCancelRejectedV2ReturnBitfield18()) {
            builder.append(", cancelRejectedV2ReturnBitfield18=").append(cancelRejectedV2ReturnBitfield18());
        }
        if (hasCancelRejectedV2ReturnBitfield19()) {
            builder.append(", cancelRejectedV2ReturnBitfield19=").append(cancelRejectedV2ReturnBitfield19());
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
        if (hasPegDifference()) {
            builder.append(", pegDifference=").append(pegDifference());
        }
        if (hasPrice()) {
            builder.append(", price=").append(price());
        }
        if (hasExecInst()) {
            ExecInst execInst = execInst();
            if (execInst == null) {
                builder.append(", execInst=").append(execInstRaw());
            }
            else {
                builder.append(", execInst=").append(execInst.name());
            }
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
        if (hasSymbol()) {
            builder.append(", symbol=").append(symbol());
        }
        if (hasCurrency()) {
            builder.append(", currency=").append(currency());
        }
        if (hasIdSource()) {
            IdSource idSource = idSource();
            if (idSource == null) {
                builder.append(", idSource=").append(idSourceRaw());
            }
            else {
                builder.append(", idSource=").append(idSource.name());
            }
        }
        if (hasSecurityId()) {
            builder.append(", securityId=").append(securityId());
        }
        if (hasSecurityExchange()) {
            builder.append(", securityExchange=").append(securityExchange());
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
        if (hasExtExecInst()) {
            ExtExecInst extExecInst = extExecInst();
            if (extExecInst == null) {
                builder.append(", extExecInst=").append(extExecInstRaw());
            }
            else {
                builder.append(", extExecInst=").append(extExecInst.name());
            }
        }
        if (hasLiquidityProvision()) {
            LiquidityProvision liquidityProvision = liquidityProvision();
            if (liquidityProvision == null) {
                builder.append(", liquidityProvision=").append(liquidityProvisionRaw());
            }
            else {
                builder.append(", liquidityProvision=").append(liquidityProvision.name());
            }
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
