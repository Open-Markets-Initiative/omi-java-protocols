package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.Capacity;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.CtiCode;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.CustOrderHandlingInst;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.MultilegReportingType;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.OpenClose;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.OrdType;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.Side;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.TimeInForce;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.TextView;

/**
 * Represents the VarianceRestatementNewOrderMessageMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Variance Restatement (New Order Message) Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VarianceRestatementNewOrderMessageMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Variance Restatement New Order Message Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 38;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 28;

    /**
     * Where {@link #numberOfVarianceRestatementBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_VARIANCE_RESTATEMENT_BITFIELDS_OFFSET = 37;

    /**
     * Where {@link #varianceRestatementBitfield1()} starts, from the message's start.
     */
    public static final int VARIANCE_RESTATEMENT_BITFIELD_1_OFFSET = 38;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #clearingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLEARING_PRICE_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventParticipantMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView oeoidView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView clearingSymbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VarianceRestatementNewOrderMessageMessage() {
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
        if (hasVarianceRestatementBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVarianceRestatementBitfield18()) {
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
        if (hasPreventParticipantMatch()) {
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
        if (hasOrigClOrdId()) {
            length += 20;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLastShares()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLastPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFeeCode()) {
            length += 2;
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
        if (hasTradeDate()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingSize()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingSymbol()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMultilegReportingType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecondaryExecId()) {
            length += 8;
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
     * Corresponds to ExecID (17) in CFE FIX. Sent to the OCC in the Trade ID field. Execution ID. Unique across all matching units on a given day. Note: ExecIDs will be represented on ODROP and FIXDROP ports as base 36 ASCII. Example conversion: Decimal Base 36 28294005440239 A1234B567 76335905726621 R248BC23H 728557228187 09AP05V2Z
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfVarianceRestatementBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_VARIANCE_RESTATEMENT_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield1() {
        return numberOfVarianceRestatementBitfields() >= 1L;
    }

    /**
     * BitSet VarianceRestatement byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield1()} says it is not on the wire
     */
    public byte varianceRestatementBitfield1() {
        if (!hasVarianceRestatementBitfield1()) {
            throw new IllegalStateException("Variance Restatement Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + VARIANCE_RESTATEMENT_BITFIELD_1_OFFSET);
    }

    /**
     * Variance Restatement Bitfield 1 Side
     *
     * @return bit 0 of {@link #varianceRestatementBitfield1()}
     */
    public boolean varianceRestatementBitfield1VarianceRestatementBitfield1Side() {
        return (varianceRestatementBitfield1() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #varianceRestatementBitfield1()}
     */
    public boolean varianceRestatementBitfield1VarianceRestatementBitfield1PegDifference() {
        return ((varianceRestatementBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 1 Price
     *
     * @return bit 2 of {@link #varianceRestatementBitfield1()}
     */
    public boolean varianceRestatementBitfield1VarianceRestatementBitfield1Price() {
        return ((varianceRestatementBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #varianceRestatementBitfield1()}
     */
    public boolean varianceRestatementBitfield1VarianceRestatementBitfield1ExecInst() {
        return ((varianceRestatementBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #varianceRestatementBitfield1()}
     */
    public boolean varianceRestatementBitfield1VarianceRestatementBitfield1OrdType() {
        return ((varianceRestatementBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #varianceRestatementBitfield1()}
     */
    public boolean varianceRestatementBitfield1VarianceRestatementBitfield1TimeInForce() {
        return ((varianceRestatementBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #varianceRestatementBitfield1()}
     */
    public boolean varianceRestatementBitfield1VarianceRestatementBitfield1MinQty() {
        return ((varianceRestatementBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #varianceRestatementBitfield1()}
     */
    public boolean varianceRestatementBitfield1VarianceRestatementBitfield1MaxRemovePct() {
        return ((varianceRestatementBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield2() {
        return numberOfVarianceRestatementBitfields() >= 2L;
    }

    /**
     * BitSet VarianceRestatement byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield2()} says it is not on the wire
     */
    public byte varianceRestatementBitfield2() {
        if (!hasVarianceRestatementBitfield2()) {
            throw new IllegalStateException("Variance Restatement Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield2());
    }

    /**
     * Variance Restatement Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #varianceRestatementBitfield2()}
     */
    public boolean varianceRestatementBitfield2VarianceRestatementBitfield2Symbol() {
        return (varianceRestatementBitfield2() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #varianceRestatementBitfield2()}
     */
    public boolean varianceRestatementBitfield2VarianceRestatementBitfield2SymbolSfx() {
        return ((varianceRestatementBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 2 Currency
     *
     * @return bit 2 of {@link #varianceRestatementBitfield2()}
     */
    public boolean varianceRestatementBitfield2VarianceRestatementBitfield2Currency() {
        return ((varianceRestatementBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #varianceRestatementBitfield2()}
     */
    public boolean varianceRestatementBitfield2VarianceRestatementBitfield2IdSource() {
        return ((varianceRestatementBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #varianceRestatementBitfield2()}
     */
    public boolean varianceRestatementBitfield2VarianceRestatementBitfield2SecurityId() {
        return ((varianceRestatementBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #varianceRestatementBitfield2()}
     */
    public boolean varianceRestatementBitfield2VarianceRestatementBitfield2SecurityExchange() {
        return ((varianceRestatementBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #varianceRestatementBitfield2()}
     */
    public boolean varianceRestatementBitfield2VarianceRestatementBitfield2Capacity() {
        return ((varianceRestatementBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 2 Reserved
     *
     * @return bit 7 of {@link #varianceRestatementBitfield2()}
     */
    public boolean varianceRestatementBitfield2VarianceRestatementBitfield2Reserved() {
        return ((varianceRestatementBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield2() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield3() {
        return numberOfVarianceRestatementBitfields() >= 3L;
    }

    /**
     * BitSet VarianceRestatement byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield3()} says it is not on the wire
     */
    public byte varianceRestatementBitfield3() {
        if (!hasVarianceRestatementBitfield3()) {
            throw new IllegalStateException("Variance Restatement Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield3());
    }

    /**
     * Variance Restatement Bitfield 3 Account
     *
     * @return bit 0 of {@link #varianceRestatementBitfield3()}
     */
    public boolean varianceRestatementBitfield3VarianceRestatementBitfield3Account() {
        return (varianceRestatementBitfield3() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #varianceRestatementBitfield3()}
     */
    public boolean varianceRestatementBitfield3VarianceRestatementBitfield3ClearingFirm() {
        return ((varianceRestatementBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #varianceRestatementBitfield3()}
     */
    public boolean varianceRestatementBitfield3VarianceRestatementBitfield3ClearingAccount() {
        return ((varianceRestatementBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #varianceRestatementBitfield3()}
     */
    public boolean varianceRestatementBitfield3VarianceRestatementBitfield3DisplayIndicator() {
        return ((varianceRestatementBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #varianceRestatementBitfield3()}
     */
    public boolean varianceRestatementBitfield3VarianceRestatementBitfield3MaxFloor() {
        return ((varianceRestatementBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #varianceRestatementBitfield3()}
     */
    public boolean varianceRestatementBitfield3VarianceRestatementBitfield3DiscretionAmount() {
        return ((varianceRestatementBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #varianceRestatementBitfield3()}
     */
    public boolean varianceRestatementBitfield3VarianceRestatementBitfield3OrderQty() {
        return ((varianceRestatementBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 3 Prevent Participant Match
     *
     * @return bit 7 of {@link #varianceRestatementBitfield3()}
     */
    public boolean varianceRestatementBitfield3VarianceRestatementBitfield3PreventParticipantMatch() {
        return ((varianceRestatementBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield3() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield4() {
        return numberOfVarianceRestatementBitfields() >= 4L;
    }

    /**
     * BitSet VarianceRestatement byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield4()} says it is not on the wire
     */
    public byte varianceRestatementBitfield4() {
        if (!hasVarianceRestatementBitfield4()) {
            throw new IllegalStateException("Variance Restatement Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield4());
    }

    /**
     * Variance Restatement Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #varianceRestatementBitfield4()}
     */
    public boolean varianceRestatementBitfield4VarianceRestatementBitfield4MaturityDate() {
        return (varianceRestatementBitfield4() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #varianceRestatementBitfield4()}
     */
    public boolean varianceRestatementBitfield4VarianceRestatementBitfield4StrikePrice() {
        return ((varianceRestatementBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #varianceRestatementBitfield4()}
     */
    public boolean varianceRestatementBitfield4VarianceRestatementBitfield4PutOrCall() {
        return ((varianceRestatementBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #varianceRestatementBitfield4()}
     */
    public boolean varianceRestatementBitfield4VarianceRestatementBitfield4OpenClose() {
        return ((varianceRestatementBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #varianceRestatementBitfield4()}
     */
    public boolean varianceRestatementBitfield4VarianceRestatementBitfield4ClOrdIdBatch() {
        return ((varianceRestatementBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #varianceRestatementBitfield4()}
     */
    public boolean varianceRestatementBitfield4VarianceRestatementBitfield4CorrectedSize() {
        return ((varianceRestatementBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #varianceRestatementBitfield4()}
     */
    public boolean varianceRestatementBitfield4VarianceRestatementBitfield4PartyId() {
        return ((varianceRestatementBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #varianceRestatementBitfield4()}
     */
    public boolean varianceRestatementBitfield4VarianceRestatementBitfield4AccessFee() {
        return ((varianceRestatementBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield4() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield5() {
        return numberOfVarianceRestatementBitfields() >= 5L;
    }

    /**
     * BitSet VarianceRestatement byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield5()} says it is not on the wire
     */
    public byte varianceRestatementBitfield5() {
        if (!hasVarianceRestatementBitfield5()) {
            throw new IllegalStateException("Variance Restatement Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield5());
    }

    /**
     * Variance Restatement Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #varianceRestatementBitfield5()}
     */
    public boolean varianceRestatementBitfield5VarianceRestatementBitfield5OrigClOrdId() {
        return (varianceRestatementBitfield5() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #varianceRestatementBitfield5()}
     */
    public boolean varianceRestatementBitfield5VarianceRestatementBitfield5LeavesQty() {
        return ((varianceRestatementBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #varianceRestatementBitfield5()}
     */
    public boolean varianceRestatementBitfield5VarianceRestatementBitfield5LastShares() {
        return ((varianceRestatementBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #varianceRestatementBitfield5()}
     */
    public boolean varianceRestatementBitfield5VarianceRestatementBitfield5LastPx() {
        return ((varianceRestatementBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #varianceRestatementBitfield5()}
     */
    public boolean varianceRestatementBitfield5VarianceRestatementBitfield5DisplayPrice() {
        return ((varianceRestatementBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #varianceRestatementBitfield5()}
     */
    public boolean varianceRestatementBitfield5VarianceRestatementBitfield5WorkingPrice() {
        return ((varianceRestatementBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #varianceRestatementBitfield5()}
     */
    public boolean varianceRestatementBitfield5VarianceRestatementBitfield5BaseLiquidityIndicator() {
        return ((varianceRestatementBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #varianceRestatementBitfield5()}
     */
    public boolean varianceRestatementBitfield5VarianceRestatementBitfield5ExpireTime() {
        return ((varianceRestatementBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield5() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield6() {
        return numberOfVarianceRestatementBitfields() >= 6L;
    }

    /**
     * BitSet VarianceRestatement byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield6()} says it is not on the wire
     */
    public byte varianceRestatementBitfield6() {
        if (!hasVarianceRestatementBitfield6()) {
            throw new IllegalStateException("Variance Restatement Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield6());
    }

    /**
     * Variance Restatement Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #varianceRestatementBitfield6()}
     */
    public boolean varianceRestatementBitfield6VarianceRestatementBitfield6SecondaryOrderId() {
        return (varianceRestatementBitfield6() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #varianceRestatementBitfield6()}
     */
    public boolean varianceRestatementBitfield6VarianceRestatementBitfield6Ccp() {
        return ((varianceRestatementBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #varianceRestatementBitfield6()}
     */
    public boolean varianceRestatementBitfield6VarianceRestatementBitfield6ContraCapacity() {
        return ((varianceRestatementBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 6 Attributed Order
     *
     * @return bit 3 of {@link #varianceRestatementBitfield6()}
     */
    public boolean varianceRestatementBitfield6VarianceRestatementBitfield6AttributedOrder() {
        return ((varianceRestatementBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #varianceRestatementBitfield6()}
     */
    public boolean varianceRestatementBitfield6VarianceRestatementBitfield6ExtExecInst() {
        return ((varianceRestatementBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #varianceRestatementBitfield6()}
     */
    public boolean varianceRestatementBitfield6VarianceRestatementBitfield6BulkOrderIds() {
        return ((varianceRestatementBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #varianceRestatementBitfield6()}
     */
    public boolean varianceRestatementBitfield6VarianceRestatementBitfield6BulkRejectReasons() {
        return ((varianceRestatementBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #varianceRestatementBitfield6()}
     */
    public boolean varianceRestatementBitfield6VarianceRestatementBitfield6PartyRole() {
        return ((varianceRestatementBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield6() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield7() {
        return numberOfVarianceRestatementBitfields() >= 7L;
    }

    /**
     * BitSet VarianceRestatement byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield7()} says it is not on the wire
     */
    public byte varianceRestatementBitfield7() {
        if (!hasVarianceRestatementBitfield7()) {
            throw new IllegalStateException("Variance Restatement Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield7());
    }

    /**
     * Variance Restatement Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #varianceRestatementBitfield7()}
     */
    public boolean varianceRestatementBitfield7VarianceRestatementBitfield7SubLiquidityIndicator() {
        return (varianceRestatementBitfield7() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #varianceRestatementBitfield7()}
     */
    public boolean varianceRestatementBitfield7VarianceRestatementBitfield7TradeReportTypeReturn() {
        return ((varianceRestatementBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #varianceRestatementBitfield7()}
     */
    public boolean varianceRestatementBitfield7VarianceRestatementBitfield7TradePublishIndReturn() {
        return ((varianceRestatementBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 7 Text
     *
     * @return bit 3 of {@link #varianceRestatementBitfield7()}
     */
    public boolean varianceRestatementBitfield7VarianceRestatementBitfield7Text() {
        return ((varianceRestatementBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 7 Bid
     *
     * @return bit 4 of {@link #varianceRestatementBitfield7()}
     */
    public boolean varianceRestatementBitfield7VarianceRestatementBitfield7Bid() {
        return ((varianceRestatementBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 7 Offer
     *
     * @return bit 5 of {@link #varianceRestatementBitfield7()}
     */
    public boolean varianceRestatementBitfield7VarianceRestatementBitfield7Offer() {
        return ((varianceRestatementBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #varianceRestatementBitfield7()}
     */
    public boolean varianceRestatementBitfield7VarianceRestatementBitfield7LargeSize() {
        return ((varianceRestatementBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #varianceRestatementBitfield7()}
     */
    public boolean varianceRestatementBitfield7VarianceRestatementBitfield7LastMkt() {
        return ((varianceRestatementBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield7() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield8() {
        return numberOfVarianceRestatementBitfields() >= 8L;
    }

    /**
     * BitSet VarianceRestatement byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield8()} says it is not on the wire
     */
    public byte varianceRestatementBitfield8() {
        if (!hasVarianceRestatementBitfield8()) {
            throw new IllegalStateException("Variance Restatement Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield8());
    }

    /**
     * Variance Restatement Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #varianceRestatementBitfield8()}
     */
    public boolean varianceRestatementBitfield8VarianceRestatementBitfield8FeeCode() {
        return (varianceRestatementBitfield8() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #varianceRestatementBitfield8()}
     */
    public boolean varianceRestatementBitfield8VarianceRestatementBitfield8EchoText() {
        return ((varianceRestatementBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #varianceRestatementBitfield8()}
     */
    public boolean varianceRestatementBitfield8VarianceRestatementBitfield8StopPx() {
        return ((varianceRestatementBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #varianceRestatementBitfield8()}
     */
    public boolean varianceRestatementBitfield8VarianceRestatementBitfield8RoutingInst() {
        return ((varianceRestatementBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #varianceRestatementBitfield8()}
     */
    public boolean varianceRestatementBitfield8VarianceRestatementBitfield8RoutStrategy() {
        return ((varianceRestatementBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #varianceRestatementBitfield8()}
     */
    public boolean varianceRestatementBitfield8VarianceRestatementBitfield8RouteDeliveryMethod() {
        return ((varianceRestatementBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #varianceRestatementBitfield8()}
     */
    public boolean varianceRestatementBitfield8VarianceRestatementBitfield8ExDestination() {
        return ((varianceRestatementBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #varianceRestatementBitfield8()}
     */
    public boolean varianceRestatementBitfield8VarianceRestatementBitfield8TradeReportRefId() {
        return ((varianceRestatementBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield8() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield9() {
        return numberOfVarianceRestatementBitfields() >= 9L;
    }

    /**
     * BitSet VarianceRestatement byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield9()} says it is not on the wire
     */
    public byte varianceRestatementBitfield9() {
        if (!hasVarianceRestatementBitfield9()) {
            throw new IllegalStateException("Variance Restatement Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield9());
    }

    /**
     * Variance Restatement Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #varianceRestatementBitfield9()}
     */
    public boolean varianceRestatementBitfield9VarianceRestatementBitfield9MarketingFeeCode() {
        return (varianceRestatementBitfield9() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #varianceRestatementBitfield9()}
     */
    public boolean varianceRestatementBitfield9VarianceRestatementBitfield9TargetPartyId() {
        return ((varianceRestatementBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #varianceRestatementBitfield9()}
     */
    public boolean varianceRestatementBitfield9VarianceRestatementBitfield9AuctionId() {
        return ((varianceRestatementBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #varianceRestatementBitfield9()}
     */
    public boolean varianceRestatementBitfield9VarianceRestatementBitfield9OrderCategory() {
        return ((varianceRestatementBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #varianceRestatementBitfield9()}
     */
    public boolean varianceRestatementBitfield9VarianceRestatementBitfield9LiquidityProvision() {
        return ((varianceRestatementBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #varianceRestatementBitfield9()}
     */
    public boolean varianceRestatementBitfield9VarianceRestatementBitfield9CmtaNumber() {
        return ((varianceRestatementBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #varianceRestatementBitfield9()}
     */
    public boolean varianceRestatementBitfield9VarianceRestatementBitfield9CrossType() {
        return ((varianceRestatementBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #varianceRestatementBitfield9()}
     */
    public boolean varianceRestatementBitfield9VarianceRestatementBitfield9CrossPrioritization() {
        return ((varianceRestatementBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield9() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield10() {
        return numberOfVarianceRestatementBitfields() >= 10L;
    }

    /**
     * BitSet VarianceRestatement byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield10()} says it is not on the wire
     */
    public byte varianceRestatementBitfield10() {
        if (!hasVarianceRestatementBitfield10()) {
            throw new IllegalStateException("Variance Restatement Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield10());
    }

    /**
     * Variance Restatement Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #varianceRestatementBitfield10()}
     */
    public boolean varianceRestatementBitfield10VarianceRestatementBitfield10CrossId() {
        return (varianceRestatementBitfield10() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #varianceRestatementBitfield10()}
     */
    public boolean varianceRestatementBitfield10VarianceRestatementBitfield10AllocQty() {
        return ((varianceRestatementBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #varianceRestatementBitfield10()}
     */
    public boolean varianceRestatementBitfield10VarianceRestatementBitfield10GiveUpFirmId() {
        return ((varianceRestatementBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 10 Routing F Irm Id
     *
     * @return bit 3 of {@link #varianceRestatementBitfield10()}
     */
    public boolean varianceRestatementBitfield10VarianceRestatementBitfield10RoutingFIrmId() {
        return ((varianceRestatementBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #varianceRestatementBitfield10()}
     */
    public boolean varianceRestatementBitfield10VarianceRestatementBitfield10WaiverType() {
        return ((varianceRestatementBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #varianceRestatementBitfield10()}
     */
    public boolean varianceRestatementBitfield10VarianceRestatementBitfield10CrossExclusionIndicator() {
        return ((varianceRestatementBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #varianceRestatementBitfield10()}
     */
    public boolean varianceRestatementBitfield10VarianceRestatementBitfield10PriceFormation() {
        return ((varianceRestatementBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #varianceRestatementBitfield10()}
     */
    public boolean varianceRestatementBitfield10VarianceRestatementBitfield10ClientQualifiedRole() {
        return ((varianceRestatementBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield10() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield11() {
        return numberOfVarianceRestatementBitfields() >= 11L;
    }

    /**
     * BitSet VarianceRestatement byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield11()} says it is not on the wire
     */
    public byte varianceRestatementBitfield11() {
        if (!hasVarianceRestatementBitfield11()) {
            throw new IllegalStateException("Variance Restatement Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield11());
    }

    /**
     * Variance Restatement Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #varianceRestatementBitfield11()}
     */
    public boolean varianceRestatementBitfield11VarianceRestatementBitfield11ClientId() {
        return (varianceRestatementBitfield11() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #varianceRestatementBitfield11()}
     */
    public boolean varianceRestatementBitfield11VarianceRestatementBitfield11InvestorId() {
        return ((varianceRestatementBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #varianceRestatementBitfield11()}
     */
    public boolean varianceRestatementBitfield11VarianceRestatementBitfield11ExecutorId() {
        return ((varianceRestatementBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #varianceRestatementBitfield11()}
     */
    public boolean varianceRestatementBitfield11VarianceRestatementBitfield11OrderOrigination() {
        return ((varianceRestatementBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 11 Algo
     *
     * @return bit 4 of {@link #varianceRestatementBitfield11()}
     */
    public boolean varianceRestatementBitfield11VarianceRestatementBitfield11Algo() {
        return ((varianceRestatementBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #varianceRestatementBitfield11()}
     */
    public boolean varianceRestatementBitfield11VarianceRestatementBitfield11DeferralReason() {
        return ((varianceRestatementBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #varianceRestatementBitfield11()}
     */
    public boolean varianceRestatementBitfield11VarianceRestatementBitfield11InvestorQualifiedRole() {
        return ((varianceRestatementBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #varianceRestatementBitfield11()}
     */
    public boolean varianceRestatementBitfield11VarianceRestatementBitfield11ExecutorQualifiedRole() {
        return ((varianceRestatementBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield11() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield12() {
        return numberOfVarianceRestatementBitfields() >= 12L;
    }

    /**
     * BitSet VarianceRestatement byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield12()} says it is not on the wire
     */
    public byte varianceRestatementBitfield12() {
        if (!hasVarianceRestatementBitfield12()) {
            throw new IllegalStateException("Variance Restatement Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield12());
    }

    /**
     * Variance Restatement Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #varianceRestatementBitfield12()}
     */
    public boolean varianceRestatementBitfield12VarianceRestatementBitfield12CtiCode() {
        return (varianceRestatementBitfield12() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #varianceRestatementBitfield12()}
     */
    public boolean varianceRestatementBitfield12VarianceRestatementBitfield12ManualOrderIndicator() {
        return ((varianceRestatementBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 12 Oeoid
     *
     * @return bit 2 of {@link #varianceRestatementBitfield12()}
     */
    public boolean varianceRestatementBitfield12VarianceRestatementBitfield12Oeoid() {
        return ((varianceRestatementBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #varianceRestatementBitfield12()}
     */
    public boolean varianceRestatementBitfield12VarianceRestatementBitfield12TradeDate() {
        return ((varianceRestatementBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #varianceRestatementBitfield12()}
     */
    public boolean varianceRestatementBitfield12VarianceRestatementBitfield12ClearingPrice() {
        return ((varianceRestatementBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #varianceRestatementBitfield12()}
     */
    public boolean varianceRestatementBitfield12VarianceRestatementBitfield12ClearingSize() {
        return ((varianceRestatementBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #varianceRestatementBitfield12()}
     */
    public boolean varianceRestatementBitfield12VarianceRestatementBitfield12ClearingSymbol() {
        return ((varianceRestatementBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 12 Reserved
     *
     * @return bit 7 of {@link #varianceRestatementBitfield12()}
     */
    public boolean varianceRestatementBitfield12VarianceRestatementBitfield12Reserved() {
        return ((varianceRestatementBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield12() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield13() {
        return numberOfVarianceRestatementBitfields() >= 13L;
    }

    /**
     * BitSet VarianceRestatement byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield13()} says it is not on the wire
     */
    public byte varianceRestatementBitfield13() {
        if (!hasVarianceRestatementBitfield13()) {
            throw new IllegalStateException("Variance Restatement Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield13());
    }

    /**
     * Variance Restatement Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #varianceRestatementBitfield13()}
     */
    public boolean varianceRestatementBitfield13VarianceRestatementBitfield13CumQty() {
        return (varianceRestatementBitfield13() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #varianceRestatementBitfield13()}
     */
    public boolean varianceRestatementBitfield13VarianceRestatementBitfield13DayOrderQty() {
        return ((varianceRestatementBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #varianceRestatementBitfield13()}
     */
    public boolean varianceRestatementBitfield13VarianceRestatementBitfield13DayCumQty() {
        return ((varianceRestatementBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #varianceRestatementBitfield13()}
     */
    public boolean varianceRestatementBitfield13VarianceRestatementBitfield13AvgPx() {
        return ((varianceRestatementBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #varianceRestatementBitfield13()}
     */
    public boolean varianceRestatementBitfield13VarianceRestatementBitfield13DayAvgPx() {
        return ((varianceRestatementBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #varianceRestatementBitfield13()}
     */
    public boolean varianceRestatementBitfield13VarianceRestatementBitfield13PendingStatus() {
        return ((varianceRestatementBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #varianceRestatementBitfield13()}
     */
    public boolean varianceRestatementBitfield13VarianceRestatementBitfield13DrillThruProtection() {
        return ((varianceRestatementBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #varianceRestatementBitfield13()}
     */
    public boolean varianceRestatementBitfield13VarianceRestatementBitfield13MultilegReportingType() {
        return ((varianceRestatementBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield13() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield14() {
        return numberOfVarianceRestatementBitfields() >= 14L;
    }

    /**
     * BitSet VarianceRestatement byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield14()} says it is not on the wire
     */
    public byte varianceRestatementBitfield14() {
        if (!hasVarianceRestatementBitfield14()) {
            throw new IllegalStateException("Variance Restatement Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield14());
    }

    /**
     * Variance Restatement Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #varianceRestatementBitfield14()}
     */
    public boolean varianceRestatementBitfield14VarianceRestatementBitfield14LegCfiCode() {
        return (varianceRestatementBitfield14() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #varianceRestatementBitfield14()}
     */
    public boolean varianceRestatementBitfield14VarianceRestatementBitfield14LegMaturityDate() {
        return ((varianceRestatementBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #varianceRestatementBitfield14()}
     */
    public boolean varianceRestatementBitfield14VarianceRestatementBitfield14LegStrikePrice() {
        return ((varianceRestatementBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #varianceRestatementBitfield14()}
     */
    public boolean varianceRestatementBitfield14VarianceRestatementBitfield14RoomId() {
        return ((varianceRestatementBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #varianceRestatementBitfield14()}
     */
    public boolean varianceRestatementBitfield14VarianceRestatementBitfield14SecondaryExecId() {
        return ((varianceRestatementBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #varianceRestatementBitfield14()}
     */
    public boolean varianceRestatementBitfield14VarianceRestatementBitfield14UserRequestId() {
        return ((varianceRestatementBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #varianceRestatementBitfield14()}
     */
    public boolean varianceRestatementBitfield14VarianceRestatementBitfield14SisUsername() {
        return ((varianceRestatementBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 14 User Status
     *
     * @return bit 7 of {@link #varianceRestatementBitfield14()}
     */
    public boolean varianceRestatementBitfield14VarianceRestatementBitfield14UserStatus() {
        return ((varianceRestatementBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield14() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield15() {
        return numberOfVarianceRestatementBitfields() >= 15L;
    }

    /**
     * BitSet VarianceRestatement byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield15()} says it is not on the wire
     */
    public byte varianceRestatementBitfield15() {
        if (!hasVarianceRestatementBitfield15()) {
            throw new IllegalStateException("Variance Restatement Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield15());
    }

    /**
     * Variance Restatement Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #varianceRestatementBitfield15()}
     */
    public boolean varianceRestatementBitfield15VarianceRestatementBitfield15TradeReportingIndicator() {
        return (varianceRestatementBitfield15() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #varianceRestatementBitfield15()}
     */
    public boolean varianceRestatementBitfield15VarianceRestatementBitfield15EquityPartyId() {
        return ((varianceRestatementBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #varianceRestatementBitfield15()}
     */
    public boolean varianceRestatementBitfield15VarianceRestatementBitfield15EquityNbboProtect() {
        return ((varianceRestatementBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #varianceRestatementBitfield15()}
     */
    public boolean varianceRestatementBitfield15VarianceRestatementBitfield15MassCancelId() {
        return ((varianceRestatementBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #varianceRestatementBitfield15()}
     */
    public boolean varianceRestatementBitfield15VarianceRestatementBitfield15TradePublishInd() {
        return ((varianceRestatementBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #varianceRestatementBitfield15()}
     */
    public boolean varianceRestatementBitfield15VarianceRestatementBitfield15ReportTime() {
        return ((varianceRestatementBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #varianceRestatementBitfield15()}
     */
    public boolean varianceRestatementBitfield15VarianceRestatementBitfield15LegSymbolSfx() {
        return ((varianceRestatementBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #varianceRestatementBitfield15()}
     */
    public boolean varianceRestatementBitfield15VarianceRestatementBitfield15ClientIdAttr() {
        return ((varianceRestatementBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield15() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield16() {
        return numberOfVarianceRestatementBitfields() >= 16L;
    }

    /**
     * BitSet VarianceRestatement byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield16()} says it is not on the wire
     */
    public byte varianceRestatementBitfield16() {
        if (!hasVarianceRestatementBitfield16()) {
            throw new IllegalStateException("Variance Restatement Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield16());
    }

    /**
     * Variance Restatement Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #varianceRestatementBitfield16()}
     */
    public boolean varianceRestatementBitfield16VarianceRestatementBitfield16FrequentTraderId() {
        return (varianceRestatementBitfield16() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #varianceRestatementBitfield16()}
     */
    public boolean varianceRestatementBitfield16VarianceRestatementBitfield16SessionEligibility() {
        return ((varianceRestatementBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #varianceRestatementBitfield16()}
     */
    public boolean varianceRestatementBitfield16VarianceRestatementBitfield16ComboOrder() {
        return ((varianceRestatementBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 16 Compression
     *
     * @return bit 3 of {@link #varianceRestatementBitfield16()}
     */
    public boolean varianceRestatementBitfield16VarianceRestatementBitfield16Compression() {
        return ((varianceRestatementBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #varianceRestatementBitfield16()}
     */
    public boolean varianceRestatementBitfield16VarianceRestatementBitfield16FloorDestination() {
        return ((varianceRestatementBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #varianceRestatementBitfield16()}
     */
    public boolean varianceRestatementBitfield16VarianceRestatementBitfield16FloorRoutingInst() {
        return ((varianceRestatementBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #varianceRestatementBitfield16()}
     */
    public boolean varianceRestatementBitfield16VarianceRestatementBitfield16MultiClassSprd() {
        return ((varianceRestatementBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #varianceRestatementBitfield16()}
     */
    public boolean varianceRestatementBitfield16VarianceRestatementBitfield16OrderOrigin() {
        return ((varianceRestatementBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield16() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield17() {
        return numberOfVarianceRestatementBitfields() >= 17L;
    }

    /**
     * BitSet VarianceRestatement byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield17()} says it is not on the wire
     */
    public byte varianceRestatementBitfield17() {
        if (!hasVarianceRestatementBitfield17()) {
            throw new IllegalStateException("Variance Restatement Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield17());
    }

    /**
     * Variance Restatement Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #varianceRestatementBitfield17()}
     */
    public boolean varianceRestatementBitfield17VarianceRestatementBitfield17PriceType() {
        return (varianceRestatementBitfield17() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #varianceRestatementBitfield17()}
     */
    public boolean varianceRestatementBitfield17VarianceRestatementBitfield17StrategyId() {
        return ((varianceRestatementBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #varianceRestatementBitfield17()}
     */
    public boolean varianceRestatementBitfield17VarianceRestatementBitfield17TradingSessionId() {
        return ((varianceRestatementBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #varianceRestatementBitfield17()}
     */
    public boolean varianceRestatementBitfield17VarianceRestatementBitfield17TradeThroughAlertType() {
        return ((varianceRestatementBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #varianceRestatementBitfield17()}
     */
    public boolean varianceRestatementBitfield17VarianceRestatementBitfield17SenderLocationId() {
        return ((varianceRestatementBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #varianceRestatementBitfield17()}
     */
    public boolean varianceRestatementBitfield17VarianceRestatementBitfield17FloorTraderAcronym() {
        return ((varianceRestatementBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #varianceRestatementBitfield17()}
     */
    public boolean varianceRestatementBitfield17VarianceRestatementBitfield17ExecLegCfiCode() {
        return ((varianceRestatementBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #varianceRestatementBitfield17()}
     */
    public boolean varianceRestatementBitfield17VarianceRestatementBitfield17CustOrderHandlingInst() {
        return ((varianceRestatementBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield17() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #varianceRestatementBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVarianceRestatementBitfield18() {
        return numberOfVarianceRestatementBitfields() >= 18L;
    }

    /**
     * BitSet VarianceRestatement byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasVarianceRestatementBitfield18()} says it is not on the wire
     */
    public byte varianceRestatementBitfield18() {
        if (!hasVarianceRestatementBitfield18()) {
            throw new IllegalStateException("Variance Restatement Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfVarianceRestatementBitfield18());
    }

    /**
     * Variance Restatement Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #varianceRestatementBitfield18()}
     */
    public boolean varianceRestatementBitfield18VarianceRestatementBitfield18Reserved1() {
        return (varianceRestatementBitfield18() & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #varianceRestatementBitfield18()}
     */
    public boolean varianceRestatementBitfield18VarianceRestatementBitfield18CrossInitiator() {
        return ((varianceRestatementBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #varianceRestatementBitfield18()}
     */
    public boolean varianceRestatementBitfield18VarianceRestatementBitfield18Subreason() {
        return ((varianceRestatementBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 18 Reserved 8
     *
     * @return bit 3 of {@link #varianceRestatementBitfield18()}
     */
    public boolean varianceRestatementBitfield18VarianceRestatementBitfield18Reserved8() {
        return ((varianceRestatementBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #varianceRestatementBitfield18()}
     */
    public boolean varianceRestatementBitfield18VarianceRestatementBitfield18Reserved16() {
        return ((varianceRestatementBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 18 Reserved 32
     *
     * @return bit 5 of {@link #varianceRestatementBitfield18()}
     */
    public boolean varianceRestatementBitfield18VarianceRestatementBitfield18Reserved32() {
        return ((varianceRestatementBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 18 Reserved 64
     *
     * @return bit 6 of {@link #varianceRestatementBitfield18()}
     */
    public boolean varianceRestatementBitfield18VarianceRestatementBitfield18Reserved64() {
        return ((varianceRestatementBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Variance Restatement Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #varianceRestatementBitfield18()}
     */
    public boolean varianceRestatementBitfield18VarianceRestatementBitfield18Reserved128() {
        return ((varianceRestatementBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfVarianceRestatementBitfield18() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfVarianceRestatementBitfields() >= 1L) && (hasVarianceRestatementBitfield1() && varianceRestatementBitfield1VarianceRestatementBitfield1Side());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfVarianceRestatementBitfields() >= 1L) && (hasVarianceRestatementBitfield1() && varianceRestatementBitfield1VarianceRestatementBitfield1Price());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfVarianceRestatementBitfields() >= 1L) && (hasVarianceRestatementBitfield1() && varianceRestatementBitfield1VarianceRestatementBitfield1OrdType());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfVarianceRestatementBitfields() >= 1L) && (hasVarianceRestatementBitfield1() && varianceRestatementBitfield1VarianceRestatementBitfield1TimeInForce());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfVarianceRestatementBitfields() >= 1L) && (hasVarianceRestatementBitfield1() && varianceRestatementBitfield1VarianceRestatementBitfield1MinQty());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfVarianceRestatementBitfields() >= 2L) && (hasVarianceRestatementBitfield2() && varianceRestatementBitfield2VarianceRestatementBitfield2Symbol());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfVarianceRestatementBitfields() >= 2L) && (hasVarianceRestatementBitfield2() && varianceRestatementBitfield2VarianceRestatementBitfield2Capacity());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfVarianceRestatementBitfields() >= 3L) && (hasVarianceRestatementBitfield3() && varianceRestatementBitfield3VarianceRestatementBitfield3Account());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfVarianceRestatementBitfields() >= 3L) && (hasVarianceRestatementBitfield3() && varianceRestatementBitfield3VarianceRestatementBitfield3ClearingFirm());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfVarianceRestatementBitfields() >= 3L) && (hasVarianceRestatementBitfield3() && varianceRestatementBitfield3VarianceRestatementBitfield3ClearingAccount());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventParticipantMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventParticipantMatch() {
        return (numberOfVarianceRestatementBitfields() >= 3L) && (hasVarianceRestatementBitfield3() && varianceRestatementBitfield3VarianceRestatementBitfield3PreventParticipantMatch());
    }

    /**
     * Prevent Participant Match
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasPreventParticipantMatch()} says it is not on the wire
     */
    public TextView preventParticipantMatch() {
        if (!hasPreventParticipantMatch()) {
            throw new IllegalStateException("Prevent Participant Match is not on the wire");
        }
        return preventParticipantMatchView.wrap(buffer, offset + offsetOfPreventParticipantMatch());
    }

    /**
     * Prevent Participant Match
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasPreventParticipantMatch()} says it is not on the wire
     */
    public long preventParticipantMatchRaw() {
        if (!hasPreventParticipantMatch()) {
            throw new IllegalStateException("Prevent Participant Match is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfPreventParticipantMatch());
    }

    private int offsetOfPreventParticipantMatch() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfVarianceRestatementBitfields() >= 4L) && (hasVarianceRestatementBitfield4() && varianceRestatementBitfield4VarianceRestatementBitfield4MaturityDate());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfVarianceRestatementBitfields() >= 4L) && (hasVarianceRestatementBitfield4() && varianceRestatementBitfield4VarianceRestatementBitfield4OpenClose());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #origClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrigClOrdId() {
        return (numberOfVarianceRestatementBitfields() >= 5L) && (hasVarianceRestatementBitfield5() && varianceRestatementBitfield5VarianceRestatementBitfield5OrigClOrdId());
    }

    /**
     * Corresponds to OrigClOrdID (41) in CFE FIX. ClOrdID of the order to cancel. For mass cancel requests, must be empty (all zeroes).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasOrigClOrdId()} says it is not on the wire
     */
    public TextView origClOrdId() {
        if (!hasOrigClOrdId()) {
            throw new IllegalStateException("Orig Cl Ord Id is not on the wire");
        }
        return origClOrdIdView.wrap(buffer, offset + offsetOfOrigClOrdId());
    }

    private int offsetOfOrigClOrdId() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #lastShares()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastShares() {
        return (numberOfVarianceRestatementBitfields() >= 5L) && (hasVarianceRestatementBitfield5() && varianceRestatementBitfield5VarianceRestatementBitfield5LastShares());
    }

    /**
     * Last Shares
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLastShares()} says it is not on the wire
     */
    public long lastShares() {
        if (!hasLastShares()) {
            throw new IllegalStateException("Last Shares is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLastShares()) & 0xFFFFFFFFL;
    }

    private int offsetOfLastShares() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #lastPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastPx() {
        return (numberOfVarianceRestatementBitfields() >= 5L) && (hasVarianceRestatementBitfield5() && varianceRestatementBitfield5VarianceRestatementBitfield5LastPx());
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasLastPx()} says it is not on the wire
     */
    public long lastPx() {
        if (!hasLastPx()) {
            throw new IllegalStateException("Last Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLastPx());
    }

    private int offsetOfLastPx() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0);
    }

    /**
     * Gets whether {@link #feeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFeeCode() {
        return (numberOfVarianceRestatementBitfields() >= 8L) && (hasVarianceRestatementBitfield8() && varianceRestatementBitfield8VarianceRestatementBitfield8FeeCode());
    }

    /**
     * Fee Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasFeeCode()} says it is not on the wire
     */
    public TextView feeCode() {
        if (!hasFeeCode()) {
            throw new IllegalStateException("Fee Code is not on the wire");
        }
        return feeCodeView.wrap(buffer, offset + offsetOfFeeCode());
    }

    /**
     * Fee Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasFeeCode()} says it is not on the wire
     */
    public long feeCodeRaw() {
        if (!hasFeeCode()) {
            throw new IllegalStateException("Fee Code is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfFeeCode()) & 0xFFFFL);
    }

    private int offsetOfFeeCode() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfVarianceRestatementBitfields() >= 8L) && (hasVarianceRestatementBitfield8() && varianceRestatementBitfield8VarianceRestatementBitfield8StopPx());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfVarianceRestatementBitfields() >= 9L) && (hasVarianceRestatementBitfield9() && varianceRestatementBitfield9VarianceRestatementBitfield9CmtaNumber());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ctiCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCtiCode() {
        return (numberOfVarianceRestatementBitfields() >= 12L) && (hasVarianceRestatementBitfield12() && varianceRestatementBitfield12VarianceRestatementBitfield12CtiCode());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #manualOrderIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasManualOrderIndicator() {
        return (numberOfVarianceRestatementBitfields() >= 12L) && (hasVarianceRestatementBitfield12() && varianceRestatementBitfield12VarianceRestatementBitfield12ManualOrderIndicator());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0);
    }

    /**
     * Gets whether {@link #oeoid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOeoid() {
        return (numberOfVarianceRestatementBitfields() >= 12L) && (hasVarianceRestatementBitfield12() && varianceRestatementBitfield12VarianceRestatementBitfield12Oeoid());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeDate() {
        return (numberOfVarianceRestatementBitfields() >= 12L) && (hasVarianceRestatementBitfield12() && varianceRestatementBitfield12VarianceRestatementBitfield12TradeDate());
    }

    /**
     * Trade Date
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasTradeDate()} says it is not on the wire
     */
    public long tradeDate() {
        if (!hasTradeDate()) {
            throw new IllegalStateException("Trade Date is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfTradeDate()) & 0xFFFFFFFFL;
    }

    private int offsetOfTradeDate() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0);
    }

    /**
     * Gets whether {@link #clearingPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingPrice() {
        return (numberOfVarianceRestatementBitfields() >= 12L) && (hasVarianceRestatementBitfield12() && varianceRestatementBitfield12VarianceRestatementBitfield12ClearingPrice());
    }

    /**
     * Clearing Price
     *
     * @return the raw integer, the value times ten to the power of CLEARING_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasClearingPrice()} says it is not on the wire
     */
    public long clearingPrice() {
        if (!hasClearingPrice()) {
            throw new IllegalStateException("Clearing Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfClearingPrice());
    }

    private int offsetOfClearingPrice() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingSize() {
        return (numberOfVarianceRestatementBitfields() >= 12L) && (hasVarianceRestatementBitfield12() && varianceRestatementBitfield12VarianceRestatementBitfield12ClearingSize());
    }

    /**
     * Clearing Size
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasClearingSize()} says it is not on the wire
     */
    public long clearingSize() {
        if (!hasClearingSize()) {
            throw new IllegalStateException("Clearing Size is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfClearingSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfClearingSize() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #clearingSymbol()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingSymbol() {
        return (numberOfVarianceRestatementBitfields() >= 12L) && (hasVarianceRestatementBitfield12() && varianceRestatementBitfield12VarianceRestatementBitfield12ClearingSymbol());
    }

    /**
     * Clearing Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingSymbol()} says it is not on the wire
     */
    public TextView clearingSymbol() {
        if (!hasClearingSymbol()) {
            throw new IllegalStateException("Clearing Symbol is not on the wire");
        }
        return clearingSymbolView.wrap(buffer, offset + offsetOfClearingSymbol());
    }

    /**
     * Clearing Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingSymbol()} says it is not on the wire
     */
    public long clearingSymbolRaw() {
        if (!hasClearingSymbol()) {
            throw new IllegalStateException("Clearing Symbol is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfClearingSymbol());
    }

    private int offsetOfClearingSymbol() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0) + (hasClearingSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #multilegReportingType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMultilegReportingType() {
        return (numberOfVarianceRestatementBitfields() >= 13L) && (hasVarianceRestatementBitfield13() && varianceRestatementBitfield13VarianceRestatementBitfield13MultilegReportingType());
    }

    /**
     * Multileg Reporting Type
     *
     * @return the value, or null when the protocol declares none for {@link #multilegReportingTypeRaw()}
     * @throws IllegalStateException when {@link #hasMultilegReportingType()} says it is not on the wire
     */
    public MultilegReportingType multilegReportingType() {
        return MultilegReportingType.get(multilegReportingTypeRaw());
    }

    /**
     * Multileg Reporting Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMultilegReportingType()} says it is not on the wire
     */
    public char multilegReportingTypeRaw() {
        if (!hasMultilegReportingType()) {
            throw new IllegalStateException("Multileg Reporting Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfMultilegReportingType()) & 0xFF);
    }

    private int offsetOfMultilegReportingType() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0) + (hasClearingSize() ? 4 : 0) + (hasClearingSymbol() ? 8 : 0);
    }

    /**
     * Gets whether {@link #secondaryExecId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryExecId() {
        return (numberOfVarianceRestatementBitfields() >= 14L) && (hasVarianceRestatementBitfield14() && varianceRestatementBitfield14VarianceRestatementBitfield14SecondaryExecId());
    }

    /**
     * Secondary Exec Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     * @throws IllegalStateException when {@link #hasSecondaryExecId()} says it is not on the wire
     */
    public long secondaryExecId() {
        if (!hasSecondaryExecId()) {
            throw new IllegalStateException("Secondary Exec Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfSecondaryExecId());
    }

    private int offsetOfSecondaryExecId() {
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0) + (hasClearingSize() ? 4 : 0) + (hasClearingSymbol() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfVarianceRestatementBitfields() >= 16L) && (hasVarianceRestatementBitfield16() && varianceRestatementBitfield16VarianceRestatementBitfield16FrequentTraderId());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0) + (hasClearingSize() ? 4 : 0) + (hasClearingSymbol() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #custOrderHandlingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustOrderHandlingInst() {
        return (numberOfVarianceRestatementBitfields() >= 17L) && (hasVarianceRestatementBitfield17() && varianceRestatementBitfield17VarianceRestatementBitfield17CustOrderHandlingInst());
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
        return 38 + (hasVarianceRestatementBitfield1() ? 1 : 0) + (hasVarianceRestatementBitfield2() ? 1 : 0) + (hasVarianceRestatementBitfield3() ? 1 : 0) + (hasVarianceRestatementBitfield4() ? 1 : 0) + (hasVarianceRestatementBitfield5() ? 1 : 0) + (hasVarianceRestatementBitfield6() ? 1 : 0) + (hasVarianceRestatementBitfield7() ? 1 : 0) + (hasVarianceRestatementBitfield8() ? 1 : 0) + (hasVarianceRestatementBitfield9() ? 1 : 0) + (hasVarianceRestatementBitfield10() ? 1 : 0) + (hasVarianceRestatementBitfield11() ? 1 : 0) + (hasVarianceRestatementBitfield12() ? 1 : 0) + (hasVarianceRestatementBitfield13() ? 1 : 0) + (hasVarianceRestatementBitfield14() ? 1 : 0) + (hasVarianceRestatementBitfield15() ? 1 : 0) + (hasVarianceRestatementBitfield16() ? 1 : 0) + (hasVarianceRestatementBitfield17() ? 1 : 0) + (hasVarianceRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventParticipantMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0) + (hasClearingSize() ? 4 : 0) + (hasClearingSymbol() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", numberOfVarianceRestatementBitfields=").append(numberOfVarianceRestatementBitfields());
        if (hasVarianceRestatementBitfield1()) {
            builder.append(", varianceRestatementBitfield1=").append(varianceRestatementBitfield1());
        }
        if (hasVarianceRestatementBitfield2()) {
            builder.append(", varianceRestatementBitfield2=").append(varianceRestatementBitfield2());
        }
        if (hasVarianceRestatementBitfield3()) {
            builder.append(", varianceRestatementBitfield3=").append(varianceRestatementBitfield3());
        }
        if (hasVarianceRestatementBitfield4()) {
            builder.append(", varianceRestatementBitfield4=").append(varianceRestatementBitfield4());
        }
        if (hasVarianceRestatementBitfield5()) {
            builder.append(", varianceRestatementBitfield5=").append(varianceRestatementBitfield5());
        }
        if (hasVarianceRestatementBitfield6()) {
            builder.append(", varianceRestatementBitfield6=").append(varianceRestatementBitfield6());
        }
        if (hasVarianceRestatementBitfield7()) {
            builder.append(", varianceRestatementBitfield7=").append(varianceRestatementBitfield7());
        }
        if (hasVarianceRestatementBitfield8()) {
            builder.append(", varianceRestatementBitfield8=").append(varianceRestatementBitfield8());
        }
        if (hasVarianceRestatementBitfield9()) {
            builder.append(", varianceRestatementBitfield9=").append(varianceRestatementBitfield9());
        }
        if (hasVarianceRestatementBitfield10()) {
            builder.append(", varianceRestatementBitfield10=").append(varianceRestatementBitfield10());
        }
        if (hasVarianceRestatementBitfield11()) {
            builder.append(", varianceRestatementBitfield11=").append(varianceRestatementBitfield11());
        }
        if (hasVarianceRestatementBitfield12()) {
            builder.append(", varianceRestatementBitfield12=").append(varianceRestatementBitfield12());
        }
        if (hasVarianceRestatementBitfield13()) {
            builder.append(", varianceRestatementBitfield13=").append(varianceRestatementBitfield13());
        }
        if (hasVarianceRestatementBitfield14()) {
            builder.append(", varianceRestatementBitfield14=").append(varianceRestatementBitfield14());
        }
        if (hasVarianceRestatementBitfield15()) {
            builder.append(", varianceRestatementBitfield15=").append(varianceRestatementBitfield15());
        }
        if (hasVarianceRestatementBitfield16()) {
            builder.append(", varianceRestatementBitfield16=").append(varianceRestatementBitfield16());
        }
        if (hasVarianceRestatementBitfield17()) {
            builder.append(", varianceRestatementBitfield17=").append(varianceRestatementBitfield17());
        }
        if (hasVarianceRestatementBitfield18()) {
            builder.append(", varianceRestatementBitfield18=").append(varianceRestatementBitfield18());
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
        if (hasPreventParticipantMatch()) {
            builder.append(", preventParticipantMatch=").append(preventParticipantMatch());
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
        if (hasOrigClOrdId()) {
            builder.append(", origClOrdId=").append(origClOrdId());
        }
        if (hasLastShares()) {
            builder.append(", lastShares=").append(lastShares());
        }
        if (hasLastPx()) {
            builder.append(", lastPx=").append(lastPx());
        }
        if (hasFeeCode()) {
            builder.append(", feeCode=").append(feeCode());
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
        if (hasTradeDate()) {
            builder.append(", tradeDate=").append(tradeDate());
        }
        if (hasClearingPrice()) {
            builder.append(", clearingPrice=").append(clearingPrice());
        }
        if (hasClearingSize()) {
            builder.append(", clearingSize=").append(clearingSize());
        }
        if (hasClearingSymbol()) {
            builder.append(", clearingSymbol=").append(clearingSymbol());
        }
        if (hasMultilegReportingType()) {
            MultilegReportingType multilegReportingType = multilegReportingType();
            if (multilegReportingType == null) {
                builder.append(", multilegReportingType=").append(multilegReportingTypeRaw());
            }
            else {
                builder.append(", multilegReportingType=").append(multilegReportingType.name());
            }
        }
        if (hasSecondaryExecId()) {
            builder.append(", secondaryExecId=").append(Long.toUnsignedString(secondaryExecId()));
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
