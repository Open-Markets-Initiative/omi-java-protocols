package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.Capacity;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.CtiCode;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.ManualOrderIndicator;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.MultilegReportingType;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.OpenClose;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.OrdType;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.PendingStatus;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.Side;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.TimeInForce;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.TextView;

/**
 * Represents the OrderExecutionMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * An Order Execution is sent for each fill on an order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execution Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 60;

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
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 36;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 40;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 48;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 52;

    /**
     * Where {@link #subLiquidityIndicator()} starts, from the message's start.
     */
    public static final int SUB_LIQUIDITY_INDICATOR_OFFSET = 53;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 54;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 59;

    /**
     * Where {@link #returnBitfield1()} starts, from the message's start.
     */
    public static final int RETURN_BITFIELD_1_OFFSET = 60;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #avgPx()}: its raw integer is the value times ten to this power.
     */
    public static final int AVG_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #dayAvgPx()}: its raw integer is the value times ten to this power.
     */
    public static final int DAY_AVG_PX_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView contraBrokerView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView oeoidView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionMessage() {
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
        if (hasReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield17()) {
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
        if (hasExpireTime()) {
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
        if (hasClearingSize()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCumQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDayOrderQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDayCumQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAvgPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDayAvgPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPendingStatus()) {
            length += 1;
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
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the CFE matching engine.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Execution ID. Unique across all matching units on a given day. Note: ExecIDs will be represented on ODROP and FIXDROP ports as nine character, base 36 ASCII. Leading zeros should be added if the converted base 36 value is shorter than nine characters.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Last Shares
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Leaves Qty
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #subLiquidityIndicatorRaw()}
     */
    public SubLiquidityIndicator subLiquidityIndicator() {
        return SubLiquidityIndicator.get(subLiquidityIndicatorRaw());
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value as it was sent
     */
    public char subLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + SUB_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Corresponds to ContraBroker (375) in Cboe FIX.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraBroker() {
        return contraBrokerView.wrap(buffer, offset + CONTRA_BROKER_OFFSET);
    }

    /**
     * Corresponds to ContraBroker (375) in Cboe FIX.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraBrokerRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_BROKER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended to the message.
     *
     * @return the value
     */
    public short numberOfReturnBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #returnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderAcknowledgment byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield1()} says it is not on the wire
     */
    public byte returnBitfield1() {
        if (!hasReturnBitfield1()) {
            throw new IllegalStateException("Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1Side() {
        return (returnBitfield1() & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1Reserved2() {
        return ((returnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1Price() {
        return ((returnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1Reserved8() {
        return ((returnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1OrdType() {
        return ((returnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1TimeInForce() {
        return ((returnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1MinQty() {
        return ((returnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1Reserved128() {
        return ((returnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #returnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderAcknowledgment byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield2()} says it is not on the wire
     */
    public byte returnBitfield2() {
        if (!hasReturnBitfield2()) {
            throw new IllegalStateException("Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield2());
    }

    /**
     * Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Symbol() {
        return (returnBitfield2() & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved2() {
        return ((returnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved4() {
        return ((returnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved8() {
        return ((returnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved16() {
        return ((returnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved32() {
        return ((returnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Capacity() {
        return ((returnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved128() {
        return ((returnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield2() {
        return 60 + (hasReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderAcknowledgment byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield3()} says it is not on the wire
     */
    public byte returnBitfield3() {
        if (!hasReturnBitfield3()) {
            throw new IllegalStateException("Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield3());
    }

    /**
     * Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3Account() {
        return (returnBitfield3() & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3ClearingFirm() {
        return ((returnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3ClearingAccount() {
        return ((returnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3Reserved8() {
        return ((returnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3Reserved16() {
        return ((returnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3Reserved32() {
        return ((returnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3OrderQty() {
        return ((returnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3PreventMatch() {
        return ((returnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield3() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderAcknowledgment byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield4()} says it is not on the wire
     */
    public byte returnBitfield4() {
        if (!hasReturnBitfield4()) {
            throw new IllegalStateException("Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield4());
    }

    /**
     * Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4MaturityDate() {
        return (returnBitfield4() & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4Reserved2() {
        return ((returnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4Reserved4() {
        return ((returnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4OpenClose() {
        return ((returnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4Reserved16() {
        return ((returnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4CorrectedSize() {
        return ((returnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4Reserved64() {
        return ((returnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4Reserved128() {
        return ((returnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield4() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderAcknowledgment byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield5()} says it is not on the wire
     */
    public byte returnBitfield5() {
        if (!hasReturnBitfield5()) {
            throw new IllegalStateException("Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield5());
    }

    /**
     * Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5OrigClOrdId() {
        return (returnBitfield5() & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5LeavesQty() {
        return ((returnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5LastShares() {
        return ((returnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5LastPx() {
        return ((returnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5Reserved16() {
        return ((returnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5Reserved32() {
        return ((returnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5BaseLiquidityIndicator() {
        return ((returnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5ExpireTime() {
        return ((returnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield5() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderAcknowledgment byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield6()} says it is not on the wire
     */
    public byte returnBitfield6() {
        if (!hasReturnBitfield6()) {
            throw new IllegalStateException("Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield6());
    }

    /**
     * Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6SecondaryOrderId() {
        return (returnBitfield6() & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved2() {
        return ((returnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved4() {
        return ((returnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved8() {
        return ((returnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved16() {
        return ((returnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved32() {
        return ((returnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved64() {
        return ((returnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved128() {
        return ((returnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield6() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderAcknowledgment byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield7()} says it is not on the wire
     */
    public byte returnBitfield7() {
        if (!hasReturnBitfield7()) {
            throw new IllegalStateException("Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield7());
    }

    /**
     * Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7SubLiquidityIndicator() {
        return (returnBitfield7() & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved2() {
        return ((returnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved4() {
        return ((returnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved8() {
        return ((returnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved16() {
        return ((returnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved32() {
        return ((returnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved64() {
        return ((returnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved128() {
        return ((returnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield7() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderAcknowledgment byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield8()} says it is not on the wire
     */
    public byte returnBitfield8() {
        if (!hasReturnBitfield8()) {
            throw new IllegalStateException("Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield8());
    }

    /**
     * Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8FeeCode() {
        return (returnBitfield8() & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8Reserved2() {
        return ((returnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8StopPx() {
        return ((returnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8Reserved8() {
        return ((returnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8Reserved16() {
        return ((returnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8Reserved32() {
        return ((returnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8Reserved64() {
        return ((returnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8Reserved128() {
        return ((returnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield8() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderAcknowledgment byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield9()} says it is not on the wire
     */
    public byte returnBitfield9() {
        if (!hasReturnBitfield9()) {
            throw new IllegalStateException("Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield9());
    }

    /**
     * Return Bitfield 9 Reserved 1
     *
     * @return bit 0 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9Reserved1() {
        return (returnBitfield9() & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9Reserved2() {
        return ((returnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9Reserved4() {
        return ((returnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9Reserved8() {
        return ((returnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9Reserved16() {
        return ((returnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9CmtaNumber() {
        return ((returnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9Reserved64() {
        return ((returnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9Reserved128() {
        return ((returnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield9() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderAcknowledgment byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield10()} says it is not on the wire
     */
    public byte returnBitfield10() {
        if (!hasReturnBitfield10()) {
            throw new IllegalStateException("Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield10());
    }

    /**
     * Return Bitfield 10 Reserved 1
     *
     * @return bit 0 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved1() {
        return (returnBitfield10() & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved2() {
        return ((returnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved4() {
        return ((returnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved8() {
        return ((returnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved16() {
        return ((returnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved32() {
        return ((returnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved64() {
        return ((returnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved128() {
        return ((returnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield10() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderAcknowledgment byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield11()} says it is not on the wire
     */
    public byte returnBitfield11() {
        if (!hasReturnBitfield11()) {
            throw new IllegalStateException("Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield11());
    }

    /**
     * Return Bitfield 11 Reserved 1
     *
     * @return bit 0 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved1() {
        return (returnBitfield11() & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved2() {
        return ((returnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved4() {
        return ((returnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved8() {
        return ((returnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved16() {
        return ((returnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved32() {
        return ((returnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved64() {
        return ((returnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved128() {
        return ((returnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield11() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderAcknowledgment byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield12()} says it is not on the wire
     */
    public byte returnBitfield12() {
        if (!hasReturnBitfield12()) {
            throw new IllegalStateException("Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield12());
    }

    /**
     * Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12CtiCode() {
        return (returnBitfield12() & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12ManualOrderIndicator() {
        return ((returnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Oeoid
     *
     * @return bit 2 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12Oeoid() {
        return ((returnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12TradeDate() {
        return ((returnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12ClearingPrice() {
        return ((returnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12ClearingSize() {
        return ((returnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12ClearingSymbol() {
        return ((returnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Reserved
     *
     * @return bit 7 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12Reserved() {
        return ((returnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield12() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderAcknowledgment byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield13()} says it is not on the wire
     */
    public byte returnBitfield13() {
        if (!hasReturnBitfield13()) {
            throw new IllegalStateException("Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield13());
    }

    /**
     * Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13CumQty() {
        return (returnBitfield13() & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DayOrderQty() {
        return ((returnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DayCumQty() {
        return ((returnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13AvgPx() {
        return ((returnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DayAvgPx() {
        return ((returnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13PendingStatus() {
        return ((returnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Reserved
     *
     * @return bit 6 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13Reserved() {
        return ((returnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13MultilegReportingType() {
        return ((returnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield13() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderAcknowledgment byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield14()} says it is not on the wire
     */
    public byte returnBitfield14() {
        if (!hasReturnBitfield14()) {
            throw new IllegalStateException("Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield14());
    }

    /**
     * Return Bitfield 14 Reserved 1
     *
     * @return bit 0 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved1() {
        return (returnBitfield14() & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved2() {
        return ((returnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved4() {
        return ((returnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved8() {
        return ((returnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14SecondaryExecId() {
        return ((returnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved32() {
        return ((returnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved64() {
        return ((returnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved128() {
        return ((returnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield14() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderAcknowledgment byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield15()} says it is not on the wire
     */
    public byte returnBitfield15() {
        if (!hasReturnBitfield15()) {
            throw new IllegalStateException("Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield15());
    }

    /**
     * Return Bitfield 15 Reserved 1
     *
     * @return bit 0 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved1() {
        return (returnBitfield15() & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved2() {
        return ((returnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved4() {
        return ((returnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15MassCancelId() {
        return ((returnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved16() {
        return ((returnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved32() {
        return ((returnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved64() {
        return ((returnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved128() {
        return ((returnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield15() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderAcknowledgment byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield16()} says it is not on the wire
     */
    public byte returnBitfield16() {
        if (!hasReturnBitfield16()) {
            throw new IllegalStateException("Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield16());
    }

    /**
     * Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16FrequentTraderId() {
        return (returnBitfield16() & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Reserved2() {
        return ((returnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Reserved4() {
        return ((returnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Reserved8() {
        return ((returnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Reserved16() {
        return ((returnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Reserved32() {
        return ((returnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Reserved64() {
        return ((returnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Reserved128() {
        return ((returnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield16() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderAcknowledgment byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield17()} says it is not on the wire
     */
    public byte returnBitfield17() {
        if (!hasReturnBitfield17()) {
            throw new IllegalStateException("Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield17());
    }

    /**
     * Return Bitfield 17 Reserved 1
     *
     * @return bit 0 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved1() {
        return (returnBitfield17() & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved2() {
        return ((returnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved4() {
        return ((returnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved8() {
        return ((returnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved16() {
        return ((returnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved32() {
        return ((returnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved64() {
        return ((returnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved128() {
        return ((returnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield17() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasReturnBitfield1() && returnBitfield1ReturnBitfield1Side());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX.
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfReturnBitfields() >= 1L) && (hasReturnBitfield1() && returnBitfield1ReturnBitfield1Price());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasReturnBitfield1() && returnBitfield1ReturnBitfield1OrdType());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasReturnBitfield1() && returnBitfield1ReturnBitfield1TimeInForce());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasReturnBitfield1() && returnBitfield1ReturnBitfield1MinQty());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasReturnBitfield2() && returnBitfield2ReturnBitfield2Symbol());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasReturnBitfield2() && returnBitfield2ReturnBitfield2Capacity());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasReturnBitfield3() && returnBitfield3ReturnBitfield3Account());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasReturnBitfield3() && returnBitfield3ReturnBitfield3ClearingFirm());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasReturnBitfield3() && returnBitfield3ReturnBitfield3ClearingAccount());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQty() {
        return (numberOfReturnBitfields() >= 3L) && (hasReturnBitfield3() && returnBitfield3ReturnBitfield3OrderQty());
    }

    /**
     * Order quantity. System limit is 999,999 shares.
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasReturnBitfield3() && returnBitfield3ReturnBitfield3PreventMatch());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfReturnBitfields() >= 4L) && (hasReturnBitfield4() && returnBitfield4ReturnBitfield4MaturityDate());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasReturnBitfield4() && returnBitfield4ReturnBitfield4OpenClose());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfReturnBitfields() >= 5L) && (hasReturnBitfield5() && returnBitfield5ReturnBitfield5ExpireTime());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #feeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFeeCode() {
        return (numberOfReturnBitfields() >= 8L) && (hasReturnBitfield8() && returnBitfield8ReturnBitfield8FeeCode());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasReturnBitfield8() && returnBitfield8ReturnBitfield8StopPx());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfReturnBitfields() >= 9L) && (hasReturnBitfield9() && returnBitfield9ReturnBitfield9CmtaNumber());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ctiCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCtiCode() {
        return (numberOfReturnBitfields() >= 12L) && (hasReturnBitfield12() && returnBitfield12ReturnBitfield12CtiCode());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #manualOrderIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasManualOrderIndicator() {
        return (numberOfReturnBitfields() >= 12L) && (hasReturnBitfield12() && returnBitfield12ReturnBitfield12ManualOrderIndicator());
    }

    /**
     * Manual Order Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasManualOrderIndicator()} says it is not on the wire
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Manual Order Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasManualOrderIndicator()} says it is not on the wire
     */
    public char manualOrderIndicatorRaw() {
        if (!hasManualOrderIndicator()) {
            throw new IllegalStateException("Manual Order Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfManualOrderIndicator()) & 0xFF);
    }

    private int offsetOfManualOrderIndicator() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0);
    }

    /**
     * Gets whether {@link #oeoid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOeoid() {
        return (numberOfReturnBitfields() >= 12L) && (hasReturnBitfield12() && returnBitfield12ReturnBitfield12Oeoid());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeDate() {
        return (numberOfReturnBitfields() >= 12L) && (hasReturnBitfield12() && returnBitfield12ReturnBitfield12TradeDate());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0);
    }

    /**
     * Gets whether {@link #clearingSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingSize() {
        return (numberOfReturnBitfields() >= 12L) && (hasReturnBitfield12() && returnBitfield12ReturnBitfield12ClearingSize());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #cumQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCumQty() {
        return (numberOfReturnBitfields() >= 13L) && (hasReturnBitfield13() && returnBitfield13ReturnBitfield13CumQty());
    }

    /**
     * Cum Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCumQty()} says it is not on the wire
     */
    public long cumQty() {
        if (!hasCumQty()) {
            throw new IllegalStateException("Cum Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCumQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfCumQty() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #dayOrderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDayOrderQty() {
        return (numberOfReturnBitfields() >= 13L) && (hasReturnBitfield13() && returnBitfield13ReturnBitfield13DayOrderQty());
    }

    /**
     * Day Order Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasDayOrderQty()} says it is not on the wire
     */
    public long dayOrderQty() {
        if (!hasDayOrderQty()) {
            throw new IllegalStateException("Day Order Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfDayOrderQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfDayOrderQty() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingSize() ? 4 : 0) + (hasCumQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #dayCumQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDayCumQty() {
        return (numberOfReturnBitfields() >= 13L) && (hasReturnBitfield13() && returnBitfield13ReturnBitfield13DayCumQty());
    }

    /**
     * Day Cum Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasDayCumQty()} says it is not on the wire
     */
    public long dayCumQty() {
        if (!hasDayCumQty()) {
            throw new IllegalStateException("Day Cum Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfDayCumQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfDayCumQty() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingSize() ? 4 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #avgPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAvgPx() {
        return (numberOfReturnBitfields() >= 13L) && (hasReturnBitfield13() && returnBitfield13ReturnBitfield13AvgPx());
    }

    /**
     * Avg Px
     *
     * @return the raw integer, the value times ten to the power of AVG_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasAvgPx()} says it is not on the wire
     */
    public long avgPx() {
        if (!hasAvgPx()) {
            throw new IllegalStateException("Avg Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfAvgPx());
    }

    private int offsetOfAvgPx() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingSize() ? 4 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #dayAvgPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDayAvgPx() {
        return (numberOfReturnBitfields() >= 13L) && (hasReturnBitfield13() && returnBitfield13ReturnBitfield13DayAvgPx());
    }

    /**
     * Day Avg Px
     *
     * @return the raw integer, the value times ten to the power of DAY_AVG_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasDayAvgPx()} says it is not on the wire
     */
    public long dayAvgPx() {
        if (!hasDayAvgPx()) {
            throw new IllegalStateException("Day Avg Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfDayAvgPx());
    }

    private int offsetOfDayAvgPx() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingSize() ? 4 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #pendingStatus()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPendingStatus() {
        return (numberOfReturnBitfields() >= 13L) && (hasReturnBitfield13() && returnBitfield13ReturnBitfield13PendingStatus());
    }

    /**
     * Pending Status
     *
     * @return the value, or null when the protocol declares none for {@link #pendingStatusRaw()}
     * @throws IllegalStateException when {@link #hasPendingStatus()} says it is not on the wire
     */
    public PendingStatus pendingStatus() {
        return PendingStatus.get(pendingStatusRaw());
    }

    /**
     * Pending Status
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasPendingStatus()} says it is not on the wire
     */
    public char pendingStatusRaw() {
        if (!hasPendingStatus()) {
            throw new IllegalStateException("Pending Status is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfPendingStatus()) & 0xFF);
    }

    private int offsetOfPendingStatus() {
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingSize() ? 4 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #multilegReportingType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMultilegReportingType() {
        return (numberOfReturnBitfields() >= 13L) && (hasReturnBitfield13() && returnBitfield13ReturnBitfield13MultilegReportingType());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingSize() ? 4 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasPendingStatus() ? 1 : 0);
    }

    /**
     * Gets whether {@link #secondaryExecId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryExecId() {
        return (numberOfReturnBitfields() >= 14L) && (hasReturnBitfield14() && returnBitfield14ReturnBitfield14SecondaryExecId());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingSize() ? 4 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasPendingStatus() ? 1 : 0) + (hasMultilegReportingType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfReturnBitfields() >= 16L) && (hasReturnBitfield16() && returnBitfield16ReturnBitfield16FrequentTraderId());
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
        return 60 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasFeeCode() ? 2 : 0) + (hasStopPx() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0) + (hasTradeDate() ? 4 : 0) + (hasClearingSize() ? 4 : 0) + (hasCumQty() ? 4 : 0) + (hasDayOrderQty() ? 4 : 0) + (hasDayCumQty() ? 4 : 0) + (hasAvgPx() ? 8 : 0) + (hasDayAvgPx() ? 8 : 0) + (hasPendingStatus() ? 1 : 0) + (hasMultilegReportingType() ? 1 : 0) + (hasSecondaryExecId() ? 8 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", lastShares=").append(lastShares());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", leavesQty=").append(leavesQty());
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        SubLiquidityIndicator subLiquidityIndicator = subLiquidityIndicator();
        if (subLiquidityIndicator == null) {
            builder.append(", subLiquidityIndicator=").append(subLiquidityIndicatorRaw());
        }
        else {
            builder.append(", subLiquidityIndicator=").append(subLiquidityIndicator.name());
        }
        builder.append(", contraBroker=").append(contraBroker());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasReturnBitfield1()) {
            builder.append(", returnBitfield1=").append(returnBitfield1());
        }
        if (hasReturnBitfield2()) {
            builder.append(", returnBitfield2=").append(returnBitfield2());
        }
        if (hasReturnBitfield3()) {
            builder.append(", returnBitfield3=").append(returnBitfield3());
        }
        if (hasReturnBitfield4()) {
            builder.append(", returnBitfield4=").append(returnBitfield4());
        }
        if (hasReturnBitfield5()) {
            builder.append(", returnBitfield5=").append(returnBitfield5());
        }
        if (hasReturnBitfield6()) {
            builder.append(", returnBitfield6=").append(returnBitfield6());
        }
        if (hasReturnBitfield7()) {
            builder.append(", returnBitfield7=").append(returnBitfield7());
        }
        if (hasReturnBitfield8()) {
            builder.append(", returnBitfield8=").append(returnBitfield8());
        }
        if (hasReturnBitfield9()) {
            builder.append(", returnBitfield9=").append(returnBitfield9());
        }
        if (hasReturnBitfield10()) {
            builder.append(", returnBitfield10=").append(returnBitfield10());
        }
        if (hasReturnBitfield11()) {
            builder.append(", returnBitfield11=").append(returnBitfield11());
        }
        if (hasReturnBitfield12()) {
            builder.append(", returnBitfield12=").append(returnBitfield12());
        }
        if (hasReturnBitfield13()) {
            builder.append(", returnBitfield13=").append(returnBitfield13());
        }
        if (hasReturnBitfield14()) {
            builder.append(", returnBitfield14=").append(returnBitfield14());
        }
        if (hasReturnBitfield15()) {
            builder.append(", returnBitfield15=").append(returnBitfield15());
        }
        if (hasReturnBitfield16()) {
            builder.append(", returnBitfield16=").append(returnBitfield16());
        }
        if (hasReturnBitfield17()) {
            builder.append(", returnBitfield17=").append(returnBitfield17());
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
        if (hasExpireTime()) {
            builder.append(", expireTime=").append(expireTime());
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
            ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
            if (manualOrderIndicator == null) {
                builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
            }
            else {
                builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
            }
        }
        if (hasOeoid()) {
            builder.append(", oeoid=").append(oeoid());
        }
        if (hasTradeDate()) {
            builder.append(", tradeDate=").append(tradeDate());
        }
        if (hasClearingSize()) {
            builder.append(", clearingSize=").append(clearingSize());
        }
        if (hasCumQty()) {
            builder.append(", cumQty=").append(cumQty());
        }
        if (hasDayOrderQty()) {
            builder.append(", dayOrderQty=").append(dayOrderQty());
        }
        if (hasDayCumQty()) {
            builder.append(", dayCumQty=").append(dayCumQty());
        }
        if (hasAvgPx()) {
            builder.append(", avgPx=").append(avgPx());
        }
        if (hasDayAvgPx()) {
            builder.append(", dayAvgPx=").append(dayAvgPx());
        }
        if (hasPendingStatus()) {
            PendingStatus pendingStatus = pendingStatus();
            if (pendingStatus == null) {
                builder.append(", pendingStatus=").append(pendingStatusRaw());
            }
            else {
                builder.append(", pendingStatus=").append(pendingStatus.name());
            }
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
