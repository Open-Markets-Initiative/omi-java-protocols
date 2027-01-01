package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.Capacity;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.CtiCode;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.CustOrderHandlingInst;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.OpenClose;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.OrdType;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.OrderRejectReason;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.Side;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.TimeInForce;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.TextView;

/**
 * Represents the OrderRejectedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Rejected Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Rejected Message";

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
     * Where {@link #orderRejectReason()} starts, from the message's start.
     */
    public static final int ORDER_REJECT_REASON_OFFSET = 28;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 29;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 90;

    /**
     * Where {@link #orderRejectedReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_REJECTED_RETURN_BITFIELD_1_OFFSET = 91;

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

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView oeoidView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRejectedMessage() {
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
        if (hasOrderRejectedReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield18()) {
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
        if (hasAccount()) {
            length += 16;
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
        if (hasClearingAccount()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPreventMatch()) {
            length += 3;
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
        if (hasFrequentTraderId()) {
            length += 6;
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
     * Reason for an order rejection. See ‘Section 8 – Reason Codes’ for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #orderRejectReasonRaw()}
     */
    public OrderRejectReason orderRejectReason() {
        return OrderRejectReason.get(orderRejectReasonRaw());
    }

    /**
     * Reason for an order rejection. See ‘Section 8 – Reason Codes’ for a list of possible reasons.
     *
     * @return the value as it was sent
     */
    public char orderRejectReasonRaw() {
        return (char) (buffer.getByte(offset + ORDER_REJECT_REASON_OFFSET) & 0xFF);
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
     * Gets whether {@link #orderRejectedReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderRejected byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield1()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield1() {
        if (!hasOrderRejectedReturnBitfield1()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_REJECTED_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Rejected Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1Side() {
        return (orderRejectedReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1PegDifference() {
        return ((orderRejectedReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1Price() {
        return ((orderRejectedReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1ExecInst() {
        return ((orderRejectedReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1OrdType() {
        return ((orderRejectedReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1TimeInForce() {
        return ((orderRejectedReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1MinQty() {
        return ((orderRejectedReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1MaxRemovePct() {
        return ((orderRejectedReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderRejected byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield2()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield2() {
        if (!hasOrderRejectedReturnBitfield2()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield2());
    }

    /**
     * Order Rejected Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Symbol() {
        return (orderRejectedReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2SymbolSfx() {
        return ((orderRejectedReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Currency() {
        return ((orderRejectedReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2IdSource() {
        return ((orderRejectedReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2SecurityId() {
        return ((orderRejectedReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2SecurityExchange() {
        return ((orderRejectedReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Capacity() {
        return ((orderRejectedReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Reserved
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Reserved() {
        return ((orderRejectedReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield2() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderRejected byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield3()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield3() {
        if (!hasOrderRejectedReturnBitfield3()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield3());
    }

    /**
     * Order Rejected Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3Account() {
        return (orderRejectedReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3ClearingFirm() {
        return ((orderRejectedReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3ClearingAccount() {
        return ((orderRejectedReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3DisplayIndicator() {
        return ((orderRejectedReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3MaxFloor() {
        return ((orderRejectedReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3DiscretionAmount() {
        return ((orderRejectedReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3OrderQty() {
        return ((orderRejectedReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3PreventMatch() {
        return ((orderRejectedReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield3() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderRejected byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield4()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield4() {
        if (!hasOrderRejectedReturnBitfield4()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield4());
    }

    /**
     * Order Rejected Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4MaturityDate() {
        return (orderRejectedReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4StrikePrice() {
        return ((orderRejectedReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4PutOrCall() {
        return ((orderRejectedReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4OpenClose() {
        return ((orderRejectedReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4ClOrdIdBatch() {
        return ((orderRejectedReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4CorrectedSize() {
        return ((orderRejectedReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4PartyId() {
        return ((orderRejectedReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4AccessFee() {
        return ((orderRejectedReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield4() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderRejected byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield5()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield5() {
        if (!hasOrderRejectedReturnBitfield5()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield5());
    }

    /**
     * Order Rejected Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5OrigClOrdId() {
        return (orderRejectedReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5LeavesQty() {
        return ((orderRejectedReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5LastShares() {
        return ((orderRejectedReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5LastPx() {
        return ((orderRejectedReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5DisplayPrice() {
        return ((orderRejectedReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5WorkingPrice() {
        return ((orderRejectedReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5BaseLiquidityIndicator() {
        return ((orderRejectedReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5ExpireTime() {
        return ((orderRejectedReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield5() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderRejected byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield6()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield6() {
        if (!hasOrderRejectedReturnBitfield6()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield6());
    }

    /**
     * Order Rejected Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6SecondaryOrderId() {
        return (orderRejectedReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6Ccp() {
        return ((orderRejectedReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6ContraCapacity() {
        return ((orderRejectedReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Attributed Order
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6AttributedOrder() {
        return ((orderRejectedReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6ExtExecInst() {
        return ((orderRejectedReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6BulkOrderIds() {
        return ((orderRejectedReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6BulkRejectReasons() {
        return ((orderRejectedReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6PartyRole() {
        return ((orderRejectedReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield6() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderRejected byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield7()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield7() {
        if (!hasOrderRejectedReturnBitfield7()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield7());
    }

    /**
     * Order Rejected Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7SubLiquidityIndicator() {
        return (orderRejectedReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7TradeReportTypeReturn() {
        return ((orderRejectedReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7TradePublishIndReturn() {
        return ((orderRejectedReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7Text() {
        return ((orderRejectedReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7Bid() {
        return ((orderRejectedReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7Offer() {
        return ((orderRejectedReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7LargeSize() {
        return ((orderRejectedReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7LastMkt() {
        return ((orderRejectedReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield7() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderRejected byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield8()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield8() {
        if (!hasOrderRejectedReturnBitfield8()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield8());
    }

    /**
     * Order Rejected Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8FeeCode() {
        return (orderRejectedReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8EchoText() {
        return ((orderRejectedReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8StopPx() {
        return ((orderRejectedReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8RoutingInst() {
        return ((orderRejectedReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8RoutStrategy() {
        return ((orderRejectedReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8RouteDeliveryMethod() {
        return ((orderRejectedReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8ExDestination() {
        return ((orderRejectedReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8TradeReportRefId() {
        return ((orderRejectedReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield8() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderRejected byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield9()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield9() {
        if (!hasOrderRejectedReturnBitfield9()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield9());
    }

    /**
     * Order Rejected Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9MarketingFeeCode() {
        return (orderRejectedReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9TargetPartyId() {
        return ((orderRejectedReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9AuctionId() {
        return ((orderRejectedReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9OrderCategory() {
        return ((orderRejectedReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9LiquidityProvision() {
        return ((orderRejectedReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9CmtaNumber() {
        return ((orderRejectedReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9CrossType() {
        return ((orderRejectedReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9CrossPrioritization() {
        return ((orderRejectedReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield9() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderRejected byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield10()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield10() {
        if (!hasOrderRejectedReturnBitfield10()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield10());
    }

    /**
     * Order Rejected Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10CrossId() {
        return (orderRejectedReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10AllocQty() {
        return ((orderRejectedReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10GiveUpFirmId() {
        return ((orderRejectedReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Routing F Irm Id
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10RoutingFIrmId() {
        return ((orderRejectedReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10WaiverType() {
        return ((orderRejectedReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10CrossExclusionIndicator() {
        return ((orderRejectedReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10PriceFormation() {
        return ((orderRejectedReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10ClientQualifiedRole() {
        return ((orderRejectedReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield10() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderRejected byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield11()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield11() {
        if (!hasOrderRejectedReturnBitfield11()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield11());
    }

    /**
     * Order Rejected Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11ClientId() {
        return (orderRejectedReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11InvestorId() {
        return ((orderRejectedReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11ExecutorId() {
        return ((orderRejectedReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11OrderOrigination() {
        return ((orderRejectedReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11Algo() {
        return ((orderRejectedReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11DeferralReason() {
        return ((orderRejectedReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11InvestorQualifiedRole() {
        return ((orderRejectedReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11ExecutorQualifiedRole() {
        return ((orderRejectedReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield11() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderRejected byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield12()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield12() {
        if (!hasOrderRejectedReturnBitfield12()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield12());
    }

    /**
     * Order Rejected Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12CtiCode() {
        return (orderRejectedReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ManualOrderIndicator() {
        return ((orderRejectedReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Oeoid
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12Oeoid() {
        return ((orderRejectedReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12TradeDate() {
        return ((orderRejectedReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ClearingPrice() {
        return ((orderRejectedReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ClearingSize() {
        return ((orderRejectedReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ClearingSymbol() {
        return ((orderRejectedReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Reserved
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12Reserved() {
        return ((orderRejectedReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield12() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderRejected byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield13()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield13() {
        if (!hasOrderRejectedReturnBitfield13()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield13());
    }

    /**
     * Order Rejected Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13CumQty() {
        return (orderRejectedReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13DayOrderQty() {
        return ((orderRejectedReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13DayCumQty() {
        return ((orderRejectedReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13AvgPx() {
        return ((orderRejectedReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13DayAvgPx() {
        return ((orderRejectedReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13PendingStatus() {
        return ((orderRejectedReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13DrillThruProtection() {
        return ((orderRejectedReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13MultilegReportingType() {
        return ((orderRejectedReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield13() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderRejected byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield14()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield14() {
        if (!hasOrderRejectedReturnBitfield14()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield14());
    }

    /**
     * Order Rejected Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14LegCfiCode() {
        return (orderRejectedReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14LegMaturityDate() {
        return ((orderRejectedReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14LegStrikePrice() {
        return ((orderRejectedReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14RoomId() {
        return ((orderRejectedReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14SecondaryExecId() {
        return ((orderRejectedReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14UserRequestId() {
        return ((orderRejectedReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14SisUsername() {
        return ((orderRejectedReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14UserStatus() {
        return ((orderRejectedReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield14() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderRejected byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield15()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield15() {
        if (!hasOrderRejectedReturnBitfield15()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield15());
    }

    /**
     * Order Rejected Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15TradeReportingIndicator() {
        return (orderRejectedReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15EquityPartyId() {
        return ((orderRejectedReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15EquityNbboProtect() {
        return ((orderRejectedReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15MassCancelId() {
        return ((orderRejectedReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15TradePublishInd() {
        return ((orderRejectedReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15ReportTime() {
        return ((orderRejectedReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15LegSymbolSfx() {
        return ((orderRejectedReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15ClientIdAttr() {
        return ((orderRejectedReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield15() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderRejected byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield16()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield16() {
        if (!hasOrderRejectedReturnBitfield16()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield16());
    }

    /**
     * Order Rejected Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16FrequentTraderId() {
        return (orderRejectedReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16SessionEligibility() {
        return ((orderRejectedReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16ComboOrder() {
        return ((orderRejectedReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16Compression() {
        return ((orderRejectedReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16FloorDestination() {
        return ((orderRejectedReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16FloorRoutingInst() {
        return ((orderRejectedReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16MultiClassSprd() {
        return ((orderRejectedReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16OrderOrigin() {
        return ((orderRejectedReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield16() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderRejected byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield17()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield17() {
        if (!hasOrderRejectedReturnBitfield17()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield17());
    }

    /**
     * Order Rejected Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17PriceType() {
        return (orderRejectedReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17StrategyId() {
        return ((orderRejectedReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17TradingSessionId() {
        return ((orderRejectedReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17TradeThroughAlertType() {
        return ((orderRejectedReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17SenderLocationId() {
        return ((orderRejectedReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17FloorTraderAcronym() {
        return ((orderRejectedReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17ExecLegCfiCode() {
        return ((orderRejectedReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17CustOrderHandlingInst() {
        return ((orderRejectedReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield17() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderRejected byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield18()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield18() {
        if (!hasOrderRejectedReturnBitfield18()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield18());
    }

    /**
     * Order Rejected Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Reserved1() {
        return (orderRejectedReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18CrossInitiator() {
        return ((orderRejectedReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Subreason() {
        return ((orderRejectedReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Reserved 8
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Reserved8() {
        return ((orderRejectedReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Reserved16() {
        return ((orderRejectedReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Reserved 32
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Reserved32() {
        return ((orderRejectedReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Reserved 64
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Reserved64() {
        return ((orderRejectedReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Reserved128() {
        return ((orderRejectedReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield18() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1Side());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1Price());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1OrdType());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1TimeInForce());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1MinQty());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRejectedReturnBitfield2() && orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Symbol());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRejectedReturnBitfield2() && orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Capacity());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3Account());
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasAccount()} says it is not on the wire
     */
    public TextView account() {
        if (!hasAccount()) {
            throw new IllegalStateException("Account is not on the wire");
        }
        return accountView.wrap(buffer, offset + offsetOfAccount());
    }

    private int offsetOfAccount() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3ClearingFirm());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3ClearingAccount());
    }

    /**
     * Clearing Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingAccount()} says it is not on the wire
     */
    public TextView clearingAccount() {
        if (!hasClearingAccount()) {
            throw new IllegalStateException("Clearing Account is not on the wire");
        }
        return clearingAccountView.wrap(buffer, offset + offsetOfClearingAccount());
    }

    /**
     * Clearing Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingAccount()} says it is not on the wire
     */
    public long clearingAccountRaw() {
        if (!hasClearingAccount()) {
            throw new IllegalStateException("Clearing Account is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingAccount()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingAccount() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQty() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3OrderQty());
    }

    /**
     * Corresponds to OrderQty (38) in CFE FIX. Order quantity. System limit is 999,999 contracts.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderQty()} says it is not on the wire
     */
    public long orderQty() {
        if (!hasOrderQty()) {
            throw new IllegalStateException("Order Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOrderQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfOrderQty() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3PreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public TextView preventMatch() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return preventMatchView.wrap(buffer, offset + offsetOfPreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public long preventMatchRaw() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfPreventMatch());
    }

    private int offsetOfPreventMatch() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderRejectedReturnBitfield4() && orderRejectedReturnBitfield4OrderRejectedReturnBitfield4MaturityDate());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderRejectedReturnBitfield4() && orderRejectedReturnBitfield4OrderRejectedReturnBitfield4OpenClose());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRejectedReturnBitfield8() && orderRejectedReturnBitfield8OrderRejectedReturnBitfield8StopPx());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderRejectedReturnBitfield9() && orderRejectedReturnBitfield9OrderRejectedReturnBitfield9CmtaNumber());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ctiCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCtiCode() {
        return (numberOfReturnBitfields() >= 12L) && (hasOrderRejectedReturnBitfield12() && orderRejectedReturnBitfield12OrderRejectedReturnBitfield12CtiCode());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #manualOrderIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasManualOrderIndicator() {
        return (numberOfReturnBitfields() >= 12L) && (hasOrderRejectedReturnBitfield12() && orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ManualOrderIndicator());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0);
    }

    /**
     * Gets whether {@link #oeoid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOeoid() {
        return (numberOfReturnBitfields() >= 12L) && (hasOrderRejectedReturnBitfield12() && orderRejectedReturnBitfield12OrderRejectedReturnBitfield12Oeoid());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderRejectedReturnBitfield16() && orderRejectedReturnBitfield16OrderRejectedReturnBitfield16FrequentTraderId());
    }

    /**
     * Frequent Trader Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasFrequentTraderId()} says it is not on the wire
     */
    public TextView frequentTraderId() {
        if (!hasFrequentTraderId()) {
            throw new IllegalStateException("Frequent Trader Id is not on the wire");
        }
        return frequentTraderIdView.wrap(buffer, offset + offsetOfFrequentTraderId());
    }

    /**
     * Frequent Trader Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasFrequentTraderId()} says it is not on the wire
     */
    public long frequentTraderIdRaw() {
        if (!hasFrequentTraderId()) {
            throw new IllegalStateException("Frequent Trader Id is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfFrequentTraderId());
    }

    private int offsetOfFrequentTraderId() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0);
    }

    /**
     * Gets whether {@link #custOrderHandlingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustOrderHandlingInst() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderRejectedReturnBitfield17() && orderRejectedReturnBitfield17OrderRejectedReturnBitfield17CustOrderHandlingInst());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        OrderRejectReason orderRejectReason = orderRejectReason();
        if (orderRejectReason == null) {
            builder.append(", orderRejectReason=").append(orderRejectReasonRaw());
        }
        else {
            builder.append(", orderRejectReason=").append(orderRejectReason.name());
        }
        builder.append(", text=").append(text());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasOrderRejectedReturnBitfield1()) {
            builder.append(", orderRejectedReturnBitfield1=").append(orderRejectedReturnBitfield1());
        }
        if (hasOrderRejectedReturnBitfield2()) {
            builder.append(", orderRejectedReturnBitfield2=").append(orderRejectedReturnBitfield2());
        }
        if (hasOrderRejectedReturnBitfield3()) {
            builder.append(", orderRejectedReturnBitfield3=").append(orderRejectedReturnBitfield3());
        }
        if (hasOrderRejectedReturnBitfield4()) {
            builder.append(", orderRejectedReturnBitfield4=").append(orderRejectedReturnBitfield4());
        }
        if (hasOrderRejectedReturnBitfield5()) {
            builder.append(", orderRejectedReturnBitfield5=").append(orderRejectedReturnBitfield5());
        }
        if (hasOrderRejectedReturnBitfield6()) {
            builder.append(", orderRejectedReturnBitfield6=").append(orderRejectedReturnBitfield6());
        }
        if (hasOrderRejectedReturnBitfield7()) {
            builder.append(", orderRejectedReturnBitfield7=").append(orderRejectedReturnBitfield7());
        }
        if (hasOrderRejectedReturnBitfield8()) {
            builder.append(", orderRejectedReturnBitfield8=").append(orderRejectedReturnBitfield8());
        }
        if (hasOrderRejectedReturnBitfield9()) {
            builder.append(", orderRejectedReturnBitfield9=").append(orderRejectedReturnBitfield9());
        }
        if (hasOrderRejectedReturnBitfield10()) {
            builder.append(", orderRejectedReturnBitfield10=").append(orderRejectedReturnBitfield10());
        }
        if (hasOrderRejectedReturnBitfield11()) {
            builder.append(", orderRejectedReturnBitfield11=").append(orderRejectedReturnBitfield11());
        }
        if (hasOrderRejectedReturnBitfield12()) {
            builder.append(", orderRejectedReturnBitfield12=").append(orderRejectedReturnBitfield12());
        }
        if (hasOrderRejectedReturnBitfield13()) {
            builder.append(", orderRejectedReturnBitfield13=").append(orderRejectedReturnBitfield13());
        }
        if (hasOrderRejectedReturnBitfield14()) {
            builder.append(", orderRejectedReturnBitfield14=").append(orderRejectedReturnBitfield14());
        }
        if (hasOrderRejectedReturnBitfield15()) {
            builder.append(", orderRejectedReturnBitfield15=").append(orderRejectedReturnBitfield15());
        }
        if (hasOrderRejectedReturnBitfield16()) {
            builder.append(", orderRejectedReturnBitfield16=").append(orderRejectedReturnBitfield16());
        }
        if (hasOrderRejectedReturnBitfield17()) {
            builder.append(", orderRejectedReturnBitfield17=").append(orderRejectedReturnBitfield17());
        }
        if (hasOrderRejectedReturnBitfield18()) {
            builder.append(", orderRejectedReturnBitfield18=").append(orderRejectedReturnBitfield18());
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
        if (hasAccount()) {
            builder.append(", account=").append(account());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        if (hasClearingAccount()) {
            builder.append(", clearingAccount=").append(clearingAccount());
        }
        if (hasOrderQty()) {
            builder.append(", orderQty=").append(orderQty());
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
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
        if (hasFrequentTraderId()) {
            builder.append(", frequentTraderId=").append(frequentTraderId());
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
