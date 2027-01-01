package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OrderRejectReason;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the ComplexInstrumentRejectedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Complex Instrument Rejected Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexInstrumentRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Instrument Rejected Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 95;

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
     * Where {@link #noOfSecurities()} starts, from the message's start.
     */
    public static final int NO_OF_SECURITIES_OFFSET = 89;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 94;

    /**
     * Where {@link #complexInstrumentRejectedReturnBitfield1()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_REJECTED_RETURN_BITFIELD_1_OFFSET = 95;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexInstrumentRejectedMessage() {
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
        if (hasComplexInstrumentRejectedReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComplexInstrumentRejectedReturnBitfield21()) {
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
     * Reason for an order rejection. See Order Reason Codes for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #orderRejectReasonRaw()}
     */
    public OrderRejectReason orderRejectReason() {
        return OrderRejectReason.get(orderRejectReasonRaw());
    }

    /**
     * Reason for an order rejection. See Order Reason Codes for a list of possible reasons.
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
     * Corresponds to NoOfSecurities (8641) in Cboe FIX. Indicates the number of securities created by the member in the trading session.
     *
     * @return the value
     */
    public long noOfSecurities() {
        return Codec.getIntLE(buffer, offset + NO_OF_SECURITIES_OFFSET) & 0xFFFFFFFFL;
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
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield1()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield1() {
        if (!hasComplexInstrumentRejectedReturnBitfield1()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + COMPLEX_INSTRUMENT_REJECTED_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Complex Instrument Rejected Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield1()}
     */
    public boolean complexInstrumentRejectedReturnBitfield1ComplexInstrumentRejectedReturnBitfield1Side() {
        return (complexInstrumentRejectedReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield1()}
     */
    public boolean complexInstrumentRejectedReturnBitfield1ComplexInstrumentRejectedReturnBitfield1PegDifference() {
        return ((complexInstrumentRejectedReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield1()}
     */
    public boolean complexInstrumentRejectedReturnBitfield1ComplexInstrumentRejectedReturnBitfield1Price() {
        return ((complexInstrumentRejectedReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield1()}
     */
    public boolean complexInstrumentRejectedReturnBitfield1ComplexInstrumentRejectedReturnBitfield1ExecInst() {
        return ((complexInstrumentRejectedReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield1()}
     */
    public boolean complexInstrumentRejectedReturnBitfield1ComplexInstrumentRejectedReturnBitfield1OrdType() {
        return ((complexInstrumentRejectedReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield1()}
     */
    public boolean complexInstrumentRejectedReturnBitfield1ComplexInstrumentRejectedReturnBitfield1TimeInForce() {
        return ((complexInstrumentRejectedReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield1()}
     */
    public boolean complexInstrumentRejectedReturnBitfield1ComplexInstrumentRejectedReturnBitfield1MinQty() {
        return ((complexInstrumentRejectedReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield1()}
     */
    public boolean complexInstrumentRejectedReturnBitfield1ComplexInstrumentRejectedReturnBitfield1Reserved() {
        return ((complexInstrumentRejectedReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield2()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield2() {
        if (!hasComplexInstrumentRejectedReturnBitfield2()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield2());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield2()}
     */
    public boolean complexInstrumentRejectedReturnBitfield2ComplexInstrumentRejectedReturnBitfield2Symbol() {
        return (complexInstrumentRejectedReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield2()}
     */
    public boolean complexInstrumentRejectedReturnBitfield2ComplexInstrumentRejectedReturnBitfield2SymbolSfx() {
        return ((complexInstrumentRejectedReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield2()}
     */
    public boolean complexInstrumentRejectedReturnBitfield2ComplexInstrumentRejectedReturnBitfield2Currency() {
        return ((complexInstrumentRejectedReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield2()}
     */
    public boolean complexInstrumentRejectedReturnBitfield2ComplexInstrumentRejectedReturnBitfield2IdSource() {
        return ((complexInstrumentRejectedReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield2()}
     */
    public boolean complexInstrumentRejectedReturnBitfield2ComplexInstrumentRejectedReturnBitfield2SecurityId() {
        return ((complexInstrumentRejectedReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield2()}
     */
    public boolean complexInstrumentRejectedReturnBitfield2ComplexInstrumentRejectedReturnBitfield2SecurityExchange() {
        return ((complexInstrumentRejectedReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield2()}
     */
    public boolean complexInstrumentRejectedReturnBitfield2ComplexInstrumentRejectedReturnBitfield2Capacity() {
        return ((complexInstrumentRejectedReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield2()}
     */
    public boolean complexInstrumentRejectedReturnBitfield2ComplexInstrumentRejectedReturnBitfield2ContraTrader() {
        return ((complexInstrumentRejectedReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield2() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield3()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield3() {
        if (!hasComplexInstrumentRejectedReturnBitfield3()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield3());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield3()}
     */
    public boolean complexInstrumentRejectedReturnBitfield3ComplexInstrumentRejectedReturnBitfield3Account() {
        return (complexInstrumentRejectedReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield3()}
     */
    public boolean complexInstrumentRejectedReturnBitfield3ComplexInstrumentRejectedReturnBitfield3ClearingFirm() {
        return ((complexInstrumentRejectedReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield3()}
     */
    public boolean complexInstrumentRejectedReturnBitfield3ComplexInstrumentRejectedReturnBitfield3ClearingAccount() {
        return ((complexInstrumentRejectedReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield3()}
     */
    public boolean complexInstrumentRejectedReturnBitfield3ComplexInstrumentRejectedReturnBitfield3DisplayIndicator() {
        return ((complexInstrumentRejectedReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield3()}
     */
    public boolean complexInstrumentRejectedReturnBitfield3ComplexInstrumentRejectedReturnBitfield3MaxFloor() {
        return ((complexInstrumentRejectedReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield3()}
     */
    public boolean complexInstrumentRejectedReturnBitfield3ComplexInstrumentRejectedReturnBitfield3DiscretionAmount() {
        return ((complexInstrumentRejectedReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield3()}
     */
    public boolean complexInstrumentRejectedReturnBitfield3ComplexInstrumentRejectedReturnBitfield3OrderQty() {
        return ((complexInstrumentRejectedReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield3()}
     */
    public boolean complexInstrumentRejectedReturnBitfield3ComplexInstrumentRejectedReturnBitfield3PreventMatch() {
        return ((complexInstrumentRejectedReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield3() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield4()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield4() {
        if (!hasComplexInstrumentRejectedReturnBitfield4()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield4());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield4()}
     */
    public boolean complexInstrumentRejectedReturnBitfield4ComplexInstrumentRejectedReturnBitfield4MaturityDate() {
        return (complexInstrumentRejectedReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield4()}
     */
    public boolean complexInstrumentRejectedReturnBitfield4ComplexInstrumentRejectedReturnBitfield4StrikePrice() {
        return ((complexInstrumentRejectedReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield4()}
     */
    public boolean complexInstrumentRejectedReturnBitfield4ComplexInstrumentRejectedReturnBitfield4PutOrCall() {
        return ((complexInstrumentRejectedReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield4()}
     */
    public boolean complexInstrumentRejectedReturnBitfield4ComplexInstrumentRejectedReturnBitfield4OpenClose() {
        return ((complexInstrumentRejectedReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield4()}
     */
    public boolean complexInstrumentRejectedReturnBitfield4ComplexInstrumentRejectedReturnBitfield4ClOrdIdBatch() {
        return ((complexInstrumentRejectedReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield4()}
     */
    public boolean complexInstrumentRejectedReturnBitfield4ComplexInstrumentRejectedReturnBitfield4CorrectedSize() {
        return ((complexInstrumentRejectedReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield4()}
     */
    public boolean complexInstrumentRejectedReturnBitfield4ComplexInstrumentRejectedReturnBitfield4PartyId() {
        return ((complexInstrumentRejectedReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield4()}
     */
    public boolean complexInstrumentRejectedReturnBitfield4ComplexInstrumentRejectedReturnBitfield4AccessFee() {
        return ((complexInstrumentRejectedReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield4() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield5()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield5() {
        if (!hasComplexInstrumentRejectedReturnBitfield5()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield5());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield5()}
     */
    public boolean complexInstrumentRejectedReturnBitfield5ComplexInstrumentRejectedReturnBitfield5OrigClOrdId() {
        return (complexInstrumentRejectedReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield5()}
     */
    public boolean complexInstrumentRejectedReturnBitfield5ComplexInstrumentRejectedReturnBitfield5LeavesQty() {
        return ((complexInstrumentRejectedReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield5()}
     */
    public boolean complexInstrumentRejectedReturnBitfield5ComplexInstrumentRejectedReturnBitfield5LastShares() {
        return ((complexInstrumentRejectedReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield5()}
     */
    public boolean complexInstrumentRejectedReturnBitfield5ComplexInstrumentRejectedReturnBitfield5LastPx() {
        return ((complexInstrumentRejectedReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield5()}
     */
    public boolean complexInstrumentRejectedReturnBitfield5ComplexInstrumentRejectedReturnBitfield5DisplayPrice() {
        return ((complexInstrumentRejectedReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield5()}
     */
    public boolean complexInstrumentRejectedReturnBitfield5ComplexInstrumentRejectedReturnBitfield5WorkingPrice() {
        return ((complexInstrumentRejectedReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield5()}
     */
    public boolean complexInstrumentRejectedReturnBitfield5ComplexInstrumentRejectedReturnBitfield5BaseLiquidityIndicator() {
        return ((complexInstrumentRejectedReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield5()}
     */
    public boolean complexInstrumentRejectedReturnBitfield5ComplexInstrumentRejectedReturnBitfield5ExpireTime() {
        return ((complexInstrumentRejectedReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield5() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield6()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield6() {
        if (!hasComplexInstrumentRejectedReturnBitfield6()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield6());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield6()}
     */
    public boolean complexInstrumentRejectedReturnBitfield6ComplexInstrumentRejectedReturnBitfield6SecondaryOrderId() {
        return (complexInstrumentRejectedReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield6()}
     */
    public boolean complexInstrumentRejectedReturnBitfield6ComplexInstrumentRejectedReturnBitfield6Ccp() {
        return ((complexInstrumentRejectedReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield6()}
     */
    public boolean complexInstrumentRejectedReturnBitfield6ComplexInstrumentRejectedReturnBitfield6ContraCapacity() {
        return ((complexInstrumentRejectedReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield6()}
     */
    public boolean complexInstrumentRejectedReturnBitfield6ComplexInstrumentRejectedReturnBitfield6AttributedQuote() {
        return ((complexInstrumentRejectedReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield6()}
     */
    public boolean complexInstrumentRejectedReturnBitfield6ComplexInstrumentRejectedReturnBitfield6ExtExecInst() {
        return ((complexInstrumentRejectedReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield6()}
     */
    public boolean complexInstrumentRejectedReturnBitfield6ComplexInstrumentRejectedReturnBitfield6BulkOrderIds() {
        return ((complexInstrumentRejectedReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield6()}
     */
    public boolean complexInstrumentRejectedReturnBitfield6ComplexInstrumentRejectedReturnBitfield6BulkRejectReasons() {
        return ((complexInstrumentRejectedReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield6()}
     */
    public boolean complexInstrumentRejectedReturnBitfield6ComplexInstrumentRejectedReturnBitfield6PartyRole() {
        return ((complexInstrumentRejectedReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield6() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield7()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield7() {
        if (!hasComplexInstrumentRejectedReturnBitfield7()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield7());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield7()}
     */
    public boolean complexInstrumentRejectedReturnBitfield7ComplexInstrumentRejectedReturnBitfield7SubLiquidityIndicator() {
        return (complexInstrumentRejectedReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield7()}
     */
    public boolean complexInstrumentRejectedReturnBitfield7ComplexInstrumentRejectedReturnBitfield7TradeReportTypeReturn() {
        return ((complexInstrumentRejectedReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield7()}
     */
    public boolean complexInstrumentRejectedReturnBitfield7ComplexInstrumentRejectedReturnBitfield7TradePublishIndReturn() {
        return ((complexInstrumentRejectedReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield7()}
     */
    public boolean complexInstrumentRejectedReturnBitfield7ComplexInstrumentRejectedReturnBitfield7Text() {
        return ((complexInstrumentRejectedReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield7()}
     */
    public boolean complexInstrumentRejectedReturnBitfield7ComplexInstrumentRejectedReturnBitfield7Bid() {
        return ((complexInstrumentRejectedReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield7()}
     */
    public boolean complexInstrumentRejectedReturnBitfield7ComplexInstrumentRejectedReturnBitfield7Offer() {
        return ((complexInstrumentRejectedReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield7()}
     */
    public boolean complexInstrumentRejectedReturnBitfield7ComplexInstrumentRejectedReturnBitfield7LargeSize() {
        return ((complexInstrumentRejectedReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield7()}
     */
    public boolean complexInstrumentRejectedReturnBitfield7ComplexInstrumentRejectedReturnBitfield7LastMkt() {
        return ((complexInstrumentRejectedReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield7() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield8()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield8() {
        if (!hasComplexInstrumentRejectedReturnBitfield8()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield8());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield8()}
     */
    public boolean complexInstrumentRejectedReturnBitfield8ComplexInstrumentRejectedReturnBitfield8FeeCode() {
        return (complexInstrumentRejectedReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield8()}
     */
    public boolean complexInstrumentRejectedReturnBitfield8ComplexInstrumentRejectedReturnBitfield8EchoText() {
        return ((complexInstrumentRejectedReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield8()}
     */
    public boolean complexInstrumentRejectedReturnBitfield8ComplexInstrumentRejectedReturnBitfield8StopPx() {
        return ((complexInstrumentRejectedReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield8()}
     */
    public boolean complexInstrumentRejectedReturnBitfield8ComplexInstrumentRejectedReturnBitfield8RoutingInst() {
        return ((complexInstrumentRejectedReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield8()}
     */
    public boolean complexInstrumentRejectedReturnBitfield8ComplexInstrumentRejectedReturnBitfield8RoutStrategy() {
        return ((complexInstrumentRejectedReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield8()}
     */
    public boolean complexInstrumentRejectedReturnBitfield8ComplexInstrumentRejectedReturnBitfield8RouteDeliveryMethod() {
        return ((complexInstrumentRejectedReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield8()}
     */
    public boolean complexInstrumentRejectedReturnBitfield8ComplexInstrumentRejectedReturnBitfield8ExDestination() {
        return ((complexInstrumentRejectedReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield8()}
     */
    public boolean complexInstrumentRejectedReturnBitfield8ComplexInstrumentRejectedReturnBitfield8TradeReportRefId() {
        return ((complexInstrumentRejectedReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield8() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield9()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield9() {
        if (!hasComplexInstrumentRejectedReturnBitfield9()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield9());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield9()}
     */
    public boolean complexInstrumentRejectedReturnBitfield9ComplexInstrumentRejectedReturnBitfield9MarketingFeeCode() {
        return (complexInstrumentRejectedReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield9()}
     */
    public boolean complexInstrumentRejectedReturnBitfield9ComplexInstrumentRejectedReturnBitfield9TargetPartyId() {
        return ((complexInstrumentRejectedReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield9()}
     */
    public boolean complexInstrumentRejectedReturnBitfield9ComplexInstrumentRejectedReturnBitfield9AuctionId() {
        return ((complexInstrumentRejectedReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield9()}
     */
    public boolean complexInstrumentRejectedReturnBitfield9ComplexInstrumentRejectedReturnBitfield9OrderCategory() {
        return ((complexInstrumentRejectedReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield9()}
     */
    public boolean complexInstrumentRejectedReturnBitfield9ComplexInstrumentRejectedReturnBitfield9LiquidityProvision() {
        return ((complexInstrumentRejectedReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield9()}
     */
    public boolean complexInstrumentRejectedReturnBitfield9ComplexInstrumentRejectedReturnBitfield9CmtaNumber() {
        return ((complexInstrumentRejectedReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield9()}
     */
    public boolean complexInstrumentRejectedReturnBitfield9ComplexInstrumentRejectedReturnBitfield9CrossType() {
        return ((complexInstrumentRejectedReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield9()}
     */
    public boolean complexInstrumentRejectedReturnBitfield9ComplexInstrumentRejectedReturnBitfield9CrossPrioritization() {
        return ((complexInstrumentRejectedReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield9() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield10()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield10() {
        if (!hasComplexInstrumentRejectedReturnBitfield10()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield10());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield10()}
     */
    public boolean complexInstrumentRejectedReturnBitfield10ComplexInstrumentRejectedReturnBitfield10CrossId() {
        return (complexInstrumentRejectedReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield10()}
     */
    public boolean complexInstrumentRejectedReturnBitfield10ComplexInstrumentRejectedReturnBitfield10AllocQty() {
        return ((complexInstrumentRejectedReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield10()}
     */
    public boolean complexInstrumentRejectedReturnBitfield10ComplexInstrumentRejectedReturnBitfield10GiveUpFirmId() {
        return ((complexInstrumentRejectedReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield10()}
     */
    public boolean complexInstrumentRejectedReturnBitfield10ComplexInstrumentRejectedReturnBitfield10RoutingFirmId() {
        return ((complexInstrumentRejectedReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield10()}
     */
    public boolean complexInstrumentRejectedReturnBitfield10ComplexInstrumentRejectedReturnBitfield10WaiverType() {
        return ((complexInstrumentRejectedReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield10()}
     */
    public boolean complexInstrumentRejectedReturnBitfield10ComplexInstrumentRejectedReturnBitfield10CrossExclusionIndicator() {
        return ((complexInstrumentRejectedReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield10()}
     */
    public boolean complexInstrumentRejectedReturnBitfield10ComplexInstrumentRejectedReturnBitfield10PriceFormation() {
        return ((complexInstrumentRejectedReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield10()}
     */
    public boolean complexInstrumentRejectedReturnBitfield10ComplexInstrumentRejectedReturnBitfield10ClientQualifiedRole() {
        return ((complexInstrumentRejectedReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield10() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield11()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield11() {
        if (!hasComplexInstrumentRejectedReturnBitfield11()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield11());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 11 Client Id Attr
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield11()}
     */
    public boolean complexInstrumentRejectedReturnBitfield11ComplexInstrumentRejectedReturnBitfield11ClientIdAttr() {
        return (complexInstrumentRejectedReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield11()}
     */
    public boolean complexInstrumentRejectedReturnBitfield11ComplexInstrumentRejectedReturnBitfield11InvestorId() {
        return ((complexInstrumentRejectedReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield11()}
     */
    public boolean complexInstrumentRejectedReturnBitfield11ComplexInstrumentRejectedReturnBitfield11ExecutorId() {
        return ((complexInstrumentRejectedReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield11()}
     */
    public boolean complexInstrumentRejectedReturnBitfield11ComplexInstrumentRejectedReturnBitfield11OrderOrigination() {
        return ((complexInstrumentRejectedReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield11()}
     */
    public boolean complexInstrumentRejectedReturnBitfield11ComplexInstrumentRejectedReturnBitfield11Algo() {
        return ((complexInstrumentRejectedReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield11()}
     */
    public boolean complexInstrumentRejectedReturnBitfield11ComplexInstrumentRejectedReturnBitfield11DeferralReason() {
        return ((complexInstrumentRejectedReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield11()}
     */
    public boolean complexInstrumentRejectedReturnBitfield11ComplexInstrumentRejectedReturnBitfield11InvestorQualifiedRole() {
        return ((complexInstrumentRejectedReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield11()}
     */
    public boolean complexInstrumentRejectedReturnBitfield11ComplexInstrumentRejectedReturnBitfield11ExecutorQualifiedRole() {
        return ((complexInstrumentRejectedReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield11() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield12()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield12() {
        if (!hasComplexInstrumentRejectedReturnBitfield12()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield12());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield12()}
     */
    public boolean complexInstrumentRejectedReturnBitfield12ComplexInstrumentRejectedReturnBitfield12CtiCode() {
        return (complexInstrumentRejectedReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield12()}
     */
    public boolean complexInstrumentRejectedReturnBitfield12ComplexInstrumentRejectedReturnBitfield12ManualOrderIndicator() {
        return ((complexInstrumentRejectedReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield12()}
     */
    public boolean complexInstrumentRejectedReturnBitfield12ComplexInstrumentRejectedReturnBitfield12OperatorId() {
        return ((complexInstrumentRejectedReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield12()}
     */
    public boolean complexInstrumentRejectedReturnBitfield12ComplexInstrumentRejectedReturnBitfield12TradeDate() {
        return ((complexInstrumentRejectedReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield12()}
     */
    public boolean complexInstrumentRejectedReturnBitfield12ComplexInstrumentRejectedReturnBitfield12ClearingPrice() {
        return ((complexInstrumentRejectedReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield12()}
     */
    public boolean complexInstrumentRejectedReturnBitfield12ComplexInstrumentRejectedReturnBitfield12ClearingSize() {
        return ((complexInstrumentRejectedReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield12()}
     */
    public boolean complexInstrumentRejectedReturnBitfield12ComplexInstrumentRejectedReturnBitfield12ClearingSymbol() {
        return ((complexInstrumentRejectedReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield12()}
     */
    public boolean complexInstrumentRejectedReturnBitfield12ComplexInstrumentRejectedReturnBitfield12ClearingOptionalData() {
        return ((complexInstrumentRejectedReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield12() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield13()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield13() {
        if (!hasComplexInstrumentRejectedReturnBitfield13()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield13());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield13()}
     */
    public boolean complexInstrumentRejectedReturnBitfield13ComplexInstrumentRejectedReturnBitfield13CumQty() {
        return (complexInstrumentRejectedReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield13()}
     */
    public boolean complexInstrumentRejectedReturnBitfield13ComplexInstrumentRejectedReturnBitfield13DayOrderQty() {
        return ((complexInstrumentRejectedReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield13()}
     */
    public boolean complexInstrumentRejectedReturnBitfield13ComplexInstrumentRejectedReturnBitfield13DayCumQty() {
        return ((complexInstrumentRejectedReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield13()}
     */
    public boolean complexInstrumentRejectedReturnBitfield13ComplexInstrumentRejectedReturnBitfield13AvgPx() {
        return ((complexInstrumentRejectedReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield13()}
     */
    public boolean complexInstrumentRejectedReturnBitfield13ComplexInstrumentRejectedReturnBitfield13DayAvgPx() {
        return ((complexInstrumentRejectedReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield13()}
     */
    public boolean complexInstrumentRejectedReturnBitfield13ComplexInstrumentRejectedReturnBitfield13PendingStatus() {
        return ((complexInstrumentRejectedReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield13()}
     */
    public boolean complexInstrumentRejectedReturnBitfield13ComplexInstrumentRejectedReturnBitfield13DrillThruProtection() {
        return ((complexInstrumentRejectedReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield13()}
     */
    public boolean complexInstrumentRejectedReturnBitfield13ComplexInstrumentRejectedReturnBitfield13MultilegReportingType() {
        return ((complexInstrumentRejectedReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield13() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield11() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield14()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield14() {
        if (!hasComplexInstrumentRejectedReturnBitfield14()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield14());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield14()}
     */
    public boolean complexInstrumentRejectedReturnBitfield14ComplexInstrumentRejectedReturnBitfield14LegCfiCode() {
        return (complexInstrumentRejectedReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield14()}
     */
    public boolean complexInstrumentRejectedReturnBitfield14ComplexInstrumentRejectedReturnBitfield14LegMaturityDate() {
        return ((complexInstrumentRejectedReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield14()}
     */
    public boolean complexInstrumentRejectedReturnBitfield14ComplexInstrumentRejectedReturnBitfield14LegStrikePrice() {
        return ((complexInstrumentRejectedReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield14()}
     */
    public boolean complexInstrumentRejectedReturnBitfield14ComplexInstrumentRejectedReturnBitfield14RoomId() {
        return ((complexInstrumentRejectedReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield14()}
     */
    public boolean complexInstrumentRejectedReturnBitfield14ComplexInstrumentRejectedReturnBitfield14SecondaryExecId() {
        return ((complexInstrumentRejectedReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield14()}
     */
    public boolean complexInstrumentRejectedReturnBitfield14ComplexInstrumentRejectedReturnBitfield14UserRequestId() {
        return ((complexInstrumentRejectedReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield14()}
     */
    public boolean complexInstrumentRejectedReturnBitfield14ComplexInstrumentRejectedReturnBitfield14SisUsername() {
        return ((complexInstrumentRejectedReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield14()}
     */
    public boolean complexInstrumentRejectedReturnBitfield14ComplexInstrumentRejectedReturnBitfield14UserStatus() {
        return ((complexInstrumentRejectedReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield14() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield11() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield12() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield15()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield15() {
        if (!hasComplexInstrumentRejectedReturnBitfield15()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield15());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 15 Trade Reporting Indicato
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield15()}
     */
    public boolean complexInstrumentRejectedReturnBitfield15ComplexInstrumentRejectedReturnBitfield15TradeReportingIndicato() {
        return (complexInstrumentRejectedReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield15()}
     */
    public boolean complexInstrumentRejectedReturnBitfield15ComplexInstrumentRejectedReturnBitfield15EquityPartyId() {
        return ((complexInstrumentRejectedReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield15()}
     */
    public boolean complexInstrumentRejectedReturnBitfield15ComplexInstrumentRejectedReturnBitfield15EquityNbboProtect() {
        return ((complexInstrumentRejectedReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield15()}
     */
    public boolean complexInstrumentRejectedReturnBitfield15ComplexInstrumentRejectedReturnBitfield15MassCancelId() {
        return ((complexInstrumentRejectedReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield15()}
     */
    public boolean complexInstrumentRejectedReturnBitfield15ComplexInstrumentRejectedReturnBitfield15TradePublishInd() {
        return ((complexInstrumentRejectedReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield15()}
     */
    public boolean complexInstrumentRejectedReturnBitfield15ComplexInstrumentRejectedReturnBitfield15ReportTime() {
        return ((complexInstrumentRejectedReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield15()}
     */
    public boolean complexInstrumentRejectedReturnBitfield15ComplexInstrumentRejectedReturnBitfield15LegSymbolSfx() {
        return ((complexInstrumentRejectedReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield15()}
     */
    public boolean complexInstrumentRejectedReturnBitfield15ComplexInstrumentRejectedReturnBitfield15ClientIdAttr() {
        return ((complexInstrumentRejectedReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield15() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield11() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield12() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield13() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield16()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield16() {
        if (!hasComplexInstrumentRejectedReturnBitfield16()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield16());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield16()}
     */
    public boolean complexInstrumentRejectedReturnBitfield16ComplexInstrumentRejectedReturnBitfield16FrequentTraderId() {
        return (complexInstrumentRejectedReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield16()}
     */
    public boolean complexInstrumentRejectedReturnBitfield16ComplexInstrumentRejectedReturnBitfield16SessionEligibility() {
        return ((complexInstrumentRejectedReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield16()}
     */
    public boolean complexInstrumentRejectedReturnBitfield16ComplexInstrumentRejectedReturnBitfield16ComboOrder() {
        return ((complexInstrumentRejectedReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield16()}
     */
    public boolean complexInstrumentRejectedReturnBitfield16ComplexInstrumentRejectedReturnBitfield16Compression() {
        return ((complexInstrumentRejectedReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield16()}
     */
    public boolean complexInstrumentRejectedReturnBitfield16ComplexInstrumentRejectedReturnBitfield16FloorDestination() {
        return ((complexInstrumentRejectedReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield16()}
     */
    public boolean complexInstrumentRejectedReturnBitfield16ComplexInstrumentRejectedReturnBitfield16FloorRoutingInst() {
        return ((complexInstrumentRejectedReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield16()}
     */
    public boolean complexInstrumentRejectedReturnBitfield16ComplexInstrumentRejectedReturnBitfield16MultiClassSprd() {
        return ((complexInstrumentRejectedReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield16()}
     */
    public boolean complexInstrumentRejectedReturnBitfield16ComplexInstrumentRejectedReturnBitfield16OrderOrigin() {
        return ((complexInstrumentRejectedReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield16() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield11() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield12() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield13() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield14() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield17()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield17() {
        if (!hasComplexInstrumentRejectedReturnBitfield17()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield17());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield17()}
     */
    public boolean complexInstrumentRejectedReturnBitfield17ComplexInstrumentRejectedReturnBitfield17PriceType() {
        return (complexInstrumentRejectedReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield17()}
     */
    public boolean complexInstrumentRejectedReturnBitfield17ComplexInstrumentRejectedReturnBitfield17StrategyId() {
        return ((complexInstrumentRejectedReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield17()}
     */
    public boolean complexInstrumentRejectedReturnBitfield17ComplexInstrumentRejectedReturnBitfield17TradingSessionId() {
        return ((complexInstrumentRejectedReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield17()}
     */
    public boolean complexInstrumentRejectedReturnBitfield17ComplexInstrumentRejectedReturnBitfield17TradeThroughAlertType() {
        return ((complexInstrumentRejectedReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield17()}
     */
    public boolean complexInstrumentRejectedReturnBitfield17ComplexInstrumentRejectedReturnBitfield17SenderLocationId() {
        return ((complexInstrumentRejectedReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield17()}
     */
    public boolean complexInstrumentRejectedReturnBitfield17ComplexInstrumentRejectedReturnBitfield17FloorTraderAcronym() {
        return ((complexInstrumentRejectedReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield17()}
     */
    public boolean complexInstrumentRejectedReturnBitfield17ComplexInstrumentRejectedReturnBitfield17ExecLegCfiCode() {
        return ((complexInstrumentRejectedReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield17()}
     */
    public boolean complexInstrumentRejectedReturnBitfield17ComplexInstrumentRejectedReturnBitfield17CustOrderHandlingInst() {
        return ((complexInstrumentRejectedReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield17() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield11() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield12() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield13() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield14() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield15() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield18()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield18() {
        if (!hasComplexInstrumentRejectedReturnBitfield18()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield18());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield18()}
     */
    public boolean complexInstrumentRejectedReturnBitfield18ComplexInstrumentRejectedReturnBitfield18Reserved1() {
        return (complexInstrumentRejectedReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield18()}
     */
    public boolean complexInstrumentRejectedReturnBitfield18ComplexInstrumentRejectedReturnBitfield18CrossInitiator() {
        return ((complexInstrumentRejectedReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield18()}
     */
    public boolean complexInstrumentRejectedReturnBitfield18ComplexInstrumentRejectedReturnBitfield18Subreason() {
        return ((complexInstrumentRejectedReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield18()}
     */
    public boolean complexInstrumentRejectedReturnBitfield18ComplexInstrumentRejectedReturnBitfield18CrossTradeFlag() {
        return ((complexInstrumentRejectedReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield18()}
     */
    public boolean complexInstrumentRejectedReturnBitfield18ComplexInstrumentRejectedReturnBitfield18Reserved16() {
        return ((complexInstrumentRejectedReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield18()}
     */
    public boolean complexInstrumentRejectedReturnBitfield18ComplexInstrumentRejectedReturnBitfield18Held() {
        return ((complexInstrumentRejectedReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield18()}
     */
    public boolean complexInstrumentRejectedReturnBitfield18ComplexInstrumentRejectedReturnBitfield18LocateBroker() {
        return ((complexInstrumentRejectedReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield18()}
     */
    public boolean complexInstrumentRejectedReturnBitfield18ComplexInstrumentRejectedReturnBitfield18Reserved128() {
        return ((complexInstrumentRejectedReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield18() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield11() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield12() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield13() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield14() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield15() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield16() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield19()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield19() {
        if (!hasComplexInstrumentRejectedReturnBitfield19()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield19());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield19()}
     */
    public boolean complexInstrumentRejectedReturnBitfield19ComplexInstrumentRejectedReturnBitfield19FloorTradeTime() {
        return (complexInstrumentRejectedReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield19()}
     */
    public boolean complexInstrumentRejectedReturnBitfield19ComplexInstrumentRejectedReturnBitfield19EquityExDestination() {
        return ((complexInstrumentRejectedReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield19()}
     */
    public boolean complexInstrumentRejectedReturnBitfield19ComplexInstrumentRejectedReturnBitfield19CrossOnBehalfOfId() {
        return ((complexInstrumentRejectedReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield19()}
     */
    public boolean complexInstrumentRejectedReturnBitfield19ComplexInstrumentRejectedReturnBitfield19CmcSessions() {
        return ((complexInstrumentRejectedReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield19()}
     */
    public boolean complexInstrumentRejectedReturnBitfield19ComplexInstrumentRejectedReturnBitfield19IntraFirmTradeInd() {
        return ((complexInstrumentRejectedReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield19()}
     */
    public boolean complexInstrumentRejectedReturnBitfield19ComplexInstrumentRejectedReturnBitfield19CmcMatchQty() {
        return ((complexInstrumentRejectedReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 19 Stop Px Type
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield19()}
     */
    public boolean complexInstrumentRejectedReturnBitfield19ComplexInstrumentRejectedReturnBitfield19StopPxType() {
        return ((complexInstrumentRejectedReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield19()}
     */
    public boolean complexInstrumentRejectedReturnBitfield19ComplexInstrumentRejectedReturnBitfield19Reserved() {
        return ((complexInstrumentRejectedReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield19() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield11() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield12() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield13() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield14() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield15() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield16() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield17() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield20()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield20() {
        if (!hasComplexInstrumentRejectedReturnBitfield20()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield20());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield20()}
     */
    public boolean complexInstrumentRejectedReturnBitfield20ComplexInstrumentRejectedReturnBitfield20Reserved1() {
        return (complexInstrumentRejectedReturnBitfield20() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield20()}
     */
    public boolean complexInstrumentRejectedReturnBitfield20ComplexInstrumentRejectedReturnBitfield20Reserved2() {
        return ((complexInstrumentRejectedReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield20()}
     */
    public boolean complexInstrumentRejectedReturnBitfield20ComplexInstrumentRejectedReturnBitfield20Reserved4() {
        return ((complexInstrumentRejectedReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield20()}
     */
    public boolean complexInstrumentRejectedReturnBitfield20ComplexInstrumentRejectedReturnBitfield20Reserved8() {
        return ((complexInstrumentRejectedReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield20()}
     */
    public boolean complexInstrumentRejectedReturnBitfield20ComplexInstrumentRejectedReturnBitfield20Reserved16() {
        return ((complexInstrumentRejectedReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield20()}
     */
    public boolean complexInstrumentRejectedReturnBitfield20ComplexInstrumentRejectedReturnBitfield20Reserved32() {
        return ((complexInstrumentRejectedReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield20()}
     */
    public boolean complexInstrumentRejectedReturnBitfield20ComplexInstrumentRejectedReturnBitfield20Reserved64() {
        return ((complexInstrumentRejectedReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield20()}
     */
    public boolean complexInstrumentRejectedReturnBitfield20ComplexInstrumentRejectedReturnBitfield20Reserved128() {
        return ((complexInstrumentRejectedReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield20() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield11() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield12() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield13() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield14() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield15() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield16() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield17() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield18() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #complexInstrumentRejectedReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComplexInstrumentRejectedReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet ComplexInstrumentRejected byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasComplexInstrumentRejectedReturnBitfield21()} says it is not on the wire
     */
    public byte complexInstrumentRejectedReturnBitfield21() {
        if (!hasComplexInstrumentRejectedReturnBitfield21()) {
            throw new IllegalStateException("Complex Instrument Rejected Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfComplexInstrumentRejectedReturnBitfield21());
    }

    /**
     * Complex Instrument Rejected Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #complexInstrumentRejectedReturnBitfield21()}
     */
    public boolean complexInstrumentRejectedReturnBitfield21ComplexInstrumentRejectedReturnBitfield21Reserved1() {
        return (complexInstrumentRejectedReturnBitfield21() & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #complexInstrumentRejectedReturnBitfield21()}
     */
    public boolean complexInstrumentRejectedReturnBitfield21ComplexInstrumentRejectedReturnBitfield21Reserved2() {
        return ((complexInstrumentRejectedReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #complexInstrumentRejectedReturnBitfield21()}
     */
    public boolean complexInstrumentRejectedReturnBitfield21ComplexInstrumentRejectedReturnBitfield21Reserved4() {
        return ((complexInstrumentRejectedReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #complexInstrumentRejectedReturnBitfield21()}
     */
    public boolean complexInstrumentRejectedReturnBitfield21ComplexInstrumentRejectedReturnBitfield21Reserved8() {
        return ((complexInstrumentRejectedReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #complexInstrumentRejectedReturnBitfield21()}
     */
    public boolean complexInstrumentRejectedReturnBitfield21ComplexInstrumentRejectedReturnBitfield21Reserved16() {
        return ((complexInstrumentRejectedReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #complexInstrumentRejectedReturnBitfield21()}
     */
    public boolean complexInstrumentRejectedReturnBitfield21ComplexInstrumentRejectedReturnBitfield21Reserved32() {
        return ((complexInstrumentRejectedReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #complexInstrumentRejectedReturnBitfield21()}
     */
    public boolean complexInstrumentRejectedReturnBitfield21ComplexInstrumentRejectedReturnBitfield21Reserved64() {
        return ((complexInstrumentRejectedReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * Complex Instrument Rejected Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #complexInstrumentRejectedReturnBitfield21()}
     */
    public boolean complexInstrumentRejectedReturnBitfield21ComplexInstrumentRejectedReturnBitfield21Reserved128() {
        return ((complexInstrumentRejectedReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfComplexInstrumentRejectedReturnBitfield21() {
        return 95 + (hasComplexInstrumentRejectedReturnBitfield1() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield2() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield3() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield4() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield5() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield6() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield7() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield8() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield9() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield10() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield11() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield12() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield13() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield14() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield15() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield16() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield17() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield18() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield19() ? 1 : 0) + (hasComplexInstrumentRejectedReturnBitfield20() ? 1 : 0);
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
        builder.append(", noOfSecurities=").append(noOfSecurities());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasComplexInstrumentRejectedReturnBitfield1()) {
            builder.append(", complexInstrumentRejectedReturnBitfield1=").append(complexInstrumentRejectedReturnBitfield1());
        }
        if (hasComplexInstrumentRejectedReturnBitfield2()) {
            builder.append(", complexInstrumentRejectedReturnBitfield2=").append(complexInstrumentRejectedReturnBitfield2());
        }
        if (hasComplexInstrumentRejectedReturnBitfield3()) {
            builder.append(", complexInstrumentRejectedReturnBitfield3=").append(complexInstrumentRejectedReturnBitfield3());
        }
        if (hasComplexInstrumentRejectedReturnBitfield4()) {
            builder.append(", complexInstrumentRejectedReturnBitfield4=").append(complexInstrumentRejectedReturnBitfield4());
        }
        if (hasComplexInstrumentRejectedReturnBitfield5()) {
            builder.append(", complexInstrumentRejectedReturnBitfield5=").append(complexInstrumentRejectedReturnBitfield5());
        }
        if (hasComplexInstrumentRejectedReturnBitfield6()) {
            builder.append(", complexInstrumentRejectedReturnBitfield6=").append(complexInstrumentRejectedReturnBitfield6());
        }
        if (hasComplexInstrumentRejectedReturnBitfield7()) {
            builder.append(", complexInstrumentRejectedReturnBitfield7=").append(complexInstrumentRejectedReturnBitfield7());
        }
        if (hasComplexInstrumentRejectedReturnBitfield8()) {
            builder.append(", complexInstrumentRejectedReturnBitfield8=").append(complexInstrumentRejectedReturnBitfield8());
        }
        if (hasComplexInstrumentRejectedReturnBitfield9()) {
            builder.append(", complexInstrumentRejectedReturnBitfield9=").append(complexInstrumentRejectedReturnBitfield9());
        }
        if (hasComplexInstrumentRejectedReturnBitfield10()) {
            builder.append(", complexInstrumentRejectedReturnBitfield10=").append(complexInstrumentRejectedReturnBitfield10());
        }
        if (hasComplexInstrumentRejectedReturnBitfield11()) {
            builder.append(", complexInstrumentRejectedReturnBitfield11=").append(complexInstrumentRejectedReturnBitfield11());
        }
        if (hasComplexInstrumentRejectedReturnBitfield12()) {
            builder.append(", complexInstrumentRejectedReturnBitfield12=").append(complexInstrumentRejectedReturnBitfield12());
        }
        if (hasComplexInstrumentRejectedReturnBitfield13()) {
            builder.append(", complexInstrumentRejectedReturnBitfield13=").append(complexInstrumentRejectedReturnBitfield13());
        }
        if (hasComplexInstrumentRejectedReturnBitfield14()) {
            builder.append(", complexInstrumentRejectedReturnBitfield14=").append(complexInstrumentRejectedReturnBitfield14());
        }
        if (hasComplexInstrumentRejectedReturnBitfield15()) {
            builder.append(", complexInstrumentRejectedReturnBitfield15=").append(complexInstrumentRejectedReturnBitfield15());
        }
        if (hasComplexInstrumentRejectedReturnBitfield16()) {
            builder.append(", complexInstrumentRejectedReturnBitfield16=").append(complexInstrumentRejectedReturnBitfield16());
        }
        if (hasComplexInstrumentRejectedReturnBitfield17()) {
            builder.append(", complexInstrumentRejectedReturnBitfield17=").append(complexInstrumentRejectedReturnBitfield17());
        }
        if (hasComplexInstrumentRejectedReturnBitfield18()) {
            builder.append(", complexInstrumentRejectedReturnBitfield18=").append(complexInstrumentRejectedReturnBitfield18());
        }
        if (hasComplexInstrumentRejectedReturnBitfield19()) {
            builder.append(", complexInstrumentRejectedReturnBitfield19=").append(complexInstrumentRejectedReturnBitfield19());
        }
        if (hasComplexInstrumentRejectedReturnBitfield20()) {
            builder.append(", complexInstrumentRejectedReturnBitfield20=").append(complexInstrumentRejectedReturnBitfield20());
        }
        if (hasComplexInstrumentRejectedReturnBitfield21()) {
            builder.append(", complexInstrumentRejectedReturnBitfield21=").append(complexInstrumentRejectedReturnBitfield21());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
