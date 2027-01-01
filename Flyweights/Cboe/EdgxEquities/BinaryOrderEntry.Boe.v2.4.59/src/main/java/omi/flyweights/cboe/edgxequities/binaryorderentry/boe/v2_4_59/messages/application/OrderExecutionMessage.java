package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.messages.application;

import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.AttributedQuote;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.Capacity;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.CrossTradeFlag;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.DisplayIndicator;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.ExDestination;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.ExecInst;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.ExtExecInst;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.OrdType;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.Side;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.enums.TimeInForce;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.types.Codec;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.types.Flyweight;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.types.Message;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_59.types.TextView;

/**
 * Represents the OrderExecutionMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Execution Message.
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
     * Where {@link #orderExecutionReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_EXECUTION_RETURN_BITFIELD_1_OFFSET = 60;

    /**
     * The decimal places of {@link #pegDifference()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_DIFFERENCE_DECIMALS = 4;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #discretionAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int DISCRETION_AMOUNT_DECIMALS = 2;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView contraBrokerView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView symbolSfxView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView echoTextView = new TextView(64, (byte) '\u0000', false, true);

    private final TextView routingInstView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routStrategyView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView routeDeliveryMethodView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView locateBrokerView = new TextView(4, (byte) '\u0000', false, true);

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
        if (hasOrderExecutionReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield21()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderExecutionReturnBitfield22()) {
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
        if (hasSymbolSfx()) {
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
        if (hasDisplayIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMaxFloor()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDiscretionAmount()) {
            length += 2;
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
        if (hasAttributedQuote()) {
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
        if (hasFeeCode()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEchoText()) {
            length += 64;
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
        if (hasRoutingInst()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRoutStrategy()) {
            length += 6;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRouteDeliveryMethod()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExDestination()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossTradeFlag()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLocateBroker()) {
            length += 4;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the Cboe Matching Engine (not the time the message was sent).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to ClOrdID (11) in Cboe FIX. ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol and double quotes. If the ClOrdID matches a live order, the order will be rejected as duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live orders. However, we strongly recommend that you keep your ClOrdID values unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to ExecID (17) in Cboe FIX. Execution ID. Unique across all matching units on a given day. Note: ExecIDs will be represented on ODROP and FIXDROP ports as nine character, base 36 ASCII. Leading zeros should be added if the converted base 36 value is shorter than nine characters. Table 2. Example Conversion Decimal Base 36 28294005440239 A1234B567 76335905726621 R248BC23H 728557228187 09AP05V2Z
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
     * Corresponds to ContraBroker (375) in Cboe FIX. All externally matched (routed) executions will identify the away exchange. AMEX=Routed to NYSE American ARCA=Routed to NYSE Arca BEX=Routed to Nasdaq Texas CHX=Routed to NYSE Texas ICRS=Routed to Intelligent Cross (pending approval) IEX=Routed to Investors Exchange INET=Routed to Nasdaq LTSE=Routed to Long Term Stock Exchange MEMX=Routed to Members Exchange NYSE=Routed to NYSE PERL=Routed to MIAX PEARL Exchange PSX=Routed to Nasdaq PSX NSX=Routed to NYSE National DRT=Routed to DRT Pool TFXE=Routed to 24X National Exchange TXSE=Routed to Texas Stock Exchange BATS=Routed to Cboe BZX Exchange* BYXX=Routed to Cboe BYX Exchange* EDGA=Routed to Cboe EDGA Exchange* EDGX=Routed to Cboe EDGX Exchange* * Internally matched if ContraBroker matches the identifier of the local trading platform’s book.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraBroker() {
        return contraBrokerView.wrap(buffer, offset + CONTRA_BROKER_OFFSET);
    }

    /**
     * Corresponds to ContraBroker (375) in Cboe FIX. All externally matched (routed) executions will identify the away exchange. AMEX=Routed to NYSE American ARCA=Routed to NYSE Arca BEX=Routed to Nasdaq Texas CHX=Routed to NYSE Texas ICRS=Routed to Intelligent Cross (pending approval) IEX=Routed to Investors Exchange INET=Routed to Nasdaq LTSE=Routed to Long Term Stock Exchange MEMX=Routed to Members Exchange NYSE=Routed to NYSE PERL=Routed to MIAX PEARL Exchange PSX=Routed to Nasdaq PSX NSX=Routed to NYSE National DRT=Routed to DRT Pool TFXE=Routed to 24X National Exchange TXSE=Routed to Texas Stock Exchange BATS=Routed to Cboe BZX Exchange* BYXX=Routed to Cboe BYX Exchange* EDGA=Routed to Cboe EDGA Exchange* EDGX=Routed to Cboe EDGX Exchange* * Internally matched if ContraBroker matches the identifier of the local trading platform’s book.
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
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfReturnBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderExecution byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield1()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield1() {
        if (!hasOrderExecutionReturnBitfield1()) {
            throw new IllegalStateException("Order Execution Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_EXECUTION_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Execution Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1Side() {
        return (orderExecutionReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1PegDifference() {
        return ((orderExecutionReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1Price() {
        return ((orderExecutionReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1ExecInst() {
        return ((orderExecutionReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1OrdType() {
        return ((orderExecutionReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1TimeInForce() {
        return ((orderExecutionReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1MinQty() {
        return ((orderExecutionReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield1()}
     */
    public boolean orderExecutionReturnBitfield1OrderExecutionReturnBitfield1Reserved() {
        return ((orderExecutionReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderExecution byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield2()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield2() {
        if (!hasOrderExecutionReturnBitfield2()) {
            throw new IllegalStateException("Order Execution Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield2());
    }

    /**
     * Order Execution Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2Symbol() {
        return (orderExecutionReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2SymbolSfx() {
        return ((orderExecutionReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2Currency() {
        return ((orderExecutionReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2IdSource() {
        return ((orderExecutionReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2SecurityId() {
        return ((orderExecutionReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2SecurityExchange() {
        return ((orderExecutionReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2Capacity() {
        return ((orderExecutionReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield2()}
     */
    public boolean orderExecutionReturnBitfield2OrderExecutionReturnBitfield2ContraTrader() {
        return ((orderExecutionReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield2() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderExecution byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield3()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield3() {
        if (!hasOrderExecutionReturnBitfield3()) {
            throw new IllegalStateException("Order Execution Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield3());
    }

    /**
     * Order Execution Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3Account() {
        return (orderExecutionReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3ClearingFirm() {
        return ((orderExecutionReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3ClearingAccount() {
        return ((orderExecutionReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3DisplayIndicator() {
        return ((orderExecutionReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3MaxFloor() {
        return ((orderExecutionReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3DiscretionAmount() {
        return ((orderExecutionReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3OrderQty() {
        return ((orderExecutionReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield3()}
     */
    public boolean orderExecutionReturnBitfield3OrderExecutionReturnBitfield3PreventMatch() {
        return ((orderExecutionReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield3() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderExecution byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield4()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield4() {
        if (!hasOrderExecutionReturnBitfield4()) {
            throw new IllegalStateException("Order Execution Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield4());
    }

    /**
     * Order Execution Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4MaturityDate() {
        return (orderExecutionReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4StrikePrice() {
        return ((orderExecutionReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4PutOrCall() {
        return ((orderExecutionReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4OpenClose() {
        return ((orderExecutionReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4ClOrdIdBatch() {
        return ((orderExecutionReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4CorrectedSize() {
        return ((orderExecutionReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4PartyId() {
        return ((orderExecutionReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield4()}
     */
    public boolean orderExecutionReturnBitfield4OrderExecutionReturnBitfield4AccessFee() {
        return ((orderExecutionReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield4() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderExecution byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield5()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield5() {
        if (!hasOrderExecutionReturnBitfield5()) {
            throw new IllegalStateException("Order Execution Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield5());
    }

    /**
     * Order Execution Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5OrigClOrdId() {
        return (orderExecutionReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5LeavesQty() {
        return ((orderExecutionReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5LastShares() {
        return ((orderExecutionReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5LastPx() {
        return ((orderExecutionReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5DisplayPrice() {
        return ((orderExecutionReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5WorkingPrice() {
        return ((orderExecutionReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5BaseLiquidityIndicator() {
        return ((orderExecutionReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield5()}
     */
    public boolean orderExecutionReturnBitfield5OrderExecutionReturnBitfield5ExpireTime() {
        return ((orderExecutionReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield5() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderExecution byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield6()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield6() {
        if (!hasOrderExecutionReturnBitfield6()) {
            throw new IllegalStateException("Order Execution Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield6());
    }

    /**
     * Order Execution Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6SecondaryOrderId() {
        return (orderExecutionReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6Ccp() {
        return ((orderExecutionReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6ContraCapacity() {
        return ((orderExecutionReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6AttributedQuote() {
        return ((orderExecutionReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6ExtExecInst() {
        return ((orderExecutionReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6BulkOrderIds() {
        return ((orderExecutionReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6BulkRejectReasons() {
        return ((orderExecutionReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield6()}
     */
    public boolean orderExecutionReturnBitfield6OrderExecutionReturnBitfield6PartyRole() {
        return ((orderExecutionReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield6() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderExecution byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield7()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield7() {
        if (!hasOrderExecutionReturnBitfield7()) {
            throw new IllegalStateException("Order Execution Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield7());
    }

    /**
     * Order Execution Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7SubLiquidityIndicator() {
        return (orderExecutionReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7TradeReportTypeReturn() {
        return ((orderExecutionReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7TradePublishIndReturn() {
        return ((orderExecutionReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7Text() {
        return ((orderExecutionReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7Bid() {
        return ((orderExecutionReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7Offer() {
        return ((orderExecutionReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7LargeSize() {
        return ((orderExecutionReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield7()}
     */
    public boolean orderExecutionReturnBitfield7OrderExecutionReturnBitfield7LastMkt() {
        return ((orderExecutionReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield7() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderExecution byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield8()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield8() {
        if (!hasOrderExecutionReturnBitfield8()) {
            throw new IllegalStateException("Order Execution Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield8());
    }

    /**
     * Order Execution Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8FeeCode() {
        return (orderExecutionReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8EchoText() {
        return ((orderExecutionReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8StopPx() {
        return ((orderExecutionReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RoutingInst() {
        return ((orderExecutionReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RoutStrategy() {
        return ((orderExecutionReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RouteDeliveryMethod() {
        return ((orderExecutionReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8ExDestination() {
        return ((orderExecutionReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield8()}
     */
    public boolean orderExecutionReturnBitfield8OrderExecutionReturnBitfield8TradeReportRefId() {
        return ((orderExecutionReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield8() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderExecution byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield9()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield9() {
        if (!hasOrderExecutionReturnBitfield9()) {
            throw new IllegalStateException("Order Execution Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield9());
    }

    /**
     * Order Execution Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9MarketingFeeCode() {
        return (orderExecutionReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9TargetPartyId() {
        return ((orderExecutionReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9AuctionId() {
        return ((orderExecutionReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9OrderCategory() {
        return ((orderExecutionReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9LiquidityProvision() {
        return ((orderExecutionReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9CmtaNumber() {
        return ((orderExecutionReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9CrossType() {
        return ((orderExecutionReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield9()}
     */
    public boolean orderExecutionReturnBitfield9OrderExecutionReturnBitfield9CrossPrioritization() {
        return ((orderExecutionReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield9() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderExecution byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield10()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield10() {
        if (!hasOrderExecutionReturnBitfield10()) {
            throw new IllegalStateException("Order Execution Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield10());
    }

    /**
     * Order Execution Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10CrossId() {
        return (orderExecutionReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10AllocQty() {
        return ((orderExecutionReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10GiveUpFirmId() {
        return ((orderExecutionReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10RoutingFirmId() {
        return ((orderExecutionReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10WaiverType() {
        return ((orderExecutionReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10CrossExclusionIndicator() {
        return ((orderExecutionReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10PriceFormation() {
        return ((orderExecutionReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield10()}
     */
    public boolean orderExecutionReturnBitfield10OrderExecutionReturnBitfield10ClientQualifiedRole() {
        return ((orderExecutionReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield10() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderExecution byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield11()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield11() {
        if (!hasOrderExecutionReturnBitfield11()) {
            throw new IllegalStateException("Order Execution Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield11());
    }

    /**
     * Order Execution Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11ClientId() {
        return (orderExecutionReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11InvestorId() {
        return ((orderExecutionReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11ExecutorId() {
        return ((orderExecutionReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11OrderOrigination() {
        return ((orderExecutionReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11Algo() {
        return ((orderExecutionReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11DeferralReason() {
        return ((orderExecutionReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11InvestorQualifiedRole() {
        return ((orderExecutionReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield11()}
     */
    public boolean orderExecutionReturnBitfield11OrderExecutionReturnBitfield11ExecutorQualifiedRole() {
        return ((orderExecutionReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield11() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderExecution byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield12()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield12() {
        if (!hasOrderExecutionReturnBitfield12()) {
            throw new IllegalStateException("Order Execution Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield12());
    }

    /**
     * Order Execution Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12CtiCode() {
        return (orderExecutionReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ManualOrderIndicator() {
        return ((orderExecutionReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12OperatorId() {
        return ((orderExecutionReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12TradeDate() {
        return ((orderExecutionReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ClearingPrice() {
        return ((orderExecutionReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ClearingSize() {
        return ((orderExecutionReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ClearingSymbol() {
        return ((orderExecutionReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield12()}
     */
    public boolean orderExecutionReturnBitfield12OrderExecutionReturnBitfield12ClearingOptionalData() {
        return ((orderExecutionReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield12() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderExecution byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield13()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield13() {
        if (!hasOrderExecutionReturnBitfield13()) {
            throw new IllegalStateException("Order Execution Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield13());
    }

    /**
     * Order Execution Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13CumQty() {
        return (orderExecutionReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DayOrderQty() {
        return ((orderExecutionReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DayCumQty() {
        return ((orderExecutionReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13AvgPx() {
        return ((orderExecutionReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DayAvgPx() {
        return ((orderExecutionReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13PendingStatus() {
        return ((orderExecutionReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13DrillThruProtection() {
        return ((orderExecutionReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield13()}
     */
    public boolean orderExecutionReturnBitfield13OrderExecutionReturnBitfield13MultilegReportingType() {
        return ((orderExecutionReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield13() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderExecution byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield14()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield14() {
        if (!hasOrderExecutionReturnBitfield14()) {
            throw new IllegalStateException("Order Execution Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield14());
    }

    /**
     * Order Execution Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14LegCfiCode() {
        return (orderExecutionReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14LegMaturityDate() {
        return ((orderExecutionReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14LegStrikePrice() {
        return ((orderExecutionReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14RoomId() {
        return ((orderExecutionReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14SecondaryExecId() {
        return ((orderExecutionReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14UserRequestId() {
        return ((orderExecutionReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14SisUsername() {
        return ((orderExecutionReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield14()}
     */
    public boolean orderExecutionReturnBitfield14OrderExecutionReturnBitfield14UserStatus() {
        return ((orderExecutionReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield14() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderExecution byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield15()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield15() {
        if (!hasOrderExecutionReturnBitfield15()) {
            throw new IllegalStateException("Order Execution Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield15());
    }

    /**
     * Order Execution Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15TradeReportingIndicator() {
        return (orderExecutionReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15EquityPartyId() {
        return ((orderExecutionReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15EquityNbboProtect() {
        return ((orderExecutionReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15MassCancelId() {
        return ((orderExecutionReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15TradePublishInd() {
        return ((orderExecutionReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15ReportTime() {
        return ((orderExecutionReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15LegSymbolSfx() {
        return ((orderExecutionReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield15()}
     */
    public boolean orderExecutionReturnBitfield15OrderExecutionReturnBitfield15ClientIdAttr() {
        return ((orderExecutionReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield15() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderExecution byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield16()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield16() {
        if (!hasOrderExecutionReturnBitfield16()) {
            throw new IllegalStateException("Order Execution Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield16());
    }

    /**
     * Order Execution Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16FrequentTraderId() {
        return (orderExecutionReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16SessionEligibility() {
        return ((orderExecutionReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16ComboOrder() {
        return ((orderExecutionReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16Compression() {
        return ((orderExecutionReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16FloorDestination() {
        return ((orderExecutionReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16FloorRoutingInst() {
        return ((orderExecutionReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16MultiClassSprd() {
        return ((orderExecutionReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield16()}
     */
    public boolean orderExecutionReturnBitfield16OrderExecutionReturnBitfield16OrderOrigin() {
        return ((orderExecutionReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield16() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderExecution byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield17()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield17() {
        if (!hasOrderExecutionReturnBitfield17()) {
            throw new IllegalStateException("Order Execution Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield17());
    }

    /**
     * Order Execution Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17PriceType() {
        return (orderExecutionReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17StrategyId() {
        return ((orderExecutionReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17TradingSessionId() {
        return ((orderExecutionReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17TradeThroughAlertType() {
        return ((orderExecutionReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17SenderLocationId() {
        return ((orderExecutionReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17FloorTraderAcronym() {
        return ((orderExecutionReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17ExecLegCfiCode() {
        return ((orderExecutionReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield17()}
     */
    public boolean orderExecutionReturnBitfield17OrderExecutionReturnBitfield17CustOrderHandlingInst() {
        return ((orderExecutionReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield17() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderExecution byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield18()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield18() {
        if (!hasOrderExecutionReturnBitfield18()) {
            throw new IllegalStateException("Order Execution Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield18());
    }

    /**
     * Order Execution Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Reserved1() {
        return (orderExecutionReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18CrossInitiator() {
        return ((orderExecutionReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Subreason() {
        return ((orderExecutionReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18CrossTradeFlag() {
        return ((orderExecutionReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Reserved16() {
        return ((orderExecutionReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Held() {
        return ((orderExecutionReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18LocateBroker() {
        return ((orderExecutionReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield18()}
     */
    public boolean orderExecutionReturnBitfield18OrderExecutionReturnBitfield18Reserved128() {
        return ((orderExecutionReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield18() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderExecution byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield19()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield19() {
        if (!hasOrderExecutionReturnBitfield19()) {
            throw new IllegalStateException("Order Execution Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield19());
    }

    /**
     * Order Execution Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19FloorTradeTime() {
        return (orderExecutionReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19EquityExDestination() {
        return ((orderExecutionReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19CrossOnBehalfOfId() {
        return ((orderExecutionReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19CmcSessions() {
        return ((orderExecutionReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19IntraFirmTradeInd() {
        return ((orderExecutionReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19CmcMatchQty() {
        return ((orderExecutionReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Step Up Amount
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19StepUpAmount() {
        return ((orderExecutionReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield19()}
     */
    public boolean orderExecutionReturnBitfield19OrderExecutionReturnBitfield19Reserved() {
        return ((orderExecutionReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield19() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet OrderExecution byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield20()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield20() {
        if (!hasOrderExecutionReturnBitfield20()) {
            throw new IllegalStateException("Order Execution Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield20());
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved1() {
        return (orderExecutionReturnBitfield20() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved2() {
        return ((orderExecutionReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved4() {
        return ((orderExecutionReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved8() {
        return ((orderExecutionReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved16() {
        return ((orderExecutionReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved32() {
        return ((orderExecutionReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved64() {
        return ((orderExecutionReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield20()}
     */
    public boolean orderExecutionReturnBitfield20OrderExecutionReturnBitfield20Reserved128() {
        return ((orderExecutionReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield20() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet OrderExecution byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield21()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield21() {
        if (!hasOrderExecutionReturnBitfield21()) {
            throw new IllegalStateException("Order Execution Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield21());
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved1() {
        return (orderExecutionReturnBitfield21() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved2() {
        return ((orderExecutionReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved4() {
        return ((orderExecutionReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved8() {
        return ((orderExecutionReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved16() {
        return ((orderExecutionReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved32() {
        return ((orderExecutionReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved64() {
        return ((orderExecutionReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield21()}
     */
    public boolean orderExecutionReturnBitfield21OrderExecutionReturnBitfield21Reserved128() {
        return ((orderExecutionReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield21() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderExecutionReturnBitfield22()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderExecutionReturnBitfield22() {
        return numberOfReturnBitfields() >= 22L;
    }

    /**
     * BitSet OrderExecution byte 22.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderExecutionReturnBitfield22()} says it is not on the wire
     */
    public byte orderExecutionReturnBitfield22() {
        if (!hasOrderExecutionReturnBitfield22()) {
            throw new IllegalStateException("Order Execution Return Bitfield 22 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderExecutionReturnBitfield22());
    }

    /**
     * Order Execution Return Bitfield 22 Reserved 1
     *
     * @return bit 0 of {@link #orderExecutionReturnBitfield22()}
     */
    public boolean orderExecutionReturnBitfield22OrderExecutionReturnBitfield22Reserved1() {
        return (orderExecutionReturnBitfield22() & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 22 Reserved 2
     *
     * @return bit 1 of {@link #orderExecutionReturnBitfield22()}
     */
    public boolean orderExecutionReturnBitfield22OrderExecutionReturnBitfield22Reserved2() {
        return ((orderExecutionReturnBitfield22() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 22 Reserved 4
     *
     * @return bit 2 of {@link #orderExecutionReturnBitfield22()}
     */
    public boolean orderExecutionReturnBitfield22OrderExecutionReturnBitfield22Reserved4() {
        return ((orderExecutionReturnBitfield22() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 22 Reserved 8
     *
     * @return bit 3 of {@link #orderExecutionReturnBitfield22()}
     */
    public boolean orderExecutionReturnBitfield22OrderExecutionReturnBitfield22Reserved8() {
        return ((orderExecutionReturnBitfield22() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 22 Reserved 16
     *
     * @return bit 4 of {@link #orderExecutionReturnBitfield22()}
     */
    public boolean orderExecutionReturnBitfield22OrderExecutionReturnBitfield22Reserved16() {
        return ((orderExecutionReturnBitfield22() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 22 Reserved 32
     *
     * @return bit 5 of {@link #orderExecutionReturnBitfield22()}
     */
    public boolean orderExecutionReturnBitfield22OrderExecutionReturnBitfield22Reserved32() {
        return ((orderExecutionReturnBitfield22() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 22 Reserved 64
     *
     * @return bit 6 of {@link #orderExecutionReturnBitfield22()}
     */
    public boolean orderExecutionReturnBitfield22OrderExecutionReturnBitfield22Reserved64() {
        return ((orderExecutionReturnBitfield22() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Execution Return Bitfield 22 Reserved 128
     *
     * @return bit 7 of {@link #orderExecutionReturnBitfield22()}
     */
    public boolean orderExecutionReturnBitfield22OrderExecutionReturnBitfield22Reserved128() {
        return ((orderExecutionReturnBitfield22() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderExecutionReturnBitfield22() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1Side());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1=Buy 2=Sell 5=Sell Short (client affirms ability to borrow) 6=Sell Short Exempt
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1=Buy 2=Sell 5=Sell Short (client affirms ability to borrow) 6=Sell Short Exempt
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0);
    }

    /**
     * Gets whether {@link #pegDifference()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPegDifference() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1PegDifference());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1Price());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1ExecInst());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1OrdType());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1TimeInForce());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderExecutionReturnBitfield1() && orderExecutionReturnBitfield1OrderExecutionReturnBitfield1MinQty());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbol()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbol() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderExecutionReturnBitfield2() && orderExecutionReturnBitfield2OrderExecutionReturnBitfield2Symbol());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #symbolSfx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolSfx() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderExecutionReturnBitfield2() && orderExecutionReturnBitfield2OrderExecutionReturnBitfield2SymbolSfx());
    }

    /**
     * Symbol Sfx
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbolSfx()} says it is not on the wire
     */
    public TextView symbolSfx() {
        if (!hasSymbolSfx()) {
            throw new IllegalStateException("Symbol Sfx is not on the wire");
        }
        return symbolSfxView.wrap(buffer, offset + offsetOfSymbolSfx());
    }

    /**
     * Symbol Sfx
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbolSfx()} says it is not on the wire
     */
    public long symbolSfxRaw() {
        if (!hasSymbolSfx()) {
            throw new IllegalStateException("Symbol Sfx is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbolSfx());
    }

    private int offsetOfSymbolSfx() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderExecutionReturnBitfield2() && orderExecutionReturnBitfield2OrderExecutionReturnBitfield2Capacity());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3Account());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3ClearingFirm());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3ClearingAccount());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3DisplayIndicator());
    }

    /**
     * Display Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #displayIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasDisplayIndicator()} says it is not on the wire
     */
    public DisplayIndicator displayIndicator() {
        return DisplayIndicator.get(displayIndicatorRaw());
    }

    /**
     * Display Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasDisplayIndicator()} says it is not on the wire
     */
    public char displayIndicatorRaw() {
        if (!hasDisplayIndicator()) {
            throw new IllegalStateException("Display Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfDisplayIndicator()) & 0xFF);
    }

    private int offsetOfDisplayIndicator() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3MaxFloor());
    }

    /**
     * Max Floor
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMaxFloor()} says it is not on the wire
     */
    public long maxFloor() {
        if (!hasMaxFloor()) {
            throw new IllegalStateException("Max Floor is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMaxFloor()) & 0xFFFFFFFFL;
    }

    private int offsetOfMaxFloor() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #discretionAmount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDiscretionAmount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3DiscretionAmount());
    }

    /**
     * Discretion Amount
     *
     * @return the raw integer, the value times ten to the power of DISCRETION_AMOUNT_DECIMALS
     * @throws IllegalStateException when {@link #hasDiscretionAmount()} says it is not on the wire
     */
    public short discretionAmount() {
        if (!hasDiscretionAmount()) {
            throw new IllegalStateException("Discretion Amount is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfDiscretionAmount());
    }

    private int offsetOfDiscretionAmount() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQty() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3OrderQty());
    }

    /**
     * Corresponds to OrderQty (38) in Cboe FIX. Order quantity. System limit is 999,999 shares.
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderExecutionReturnBitfield3() && orderExecutionReturnBitfield3OrderExecutionReturnBitfield3PreventMatch());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderExecutionReturnBitfield6() && orderExecutionReturnBitfield6OrderExecutionReturnBitfield6AttributedQuote());
    }

    /**
     * Attributed Quote
     *
     * @return the value, or null when the protocol declares none for {@link #attributedQuoteRaw()}
     * @throws IllegalStateException when {@link #hasAttributedQuote()} says it is not on the wire
     */
    public AttributedQuote attributedQuote() {
        return AttributedQuote.get(attributedQuoteRaw());
    }

    /**
     * Attributed Quote
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAttributedQuote()} says it is not on the wire
     */
    public char attributedQuoteRaw() {
        if (!hasAttributedQuote()) {
            throw new IllegalStateException("Attributed Quote is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAttributedQuote()) & 0xFF);
    }

    private int offsetOfAttributedQuote() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #extExecInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExtExecInst() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderExecutionReturnBitfield6() && orderExecutionReturnBitfield6OrderExecutionReturnBitfield6ExtExecInst());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #feeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFeeCode() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8FeeCode());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #echoText()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEchoText() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8EchoText());
    }

    /**
     * Echo Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasEchoText()} says it is not on the wire
     */
    public TextView echoText() {
        if (!hasEchoText()) {
            throw new IllegalStateException("Echo Text is not on the wire");
        }
        return echoTextView.wrap(buffer, offset + offsetOfEchoText());
    }

    private int offsetOfEchoText() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8StopPx());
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
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RoutingInst());
    }

    /**
     * Routing Inst
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutingInst()} says it is not on the wire
     */
    public TextView routingInst() {
        if (!hasRoutingInst()) {
            throw new IllegalStateException("Routing Inst is not on the wire");
        }
        return routingInstView.wrap(buffer, offset + offsetOfRoutingInst());
    }

    /**
     * Routing Inst
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutingInst()} says it is not on the wire
     */
    public long routingInstRaw() {
        if (!hasRoutingInst()) {
            throw new IllegalStateException("Routing Inst is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfRoutingInst()) & 0xFFFFFFFFL);
    }

    private int offsetOfRoutingInst() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #routStrategy()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutStrategy() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RoutStrategy());
    }

    /**
     * Rout Strategy
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutStrategy()} says it is not on the wire
     */
    public TextView routStrategy() {
        if (!hasRoutStrategy()) {
            throw new IllegalStateException("Rout Strategy is not on the wire");
        }
        return routStrategyView.wrap(buffer, offset + offsetOfRoutStrategy());
    }

    /**
     * Rout Strategy
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutStrategy()} says it is not on the wire
     */
    public long routStrategyRaw() {
        if (!hasRoutStrategy()) {
            throw new IllegalStateException("Rout Strategy is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfRoutStrategy());
    }

    private int offsetOfRoutStrategy() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routeDeliveryMethod()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRouteDeliveryMethod() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8RouteDeliveryMethod());
    }

    /**
     * Route Delivery Method
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRouteDeliveryMethod()} says it is not on the wire
     */
    public TextView routeDeliveryMethod() {
        if (!hasRouteDeliveryMethod()) {
            throw new IllegalStateException("Route Delivery Method is not on the wire");
        }
        return routeDeliveryMethodView.wrap(buffer, offset + offsetOfRouteDeliveryMethod());
    }

    /**
     * Route Delivery Method
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRouteDeliveryMethod()} says it is not on the wire
     */
    public long routeDeliveryMethodRaw() {
        if (!hasRouteDeliveryMethod()) {
            throw new IllegalStateException("Route Delivery Method is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfRouteDeliveryMethod());
    }

    private int offsetOfRouteDeliveryMethod() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0);
    }

    /**
     * Gets whether {@link #exDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExDestination() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderExecutionReturnBitfield8() && orderExecutionReturnBitfield8OrderExecutionReturnBitfield8ExDestination());
    }

    /**
     * Ex Destination
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationRaw()}
     * @throws IllegalStateException when {@link #hasExDestination()} says it is not on the wire
     */
    public ExDestination exDestination() {
        return ExDestination.get(exDestinationRaw());
    }

    /**
     * Ex Destination
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExDestination()} says it is not on the wire
     */
    public char exDestinationRaw() {
        if (!hasExDestination()) {
            throw new IllegalStateException("Ex Destination is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExDestination()) & 0xFF);
    }

    private int offsetOfExDestination() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0);
    }

    /**
     * Gets whether {@link #crossTradeFlag()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossTradeFlag() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderExecutionReturnBitfield18() && orderExecutionReturnBitfield18OrderExecutionReturnBitfield18CrossTradeFlag());
    }

    /**
     * Cross Trade Flag
     *
     * @return the value, or null when the protocol declares none for {@link #crossTradeFlagRaw()}
     * @throws IllegalStateException when {@link #hasCrossTradeFlag()} says it is not on the wire
     */
    public CrossTradeFlag crossTradeFlag() {
        return CrossTradeFlag.get(crossTradeFlagRaw());
    }

    /**
     * Cross Trade Flag
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCrossTradeFlag()} says it is not on the wire
     */
    public char crossTradeFlagRaw() {
        if (!hasCrossTradeFlag()) {
            throw new IllegalStateException("Cross Trade Flag is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCrossTradeFlag()) & 0xFF);
    }

    private int offsetOfCrossTradeFlag() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #locateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLocateBroker() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderExecutionReturnBitfield18() && orderExecutionReturnBitfield18OrderExecutionReturnBitfield18LocateBroker());
    }

    /**
     * Locate Broker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLocateBroker()} says it is not on the wire
     */
    public TextView locateBroker() {
        if (!hasLocateBroker()) {
            throw new IllegalStateException("Locate Broker is not on the wire");
        }
        return locateBrokerView.wrap(buffer, offset + offsetOfLocateBroker());
    }

    /**
     * Locate Broker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLocateBroker()} says it is not on the wire
     */
    public long locateBrokerRaw() {
        if (!hasLocateBroker()) {
            throw new IllegalStateException("Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfLocateBroker() {
        return 60 + (hasOrderExecutionReturnBitfield1() ? 1 : 0) + (hasOrderExecutionReturnBitfield2() ? 1 : 0) + (hasOrderExecutionReturnBitfield3() ? 1 : 0) + (hasOrderExecutionReturnBitfield4() ? 1 : 0) + (hasOrderExecutionReturnBitfield5() ? 1 : 0) + (hasOrderExecutionReturnBitfield6() ? 1 : 0) + (hasOrderExecutionReturnBitfield7() ? 1 : 0) + (hasOrderExecutionReturnBitfield8() ? 1 : 0) + (hasOrderExecutionReturnBitfield9() ? 1 : 0) + (hasOrderExecutionReturnBitfield10() ? 1 : 0) + (hasOrderExecutionReturnBitfield11() ? 1 : 0) + (hasOrderExecutionReturnBitfield12() ? 1 : 0) + (hasOrderExecutionReturnBitfield13() ? 1 : 0) + (hasOrderExecutionReturnBitfield14() ? 1 : 0) + (hasOrderExecutionReturnBitfield15() ? 1 : 0) + (hasOrderExecutionReturnBitfield16() ? 1 : 0) + (hasOrderExecutionReturnBitfield17() ? 1 : 0) + (hasOrderExecutionReturnBitfield18() ? 1 : 0) + (hasOrderExecutionReturnBitfield19() ? 1 : 0) + (hasOrderExecutionReturnBitfield20() ? 1 : 0) + (hasOrderExecutionReturnBitfield21() ? 1 : 0) + (hasOrderExecutionReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasFeeCode() ? 2 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasCrossTradeFlag() ? 1 : 0);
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
        if (hasOrderExecutionReturnBitfield1()) {
            builder.append(", orderExecutionReturnBitfield1=").append(orderExecutionReturnBitfield1());
        }
        if (hasOrderExecutionReturnBitfield2()) {
            builder.append(", orderExecutionReturnBitfield2=").append(orderExecutionReturnBitfield2());
        }
        if (hasOrderExecutionReturnBitfield3()) {
            builder.append(", orderExecutionReturnBitfield3=").append(orderExecutionReturnBitfield3());
        }
        if (hasOrderExecutionReturnBitfield4()) {
            builder.append(", orderExecutionReturnBitfield4=").append(orderExecutionReturnBitfield4());
        }
        if (hasOrderExecutionReturnBitfield5()) {
            builder.append(", orderExecutionReturnBitfield5=").append(orderExecutionReturnBitfield5());
        }
        if (hasOrderExecutionReturnBitfield6()) {
            builder.append(", orderExecutionReturnBitfield6=").append(orderExecutionReturnBitfield6());
        }
        if (hasOrderExecutionReturnBitfield7()) {
            builder.append(", orderExecutionReturnBitfield7=").append(orderExecutionReturnBitfield7());
        }
        if (hasOrderExecutionReturnBitfield8()) {
            builder.append(", orderExecutionReturnBitfield8=").append(orderExecutionReturnBitfield8());
        }
        if (hasOrderExecutionReturnBitfield9()) {
            builder.append(", orderExecutionReturnBitfield9=").append(orderExecutionReturnBitfield9());
        }
        if (hasOrderExecutionReturnBitfield10()) {
            builder.append(", orderExecutionReturnBitfield10=").append(orderExecutionReturnBitfield10());
        }
        if (hasOrderExecutionReturnBitfield11()) {
            builder.append(", orderExecutionReturnBitfield11=").append(orderExecutionReturnBitfield11());
        }
        if (hasOrderExecutionReturnBitfield12()) {
            builder.append(", orderExecutionReturnBitfield12=").append(orderExecutionReturnBitfield12());
        }
        if (hasOrderExecutionReturnBitfield13()) {
            builder.append(", orderExecutionReturnBitfield13=").append(orderExecutionReturnBitfield13());
        }
        if (hasOrderExecutionReturnBitfield14()) {
            builder.append(", orderExecutionReturnBitfield14=").append(orderExecutionReturnBitfield14());
        }
        if (hasOrderExecutionReturnBitfield15()) {
            builder.append(", orderExecutionReturnBitfield15=").append(orderExecutionReturnBitfield15());
        }
        if (hasOrderExecutionReturnBitfield16()) {
            builder.append(", orderExecutionReturnBitfield16=").append(orderExecutionReturnBitfield16());
        }
        if (hasOrderExecutionReturnBitfield17()) {
            builder.append(", orderExecutionReturnBitfield17=").append(orderExecutionReturnBitfield17());
        }
        if (hasOrderExecutionReturnBitfield18()) {
            builder.append(", orderExecutionReturnBitfield18=").append(orderExecutionReturnBitfield18());
        }
        if (hasOrderExecutionReturnBitfield19()) {
            builder.append(", orderExecutionReturnBitfield19=").append(orderExecutionReturnBitfield19());
        }
        if (hasOrderExecutionReturnBitfield20()) {
            builder.append(", orderExecutionReturnBitfield20=").append(orderExecutionReturnBitfield20());
        }
        if (hasOrderExecutionReturnBitfield21()) {
            builder.append(", orderExecutionReturnBitfield21=").append(orderExecutionReturnBitfield21());
        }
        if (hasOrderExecutionReturnBitfield22()) {
            builder.append(", orderExecutionReturnBitfield22=").append(orderExecutionReturnBitfield22());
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
        if (hasSymbolSfx()) {
            builder.append(", symbolSfx=").append(symbolSfx());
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
        if (hasDisplayIndicator()) {
            DisplayIndicator displayIndicator = displayIndicator();
            if (displayIndicator == null) {
                builder.append(", displayIndicator=").append(displayIndicatorRaw());
            }
            else {
                builder.append(", displayIndicator=").append(displayIndicator.name());
            }
        }
        if (hasMaxFloor()) {
            builder.append(", maxFloor=").append(maxFloor());
        }
        if (hasDiscretionAmount()) {
            builder.append(", discretionAmount=").append(discretionAmount());
        }
        if (hasOrderQty()) {
            builder.append(", orderQty=").append(orderQty());
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
        }
        if (hasAttributedQuote()) {
            AttributedQuote attributedQuote = attributedQuote();
            if (attributedQuote == null) {
                builder.append(", attributedQuote=").append(attributedQuoteRaw());
            }
            else {
                builder.append(", attributedQuote=").append(attributedQuote.name());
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
        if (hasFeeCode()) {
            builder.append(", feeCode=").append(feeCode());
        }
        if (hasEchoText()) {
            builder.append(", echoText=").append(echoText());
        }
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasRoutingInst()) {
            builder.append(", routingInst=").append(routingInst());
        }
        if (hasRoutStrategy()) {
            builder.append(", routStrategy=").append(routStrategy());
        }
        if (hasRouteDeliveryMethod()) {
            builder.append(", routeDeliveryMethod=").append(routeDeliveryMethod());
        }
        if (hasExDestination()) {
            ExDestination exDestination = exDestination();
            if (exDestination == null) {
                builder.append(", exDestination=").append(exDestinationRaw());
            }
            else {
                builder.append(", exDestination=").append(exDestination.name());
            }
        }
        if (hasCrossTradeFlag()) {
            CrossTradeFlag crossTradeFlag = crossTradeFlag();
            if (crossTradeFlag == null) {
                builder.append(", crossTradeFlag=").append(crossTradeFlagRaw());
            }
            else {
                builder.append(", crossTradeFlag=").append(crossTradeFlag.name());
            }
        }
        if (hasLocateBroker()) {
            builder.append(", locateBroker=").append(locateBroker());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
