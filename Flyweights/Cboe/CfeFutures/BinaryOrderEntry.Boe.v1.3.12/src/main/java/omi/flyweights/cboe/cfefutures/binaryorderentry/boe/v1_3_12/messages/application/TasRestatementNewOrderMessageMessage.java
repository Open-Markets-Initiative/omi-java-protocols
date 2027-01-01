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
 * Represents the TasRestatementNewOrderMessageMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * TAS Restatement (New Order Message) Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TasRestatementNewOrderMessageMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tas Restatement New Order Message Message";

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
     * Where {@link #numberOfTasRestatementBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TAS_RESTATEMENT_BITFIELDS_OFFSET = 37;

    /**
     * Where {@link #tasRestatementBitfield1()} starts, from the message's start.
     */
    public static final int TAS_RESTATEMENT_BITFIELD_1_OFFSET = 38;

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

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView oeoidView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView clearingSymbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TasRestatementNewOrderMessageMessage() {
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
        if (hasTasRestatementBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTasRestatementBitfield18()) {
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
    public short numberOfTasRestatementBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_TAS_RESTATEMENT_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield1() {
        return numberOfTasRestatementBitfields() >= 1L;
    }

    /**
     * BitSet TASRestatement byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield1()} says it is not on the wire
     */
    public byte tasRestatementBitfield1() {
        if (!hasTasRestatementBitfield1()) {
            throw new IllegalStateException("Tas Restatement Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + TAS_RESTATEMENT_BITFIELD_1_OFFSET);
    }

    /**
     * Tas Restatement Bitfield 1 Side
     *
     * @return bit 0 of {@link #tasRestatementBitfield1()}
     */
    public boolean tasRestatementBitfield1TasRestatementBitfield1Side() {
        return (tasRestatementBitfield1() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #tasRestatementBitfield1()}
     */
    public boolean tasRestatementBitfield1TasRestatementBitfield1PegDifference() {
        return ((tasRestatementBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 1 Price
     *
     * @return bit 2 of {@link #tasRestatementBitfield1()}
     */
    public boolean tasRestatementBitfield1TasRestatementBitfield1Price() {
        return ((tasRestatementBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #tasRestatementBitfield1()}
     */
    public boolean tasRestatementBitfield1TasRestatementBitfield1ExecInst() {
        return ((tasRestatementBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #tasRestatementBitfield1()}
     */
    public boolean tasRestatementBitfield1TasRestatementBitfield1OrdType() {
        return ((tasRestatementBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #tasRestatementBitfield1()}
     */
    public boolean tasRestatementBitfield1TasRestatementBitfield1TimeInForce() {
        return ((tasRestatementBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #tasRestatementBitfield1()}
     */
    public boolean tasRestatementBitfield1TasRestatementBitfield1MinQty() {
        return ((tasRestatementBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #tasRestatementBitfield1()}
     */
    public boolean tasRestatementBitfield1TasRestatementBitfield1MaxRemovePct() {
        return ((tasRestatementBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #tasRestatementBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield2() {
        return numberOfTasRestatementBitfields() >= 2L;
    }

    /**
     * BitSet TASRestatement byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield2()} says it is not on the wire
     */
    public byte tasRestatementBitfield2() {
        if (!hasTasRestatementBitfield2()) {
            throw new IllegalStateException("Tas Restatement Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield2());
    }

    /**
     * Tas Restatement Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #tasRestatementBitfield2()}
     */
    public boolean tasRestatementBitfield2TasRestatementBitfield2Symbol() {
        return (tasRestatementBitfield2() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #tasRestatementBitfield2()}
     */
    public boolean tasRestatementBitfield2TasRestatementBitfield2SymbolSfx() {
        return ((tasRestatementBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 2 Currency
     *
     * @return bit 2 of {@link #tasRestatementBitfield2()}
     */
    public boolean tasRestatementBitfield2TasRestatementBitfield2Currency() {
        return ((tasRestatementBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #tasRestatementBitfield2()}
     */
    public boolean tasRestatementBitfield2TasRestatementBitfield2IdSource() {
        return ((tasRestatementBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #tasRestatementBitfield2()}
     */
    public boolean tasRestatementBitfield2TasRestatementBitfield2SecurityId() {
        return ((tasRestatementBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #tasRestatementBitfield2()}
     */
    public boolean tasRestatementBitfield2TasRestatementBitfield2SecurityExchange() {
        return ((tasRestatementBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #tasRestatementBitfield2()}
     */
    public boolean tasRestatementBitfield2TasRestatementBitfield2Capacity() {
        return ((tasRestatementBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 2 Reserved
     *
     * @return bit 7 of {@link #tasRestatementBitfield2()}
     */
    public boolean tasRestatementBitfield2TasRestatementBitfield2Reserved() {
        return ((tasRestatementBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield2() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield3() {
        return numberOfTasRestatementBitfields() >= 3L;
    }

    /**
     * BitSet TASRestatement byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield3()} says it is not on the wire
     */
    public byte tasRestatementBitfield3() {
        if (!hasTasRestatementBitfield3()) {
            throw new IllegalStateException("Tas Restatement Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield3());
    }

    /**
     * Tas Restatement Bitfield 3 Account
     *
     * @return bit 0 of {@link #tasRestatementBitfield3()}
     */
    public boolean tasRestatementBitfield3TasRestatementBitfield3Account() {
        return (tasRestatementBitfield3() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #tasRestatementBitfield3()}
     */
    public boolean tasRestatementBitfield3TasRestatementBitfield3ClearingFirm() {
        return ((tasRestatementBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #tasRestatementBitfield3()}
     */
    public boolean tasRestatementBitfield3TasRestatementBitfield3ClearingAccount() {
        return ((tasRestatementBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #tasRestatementBitfield3()}
     */
    public boolean tasRestatementBitfield3TasRestatementBitfield3DisplayIndicator() {
        return ((tasRestatementBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #tasRestatementBitfield3()}
     */
    public boolean tasRestatementBitfield3TasRestatementBitfield3MaxFloor() {
        return ((tasRestatementBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #tasRestatementBitfield3()}
     */
    public boolean tasRestatementBitfield3TasRestatementBitfield3DiscretionAmount() {
        return ((tasRestatementBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #tasRestatementBitfield3()}
     */
    public boolean tasRestatementBitfield3TasRestatementBitfield3OrderQty() {
        return ((tasRestatementBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #tasRestatementBitfield3()}
     */
    public boolean tasRestatementBitfield3TasRestatementBitfield3PreventMatch() {
        return ((tasRestatementBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield3() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield4() {
        return numberOfTasRestatementBitfields() >= 4L;
    }

    /**
     * BitSet TASRestatement byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield4()} says it is not on the wire
     */
    public byte tasRestatementBitfield4() {
        if (!hasTasRestatementBitfield4()) {
            throw new IllegalStateException("Tas Restatement Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield4());
    }

    /**
     * Tas Restatement Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #tasRestatementBitfield4()}
     */
    public boolean tasRestatementBitfield4TasRestatementBitfield4MaturityDate() {
        return (tasRestatementBitfield4() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #tasRestatementBitfield4()}
     */
    public boolean tasRestatementBitfield4TasRestatementBitfield4StrikePrice() {
        return ((tasRestatementBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #tasRestatementBitfield4()}
     */
    public boolean tasRestatementBitfield4TasRestatementBitfield4PutOrCall() {
        return ((tasRestatementBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #tasRestatementBitfield4()}
     */
    public boolean tasRestatementBitfield4TasRestatementBitfield4OpenClose() {
        return ((tasRestatementBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #tasRestatementBitfield4()}
     */
    public boolean tasRestatementBitfield4TasRestatementBitfield4ClOrdIdBatch() {
        return ((tasRestatementBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #tasRestatementBitfield4()}
     */
    public boolean tasRestatementBitfield4TasRestatementBitfield4CorrectedSize() {
        return ((tasRestatementBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #tasRestatementBitfield4()}
     */
    public boolean tasRestatementBitfield4TasRestatementBitfield4PartyId() {
        return ((tasRestatementBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #tasRestatementBitfield4()}
     */
    public boolean tasRestatementBitfield4TasRestatementBitfield4AccessFee() {
        return ((tasRestatementBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield4() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield5() {
        return numberOfTasRestatementBitfields() >= 5L;
    }

    /**
     * BitSet TASRestatement byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield5()} says it is not on the wire
     */
    public byte tasRestatementBitfield5() {
        if (!hasTasRestatementBitfield5()) {
            throw new IllegalStateException("Tas Restatement Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield5());
    }

    /**
     * Tas Restatement Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #tasRestatementBitfield5()}
     */
    public boolean tasRestatementBitfield5TasRestatementBitfield5OrigClOrdId() {
        return (tasRestatementBitfield5() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #tasRestatementBitfield5()}
     */
    public boolean tasRestatementBitfield5TasRestatementBitfield5LeavesQty() {
        return ((tasRestatementBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #tasRestatementBitfield5()}
     */
    public boolean tasRestatementBitfield5TasRestatementBitfield5LastShares() {
        return ((tasRestatementBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #tasRestatementBitfield5()}
     */
    public boolean tasRestatementBitfield5TasRestatementBitfield5LastPx() {
        return ((tasRestatementBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #tasRestatementBitfield5()}
     */
    public boolean tasRestatementBitfield5TasRestatementBitfield5DisplayPrice() {
        return ((tasRestatementBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #tasRestatementBitfield5()}
     */
    public boolean tasRestatementBitfield5TasRestatementBitfield5WorkingPrice() {
        return ((tasRestatementBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #tasRestatementBitfield5()}
     */
    public boolean tasRestatementBitfield5TasRestatementBitfield5BaseLiquidityIndicator() {
        return ((tasRestatementBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #tasRestatementBitfield5()}
     */
    public boolean tasRestatementBitfield5TasRestatementBitfield5ExpireTime() {
        return ((tasRestatementBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield5() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield6() {
        return numberOfTasRestatementBitfields() >= 6L;
    }

    /**
     * BitSet TASRestatement byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield6()} says it is not on the wire
     */
    public byte tasRestatementBitfield6() {
        if (!hasTasRestatementBitfield6()) {
            throw new IllegalStateException("Tas Restatement Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield6());
    }

    /**
     * Tas Restatement Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #tasRestatementBitfield6()}
     */
    public boolean tasRestatementBitfield6TasRestatementBitfield6SecondaryOrderId() {
        return (tasRestatementBitfield6() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #tasRestatementBitfield6()}
     */
    public boolean tasRestatementBitfield6TasRestatementBitfield6Ccp() {
        return ((tasRestatementBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #tasRestatementBitfield6()}
     */
    public boolean tasRestatementBitfield6TasRestatementBitfield6ContraCapacity() {
        return ((tasRestatementBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 6 Attributed Order
     *
     * @return bit 3 of {@link #tasRestatementBitfield6()}
     */
    public boolean tasRestatementBitfield6TasRestatementBitfield6AttributedOrder() {
        return ((tasRestatementBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #tasRestatementBitfield6()}
     */
    public boolean tasRestatementBitfield6TasRestatementBitfield6ExtExecInst() {
        return ((tasRestatementBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #tasRestatementBitfield6()}
     */
    public boolean tasRestatementBitfield6TasRestatementBitfield6BulkOrderIds() {
        return ((tasRestatementBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #tasRestatementBitfield6()}
     */
    public boolean tasRestatementBitfield6TasRestatementBitfield6BulkRejectReasons() {
        return ((tasRestatementBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #tasRestatementBitfield6()}
     */
    public boolean tasRestatementBitfield6TasRestatementBitfield6PartyRole() {
        return ((tasRestatementBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield6() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield7() {
        return numberOfTasRestatementBitfields() >= 7L;
    }

    /**
     * BitSet TASRestatement byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield7()} says it is not on the wire
     */
    public byte tasRestatementBitfield7() {
        if (!hasTasRestatementBitfield7()) {
            throw new IllegalStateException("Tas Restatement Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield7());
    }

    /**
     * Tas Restatement Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #tasRestatementBitfield7()}
     */
    public boolean tasRestatementBitfield7TasRestatementBitfield7SubLiquidityIndicator() {
        return (tasRestatementBitfield7() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #tasRestatementBitfield7()}
     */
    public boolean tasRestatementBitfield7TasRestatementBitfield7TradeReportTypeReturn() {
        return ((tasRestatementBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #tasRestatementBitfield7()}
     */
    public boolean tasRestatementBitfield7TasRestatementBitfield7TradePublishIndReturn() {
        return ((tasRestatementBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 7 Text
     *
     * @return bit 3 of {@link #tasRestatementBitfield7()}
     */
    public boolean tasRestatementBitfield7TasRestatementBitfield7Text() {
        return ((tasRestatementBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 7 Bid
     *
     * @return bit 4 of {@link #tasRestatementBitfield7()}
     */
    public boolean tasRestatementBitfield7TasRestatementBitfield7Bid() {
        return ((tasRestatementBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 7 Offer
     *
     * @return bit 5 of {@link #tasRestatementBitfield7()}
     */
    public boolean tasRestatementBitfield7TasRestatementBitfield7Offer() {
        return ((tasRestatementBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #tasRestatementBitfield7()}
     */
    public boolean tasRestatementBitfield7TasRestatementBitfield7LargeSize() {
        return ((tasRestatementBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #tasRestatementBitfield7()}
     */
    public boolean tasRestatementBitfield7TasRestatementBitfield7LastMkt() {
        return ((tasRestatementBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield7() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield8() {
        return numberOfTasRestatementBitfields() >= 8L;
    }

    /**
     * BitSet TASRestatement byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield8()} says it is not on the wire
     */
    public byte tasRestatementBitfield8() {
        if (!hasTasRestatementBitfield8()) {
            throw new IllegalStateException("Tas Restatement Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield8());
    }

    /**
     * Tas Restatement Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #tasRestatementBitfield8()}
     */
    public boolean tasRestatementBitfield8TasRestatementBitfield8FeeCode() {
        return (tasRestatementBitfield8() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #tasRestatementBitfield8()}
     */
    public boolean tasRestatementBitfield8TasRestatementBitfield8EchoText() {
        return ((tasRestatementBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #tasRestatementBitfield8()}
     */
    public boolean tasRestatementBitfield8TasRestatementBitfield8StopPx() {
        return ((tasRestatementBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #tasRestatementBitfield8()}
     */
    public boolean tasRestatementBitfield8TasRestatementBitfield8RoutingInst() {
        return ((tasRestatementBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #tasRestatementBitfield8()}
     */
    public boolean tasRestatementBitfield8TasRestatementBitfield8RoutStrategy() {
        return ((tasRestatementBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #tasRestatementBitfield8()}
     */
    public boolean tasRestatementBitfield8TasRestatementBitfield8RouteDeliveryMethod() {
        return ((tasRestatementBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #tasRestatementBitfield8()}
     */
    public boolean tasRestatementBitfield8TasRestatementBitfield8ExDestination() {
        return ((tasRestatementBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #tasRestatementBitfield8()}
     */
    public boolean tasRestatementBitfield8TasRestatementBitfield8TradeReportRefId() {
        return ((tasRestatementBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield8() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield9() {
        return numberOfTasRestatementBitfields() >= 9L;
    }

    /**
     * BitSet TASRestatement byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield9()} says it is not on the wire
     */
    public byte tasRestatementBitfield9() {
        if (!hasTasRestatementBitfield9()) {
            throw new IllegalStateException("Tas Restatement Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield9());
    }

    /**
     * Tas Restatement Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #tasRestatementBitfield9()}
     */
    public boolean tasRestatementBitfield9TasRestatementBitfield9MarketingFeeCode() {
        return (tasRestatementBitfield9() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #tasRestatementBitfield9()}
     */
    public boolean tasRestatementBitfield9TasRestatementBitfield9TargetPartyId() {
        return ((tasRestatementBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #tasRestatementBitfield9()}
     */
    public boolean tasRestatementBitfield9TasRestatementBitfield9AuctionId() {
        return ((tasRestatementBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #tasRestatementBitfield9()}
     */
    public boolean tasRestatementBitfield9TasRestatementBitfield9OrderCategory() {
        return ((tasRestatementBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #tasRestatementBitfield9()}
     */
    public boolean tasRestatementBitfield9TasRestatementBitfield9LiquidityProvision() {
        return ((tasRestatementBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #tasRestatementBitfield9()}
     */
    public boolean tasRestatementBitfield9TasRestatementBitfield9CmtaNumber() {
        return ((tasRestatementBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #tasRestatementBitfield9()}
     */
    public boolean tasRestatementBitfield9TasRestatementBitfield9CrossType() {
        return ((tasRestatementBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #tasRestatementBitfield9()}
     */
    public boolean tasRestatementBitfield9TasRestatementBitfield9CrossPrioritization() {
        return ((tasRestatementBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield9() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield10() {
        return numberOfTasRestatementBitfields() >= 10L;
    }

    /**
     * BitSet TASRestatement byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield10()} says it is not on the wire
     */
    public byte tasRestatementBitfield10() {
        if (!hasTasRestatementBitfield10()) {
            throw new IllegalStateException("Tas Restatement Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield10());
    }

    /**
     * Tas Restatement Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #tasRestatementBitfield10()}
     */
    public boolean tasRestatementBitfield10TasRestatementBitfield10CrossId() {
        return (tasRestatementBitfield10() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #tasRestatementBitfield10()}
     */
    public boolean tasRestatementBitfield10TasRestatementBitfield10AllocQty() {
        return ((tasRestatementBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #tasRestatementBitfield10()}
     */
    public boolean tasRestatementBitfield10TasRestatementBitfield10GiveUpFirmId() {
        return ((tasRestatementBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 10 Routing F Irm Id
     *
     * @return bit 3 of {@link #tasRestatementBitfield10()}
     */
    public boolean tasRestatementBitfield10TasRestatementBitfield10RoutingFIrmId() {
        return ((tasRestatementBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #tasRestatementBitfield10()}
     */
    public boolean tasRestatementBitfield10TasRestatementBitfield10WaiverType() {
        return ((tasRestatementBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #tasRestatementBitfield10()}
     */
    public boolean tasRestatementBitfield10TasRestatementBitfield10CrossExclusionIndicator() {
        return ((tasRestatementBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #tasRestatementBitfield10()}
     */
    public boolean tasRestatementBitfield10TasRestatementBitfield10PriceFormation() {
        return ((tasRestatementBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #tasRestatementBitfield10()}
     */
    public boolean tasRestatementBitfield10TasRestatementBitfield10ClientQualifiedRole() {
        return ((tasRestatementBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield10() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield11() {
        return numberOfTasRestatementBitfields() >= 11L;
    }

    /**
     * BitSet TASRestatement byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield11()} says it is not on the wire
     */
    public byte tasRestatementBitfield11() {
        if (!hasTasRestatementBitfield11()) {
            throw new IllegalStateException("Tas Restatement Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield11());
    }

    /**
     * Tas Restatement Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #tasRestatementBitfield11()}
     */
    public boolean tasRestatementBitfield11TasRestatementBitfield11ClientId() {
        return (tasRestatementBitfield11() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #tasRestatementBitfield11()}
     */
    public boolean tasRestatementBitfield11TasRestatementBitfield11InvestorId() {
        return ((tasRestatementBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #tasRestatementBitfield11()}
     */
    public boolean tasRestatementBitfield11TasRestatementBitfield11ExecutorId() {
        return ((tasRestatementBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #tasRestatementBitfield11()}
     */
    public boolean tasRestatementBitfield11TasRestatementBitfield11OrderOrigination() {
        return ((tasRestatementBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 11 Algo
     *
     * @return bit 4 of {@link #tasRestatementBitfield11()}
     */
    public boolean tasRestatementBitfield11TasRestatementBitfield11Algo() {
        return ((tasRestatementBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #tasRestatementBitfield11()}
     */
    public boolean tasRestatementBitfield11TasRestatementBitfield11DeferralReason() {
        return ((tasRestatementBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #tasRestatementBitfield11()}
     */
    public boolean tasRestatementBitfield11TasRestatementBitfield11InvestorQualifiedRole() {
        return ((tasRestatementBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #tasRestatementBitfield11()}
     */
    public boolean tasRestatementBitfield11TasRestatementBitfield11ExecutorQualifiedRole() {
        return ((tasRestatementBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield11() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield12() {
        return numberOfTasRestatementBitfields() >= 12L;
    }

    /**
     * BitSet TASRestatement byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield12()} says it is not on the wire
     */
    public byte tasRestatementBitfield12() {
        if (!hasTasRestatementBitfield12()) {
            throw new IllegalStateException("Tas Restatement Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield12());
    }

    /**
     * Tas Restatement Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #tasRestatementBitfield12()}
     */
    public boolean tasRestatementBitfield12TasRestatementBitfield12CtiCode() {
        return (tasRestatementBitfield12() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #tasRestatementBitfield12()}
     */
    public boolean tasRestatementBitfield12TasRestatementBitfield12ManualOrderIndicator() {
        return ((tasRestatementBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 12 Oeoid
     *
     * @return bit 2 of {@link #tasRestatementBitfield12()}
     */
    public boolean tasRestatementBitfield12TasRestatementBitfield12Oeoid() {
        return ((tasRestatementBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #tasRestatementBitfield12()}
     */
    public boolean tasRestatementBitfield12TasRestatementBitfield12TradeDate() {
        return ((tasRestatementBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #tasRestatementBitfield12()}
     */
    public boolean tasRestatementBitfield12TasRestatementBitfield12ClearingPrice() {
        return ((tasRestatementBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #tasRestatementBitfield12()}
     */
    public boolean tasRestatementBitfield12TasRestatementBitfield12ClearingSize() {
        return ((tasRestatementBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #tasRestatementBitfield12()}
     */
    public boolean tasRestatementBitfield12TasRestatementBitfield12ClearingSymbol() {
        return ((tasRestatementBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 12 Reserved
     *
     * @return bit 7 of {@link #tasRestatementBitfield12()}
     */
    public boolean tasRestatementBitfield12TasRestatementBitfield12Reserved() {
        return ((tasRestatementBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield12() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield13() {
        return numberOfTasRestatementBitfields() >= 13L;
    }

    /**
     * BitSet TASRestatement byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield13()} says it is not on the wire
     */
    public byte tasRestatementBitfield13() {
        if (!hasTasRestatementBitfield13()) {
            throw new IllegalStateException("Tas Restatement Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield13());
    }

    /**
     * Tas Restatement Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #tasRestatementBitfield13()}
     */
    public boolean tasRestatementBitfield13TasRestatementBitfield13CumQty() {
        return (tasRestatementBitfield13() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #tasRestatementBitfield13()}
     */
    public boolean tasRestatementBitfield13TasRestatementBitfield13DayOrderQty() {
        return ((tasRestatementBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #tasRestatementBitfield13()}
     */
    public boolean tasRestatementBitfield13TasRestatementBitfield13DayCumQty() {
        return ((tasRestatementBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #tasRestatementBitfield13()}
     */
    public boolean tasRestatementBitfield13TasRestatementBitfield13AvgPx() {
        return ((tasRestatementBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #tasRestatementBitfield13()}
     */
    public boolean tasRestatementBitfield13TasRestatementBitfield13DayAvgPx() {
        return ((tasRestatementBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #tasRestatementBitfield13()}
     */
    public boolean tasRestatementBitfield13TasRestatementBitfield13PendingStatus() {
        return ((tasRestatementBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #tasRestatementBitfield13()}
     */
    public boolean tasRestatementBitfield13TasRestatementBitfield13DrillThruProtection() {
        return ((tasRestatementBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #tasRestatementBitfield13()}
     */
    public boolean tasRestatementBitfield13TasRestatementBitfield13MultilegReportingType() {
        return ((tasRestatementBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield13() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield14() {
        return numberOfTasRestatementBitfields() >= 14L;
    }

    /**
     * BitSet TASRestatement byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield14()} says it is not on the wire
     */
    public byte tasRestatementBitfield14() {
        if (!hasTasRestatementBitfield14()) {
            throw new IllegalStateException("Tas Restatement Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield14());
    }

    /**
     * Tas Restatement Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #tasRestatementBitfield14()}
     */
    public boolean tasRestatementBitfield14TasRestatementBitfield14LegCfiCode() {
        return (tasRestatementBitfield14() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #tasRestatementBitfield14()}
     */
    public boolean tasRestatementBitfield14TasRestatementBitfield14LegMaturityDate() {
        return ((tasRestatementBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #tasRestatementBitfield14()}
     */
    public boolean tasRestatementBitfield14TasRestatementBitfield14LegStrikePrice() {
        return ((tasRestatementBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #tasRestatementBitfield14()}
     */
    public boolean tasRestatementBitfield14TasRestatementBitfield14RoomId() {
        return ((tasRestatementBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #tasRestatementBitfield14()}
     */
    public boolean tasRestatementBitfield14TasRestatementBitfield14SecondaryExecId() {
        return ((tasRestatementBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #tasRestatementBitfield14()}
     */
    public boolean tasRestatementBitfield14TasRestatementBitfield14UserRequestId() {
        return ((tasRestatementBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #tasRestatementBitfield14()}
     */
    public boolean tasRestatementBitfield14TasRestatementBitfield14SisUsername() {
        return ((tasRestatementBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 14 User Status
     *
     * @return bit 7 of {@link #tasRestatementBitfield14()}
     */
    public boolean tasRestatementBitfield14TasRestatementBitfield14UserStatus() {
        return ((tasRestatementBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield14() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield15() {
        return numberOfTasRestatementBitfields() >= 15L;
    }

    /**
     * BitSet TASRestatement byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield15()} says it is not on the wire
     */
    public byte tasRestatementBitfield15() {
        if (!hasTasRestatementBitfield15()) {
            throw new IllegalStateException("Tas Restatement Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield15());
    }

    /**
     * Tas Restatement Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #tasRestatementBitfield15()}
     */
    public boolean tasRestatementBitfield15TasRestatementBitfield15TradeReportingIndicator() {
        return (tasRestatementBitfield15() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #tasRestatementBitfield15()}
     */
    public boolean tasRestatementBitfield15TasRestatementBitfield15EquityPartyId() {
        return ((tasRestatementBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #tasRestatementBitfield15()}
     */
    public boolean tasRestatementBitfield15TasRestatementBitfield15EquityNbboProtect() {
        return ((tasRestatementBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #tasRestatementBitfield15()}
     */
    public boolean tasRestatementBitfield15TasRestatementBitfield15MassCancelId() {
        return ((tasRestatementBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #tasRestatementBitfield15()}
     */
    public boolean tasRestatementBitfield15TasRestatementBitfield15TradePublishInd() {
        return ((tasRestatementBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #tasRestatementBitfield15()}
     */
    public boolean tasRestatementBitfield15TasRestatementBitfield15ReportTime() {
        return ((tasRestatementBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #tasRestatementBitfield15()}
     */
    public boolean tasRestatementBitfield15TasRestatementBitfield15LegSymbolSfx() {
        return ((tasRestatementBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #tasRestatementBitfield15()}
     */
    public boolean tasRestatementBitfield15TasRestatementBitfield15ClientIdAttr() {
        return ((tasRestatementBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield15() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield16() {
        return numberOfTasRestatementBitfields() >= 16L;
    }

    /**
     * BitSet TASRestatement byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield16()} says it is not on the wire
     */
    public byte tasRestatementBitfield16() {
        if (!hasTasRestatementBitfield16()) {
            throw new IllegalStateException("Tas Restatement Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield16());
    }

    /**
     * Tas Restatement Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #tasRestatementBitfield16()}
     */
    public boolean tasRestatementBitfield16TasRestatementBitfield16FrequentTraderId() {
        return (tasRestatementBitfield16() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #tasRestatementBitfield16()}
     */
    public boolean tasRestatementBitfield16TasRestatementBitfield16SessionEligibility() {
        return ((tasRestatementBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #tasRestatementBitfield16()}
     */
    public boolean tasRestatementBitfield16TasRestatementBitfield16ComboOrder() {
        return ((tasRestatementBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 16 Compression
     *
     * @return bit 3 of {@link #tasRestatementBitfield16()}
     */
    public boolean tasRestatementBitfield16TasRestatementBitfield16Compression() {
        return ((tasRestatementBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #tasRestatementBitfield16()}
     */
    public boolean tasRestatementBitfield16TasRestatementBitfield16FloorDestination() {
        return ((tasRestatementBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #tasRestatementBitfield16()}
     */
    public boolean tasRestatementBitfield16TasRestatementBitfield16FloorRoutingInst() {
        return ((tasRestatementBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #tasRestatementBitfield16()}
     */
    public boolean tasRestatementBitfield16TasRestatementBitfield16MultiClassSprd() {
        return ((tasRestatementBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #tasRestatementBitfield16()}
     */
    public boolean tasRestatementBitfield16TasRestatementBitfield16OrderOrigin() {
        return ((tasRestatementBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield16() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield17() {
        return numberOfTasRestatementBitfields() >= 17L;
    }

    /**
     * BitSet TASRestatement byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield17()} says it is not on the wire
     */
    public byte tasRestatementBitfield17() {
        if (!hasTasRestatementBitfield17()) {
            throw new IllegalStateException("Tas Restatement Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield17());
    }

    /**
     * Tas Restatement Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #tasRestatementBitfield17()}
     */
    public boolean tasRestatementBitfield17TasRestatementBitfield17PriceType() {
        return (tasRestatementBitfield17() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #tasRestatementBitfield17()}
     */
    public boolean tasRestatementBitfield17TasRestatementBitfield17StrategyId() {
        return ((tasRestatementBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #tasRestatementBitfield17()}
     */
    public boolean tasRestatementBitfield17TasRestatementBitfield17TradingSessionId() {
        return ((tasRestatementBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #tasRestatementBitfield17()}
     */
    public boolean tasRestatementBitfield17TasRestatementBitfield17TradeThroughAlertType() {
        return ((tasRestatementBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #tasRestatementBitfield17()}
     */
    public boolean tasRestatementBitfield17TasRestatementBitfield17SenderLocationId() {
        return ((tasRestatementBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #tasRestatementBitfield17()}
     */
    public boolean tasRestatementBitfield17TasRestatementBitfield17FloorTraderAcronym() {
        return ((tasRestatementBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #tasRestatementBitfield17()}
     */
    public boolean tasRestatementBitfield17TasRestatementBitfield17ExecLegCfiCode() {
        return ((tasRestatementBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #tasRestatementBitfield17()}
     */
    public boolean tasRestatementBitfield17TasRestatementBitfield17CustOrderHandlingInst() {
        return ((tasRestatementBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield17() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tasRestatementBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTasRestatementBitfield18() {
        return numberOfTasRestatementBitfields() >= 18L;
    }

    /**
     * BitSet TASRestatement byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTasRestatementBitfield18()} says it is not on the wire
     */
    public byte tasRestatementBitfield18() {
        if (!hasTasRestatementBitfield18()) {
            throw new IllegalStateException("Tas Restatement Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTasRestatementBitfield18());
    }

    /**
     * Tas Restatement Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #tasRestatementBitfield18()}
     */
    public boolean tasRestatementBitfield18TasRestatementBitfield18Reserved1() {
        return (tasRestatementBitfield18() & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #tasRestatementBitfield18()}
     */
    public boolean tasRestatementBitfield18TasRestatementBitfield18CrossInitiator() {
        return ((tasRestatementBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #tasRestatementBitfield18()}
     */
    public boolean tasRestatementBitfield18TasRestatementBitfield18Subreason() {
        return ((tasRestatementBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 18 Reserved 8
     *
     * @return bit 3 of {@link #tasRestatementBitfield18()}
     */
    public boolean tasRestatementBitfield18TasRestatementBitfield18Reserved8() {
        return ((tasRestatementBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #tasRestatementBitfield18()}
     */
    public boolean tasRestatementBitfield18TasRestatementBitfield18Reserved16() {
        return ((tasRestatementBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 18 Reserved 32
     *
     * @return bit 5 of {@link #tasRestatementBitfield18()}
     */
    public boolean tasRestatementBitfield18TasRestatementBitfield18Reserved32() {
        return ((tasRestatementBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 18 Reserved 64
     *
     * @return bit 6 of {@link #tasRestatementBitfield18()}
     */
    public boolean tasRestatementBitfield18TasRestatementBitfield18Reserved64() {
        return ((tasRestatementBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Tas Restatement Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #tasRestatementBitfield18()}
     */
    public boolean tasRestatementBitfield18TasRestatementBitfield18Reserved128() {
        return ((tasRestatementBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTasRestatementBitfield18() {
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfTasRestatementBitfields() >= 1L) && (hasTasRestatementBitfield1() && tasRestatementBitfield1TasRestatementBitfield1Side());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfTasRestatementBitfields() >= 1L) && (hasTasRestatementBitfield1() && tasRestatementBitfield1TasRestatementBitfield1Price());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfTasRestatementBitfields() >= 1L) && (hasTasRestatementBitfield1() && tasRestatementBitfield1TasRestatementBitfield1OrdType());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfTasRestatementBitfields() >= 1L) && (hasTasRestatementBitfield1() && tasRestatementBitfield1TasRestatementBitfield1TimeInForce());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfTasRestatementBitfields() >= 1L) && (hasTasRestatementBitfield1() && tasRestatementBitfield1TasRestatementBitfield1MinQty());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfTasRestatementBitfields() >= 2L) && (hasTasRestatementBitfield2() && tasRestatementBitfield2TasRestatementBitfield2Symbol());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfTasRestatementBitfields() >= 2L) && (hasTasRestatementBitfield2() && tasRestatementBitfield2TasRestatementBitfield2Capacity());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfTasRestatementBitfields() >= 3L) && (hasTasRestatementBitfield3() && tasRestatementBitfield3TasRestatementBitfield3Account());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfTasRestatementBitfields() >= 3L) && (hasTasRestatementBitfield3() && tasRestatementBitfield3TasRestatementBitfield3ClearingFirm());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfTasRestatementBitfields() >= 3L) && (hasTasRestatementBitfield3() && tasRestatementBitfield3TasRestatementBitfield3ClearingAccount());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfTasRestatementBitfields() >= 3L) && (hasTasRestatementBitfield3() && tasRestatementBitfield3TasRestatementBitfield3PreventMatch());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfTasRestatementBitfields() >= 4L) && (hasTasRestatementBitfield4() && tasRestatementBitfield4TasRestatementBitfield4MaturityDate());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfTasRestatementBitfields() >= 4L) && (hasTasRestatementBitfield4() && tasRestatementBitfield4TasRestatementBitfield4OpenClose());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #origClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrigClOrdId() {
        return (numberOfTasRestatementBitfields() >= 5L) && (hasTasRestatementBitfield5() && tasRestatementBitfield5TasRestatementBitfield5OrigClOrdId());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #lastShares()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastShares() {
        return (numberOfTasRestatementBitfields() >= 5L) && (hasTasRestatementBitfield5() && tasRestatementBitfield5TasRestatementBitfield5LastShares());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #lastPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastPx() {
        return (numberOfTasRestatementBitfields() >= 5L) && (hasTasRestatementBitfield5() && tasRestatementBitfield5TasRestatementBitfield5LastPx());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0);
    }

    /**
     * Gets whether {@link #feeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFeeCode() {
        return (numberOfTasRestatementBitfields() >= 8L) && (hasTasRestatementBitfield8() && tasRestatementBitfield8TasRestatementBitfield8FeeCode());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfTasRestatementBitfields() >= 8L) && (hasTasRestatementBitfield8() && tasRestatementBitfield8TasRestatementBitfield8StopPx());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfTasRestatementBitfields() >= 9L) && (hasTasRestatementBitfield9() && tasRestatementBitfield9TasRestatementBitfield9CmtaNumber());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ctiCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCtiCode() {
        return (numberOfTasRestatementBitfields() >= 12L) && (hasTasRestatementBitfield12() && tasRestatementBitfield12TasRestatementBitfield12CtiCode());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #manualOrderIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasManualOrderIndicator() {
        return (numberOfTasRestatementBitfields() >= 12L) && (hasTasRestatementBitfield12() && tasRestatementBitfield12TasRestatementBitfield12ManualOrderIndicator());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0);
    }

    /**
     * Gets whether {@link #oeoid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOeoid() {
        return (numberOfTasRestatementBitfields() >= 12L) && (hasTasRestatementBitfield12() && tasRestatementBitfield12TasRestatementBitfield12Oeoid());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeDate() {
        return (numberOfTasRestatementBitfields() >= 12L) && (hasTasRestatementBitfield12() && tasRestatementBitfield12TasRestatementBitfield12TradeDate());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0);
    }

    /**
     * Gets whether {@link #clearingPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingPrice() {
        return (numberOfTasRestatementBitfields() >= 12L) && (hasTasRestatementBitfield12() && tasRestatementBitfield12TasRestatementBitfield12ClearingPrice());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingSymbol()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingSymbol() {
        return (numberOfTasRestatementBitfields() >= 12L) && (hasTasRestatementBitfield12() && tasRestatementBitfield12TasRestatementBitfield12ClearingSymbol());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #multilegReportingType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMultilegReportingType() {
        return (numberOfTasRestatementBitfields() >= 13L) && (hasTasRestatementBitfield13() && tasRestatementBitfield13TasRestatementBitfield13MultilegReportingType());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0) + (hasClearingSymbol() ? 8 : 0);
    }

    /**
     * Gets whether {@link #secondaryExecId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryExecId() {
        return (numberOfTasRestatementBitfields() >= 14L) && (hasTasRestatementBitfield14() && tasRestatementBitfield14TasRestatementBitfield14SecondaryExecId());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0) + (hasClearingSymbol() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfTasRestatementBitfields() >= 16L) && (hasTasRestatementBitfield16() && tasRestatementBitfield16TasRestatementBitfield16FrequentTraderId());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0) + (hasClearingSymbol() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #custOrderHandlingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustOrderHandlingInst() {
        return (numberOfTasRestatementBitfields() >= 17L) && (hasTasRestatementBitfield17() && tasRestatementBitfield17TasRestatementBitfield17CustOrderHandlingInst());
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
        return 38 + (hasTasRestatementBitfield1() ? 1 : 0) + (hasTasRestatementBitfield2() ? 1 : 0) + (hasTasRestatementBitfield3() ? 1 : 0) + (hasTasRestatementBitfield4() ? 1 : 0) + (hasTasRestatementBitfield5() ? 1 : 0) + (hasTasRestatementBitfield6() ? 1 : 0) + (hasTasRestatementBitfield7() ? 1 : 0) + (hasTasRestatementBitfield8() ? 1 : 0) + (hasTasRestatementBitfield9() ? 1 : 0) + (hasTasRestatementBitfield10() ? 1 : 0) + (hasTasRestatementBitfield11() ? 1 : 0) + (hasTasRestatementBitfield12() ? 1 : 0) + (hasTasRestatementBitfield13() ? 1 : 0) + (hasTasRestatementBitfield14() ? 1 : 0) + (hasTasRestatementBitfield15() ? 1 : 0) + (hasTasRestatementBitfield16() ? 1 : 0) + (hasTasRestatementBitfield17() ? 1 : 0) + (hasTasRestatementBitfield18() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingPrice() ? 8 : 0) + (hasClearingSymbol() ? 8 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", numberOfTasRestatementBitfields=").append(numberOfTasRestatementBitfields());
        if (hasTasRestatementBitfield1()) {
            builder.append(", tasRestatementBitfield1=").append(tasRestatementBitfield1());
        }
        if (hasTasRestatementBitfield2()) {
            builder.append(", tasRestatementBitfield2=").append(tasRestatementBitfield2());
        }
        if (hasTasRestatementBitfield3()) {
            builder.append(", tasRestatementBitfield3=").append(tasRestatementBitfield3());
        }
        if (hasTasRestatementBitfield4()) {
            builder.append(", tasRestatementBitfield4=").append(tasRestatementBitfield4());
        }
        if (hasTasRestatementBitfield5()) {
            builder.append(", tasRestatementBitfield5=").append(tasRestatementBitfield5());
        }
        if (hasTasRestatementBitfield6()) {
            builder.append(", tasRestatementBitfield6=").append(tasRestatementBitfield6());
        }
        if (hasTasRestatementBitfield7()) {
            builder.append(", tasRestatementBitfield7=").append(tasRestatementBitfield7());
        }
        if (hasTasRestatementBitfield8()) {
            builder.append(", tasRestatementBitfield8=").append(tasRestatementBitfield8());
        }
        if (hasTasRestatementBitfield9()) {
            builder.append(", tasRestatementBitfield9=").append(tasRestatementBitfield9());
        }
        if (hasTasRestatementBitfield10()) {
            builder.append(", tasRestatementBitfield10=").append(tasRestatementBitfield10());
        }
        if (hasTasRestatementBitfield11()) {
            builder.append(", tasRestatementBitfield11=").append(tasRestatementBitfield11());
        }
        if (hasTasRestatementBitfield12()) {
            builder.append(", tasRestatementBitfield12=").append(tasRestatementBitfield12());
        }
        if (hasTasRestatementBitfield13()) {
            builder.append(", tasRestatementBitfield13=").append(tasRestatementBitfield13());
        }
        if (hasTasRestatementBitfield14()) {
            builder.append(", tasRestatementBitfield14=").append(tasRestatementBitfield14());
        }
        if (hasTasRestatementBitfield15()) {
            builder.append(", tasRestatementBitfield15=").append(tasRestatementBitfield15());
        }
        if (hasTasRestatementBitfield16()) {
            builder.append(", tasRestatementBitfield16=").append(tasRestatementBitfield16());
        }
        if (hasTasRestatementBitfield17()) {
            builder.append(", tasRestatementBitfield17=").append(tasRestatementBitfield17());
        }
        if (hasTasRestatementBitfield18()) {
            builder.append(", tasRestatementBitfield18=").append(tasRestatementBitfield18());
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
