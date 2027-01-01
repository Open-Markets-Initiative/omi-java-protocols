package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.messages.application;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums.AccountType;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums.AlgorithmicIndicator;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums.Capacity;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums.CustOrderHandlingInst;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums.OpenClose;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums.OrderCategory;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums.PriceFormation;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums.TradePriceCondition;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums.TradeReportTransType;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums.TransactionCategory;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.types.Codec;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.types.Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.types.TextView;

/**
 * Represents the TradeCaptureReportV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Trade Capture Report V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCaptureReportV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Capture Report V 2 Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 34;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 0;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 20;

    /**
     * Where {@link #tradeCaptureLastPx()} starts, from the message's start.
     */
    public static final int TRADE_CAPTURE_LAST_PX_OFFSET = 24;

    /**
     * The decimal places of {@link #tradeCaptureLastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_CAPTURE_LAST_PX_DECIMALS = 7;

    /**
     * Where {@link #numberOfTradeCaptureReportV2Bitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADE_CAPTURE_REPORT_V2_BITFIELDS_OFFSET = 32;

    /**
     * Where {@link #tradeCaptureReportV2Bitfield1()} starts, from the message's start.
     */
    public static final int TRADE_CAPTURE_REPORT_V2_BITFIELD_1_OFFSET = 33;

    /**
     * The decimal places of {@link #grossTradeAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int GROSS_TRADE_AMT_DECIMALS = 4;

    private final TextView tradeReportIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCaptureReportV2Message() {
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
        if (hasTradeCaptureReportV2Bitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCaptureReportV2Bitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCaptureReportV2Bitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCaptureReportV2Bitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCaptureReportV2Bitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCaptureReportV2Bitfield6()) {
            length += 1;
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
        if (hasExecInst()) {
            length += 1;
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
        if (hasTransactionCategory()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeTime()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPartyRole()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeReportTransType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeId()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasVenueType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMatchType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTrdSubType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecondaryTrdType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradePriceCondition()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradePublishIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLargeSize()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecutionMethod()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeReportType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeHandlingInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeLinkId()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasGrossTradeAmt()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTolerance()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCategory()) {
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
        if (hasAlgorithmicIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCustOrderHandlingInst()) {
            length += 1;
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
        if (hasAccountType()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Corresponds to TradeReportID (571) in Cboe FIX. Day-unique ID chosen by client. Cboe will en- force port level day-uniqueness. 20 characters or less. Characters in ASCII range 33–126 are allowed, except for comma, semi- colon, and pipe. If the TradeReportID matches a live trade report (one that has been acked, but not confirmed or declined), it will be rejected as duplicate.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Corresponds to LastShares (32) in Cboe FIX. Executed share quantity. If the LargeSize op- tional field is specified, that value holds pre- cedance over this field.
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Corresponds to LastPx (31) in Cboe FIX. Price of this fill. Note the use of Binary Price to represent positive and negative prices, which can occur with complex/spread instruments.
     *
     * @return the raw integer, the value times ten to the power of TRADE_CAPTURE_LAST_PX_DECIMALS
     */
    public long tradeCaptureLastPx() {
        return Codec.getLongLE(buffer, offset + TRADE_CAPTURE_LAST_PX_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfTradeCaptureReportV2Bitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_TRADE_CAPTURE_REPORT_V2_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #tradeCaptureReportV2Bitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCaptureReportV2Bitfield1() {
        return numberOfTradeCaptureReportV2Bitfields() >= 1L;
    }

    /**
     * BitSet TradeCaptureReportV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCaptureReportV2Bitfield1()} says it is not on the wire
     */
    public byte tradeCaptureReportV2Bitfield1() {
        if (!hasTradeCaptureReportV2Bitfield1()) {
            throw new IllegalStateException("Trade Capture Report V 2 Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + TRADE_CAPTURE_REPORT_V2_BITFIELD_1_OFFSET);
    }

    /**
     * Trade Capture Report V 2 Bitfield 1 Symbol
     *
     * @return bit 0 of {@link #tradeCaptureReportV2Bitfield1()}
     */
    public boolean tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1Symbol() {
        return (tradeCaptureReportV2Bitfield1() & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 1 Reserved 2
     *
     * @return bit 1 of {@link #tradeCaptureReportV2Bitfield1()}
     */
    public boolean tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1Reserved2() {
        return ((tradeCaptureReportV2Bitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 1 Currency
     *
     * @return bit 2 of {@link #tradeCaptureReportV2Bitfield1()}
     */
    public boolean tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1Currency() {
        return ((tradeCaptureReportV2Bitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 1 Id Source
     *
     * @return bit 3 of {@link #tradeCaptureReportV2Bitfield1()}
     */
    public boolean tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1IdSource() {
        return ((tradeCaptureReportV2Bitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 1 Security Id
     *
     * @return bit 4 of {@link #tradeCaptureReportV2Bitfield1()}
     */
    public boolean tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1SecurityId() {
        return ((tradeCaptureReportV2Bitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 1 Security Exchange
     *
     * @return bit 5 of {@link #tradeCaptureReportV2Bitfield1()}
     */
    public boolean tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1SecurityExchange() {
        return ((tradeCaptureReportV2Bitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 1 Exec Inst
     *
     * @return bit 6 of {@link #tradeCaptureReportV2Bitfield1()}
     */
    public boolean tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1ExecInst() {
        return ((tradeCaptureReportV2Bitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 1 Reserved 128
     *
     * @return bit 7 of {@link #tradeCaptureReportV2Bitfield1()}
     */
    public boolean tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1Reserved128() {
        return ((tradeCaptureReportV2Bitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #tradeCaptureReportV2Bitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCaptureReportV2Bitfield2() {
        return numberOfTradeCaptureReportV2Bitfields() >= 2L;
    }

    /**
     * BitSet TradeCaptureReportV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCaptureReportV2Bitfield2()} says it is not on the wire
     */
    public byte tradeCaptureReportV2Bitfield2() {
        if (!hasTradeCaptureReportV2Bitfield2()) {
            throw new IllegalStateException("Trade Capture Report V 2 Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCaptureReportV2Bitfield2());
    }

    /**
     * Trade Capture Report V 2 Bitfield 2 Capacity
     *
     * @return bit 0 of {@link #tradeCaptureReportV2Bitfield2()}
     */
    public boolean tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2Capacity() {
        return (tradeCaptureReportV2Bitfield2() & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 2 Account
     *
     * @return bit 1 of {@link #tradeCaptureReportV2Bitfield2()}
     */
    public boolean tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2Account() {
        return ((tradeCaptureReportV2Bitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 2 Transaction Category
     *
     * @return bit 2 of {@link #tradeCaptureReportV2Bitfield2()}
     */
    public boolean tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2TransactionCategory() {
        return ((tradeCaptureReportV2Bitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 2 Trade Time
     *
     * @return bit 3 of {@link #tradeCaptureReportV2Bitfield2()}
     */
    public boolean tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2TradeTime() {
        return ((tradeCaptureReportV2Bitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 2 Party Role
     *
     * @return bit 4 of {@link #tradeCaptureReportV2Bitfield2()}
     */
    public boolean tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2PartyRole() {
        return ((tradeCaptureReportV2Bitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 2 Trade Report Trans Type
     *
     * @return bit 5 of {@link #tradeCaptureReportV2Bitfield2()}
     */
    public boolean tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2TradeReportTransType() {
        return ((tradeCaptureReportV2Bitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 2 Trade Id
     *
     * @return bit 6 of {@link #tradeCaptureReportV2Bitfield2()}
     */
    public boolean tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2TradeId() {
        return ((tradeCaptureReportV2Bitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 2 Venue Type
     *
     * @return bit 7 of {@link #tradeCaptureReportV2Bitfield2()}
     */
    public boolean tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2VenueType() {
        return ((tradeCaptureReportV2Bitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCaptureReportV2Bitfield2() {
        return 33 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCaptureReportV2Bitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCaptureReportV2Bitfield3() {
        return numberOfTradeCaptureReportV2Bitfields() >= 3L;
    }

    /**
     * BitSet TradeCaptureReportV2 byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCaptureReportV2Bitfield3()} says it is not on the wire
     */
    public byte tradeCaptureReportV2Bitfield3() {
        if (!hasTradeCaptureReportV2Bitfield3()) {
            throw new IllegalStateException("Trade Capture Report V 2 Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCaptureReportV2Bitfield3());
    }

    /**
     * Trade Capture Report V 2 Bitfield 3 Trading Session Sub Id
     *
     * @return bit 0 of {@link #tradeCaptureReportV2Bitfield3()}
     */
    public boolean tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3TradingSessionSubId() {
        return (tradeCaptureReportV2Bitfield3() & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 3 Match Type
     *
     * @return bit 1 of {@link #tradeCaptureReportV2Bitfield3()}
     */
    public boolean tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3MatchType() {
        return ((tradeCaptureReportV2Bitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 3 Trd Sub Type
     *
     * @return bit 2 of {@link #tradeCaptureReportV2Bitfield3()}
     */
    public boolean tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3TrdSubType() {
        return ((tradeCaptureReportV2Bitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 3 Secondary Trd Type
     *
     * @return bit 3 of {@link #tradeCaptureReportV2Bitfield3()}
     */
    public boolean tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3SecondaryTrdType() {
        return ((tradeCaptureReportV2Bitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 3 Trade Price Condition
     *
     * @return bit 4 of {@link #tradeCaptureReportV2Bitfield3()}
     */
    public boolean tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3TradePriceCondition() {
        return ((tradeCaptureReportV2Bitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 3 Trade Publish Indicator
     *
     * @return bit 5 of {@link #tradeCaptureReportV2Bitfield3()}
     */
    public boolean tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3TradePublishIndicator() {
        return ((tradeCaptureReportV2Bitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 3 Large Size
     *
     * @return bit 6 of {@link #tradeCaptureReportV2Bitfield3()}
     */
    public boolean tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3LargeSize() {
        return ((tradeCaptureReportV2Bitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 3 Execution Method
     *
     * @return bit 7 of {@link #tradeCaptureReportV2Bitfield3()}
     */
    public boolean tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3ExecutionMethod() {
        return ((tradeCaptureReportV2Bitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCaptureReportV2Bitfield3() {
        return 33 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCaptureReportV2Bitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCaptureReportV2Bitfield4() {
        return numberOfTradeCaptureReportV2Bitfields() >= 4L;
    }

    /**
     * BitSet TradeCaptureReportV2 byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCaptureReportV2Bitfield4()} says it is not on the wire
     */
    public byte tradeCaptureReportV2Bitfield4() {
        if (!hasTradeCaptureReportV2Bitfield4()) {
            throw new IllegalStateException("Trade Capture Report V 2 Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCaptureReportV2Bitfield4());
    }

    /**
     * Trade Capture Report V 2 Bitfield 4 Trade Report Type
     *
     * @return bit 0 of {@link #tradeCaptureReportV2Bitfield4()}
     */
    public boolean tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4TradeReportType() {
        return (tradeCaptureReportV2Bitfield4() & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 4 Trade Handling Instruction
     *
     * @return bit 1 of {@link #tradeCaptureReportV2Bitfield4()}
     */
    public boolean tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4TradeHandlingInstruction() {
        return ((tradeCaptureReportV2Bitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 4 Trade Link Id
     *
     * @return bit 2 of {@link #tradeCaptureReportV2Bitfield4()}
     */
    public boolean tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4TradeLinkId() {
        return ((tradeCaptureReportV2Bitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 4 Trade Report Ref Id
     *
     * @return bit 3 of {@link #tradeCaptureReportV2Bitfield4()}
     */
    public boolean tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4TradeReportRefId() {
        return ((tradeCaptureReportV2Bitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 4 Gross Trade Amt
     *
     * @return bit 4 of {@link #tradeCaptureReportV2Bitfield4()}
     */
    public boolean tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4GrossTradeAmt() {
        return ((tradeCaptureReportV2Bitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 4 Tolerance
     *
     * @return bit 5 of {@link #tradeCaptureReportV2Bitfield4()}
     */
    public boolean tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4Tolerance() {
        return ((tradeCaptureReportV2Bitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 4 Order Category
     *
     * @return bit 6 of {@link #tradeCaptureReportV2Bitfield4()}
     */
    public boolean tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4OrderCategory() {
        return ((tradeCaptureReportV2Bitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 4 Settlement Price
     *
     * @return bit 7 of {@link #tradeCaptureReportV2Bitfield4()}
     */
    public boolean tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4SettlementPrice() {
        return ((tradeCaptureReportV2Bitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCaptureReportV2Bitfield4() {
        return 33 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCaptureReportV2Bitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCaptureReportV2Bitfield5() {
        return numberOfTradeCaptureReportV2Bitfields() >= 5L;
    }

    /**
     * BitSet TradeCaptureReportV2 byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCaptureReportV2Bitfield5()} says it is not on the wire
     */
    public byte tradeCaptureReportV2Bitfield5() {
        if (!hasTradeCaptureReportV2Bitfield5()) {
            throw new IllegalStateException("Trade Capture Report V 2 Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCaptureReportV2Bitfield5());
    }

    /**
     * Trade Capture Report V 2 Bitfield 5 Settlement Date
     *
     * @return bit 0 of {@link #tradeCaptureReportV2Bitfield5()}
     */
    public boolean tradeCaptureReportV2Bitfield5TradeCaptureReportV2Bitfield5SettlementDate() {
        return (tradeCaptureReportV2Bitfield5() & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 5 Price Formation
     *
     * @return bit 1 of {@link #tradeCaptureReportV2Bitfield5()}
     */
    public boolean tradeCaptureReportV2Bitfield5TradeCaptureReportV2Bitfield5PriceFormation() {
        return ((tradeCaptureReportV2Bitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 5 Algorithmic Indicator
     *
     * @return bit 2 of {@link #tradeCaptureReportV2Bitfield5()}
     */
    public boolean tradeCaptureReportV2Bitfield5TradeCaptureReportV2Bitfield5AlgorithmicIndicator() {
        return ((tradeCaptureReportV2Bitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 5 Waiver Type
     *
     * @return bit 3 of {@link #tradeCaptureReportV2Bitfield5()}
     */
    public boolean tradeCaptureReportV2Bitfield5TradeCaptureReportV2Bitfield5WaiverType() {
        return ((tradeCaptureReportV2Bitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 5 Deferral Reason
     *
     * @return bit 4 of {@link #tradeCaptureReportV2Bitfield5()}
     */
    public boolean tradeCaptureReportV2Bitfield5TradeCaptureReportV2Bitfield5DeferralReason() {
        return ((tradeCaptureReportV2Bitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 5 Settlement Currency
     *
     * @return bit 5 of {@link #tradeCaptureReportV2Bitfield5()}
     */
    public boolean tradeCaptureReportV2Bitfield5TradeCaptureReportV2Bitfield5SettlementCurrency() {
        return ((tradeCaptureReportV2Bitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 5 Settlement Location
     *
     * @return bit 6 of {@link #tradeCaptureReportV2Bitfield5()}
     */
    public boolean tradeCaptureReportV2Bitfield5TradeCaptureReportV2Bitfield5SettlementLocation() {
        return ((tradeCaptureReportV2Bitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 5 Third Party
     *
     * @return bit 7 of {@link #tradeCaptureReportV2Bitfield5()}
     */
    public boolean tradeCaptureReportV2Bitfield5TradeCaptureReportV2Bitfield5ThirdParty() {
        return ((tradeCaptureReportV2Bitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCaptureReportV2Bitfield5() {
        return 33 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCaptureReportV2Bitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCaptureReportV2Bitfield6() {
        return numberOfTradeCaptureReportV2Bitfields() >= 6L;
    }

    /**
     * BitSet TradeCaptureReportV2 byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCaptureReportV2Bitfield6()} says it is not on the wire
     */
    public byte tradeCaptureReportV2Bitfield6() {
        if (!hasTradeCaptureReportV2Bitfield6()) {
            throw new IllegalStateException("Trade Capture Report V 2 Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCaptureReportV2Bitfield6());
    }

    /**
     * Trade Capture Report V 2 Bitfield 6 Cust Order Handling Inst
     *
     * @return bit 0 of {@link #tradeCaptureReportV2Bitfield6()}
     */
    public boolean tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6CustOrderHandlingInst() {
        return (tradeCaptureReportV2Bitfield6() & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 6 Open Close
     *
     * @return bit 1 of {@link #tradeCaptureReportV2Bitfield6()}
     */
    public boolean tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6OpenClose() {
        return ((tradeCaptureReportV2Bitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 6 Account Type
     *
     * @return bit 2 of {@link #tradeCaptureReportV2Bitfield6()}
     */
    public boolean tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6AccountType() {
        return ((tradeCaptureReportV2Bitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 6 Reserved 8
     *
     * @return bit 3 of {@link #tradeCaptureReportV2Bitfield6()}
     */
    public boolean tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6Reserved8() {
        return ((tradeCaptureReportV2Bitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 6 Reserved 16
     *
     * @return bit 4 of {@link #tradeCaptureReportV2Bitfield6()}
     */
    public boolean tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6Reserved16() {
        return ((tradeCaptureReportV2Bitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 6 Reserved 32
     *
     * @return bit 5 of {@link #tradeCaptureReportV2Bitfield6()}
     */
    public boolean tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6Reserved32() {
        return ((tradeCaptureReportV2Bitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 6 Reserved 64
     *
     * @return bit 6 of {@link #tradeCaptureReportV2Bitfield6()}
     */
    public boolean tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6Reserved64() {
        return ((tradeCaptureReportV2Bitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Capture Report V 2 Bitfield 6 Reserved 128
     *
     * @return bit 7 of {@link #tradeCaptureReportV2Bitfield6()}
     */
    public boolean tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6Reserved128() {
        return ((tradeCaptureReportV2Bitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCaptureReportV2Bitfield6() {
        return 33 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0);
    }

    /**
     * Corresponds to NoSides (552) in Cboe FIX. Indicates the number of repeating groups to fol- low. Must be 2.
     *
     * @return the value
     */
    public short noSides() {
        return (short) (buffer.getByte(offset + offsetOfNoSides()) & 0xFF);
    }

    private int offsetOfNoSides() {
        return 33 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 1L) && (hasTradeCaptureReportV2Bitfield1() && tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1Symbol());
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
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #idSource()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasIdSource() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 1L) && (hasTradeCaptureReportV2Bitfield1() && tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1IdSource());
    }

    /**
     * Id Source
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public char idSource() {
        if (!hasIdSource()) {
            throw new IllegalStateException("Id Source is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfIdSource()) & 0xFF);
    }

    private int offsetOfIdSource() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #securityId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityId() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 1L) && (hasTradeCaptureReportV2Bitfield1() && tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1SecurityId());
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
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 1L) && (hasTradeCaptureReportV2Bitfield1() && tradeCaptureReportV2Bitfield1TradeCaptureReportV2Bitfield1ExecInst());
    }

    /**
     * Exec Inst
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public char execInst() {
        if (!hasExecInst()) {
            throw new IllegalStateException("Exec Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExecInst()) & 0xFF);
    }

    private int offsetOfExecInst() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 2L) && (hasTradeCaptureReportV2Bitfield2() && tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2Capacity());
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
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 2L) && (hasTradeCaptureReportV2Bitfield2() && tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2Account());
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
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #transactionCategory()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTransactionCategory() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 2L) && (hasTradeCaptureReportV2Bitfield2() && tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2TransactionCategory());
    }

    /**
     * Transaction Category
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCategoryRaw()}
     * @throws IllegalStateException when {@link #hasTransactionCategory()} says it is not on the wire
     */
    public TransactionCategory transactionCategory() {
        return TransactionCategory.get(transactionCategoryRaw());
    }

    /**
     * Transaction Category
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTransactionCategory()} says it is not on the wire
     */
    public char transactionCategoryRaw() {
        if (!hasTransactionCategory()) {
            throw new IllegalStateException("Transaction Category is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfTransactionCategory()) & 0xFF);
    }

    private int offsetOfTransactionCategory() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #tradeTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeTime() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 2L) && (hasTradeCaptureReportV2Bitfield2() && tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2TradeTime());
    }

    /**
     * Trade Time
     *
     * @return nanoseconds since the Unix epoch
     * @throws IllegalStateException when {@link #hasTradeTime()} says it is not on the wire
     */
    public long tradeTime() {
        if (!hasTradeTime()) {
            throw new IllegalStateException("Trade Time is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfTradeTime());
    }

    private int offsetOfTradeTime() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0);
    }

    /**
     * Gets whether {@link #partyRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPartyRole() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 2L) && (hasTradeCaptureReportV2Bitfield2() && tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2PartyRole());
    }

    /**
     * Party Role
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasPartyRole()} says it is not on the wire
     */
    public char partyRole() {
        if (!hasPartyRole()) {
            throw new IllegalStateException("Party Role is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfPartyRole()) & 0xFF);
    }

    private int offsetOfPartyRole() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #tradeReportTransType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeReportTransType() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 2L) && (hasTradeCaptureReportV2Bitfield2() && tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2TradeReportTransType());
    }

    /**
     * Trade Report Trans Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTransTypeRaw()}
     * @throws IllegalStateException when {@link #hasTradeReportTransType()} says it is not on the wire
     */
    public TradeReportTransType tradeReportTransType() {
        return TradeReportTransType.get(tradeReportTransTypeRaw());
    }

    /**
     * Trade Report Trans Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTradeReportTransType()} says it is not on the wire
     */
    public short tradeReportTransTypeRaw() {
        if (!hasTradeReportTransType()) {
            throw new IllegalStateException("Trade Report Trans Type is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfTradeReportTransType()) & 0xFF);
    }

    private int offsetOfTradeReportTransType() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeId() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 2L) && (hasTradeCaptureReportV2Bitfield2() && tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2TradeId());
    }

    /**
     * Trade Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     * @throws IllegalStateException when {@link #hasTradeId()} says it is not on the wire
     */
    public long tradeId() {
        if (!hasTradeId()) {
            throw new IllegalStateException("Trade Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfTradeId());
    }

    private int offsetOfTradeId() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #venueType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasVenueType() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 2L) && (hasTradeCaptureReportV2Bitfield2() && tradeCaptureReportV2Bitfield2TradeCaptureReportV2Bitfield2VenueType());
    }

    /**
     * Venue Type
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasVenueType()} says it is not on the wire
     */
    public char venueType() {
        if (!hasVenueType()) {
            throw new IllegalStateException("Venue Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfVenueType()) & 0xFF);
    }

    private int offsetOfVenueType() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #matchType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMatchType() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 3L) && (hasTradeCaptureReportV2Bitfield3() && tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3MatchType());
    }

    /**
     * Match Type
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMatchType()} says it is not on the wire
     */
    public short matchType() {
        if (!hasMatchType()) {
            throw new IllegalStateException("Match Type is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfMatchType()) & 0xFF);
    }

    private int offsetOfMatchType() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #trdSubType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTrdSubType() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 3L) && (hasTradeCaptureReportV2Bitfield3() && tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3TrdSubType());
    }

    /**
     * Trd Sub Type
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasTrdSubType()} says it is not on the wire
     */
    public short trdSubType() {
        if (!hasTrdSubType()) {
            throw new IllegalStateException("Trd Sub Type is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfTrdSubType()) & 0xFF);
    }

    private int offsetOfTrdSubType() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #secondaryTrdType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryTrdType() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 3L) && (hasTradeCaptureReportV2Bitfield3() && tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3SecondaryTrdType());
    }

    /**
     * Secondary Trd Type
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasSecondaryTrdType()} says it is not on the wire
     */
    public short secondaryTrdType() {
        if (!hasSecondaryTrdType()) {
            throw new IllegalStateException("Secondary Trd Type is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfSecondaryTrdType()) & 0xFF);
    }

    private int offsetOfSecondaryTrdType() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradePriceCondition()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradePriceCondition() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 3L) && (hasTradeCaptureReportV2Bitfield3() && tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3TradePriceCondition());
    }

    /**
     * Trade Price Condition
     *
     * @return the value, or null when the protocol declares none for {@link #tradePriceConditionRaw()}
     * @throws IllegalStateException when {@link #hasTradePriceCondition()} says it is not on the wire
     */
    public TradePriceCondition tradePriceCondition() {
        return TradePriceCondition.get(tradePriceConditionRaw());
    }

    /**
     * Trade Price Condition
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTradePriceCondition()} says it is not on the wire
     */
    public short tradePriceConditionRaw() {
        if (!hasTradePriceCondition()) {
            throw new IllegalStateException("Trade Price Condition is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfTradePriceCondition()) & 0xFF);
    }

    private int offsetOfTradePriceCondition() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradePublishIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradePublishIndicator() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 3L) && (hasTradeCaptureReportV2Bitfield3() && tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3TradePublishIndicator());
    }

    /**
     * Trade Publish Indicator
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasTradePublishIndicator()} says it is not on the wire
     */
    public short tradePublishIndicator() {
        if (!hasTradePublishIndicator()) {
            throw new IllegalStateException("Trade Publish Indicator is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfTradePublishIndicator()) & 0xFF);
    }

    private int offsetOfTradePublishIndicator() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0);
    }

    /**
     * Gets whether {@link #largeSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLargeSize() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 3L) && (hasTradeCaptureReportV2Bitfield3() && tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3LargeSize());
    }

    /**
     * Large Size
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     * @throws IllegalStateException when {@link #hasLargeSize()} says it is not on the wire
     */
    public long largeSize() {
        if (!hasLargeSize()) {
            throw new IllegalStateException("Large Size is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLargeSize());
    }

    private int offsetOfLargeSize() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #executionMethod()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutionMethod() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 3L) && (hasTradeCaptureReportV2Bitfield3() && tradeCaptureReportV2Bitfield3TradeCaptureReportV2Bitfield3ExecutionMethod());
    }

    /**
     * Execution Method
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasExecutionMethod()} says it is not on the wire
     */
    public char executionMethod() {
        if (!hasExecutionMethod()) {
            throw new IllegalStateException("Execution Method is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExecutionMethod()) & 0xFF);
    }

    private int offsetOfExecutionMethod() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0);
    }

    /**
     * Gets whether {@link #tradeReportType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeReportType() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 4L) && (hasTradeCaptureReportV2Bitfield4() && tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4TradeReportType());
    }

    /**
     * Trade Report Type
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasTradeReportType()} says it is not on the wire
     */
    public short tradeReportType() {
        if (!hasTradeReportType()) {
            throw new IllegalStateException("Trade Report Type is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfTradeReportType()) & 0xFF);
    }

    private int offsetOfTradeReportType() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeHandlingInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeHandlingInstruction() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 4L) && (hasTradeCaptureReportV2Bitfield4() && tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4TradeHandlingInstruction());
    }

    /**
     * Trade Handling Instruction
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasTradeHandlingInstruction()} says it is not on the wire
     */
    public short tradeHandlingInstruction() {
        if (!hasTradeHandlingInstruction()) {
            throw new IllegalStateException("Trade Handling Instruction is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfTradeHandlingInstruction()) & 0xFF);
    }

    private int offsetOfTradeHandlingInstruction() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0) + (hasTradeReportType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeLinkId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeLinkId() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 4L) && (hasTradeCaptureReportV2Bitfield4() && tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4TradeLinkId());
    }

    /**
     * Trade Link Id
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasTradeLinkId()} says it is not on the wire
     */
    public char tradeLinkId() {
        if (!hasTradeLinkId()) {
            throw new IllegalStateException("Trade Link Id is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfTradeLinkId()) & 0xFF);
    }

    private int offsetOfTradeLinkId() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0) + (hasTradeReportType() ? 1 : 0) + (hasTradeHandlingInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #grossTradeAmt()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasGrossTradeAmt() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 4L) && (hasTradeCaptureReportV2Bitfield4() && tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4GrossTradeAmt());
    }

    /**
     * Gross Trade Amt
     *
     * @return the raw integer, the value times ten to the power of GROSS_TRADE_AMT_DECIMALS
     * @throws IllegalStateException when {@link #hasGrossTradeAmt()} says it is not on the wire
     */
    public long grossTradeAmt() {
        if (!hasGrossTradeAmt()) {
            throw new IllegalStateException("Gross Trade Amt is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfGrossTradeAmt());
    }

    private int offsetOfGrossTradeAmt() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0) + (hasTradeReportType() ? 1 : 0) + (hasTradeHandlingInstruction() ? 1 : 0) + (hasTradeLinkId() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tolerance()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTolerance() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 4L) && (hasTradeCaptureReportV2Bitfield4() && tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4Tolerance());
    }

    /**
     * Tolerance
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasTolerance()} says it is not on the wire
     */
    public int tolerance() {
        if (!hasTolerance()) {
            throw new IllegalStateException("Tolerance is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfTolerance()) & 0xFFFF;
    }

    private int offsetOfTolerance() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0) + (hasTradeReportType() ? 1 : 0) + (hasTradeHandlingInstruction() ? 1 : 0) + (hasTradeLinkId() ? 1 : 0) + (hasGrossTradeAmt() ? 8 : 0);
    }

    /**
     * Gets whether {@link #orderCategory()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCategory() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 4L) && (hasTradeCaptureReportV2Bitfield4() && tradeCaptureReportV2Bitfield4TradeCaptureReportV2Bitfield4OrderCategory());
    }

    /**
     * Order Category
     *
     * @return the value, or null when the protocol declares none for {@link #orderCategoryRaw()}
     * @throws IllegalStateException when {@link #hasOrderCategory()} says it is not on the wire
     */
    public OrderCategory orderCategory() {
        return OrderCategory.get(orderCategoryRaw());
    }

    /**
     * Order Category
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrderCategory()} says it is not on the wire
     */
    public short orderCategoryRaw() {
        if (!hasOrderCategory()) {
            throw new IllegalStateException("Order Category is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfOrderCategory()) & 0xFF);
    }

    private int offsetOfOrderCategory() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0) + (hasTradeReportType() ? 1 : 0) + (hasTradeHandlingInstruction() ? 1 : 0) + (hasTradeLinkId() ? 1 : 0) + (hasGrossTradeAmt() ? 8 : 0) + (hasTolerance() ? 2 : 0);
    }

    /**
     * Gets whether {@link #priceFormation()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceFormation() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 5L) && (hasTradeCaptureReportV2Bitfield5() && tradeCaptureReportV2Bitfield5TradeCaptureReportV2Bitfield5PriceFormation());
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
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0) + (hasTradeReportType() ? 1 : 0) + (hasTradeHandlingInstruction() ? 1 : 0) + (hasTradeLinkId() ? 1 : 0) + (hasGrossTradeAmt() ? 8 : 0) + (hasTolerance() ? 2 : 0) + (hasOrderCategory() ? 1 : 0);
    }

    /**
     * Gets whether {@link #algorithmicIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAlgorithmicIndicator() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 5L) && (hasTradeCaptureReportV2Bitfield5() && tradeCaptureReportV2Bitfield5TradeCaptureReportV2Bitfield5AlgorithmicIndicator());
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
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0) + (hasTradeReportType() ? 1 : 0) + (hasTradeHandlingInstruction() ? 1 : 0) + (hasTradeLinkId() ? 1 : 0) + (hasGrossTradeAmt() ? 8 : 0) + (hasTolerance() ? 2 : 0) + (hasOrderCategory() ? 1 : 0) + (hasPriceFormation() ? 1 : 0);
    }

    /**
     * Gets whether {@link #custOrderHandlingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustOrderHandlingInst() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 6L) && (hasTradeCaptureReportV2Bitfield6() && tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6CustOrderHandlingInst());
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
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0) + (hasTradeReportType() ? 1 : 0) + (hasTradeHandlingInstruction() ? 1 : 0) + (hasTradeLinkId() ? 1 : 0) + (hasGrossTradeAmt() ? 8 : 0) + (hasTolerance() ? 2 : 0) + (hasOrderCategory() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 6L) && (hasTradeCaptureReportV2Bitfield6() && tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6OpenClose());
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
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0) + (hasTradeReportType() ? 1 : 0) + (hasTradeHandlingInstruction() ? 1 : 0) + (hasTradeLinkId() ? 1 : 0) + (hasGrossTradeAmt() ? 8 : 0) + (hasTolerance() ? 2 : 0) + (hasOrderCategory() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasCustOrderHandlingInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #accountType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccountType() {
        return (numberOfTradeCaptureReportV2Bitfields() >= 6L) && (hasTradeCaptureReportV2Bitfield6() && tradeCaptureReportV2Bitfield6TradeCaptureReportV2Bitfield6AccountType());
    }

    /**
     * Account Type
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     * @throws IllegalStateException when {@link #hasAccountType()} says it is not on the wire
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAccountType()} says it is not on the wire
     */
    public char accountTypeRaw() {
        if (!hasAccountType()) {
            throw new IllegalStateException("Account Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAccountType()) & 0xFF);
    }

    private int offsetOfAccountType() {
        return 34 + (hasTradeCaptureReportV2Bitfield1() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield2() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield3() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield4() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield5() ? 1 : 0) + (hasTradeCaptureReportV2Bitfield6() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasExecInst() ? 1 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasTransactionCategory() ? 1 : 0) + (hasTradeTime() ? 8 : 0) + (hasPartyRole() ? 1 : 0) + (hasTradeReportTransType() ? 1 : 0) + (hasTradeId() ? 8 : 0) + (hasVenueType() ? 1 : 0) + (hasMatchType() ? 1 : 0) + (hasTrdSubType() ? 1 : 0) + (hasSecondaryTrdType() ? 1 : 0) + (hasTradePriceCondition() ? 1 : 0) + (hasTradePublishIndicator() ? 1 : 0) + (hasLargeSize() ? 8 : 0) + (hasExecutionMethod() ? 1 : 0) + (hasTradeReportType() ? 1 : 0) + (hasTradeHandlingInstruction() ? 1 : 0) + (hasTradeLinkId() ? 1 : 0) + (hasGrossTradeAmt() ? 8 : 0) + (hasTolerance() ? 2 : 0) + (hasOrderCategory() ? 1 : 0) + (hasPriceFormation() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasCustOrderHandlingInst() ? 1 : 0) + (hasOpenClose() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradeReportId=").append(tradeReportId());
        builder.append(", lastShares=").append(lastShares());
        builder.append(", tradeCaptureLastPx=").append(tradeCaptureLastPx());
        builder.append(", numberOfTradeCaptureReportV2Bitfields=").append(numberOfTradeCaptureReportV2Bitfields());
        if (hasTradeCaptureReportV2Bitfield1()) {
            builder.append(", tradeCaptureReportV2Bitfield1=").append(tradeCaptureReportV2Bitfield1());
        }
        if (hasTradeCaptureReportV2Bitfield2()) {
            builder.append(", tradeCaptureReportV2Bitfield2=").append(tradeCaptureReportV2Bitfield2());
        }
        if (hasTradeCaptureReportV2Bitfield3()) {
            builder.append(", tradeCaptureReportV2Bitfield3=").append(tradeCaptureReportV2Bitfield3());
        }
        if (hasTradeCaptureReportV2Bitfield4()) {
            builder.append(", tradeCaptureReportV2Bitfield4=").append(tradeCaptureReportV2Bitfield4());
        }
        if (hasTradeCaptureReportV2Bitfield5()) {
            builder.append(", tradeCaptureReportV2Bitfield5=").append(tradeCaptureReportV2Bitfield5());
        }
        if (hasTradeCaptureReportV2Bitfield6()) {
            builder.append(", tradeCaptureReportV2Bitfield6=").append(tradeCaptureReportV2Bitfield6());
        }
        builder.append(", noSides=").append(noSides());
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
        }
        if (hasIdSource()) {
            builder.append(", idSource=").append(idSource());
        }
        if (hasSecurityId()) {
            builder.append(", securityId=").append(securityId());
        }
        if (hasExecInst()) {
            builder.append(", execInst=").append(execInst());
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
        if (hasTransactionCategory()) {
            TransactionCategory transactionCategory = transactionCategory();
            if (transactionCategory == null) {
                builder.append(", transactionCategory=").append(transactionCategoryRaw());
            }
            else {
                builder.append(", transactionCategory=").append(transactionCategory.name());
            }
        }
        if (hasTradeTime()) {
            builder.append(", tradeTime=").append(tradeTime());
        }
        if (hasPartyRole()) {
            builder.append(", partyRole=").append(partyRole());
        }
        if (hasTradeReportTransType()) {
            TradeReportTransType tradeReportTransType = tradeReportTransType();
            if (tradeReportTransType == null) {
                builder.append(", tradeReportTransType=").append(tradeReportTransTypeRaw());
            }
            else {
                builder.append(", tradeReportTransType=").append(tradeReportTransType.name());
            }
        }
        if (hasTradeId()) {
            builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        }
        if (hasVenueType()) {
            builder.append(", venueType=").append(venueType());
        }
        if (hasMatchType()) {
            builder.append(", matchType=").append(matchType());
        }
        if (hasTrdSubType()) {
            builder.append(", trdSubType=").append(trdSubType());
        }
        if (hasSecondaryTrdType()) {
            builder.append(", secondaryTrdType=").append(secondaryTrdType());
        }
        if (hasTradePriceCondition()) {
            TradePriceCondition tradePriceCondition = tradePriceCondition();
            if (tradePriceCondition == null) {
                builder.append(", tradePriceCondition=").append(tradePriceConditionRaw());
            }
            else {
                builder.append(", tradePriceCondition=").append(tradePriceCondition.name());
            }
        }
        if (hasTradePublishIndicator()) {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicator());
        }
        if (hasLargeSize()) {
            builder.append(", largeSize=").append(Long.toUnsignedString(largeSize()));
        }
        if (hasExecutionMethod()) {
            builder.append(", executionMethod=").append(executionMethod());
        }
        if (hasTradeReportType()) {
            builder.append(", tradeReportType=").append(tradeReportType());
        }
        if (hasTradeHandlingInstruction()) {
            builder.append(", tradeHandlingInstruction=").append(tradeHandlingInstruction());
        }
        if (hasTradeLinkId()) {
            builder.append(", tradeLinkId=").append(tradeLinkId());
        }
        if (hasGrossTradeAmt()) {
            builder.append(", grossTradeAmt=").append(grossTradeAmt());
        }
        if (hasTolerance()) {
            builder.append(", tolerance=").append(tolerance());
        }
        if (hasOrderCategory()) {
            OrderCategory orderCategory = orderCategory();
            if (orderCategory == null) {
                builder.append(", orderCategory=").append(orderCategoryRaw());
            }
            else {
                builder.append(", orderCategory=").append(orderCategory.name());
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
        if (hasAlgorithmicIndicator()) {
            AlgorithmicIndicator algorithmicIndicator = algorithmicIndicator();
            if (algorithmicIndicator == null) {
                builder.append(", algorithmicIndicator=").append(algorithmicIndicatorRaw());
            }
            else {
                builder.append(", algorithmicIndicator=").append(algorithmicIndicator.name());
            }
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
        if (hasOpenClose()) {
            OpenClose openClose = openClose();
            if (openClose == null) {
                builder.append(", openClose=").append(openCloseRaw());
            }
            else {
                builder.append(", openClose=").append(openClose.name());
            }
        }
        if (hasAccountType()) {
            AccountType accountType = accountType();
            if (accountType == null) {
                builder.append(", accountType=").append(accountTypeRaw());
            }
            else {
                builder.append(", accountType=").append(accountType.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
